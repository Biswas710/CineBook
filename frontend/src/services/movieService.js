import api from "./api";

export const getAllMovies = async () => {
  const response = await api.get("/request/getMovies");
  return response.data;
};

export const getMovieById = async (id) => {
  const response = await api.get(`/request/getMovies/${id}`);
  return response.data;
};