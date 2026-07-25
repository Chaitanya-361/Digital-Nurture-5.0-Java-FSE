import React from 'react';
import { BrowserRouter as Router, Routes, Route, Link } from 'react-router-dom';
import Counter from './components/Counter';
import StudentForm from './components/StudentForm';
import CountryList from './components/CountryList';

function App() {
  return (
    <Router>
      <div style={{ padding: '20px', fontFamily: 'Arial, sans-serif' }}>
        <h1>Digital Nurture 5.0 - React Assignments</h1>
        <nav style={{ marginBottom: '20px' }}>
          <Link to="/" style={{ marginRight: '10px' }}>Home</Link>
          <Link to="/counter" style={{ marginRight: '10px' }}>Counter (State)</Link>
          <Link to="/form" style={{ marginRight: '10px' }}>Form (Controlled)</Link>
          <Link to="/list">Country List (Props & Map)</Link>
        </nav>
        <hr />
        <Routes>
          <Route path="/" element={<h3>Welcome to the React Assignments Dashboard. Please select a module above.</h3>} />
          <Route path="/counter" element={<Counter />} />
          <Route path="/form" element={<StudentForm />} />
          <Route path="/list" element={<CountryList />} />
        </Routes>
      </div>
    </Router>
  );
}

export default App;
