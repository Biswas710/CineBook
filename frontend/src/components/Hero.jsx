
import { Link } from "react-router-dom";
import { ArrowRight, Play } from "lucide-react";

function Hero() {
  return (
    <section className="hero">
      <div className="hero-overlay"></div>

      <div className="hero-content">
        <span className="hero-tag">
          <span className="live-dot"></span>
          YOUR CINEMA EXPERIENCE
        </span>

        <h1>
          Movies are better
          <br />
          on the <span>big screen.</span>
        </h1>

        <p>
          Discover the latest movies, explore available shows
          and reserve your favourite seats with CineBook.
        </p>

        <div className="hero-actions">
          <Link to="/movies" className="primary-btn">
            Explore Movies <ArrowRight size={18} />
          </Link>

          <Link to="/movies" className="secondary-btn">
            <Play size={17} /> Browse Collection
          </Link>
        </div>
      </div>
    </section>
  );
}

export default Hero;
