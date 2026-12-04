import { Routes, Route } from 'react-router-dom'
import Login from './pages/Login'
import Register from './pages/Register'
import Dashboard from './pages/Dashboard'
import Chat from './pages/Chat'
import ProtectedRoute from './pages/ProtectedRoute'
import { AuthProvider } from './pages/context/AuthContext'

function App() {
  return (
    <AuthProvider>
      <Routes>
          <Route path="/login" element={<Login />} />
          <Route path="/register" element={<Register />} />

          <Route element={<ProtectedRoute/>}>
            <Route path="/dashboard" element={<Dashboard />} />
            <Route path="/chat/:fileId" element = {<Chat />} />
          </Route>
          <Route path="/" element={<Login />} /> 
      </Routes>
    </AuthProvider>
  )
}

export default App
