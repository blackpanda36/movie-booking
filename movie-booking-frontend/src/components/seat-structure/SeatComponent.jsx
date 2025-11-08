import { useState } from 'react';
import '../../css/Seat.css'
function SeatComponent ({seat ,onSeatClick , isSelected}){

const handleClick =() =>{
    if(seat.available){
        onSeatClick();
    }
};
return(
        <div className={`seat-component ${seat.available ? "seat-available":"seat-unavailable"} ${isSelected?"seat-selected" :""}`} onClick={handleClick}>
            <div className="seat-info">
                <h5 className='seat-no'>{seat.seat_no}</h5>
                {/* <h5 className='seat-type'>{seat.seat_type}</h5> */}
                <h5 className='seat-type'>{seat.available ?"available":"booked"}</h5>

            </div>
        </div>
);
}

export default SeatComponent;
