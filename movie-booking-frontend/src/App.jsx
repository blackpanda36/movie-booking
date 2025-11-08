
import './css/App.css'
import MovieComponent from "./components/MovieComponent"
import Favarites from './pages/Favarites';
import Home from './pages/Home';
import { Routes,Route } from 'react-router-dom';
import NavBar from './components/NavBar';
import SeatLayout from './pages/SeatLayout';

function App() {
  const movieNumber=1;
  return (
    <div>
    <NavBar/>
    <main className="main-content">
      <Routes>
        <Route path="/" element={<Home/>}></Route>
        <Route path="/favarite" element={<Favarites/>}></Route>
        <Route path="/seats" element={<SeatLayout/>}></Route>
      </Routes>
    </main>
    </div>
  )
}
export default App

// function Text({display}){
//   return(
//     <div>
//       <p>{display}</p>
//     </div>
//   )
// }

