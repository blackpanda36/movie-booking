import "../../css/Seat.css"


const Footer = ({selectedSeats,totalPrice,onBookSeats})=>{
    return(
        <div className="seatlayout-footer">
            <div className="footer-info">Total Price
                <input
                type="text"
                value={selectedSeats.join(", ")}
                readOnly
                placeholder="selected seats"
                />
                <input
                type="text"
                value={totalPrice}
                readOnly
                placeholder="price"
                />
                
            </div>
            <button className="proceed-btn" onClick={onBookSeats}>Proceed</button>
        </div>
    )
}

export default Footer;