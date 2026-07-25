import React, { useState, useEffect } from 'react';

function CountryList() {
  const [countries, setCountries] = useState([]);

  // Simulating an API call (connecting with Week 4 Spring REST)
  useEffect(() => {
    // Mock data based on the Week 4 REST API assignment
    const mockData = [
      { code: 'US', name: 'United States' },
      { code: 'DE', name: 'Germany' },
      { code: 'IN', name: 'India' },
      { code: 'JP', name: 'Japan' }
    ];
    setCountries(mockData);
  }, []);

  return (
    <div>
      <h2>Lists, Keys, and Effect Hook Assignment</h2>
      <ul>
        {countries.map((country) => (
          <li key={country.code}>
            <strong>{country.code}</strong> - {country.name}
          </li>
        ))}
      </ul>
    </div>
  );
}

export default CountryList;
