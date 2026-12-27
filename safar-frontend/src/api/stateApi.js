import axios from 'axios';

const API_URL = 'http://localhost:8080/api/states';

export const getStates = () => axios.get(API_URL);
export const createState = (name) => axios.post(API_URL, { name });
export const deleteState = (id) => axios.delete(`${API_URL}/${id}`);