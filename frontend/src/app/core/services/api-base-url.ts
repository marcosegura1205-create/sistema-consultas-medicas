// Base URL del backend para que funcione en local y dentro de Docker.
// - En local: backend en localhost:8080
// - En Docker Compose: backend por nombre de servicio "backend"

export const API_BASE_URL = (() => {
  if (typeof window === 'undefined') return 'http://backend:8080/api';

  const hostname = window.location.hostname;

  if (hostname === 'localhost' || hostname === '127.0.0.1') {
    return 'http://localhost:8080/api';
  }

  return 'http://backend:8080/api';
})();
