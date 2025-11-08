import MovieComponent from "../components/MovieComponent"
import { useState ,useEffect } from "react"
import '../css/Home.css'
import { getPopularMovies } from "../services/api";


function Home(){
    const [searchQuery , setSearhQuery] = useState("");
    
    const [movies , setMovies] = useState([]);
    async function fetchMovies() {
    const data = await getPopularMovies(); // ✅ wait for the data
    setMovies(data); // store in state
    }
    useEffect(() => {
    fetchMovies(); // <-- executes the async fetch
    }, []);

   
    console.log(movies)
    const handleSearch = (e) => {
        e.preventDefault();
        alert(searchQuery);
        setSearhQuery("--")
    }

    return(
        <div className="home">
            <form onSubmit={handleSearch} className="search-form"> 
                <input type="text" placeholder="search movies....." className="seach-input"
                 value={searchQuery}
                 onChange={(e)=>{setSearhQuery(e.target.value)}}
                 />
                <button type="submit" className="search-button">Search</button>
            </form>
            <div className="movies-grid">
                {movies.map((movie,index) => movie.movieName.toLowerCase().startsWith(searchQuery)&&( <MovieComponent movie={movie} key={movie.movieName||index}/> )) }
            </div>
        </div>
    )
}

export default Home