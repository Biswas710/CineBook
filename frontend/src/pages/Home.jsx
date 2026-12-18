
import { useEffect, useState } from "react";
import { Link } from "react-router-dom";
import { ArrowRight } from "lucide-react";

import Hero from "../components/Hero";
import MovieCard from "../components/MovieCard";
import { getAllMovies } from "../services/movieService";

function Home() {
    
  const [movies, setMovies] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");

  useEffect(() => {
    const loadMovies = async () => {
      try {
        const data = await getAllMovies();
        setMovies(data);
      } catch (error) {
        console.error(error);
        setError("Unable to load movies. Check your backend.");
      } finally {
        setLoading(false);
      }
    };

    loadMovies();
  }, []);

  return (
    <main>
      <Hero />

      <section className="movies-section">
        <div className="section-heading">
          <div>
            <span className="section-tag">HANDPICKED FOR YOU</span>
            <h2>Now Showing</h2>
            <p>Discover what's playing at CineBook.</p>
          </div>

          <Link to="/movies" className="view-all">
            View all movies <ArrowRight size={17} />
          </Link>
        </div>

        {loading && <p className="message">Loading movies...</p>}

        {error && <p className="error-message">{error}</p>}

        {!loading && !error && movies.length === 0 && (
          <p className="message">No movies available.</p>
        )}

        <div className="movie-grid">
          {movies.slice(0, 4).map((movie) => (
            <MovieCard key={movie.id} movie={movie} />
          ))}
        </div>
      </section>
    </main>
  );
}

export default Home;
