import { useEffect, useState } from 'react';
import { getStates } from '../api/stateApi';

export default function StatesPage() {
  const [states, setStates] = useState([]);

  useEffect(() => {
    getStates()
      .then((res) => setStates(res.data))
      .catch((err) => console.error(err));
  }, []);

  return (
    <div style={{ minHeight: '100vh', background: '#f9fafb', padding: '48px 16px', fontFamily: 'system-ui, -apple-system, sans-serif' }}>
      <div style={{ maxWidth: 520, margin: '0 auto', background: '#ffffff', border: '1px solid #e5e7eb', borderRadius: 10, overflow: 'hidden', boxShadow: '0 1px 2px rgba(0,0,0,0.04)' }}>
        <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', padding: '18px 20px', borderBottom: '1px solid #e5e7eb' }}>
          <div>
            <h1 style={{ fontSize: 18, fontWeight: 600, margin: 0, color: '#111827' }}>States</h1>
            <p style={{ fontSize: 12, color: '#6b7280', margin: '2px 0 0' }}>Safar Admin</p>
          </div>
          <span style={{ fontSize: 12, fontWeight: 500, color: '#374151', background: '#f3f4f6', padding: '4px 10px', borderRadius: 999 }}>
            {states.length} total
          </span>
        </div>

        <ul style={{ listStyle: 'none', padding: 0, margin: 0 }}>
          {states.map((state, index) => (
            <li
              key={state.stateId}
              style={{
                display: 'flex',
                alignItems: 'center',
                gap: 12,
                padding: '12px 20px',
                borderBottom: index === states.length - 1 ? 'none' : '1px solid #f3f4f6',
                fontSize: 14,
                color: '#1f2937',
              }}
            >
              <span style={{ fontSize: 12, color: '#9ca3af', width: 20 }}>{index + 1}</span>
              <span>{state.name}</span>
            </li>
          ))}
        </ul>
      </div>
    </div>
  );
}