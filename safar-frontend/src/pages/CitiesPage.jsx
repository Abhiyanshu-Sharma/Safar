import { useEffect, useState } from 'react';
import { getCities } from '../api/cityApi';

export default function CitiesPage() {
  const [cities, setCities] = useState([]);

  useEffect(() => {
    getCities()
      .then((res) => setCities(res.data))
      .catch((err) => console.error(err));
  }, []);

  return (
    <div style={{ minHeight: '100vh', background: '#f9fafb', padding: '48px 16px', fontFamily: 'system-ui, -apple-system, sans-serif' }}>
      <div style={{ maxWidth: 520, margin: '0 auto', background: '#ffffff', border: '1px solid #e5e7eb', borderRadius: 10, overflow: 'hidden', boxShadow: '0 1px 2px rgba(0,0,0,0.04)' }}>
        <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', padding: '18px 20px', borderBottom: '1px solid #e5e7eb' }}>
          <div>
            <h1 style={{ fontSize: 18, fontWeight: 600, margin: 0, color: '#111827' }}>Cities</h1>
          </div>
          <span style={{ fontSize: 12, fontWeight: 500, color: '#374151', background: '#f3f4f6', padding: '4px 10px', borderRadius: 999 }}>
            {cities.length} total
          </span>
        </div>

        <ul style={{ listStyle: 'none', padding: 0, margin: 0 }}>
          {cities.map((city, index) => (
            <li
              key={city.cityId}
              style={{
                display: 'flex',
                alignItems: 'center',
                justifyContent: 'space-between',
                padding: '12px 20px',
                borderBottom: index === cities.length - 1 ? 'none' : '1px solid #f3f4f6',
                fontSize: 14,
                color: '#1f2937',
              }}
            >
              <div style={{ display: 'flex', alignItems: 'center', gap: 12 }}>
                <span style={{ fontSize: 12, color: '#9ca3af', width: 20 }}>{index + 1}</span>
                <span>{city.name}</span>
              </div>
              <span style={{ fontSize: 12, color: '#6b7280' }}>
                {city.state?.name}
              </span>
            </li>
          ))}
        </ul>
      </div>
    </div>
  );
}