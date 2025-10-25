import { useState } from 'react';
import apiClient from './api/apiClient'; // Importamos nuestro cliente Axios
import './App.css'; // Importamos los estilos
import EmpleadoCRUD from './components/EmpleadoCRUD';

function App() {
  // Estados para guardar el login y la clave que el usuario escribe
  const [login, setLogin] = useState('');
  const [clave, setClave] = useState('');
  const [error, setError] = useState(''); // Estado para mensajes de error
  const [loggedIn, setLoggedIn] = useState(false); // Estado para saber si ya inició sesión

  // Esta función se ejecuta cuando el usuario envía el formulario
  const handleSubmit = async (e) => {
    e.preventDefault(); // Evita que la página se recargue
    setError(''); // Limpia errores anteriores

    try {
      // Usamos apiClient para llamar al endpoint /auth/login
      // Enviamos un objeto que coincide con el DTO (LoginRequest) del backend
      const response = await apiClient.post('/auth/login', {
        login: login,
        clave: clave
      });

      // Si el backend responde OK (código 200)
      console.log('Respuesta del servidor:', response.data);
      alert('¡Login exitoso!');
      setLoggedIn(true); // Marcamos como logueado
    
    } catch (err) {
      // Si el backend responde con error (ej: 401 Unauthorized)
      console.error('Error en el login:', err);
      setError('Error: Credenciales incorrectas. Inténtalo de nuevo.');
      setLoggedIn(false);
    }
  };

  // --- Renderizado ---
  
  // Si ya inició sesión, mostramos el panel de admin (por ahora un saludo)
  // ...
  if (loggedIn) {
    // Ahora el fondo no estará centrado, sino que será un panel normal
    return (
      <div className="App-admin"> 
        <h1>Panel de Administración</h1>
        <EmpleadoCRUD /> {}
      </div>
    );
  }
// ...

  // Si no ha iniciado sesión, mostramos el formulario de login
  return (
    <div className="App">
      <form className="login-form" onSubmit={handleSubmit}>
        <h2>Inicio de Sesión</h2>
        
        <div className="input-group">
          <label htmlFor="login">Usuario</label>
          <input
            type="text"
            id="login"
            value={login}
            onChange={(e) => setLogin(e.target.value)} // Actualiza el estado 'login'
            required
          />
        </div>

        <div className="input-group">
          <label htmlFor="clave">Contraseña</label>
          <input
            type="password"
            id="clave"
            value={clave}
            onChange={(e) => setClave(e.target.value)} // Actualiza el estado 'clave'
            required
          />
        </div>

        {/* Mostramos el mensaje de error si existe */}
        {error && <p className="error-message">{error}</p>}

        <button type="submit">Ingresar</button>
      </form>
    </div>
  );
}

export default App;