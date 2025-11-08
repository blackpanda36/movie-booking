const BASE_URL = "http://localhost:8080/movie/getMovies";
const SEAT_URL = "http://localhost:8080/theater/getTheaterSeats"
const BOOK_URL = "http://localhost:8080/ticket/book";

export const getPopularMovies = async() =>{
    const response = await fetch(BASE_URL);
    const data = await response.json();
    return data;
};

export const getSeats = async(showId) =>{
    const response = await fetch(`${SEAT_URL}/${showId}`);
    const data = await response.json();
    return data;
}

export const postSeats = async (userId, showId, requestedSeats) => {
  try {
    const response = await fetch(BOOK_URL, {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
      },
      body: JSON.stringify({
        userId: userId,
        showId: showId,
        requestedSeats: requestedSeats,
      }),
    });

    if (!response.ok) {
      throw new Error("Failed to book seats");
    }

    const data = await response.json();
    return data;
  } catch (error) {
    console.error("Error booking seats:", error);
    throw error;
  }
};