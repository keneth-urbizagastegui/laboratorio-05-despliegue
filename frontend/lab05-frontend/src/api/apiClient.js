import axios from 'axios';

// Creamos una instancia de Axios con la configuración base
const apiClient = axios.create({
    // Esta es la URL base de tu API en Spring Boot
    baseURL: 'http://localhost:8080/api', 
    headers: {
        'Content-Type': 'application/json'
    }
});

export default apiClient;