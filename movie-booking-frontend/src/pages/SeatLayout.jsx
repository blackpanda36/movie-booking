import { useEffect, useState } from "react";
import Footer from "../components/seat-structure/Footer";
import Header from "../components/seat-structure/Header";
import SeatComponent from "../components/seat-structure/SeatComponent";
import { getSeats } from "../services/api";
import { useLocation } from "react-router-dom";
import { postSeats } from "../services/api";
const SeatLayout = () =>{
    const location = useLocation();
    const {movieId} = location.state || {};
    console.log(movieId);
    const [seats ,setSeats ] = useState([]);
    async function fetchSeats() {
        const data  = await getSeats(movieId);
        setSeats(data);
    }
    useEffect(() =>{
        fetchSeats();
        const intervel = setInterval(()=>{
            fetchSeats();
        },100000);
        return ()=>clearInterval(intervel);
    },[]);
    const [totalPrice , setTotalPrice] = useState(0);
    //clicking seat
    const [selectedSeats , setSelectedSeats] = useState([]);
    const handleSeatClick = (seat) =>{
        if (selectedSeats.includes(seat.seat_no)) {
      setSelectedSeats(selectedSeats.filter((s) => s !== seat.seat_no));
      setTotalPrice(totalPrice-seat.price);
     
    } else {
      setSelectedSeats([...selectedSeats, seat.seat_no]);
      setTotalPrice(totalPrice+seat.price);
     
    }
    }
    //Booking Seat
    const handleBookSeats = async ( ) => {
    try {
        const userId=3;
        const showId=movieId;
        const requestedSeats= selectedSeats;
        const result = await postSeats(userId, showId, requestedSeats);
        console.log("Booking successful:", result);
        alert("Seats booked successfully!");
         //removing selected seats
      setSelectedSeats([]);
      setTotalPrice(0);
      fetchSeats();
    
    } catch (err) {
        console.error(err);
        alert("Failed to book seats");
         //removing selected seats
      setSelectedSeats([]);
      setTotalPrice(0);
      fetchSeats();
    }
    };


    return (<>
    <div className="seats-class">
    <div className="header-div">
        <Header/>
    </div>
    <div className="seat-grid">
        {seats.map((seat,index)=> (
            <SeatComponent seat={seat} key={seat.seat_id} onSeatClick={()=>handleSeatClick(seat)} 
            isSelected={selectedSeats.includes(seat.seat_no)}/>
        ))
        }
    </div>
    <div className="seat-footer">
        <Footer selectedSeats={selectedSeats} totalPrice={totalPrice} onBookSeats={handleBookSeats}/>
    </div>
    </div>
    </>)
}

export default SeatLayout;