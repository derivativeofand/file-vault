import NavBar from './NavBar';
import { useParams } from 'react-router-dom';
import MyChatBot from './MyChatBot';

function Chat() {
    let { fileId } = useParams();
    return (
        <div className="flex h-dvh flex-col bg-gray-100">
            <NavBar />
            <div className="min-h-0 flex-1 [&>div]:h-full [&>div>div]:h-full">
                <MyChatBot fileId={fileId}/>
            </div>
        </div>
    )
}

export default Chat;