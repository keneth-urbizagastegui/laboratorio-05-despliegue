import React, { useState, useEffect } from 'react';
import apiClient from '../api/apiClient';

// Define el estado inicial y vacío para el formulario
const initialState = {
  nombre: '',
  apellido: '',
  email: '',
  telefono: '',
  fechaContratacion: '',
  salario: '',
  cargo: '',
  departamento: { id: 1 } // Por defecto, asigna al Depto 1 (RRHH)
};

function EmpleadoCRUD() {
  const [empleados, setEmpleados] = useState([]);
  const [error, setError] = useState('');
  
  // --- Estados para el Formulario ---
  // 'formData' guarda lo que el usuario escribe en el formulario
  const [formData, setFormData] = useState(initialState);
  
  // 'isEditing' cambia entre modo "Crear" (false) y "Actualizar" (true)
  const [isEditing, setIsEditing] = useState(false);

  // --- 1. READ (Cargar Empleados) ---
  const fetchEmpleados = async () => {
    try {
      const response = await apiClient.get('/empleados');
      setEmpleados(response.data);
    } catch (err) {
      console.error('Error al cargar empleados:', err);
      setError('No se pudo cargar la lista de empleados.');
    }
  };

  // Carga los empleados solo una vez, al inicio
  useEffect(() => {
    fetchEmpleados();
  }, []);

  // --- 2. DELETE (Eliminar Empleado) ---
  const handleDelete = async (id) => {
    if (window.confirm('¿Estás seguro de que deseas eliminar este empleado?')) {
      try {
        await apiClient.delete(`/empleados/${id}`);
        // Actualiza el estado local para quitar el empleado de la tabla
        setEmpleados(empleados.filter((empleado) => empleado.id !== id));
      } catch (err) {
        console.error('Error al eliminar empleado:', err);
        setError('No se pudo eliminar el empleado.');
      }
    }
  };

  // --- 3. y 4. CREATE / UPDATE (Manejo del Formulario) ---

  // Función genérica para actualizar el estado 'formData'
  const handleChange = (e) => {
    const { name, value } = e.target;
    setFormData(prev => ({
      ...prev,
      [name]: value
    }));
  };

  // Función especial para actualizar el ID del departamento (que es un objeto)
  const handleDeptChange = (e) => {
    const deptId = parseInt(e.target.value, 10);
    setFormData(prev => ({
      ...prev,
      departamento: { id: deptId }
    }));
  };

  // Función para el botón "Editar": carga los datos del empleado en el formulario
  const handleEditClick = (empleado) => {
    setIsEditing(true);
    // Aseguramos que 'departamento' no sea nulo antes de acceder a su 'id'
    const empleadoData = {
      ...empleado,
      departamento: empleado.departamento ? { id: empleado.departamento.id } : { id: 1 }
    };
    setFormData(empleadoData);
    window.scrollTo(0, 0); // Sube al inicio de la página para ver el formulario
  };

  // Función para el botón "Cancelar Edición"
  const handleCancelEdit = () => {
    setIsEditing(false);
    setFormData(initialState); // Limpia el formulario
  };

  // Función que se ejecuta al enviar el formulario (Crear o Actualizar)
  const handleSubmit = async (e) => {
    e.preventDefault(); // Evita que la página se recargue
    setError(''); // Limpia errores

    try {
      if (isEditing) {
        // --- UPDATE (PUT) ---
        // El ID del empleado que estamos editando está en 'formData.id'
        const response = await apiClient.put(`/empleados/${formData.id}`, formData);
        
        // Actualizamos la lista local: reemplazamos el empleado viejo por el nuevo
        setEmpleados(empleados.map(emp => 
          emp.id === formData.id ? response.data : emp
        ));
        alert('¡Empleado actualizado con éxito!');

      } else {
        // --- CREATE (POST) ---
        const response = await apiClient.post('/empleados', formData);
        
        // Actualizamos la lista local: añadimos el nuevo empleado al final
        setEmpleados([...empleados, response.data]);
        alert('¡Empleado creado con éxito!');
      }

      // Reseteamos el formulario
      handleCancelEdit();

    } catch (err) {
      console.error('Error al guardar empleado:', err);
      setError('No se pudo guardar el empleado. Revisa los campos.');
    }
  };

  return (
    <div className="crud-container">
      
      {/* --- FORMULARIO DE CREAR / ACTUALIZAR --- */}
      <h2>{isEditing ? 'Actualizar Empleado' : 'Crear Nuevo Empleado'}</h2>
      <form className="crud-form" onSubmit={handleSubmit}>
        <div className="form-grid">
          <input name="nombre" value={formData.nombre} onChange={handleChange} placeholder="Nombre" required />
          <input name="apellido" value={formData.apellido} onChange={handleChange} placeholder="Apellido" required />
          <input name="email" value={formData.email} onChange={handleChange} placeholder="Email" type="email" required />
          <input name="telefono" value={formData.telefono} onChange={handleChange} placeholder="Teléfono" />
          <input name="cargo" value={formData.cargo} onChange={handleChange} placeholder="Cargo" />
          <input name="salario" value={formData.salario} onChange={handleChange} placeholder="Salario" type="number" step="0.01" required />
          <input name="fechaContratacion" value={formData.fechaContratacion} onChange={handleChange} type="date" required />
          
          <select name="departamento_id" value={formData.departamento.id} onChange={handleDeptChange}>
            {/* Estos IDs vienen de tu script SQL inicial */}
            <option value="1">Recursos Humanos</option>
            <option value="2">Tecnología</option>
            <option value="3">Marketing</option>
            <option value="4">Finanzas</option>
          </select>
        </div>
        
        <div className="form-buttons">
          <button type="submit" className="btn-submit">
            {isEditing ? 'Actualizar' : 'Crear'}
          </button>
          {isEditing && (
            <button type="button" className="btn-cancel" onClick={handleCancelEdit}>
              Cancelar
            </button>
          )}
        </div>
      </form>

      {error && <p className="error-message">{error}</p>}
      
      {/* --- TABLA DE LEER (READ) --- */}
      <h2>Gestión de Empleados</h2>
      <table className="empleados-table">
        <thead>
          <tr>
            <th>ID</th>
            <th>Nombre</th>
            <th>Apellido</th>
            <th>Email</th>
            <th>Cargo</th>
            <th>Acciones</th>
          </tr>
        </thead>
        <tbody>
          {empleados.map((empleado) => (
            <tr key={empleado.id}>
              <td>{empleado.id}</td>
              <td>{empleado.nombre}</td>
              <td>{empleado.apellido}</td>
              <td>{empleado.email}</td>
              <td>{empleado.cargo}</td>
              <td>
                <button className="btn-edit" onClick={() => handleEditClick(empleado)}>
                  Editar
                </button>
                <button className="btn-delete" onClick={() => handleDelete(empleado.id)}>
                  Eliminar
                </button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}

export default EmpleadoCRUD;