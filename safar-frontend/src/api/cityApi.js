import axios from 'axios';

const BASE_URL = 'http://localhost:8080/api/cities';

export const getCities = () => axios.get(BASE_URL);

export const getCitiesByState = (stateId) =>
  axios.get(`${BASE_URL}/state/${stateId}`);

export const createCity = (stateId, name) =>
  axios.post(BASE_URL, { stateId, name });

export const deleteCity = (id) =>
  axios.delete(`${BASE_URL}/${id}`);