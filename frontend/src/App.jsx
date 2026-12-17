
import { useEffect, useState } from "react";
import "./App.css";

function App() {
  const [movies, setMovies] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");

  useEffect(() => {
    fetch("http://localhost:8080/request/getMovies")
      .then((response) => {
        if (!response.ok) {
          throw new Error("Failed to fetch movies");
        }
        return response.json();
      })
      .then((data) => {
        setMovies(data);
        setLoading(false);
      })
      .catch((err) => {
        setError(err.message);
        setLoading(false);
      });
  }, []);

  return (
    <div className="app">
      <nav className="navbar">
        <h2>CineBook 🎬</h2>
        <span>Movies</span>
      </nav>

      <main className="container">
        <h1>Discover Movies</h1>
        <p className="subtitle">
          Find your favourite movies and book your tickets.
        </p>

        {loading && <p>Loading movies...</p>}

        {error && <p className="error">{error}</p>}

        {!loading && !error && movies.length === 0 && (
          <p>No movies available.</p>
        )}

        <div className="movie-grid">
          {movies.map((movie) => (
            <div className="movie-card" key={movie.id}>
              <div className="movie-poster">
                🎬
              </div>

              <div className="movie-info">
                <h3>{movie.title}</h3>
                <p>{movie.genre}</p>
                <p>{movie.language}</p>
                <p>{movie.duration} minutes</p>

                <button>View Details</button>
              </div>
            </div>
          ))}
        </div>
      </main>
    </div>
  );
}

export default App;
