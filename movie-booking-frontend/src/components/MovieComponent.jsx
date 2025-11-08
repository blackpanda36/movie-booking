import { Link } from 'react-router-dom'
import '../css/MovieComponent.css'

export default function MovieComponent({movie}){
    function onFavarateClick(){
        alert("clicked")
    }
    return(
        <Link to="/seats" 
        state={{showId:movie.showId}}
        
        style={{ textDecoration: "none", color: "inherit" }}>
        <div className="movie-component">
            <div className="movie-poster">
                <img src={movie.posterURL} alt={movie.title}></img>
                <div className="movie-overlay">
                    <button className="favarate-btn" onClick={onFavarateClick}>❤️</button>
                </div>
            </div>
            <div className="movie-info">
                <h3>{movie.movieName}</h3>
                <p>{movie.releaseDate}</p>
            </div>
        </div>
        </Link>
    )
}