
import { NavLink, Link } from "react-router-dom";
import { Clapperboard, Search } from "lucide-react";

function Navbar() {
  return (
    <nav className="navbar">
      <Link to="/" className="logo">
        <Clapperboard />
        <span>CINE<span className="red">BOOK</span></span>
      </Link>

      <div className="nav-links">
        <NavLink to="/">Home</NavLink>
        <NavLink to="/movies">Movies</NavLink>
      </div>

      <Link to="/movies" className="nav-search">
        <Search size={18} />
        <span>Explore</span>
      </Link>
    </nav>
  );
}

export default Navbar;
