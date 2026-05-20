import React, { useState } from "react";
import "./App.css";

function App() {
  const [name, setName] = useState("");
  const [pokemon, setPokemon] = useState(null);
  const [error, setError] = useState("");
  const [loading, setLoading] = useState(false);

  const fetchPokemon = async () => {
    if (!name.trim()) return;

    setLoading(true);
    setError("");
    setPokemon(null);

    try {
      const response = await fetch(
        `http://localhost:8080/api/pokemon/${name.toLowerCase()}`
      );

      if (!response.ok) {
        throw new Error("Pokemon not found!");
      }

      const data = await response.json();
      setPokemon(data);
    } catch (err) {
      setError(err.message);
    } finally {
      setLoading(false);
    }
  };

  const handleKeyDown = (e) => {
    if (e.key === "Enter") fetchPokemon();
  };

  return (
    <div className="container">
      <h1>Pokémon Finder</h1>

      <input
        type="text"
        placeholder="Enter Pokémon name..."
        value={name}
        onChange={(e) => setName(e.target.value)}
        onKeyDown={handleKeyDown}
      />
      <button onClick={fetchPokemon}>Search</button>

      {loading && <p>Loading...</p>}
      {error && <p style={{ color: "red" }}>{error}</p>}

      {pokemon && (
        <div className="card">
          <h2>{pokemon.name.toUpperCase()}</h2>
          <img src={pokemon.image} alt={pokemon.name} />
          <p><strong>Height:</strong> {pokemon.height}</p>
          <p><strong>Weight:</strong> {pokemon.weight}</p>
          <p>
            <strong>Abilities:</strong>{" "}
            {pokemon.abilities.join(", ")}
          </p>
        </div>
      )}
    </div>
  );
}

export default App;