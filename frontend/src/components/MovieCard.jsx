
import { Link } from "react-router-dom";
import { Clock3, ArrowUpRight } from "lucide-react";

function MovieCard({ movie }) {
  return (
    <article className="movie-card">
      <Link to={`/movies/${movie.id}`} className="poster-container">
        {movie.imageUrl ? (
          <img
            src={movie.imageUrl}
            alt={movie.title}
            className="movie-poster"
          />
        ) : (
          <div className="poster-placeholder">CINEBOOK</div>
        )}

        <div className="poster-overlay">
          <span>VIEW DETAILS <ArrowUpRight size={16} /></span>
        </div>
      </Link>

      <div className="movie-card-info">
        <div>
          <h3>{movie.title}</h3>
          <p>{movie.genre} · {movie.language}</p>
        </div>

        <span className="duration">
          <Clock3 size={14} />
          {movie.duration} min
        </span>
      </div>
    </article>
  );
}

export default MovieCard;
