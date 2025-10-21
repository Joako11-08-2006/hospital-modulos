import { useEffect, useState } from 'react'
import './App.css'

const API = 'http://localhost:8080/api'

function App() {
  const [pacientes, setPacientes] = useState([])
  const [citas, setCitas] = useState([])
  const [medicos, setMedicos] = useState([])
  const [loading, setLoading] = useState(false)
  const [error, setError] = useState('')

  const [nuevoPaciente, setNuevoPaciente] = useState({
    dni: '', nombres: '', apellidos: '', fechaNacimiento: '', sexo: 'M',
    direccion: '', telefono: '', correo: ''
  })

  const [nuevoMedico, setNuevoMedico] = useState({
    nombres: '', apellidos: '', especialidad: ''
  })

  const [nuevaCita, setNuevaCita] = useState({
    idPaciente: '', idMedico: '', fecha: '', hora: '', motivo: ''
  })

  const fetchPacientes = async () => {
    try {
      setLoading(true)
      const res = await fetch(`${API}/pacientes`)
      const data = await res.json()
      setPacientes(data)
    } catch (e) {
      setError('Cannot load patients. Is backend running?')
    } finally { setLoading(false) }
  }

  const fetchMedicos = async () => {
    try {
      const res = await fetch(`${API}/medicos`)
      const data = await res.json()
      setMedicos(data)
    } catch (e) { /* ignore */ }
  }

  const fetchCitas = async () => {
    try {
      const res = await fetch(`${API}/citas`)
      const data = await res.json()
      setCitas(data)
    } catch (e) { /* ignore */ }
  }

  useEffect(() => {
    fetchPacientes()
    fetchMedicos()
    fetchCitas()
  }, [])

  const onCrearPaciente = async (e) => {
    e.preventDefault()
    setError('')
    try {
      const payload = { ...nuevoPaciente, fechaNacimiento: nuevoPaciente.fechaNacimiento }
      const res = await fetch(`${API}/pacientes`, {
        method: 'POST', headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(payload)
      })
      if (!res.ok) {
        const txt = await res.text()
        throw new Error(txt || 'Error creating patient')
      }
      await fetchPacientes()
      setNuevoPaciente({ dni: '', nombres: '', apellidos: '', fechaNacimiento: '', sexo: 'M', direccion: '', telefono: '', correo: '' })
    } catch (e) {
      setError(e.message)
    }
  }

  const onCrearMedico = async (e) => {
    e.preventDefault()
    setError('')
    try {
      const res = await fetch(`${API}/medicos`, {
        method: 'POST', headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(nuevoMedico)
      })
      if (!res.ok) throw new Error('Error creating doctor')
      await fetchMedicos()
      setNuevoMedico({ nombres: '', apellidos: '', especialidad: '' })
    } catch (e) { setError(e.message) }
  }

  const onAgendarCita = async (e) => {
    e.preventDefault()
    setError('')
    try {
      const payload = { ...nuevaCita, idPaciente: Number(nuevaCita.idPaciente), idMedico: Number(nuevaCita.idMedico) }
      const res = await fetch(`${API}/citas`, {
        method: 'POST', headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(payload)
      })
      if (!res.ok) throw new Error('Error scheduling appointment')
      await fetchCitas()
      setNuevaCita({ idPaciente: '', idMedico: '', fecha: '', hora: '', motivo: '' })
    } catch (e) { setError(e.message) }
  }

  return (
    <div className="container">
      <h1>Sistema de Gestión Hospitalaria</h1>
      {loading && <p>Loading...</p>}
      {error && <p style={{ color: 'red' }}>{error}</p>}

      <section className="panel">
        <h2>Pacientes</h2>
        <form onSubmit={onCrearPaciente} className="grid">
          <input placeholder="DNI" value={nuevoPaciente.dni} onChange={e => setNuevoPaciente(p => ({ ...p, dni: e.target.value }))} />
          <input placeholder="Nombres" value={nuevoPaciente.nombres} onChange={e => setNuevoPaciente(p => ({ ...p, nombres: e.target.value }))} />
          <input placeholder="Apellidos" value={nuevoPaciente.apellidos} onChange={e => setNuevoPaciente(p => ({ ...p, apellidos: e.target.value }))} />
          <input type="date" placeholder="Fecha Nacimiento" value={nuevoPaciente.fechaNacimiento} onChange={e => setNuevoPaciente(p => ({ ...p, fechaNacimiento: e.target.value }))} />
          <select value={nuevoPaciente.sexo} onChange={e => setNuevoPaciente(p => ({ ...p, sexo: e.target.value }))}>
            <option value="M">M</option>
            <option value="F">F</option>
          </select>
          <input placeholder="Dirección" value={nuevoPaciente.direccion} onChange={e => setNuevoPaciente(p => ({ ...p, direccion: e.target.value }))} />
          <input placeholder="Teléfono" value={nuevoPaciente.telefono} onChange={e => setNuevoPaciente(p => ({ ...p, telefono: e.target.value }))} />
          <input type="email" placeholder="Correo" value={nuevoPaciente.correo} onChange={e => setNuevoPaciente(p => ({ ...p, correo: e.target.value }))} />
          <button type="submit">Registrar Paciente</button>
        </form>
        <ul>
          {pacientes.map(p => (
            <li key={p.idPaciente}>{p.dni} - {p.nombres} {p.apellidos} ({p.estado})</li>
          ))}
        </ul>
      </section>

      <section className="panel">
        <h2>Médicos</h2>
        <form onSubmit={onCrearMedico} className="grid">
          <input placeholder="Nombres" value={nuevoMedico.nombres} onChange={e => setNuevoMedico(m => ({ ...m, nombres: e.target.value }))} />
          <input placeholder="Apellidos" value={nuevoMedico.apellidos} onChange={e => setNuevoMedico(m => ({ ...m, apellidos: e.target.value }))} />
          <input placeholder="Especialidad" value={nuevoMedico.especialidad} onChange={e => setNuevoMedico(m => ({ ...m, especialidad: e.target.value }))} />
          <button type="submit">Registrar Médico</button>
        </form>
        <ul>
          {medicos.map(m => (
            <li key={m.idMedico}>{m.nombres} {m.apellidos} - {m.especialidad}</li>
          ))}
        </ul>
      </section>

      <section className="panel">
        <h2>Citas</h2>
        <form onSubmit={onAgendarCita} className="grid">
          <select value={nuevaCita.idPaciente} onChange={e => setNuevaCita(c => ({ ...c, idPaciente: e.target.value }))}>
            <option value="">Paciente</option>
            {pacientes.map(p => (
              <option key={p.idPaciente} value={p.idPaciente}>{p.nombres} {p.apellidos}</option>
            ))}
          </select>
          <select value={nuevaCita.idMedico} onChange={e => setNuevaCita(c => ({ ...c, idMedico: e.target.value }))}>
            <option value="">Médico</option>
            {medicos.map(m => (
              <option key={m.idMedico} value={m.idMedico}>{m.nombres} {m.apellidos}</option>
            ))}
          </select>
          <input type="date" value={nuevaCita.fecha} onChange={e => setNuevaCita(c => ({ ...c, fecha: e.target.value }))} />
          <input type="time" value={nuevaCita.hora} onChange={e => setNuevaCita(c => ({ ...c, hora: e.target.value }))} />
          <input placeholder="Motivo" value={nuevaCita.motivo} onChange={e => setNuevaCita(c => ({ ...c, motivo: e.target.value }))} />
          <button type="submit">Agendar Cita</button>
        </form>
        <ul>
          {citas.map(c => (
            <li key={c.idCita}>
              {c.fecha} {c.hora} - {c.paciente?.nombres} {c.paciente?.apellidos} con {c.medico?.nombres} ({c.estado})
            </li>
          ))}
        </ul>
      </section>
    </div>
  )
}

export default App
