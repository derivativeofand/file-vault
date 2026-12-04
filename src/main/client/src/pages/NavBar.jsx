import  { useAuth } from './context/AuthContext'

function NavBar() {
    const { username, logout } = useAuth();

    return (
        <nav className="flex items-center justify-between gap-4 bg-white px-6 py-4 shadow-md">
            <span className="shrink-0 text-lg font-semibold text-gray-800">File Vault</span>

            <div className="flex min-w-0 items-center gap-4">
                <span className="truncate text-sm text-gray-700">Hello {username}</span>
                <button type="button" onClick={logout} className="shrink-0 text-sm text-blue-600 hover:underline cursor-pointer">Logout</button>
            </div>
        </nav>
    )
}

export default NavBar