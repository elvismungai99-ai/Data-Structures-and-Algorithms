//    import java.util.LinkedList;
//    import java.util.Queue;
//
//    public interface MediaControl {
//        void play();
//
//        void pause();
//
//        void stop();
//
//        void seek(int seconds);
//
//        void volume(int volume);
//
//        String getStatus();
//    }
//
//    public abstract class AbstractMediaPlayer extends MediaControl {
//        protected String mediaTittle;
//        protected int currentPosition;
//        protected int volume;
//        protected boolean isPlaying;
//
//        protected enum PlayerState {
//            STOPPED, PLAYING, PAUSED, BUFFERING
//        }
//        protected PlayerState playerState;
//
//        public AbstractMediaPlayer(String mediaTittle) {
//            this.mediaTittle = mediaTittle; //helps to store the media name
//
//            this.playerState = PlayerState.STOPPED; // shows the state at which the media is currently in
//
//            this.currentPosition = 0; // shows that the media starts at the beginning
//
//            this.volume = 50; // default volume
//
//            this.isPlaying = false; // shows that the media is not playing yet
//        }
//
//        @Override
//        public void setVolume(int volume) {
//            if (volume < 0) volume =0;
//            if (volume > 100) volume = 100;
//            this.volume = volume;
//            System.out.println("Volume set to " + this.volume);
//        }
//
//        @Override
//        public String getStatus() {
//            return "[" + mediaTittle +"] State:" + playerState
//                    + "| Position:" + currentPosition + "s"
//                    + "| volume:" + volume;
//        }
//
//        protected abstract void loadStream();
//        protected abstract void releaseStream();
//
//    }
//
//
//    public class StreamBuffer {
//        private Queue< byte[]>buffer;
//
//        private final int MAX_BUFFER_SIZE = 10; // max of 10 chunks in buffer
//
//        public StreamBuffer() {
//            this.buffer = new LinkedList<>();
//        }
//
//        public synchronized void addChunk(byte[] chunk) {
//            if (buffer.size() >= MAX_BUFFER_SIZE) {
//                buffer.offer(chunk);
//                System.out.println("Buffered chunk" + chunk.length + "bytes");
//
//            }else  {
//                System.out.println("Buffer full dropping the chunk");
//            }
//        }
//        public synchronized byte[] getNextChunk() {
//            return buffer.poll(); // returns null if the chunk is empty
//        }
//
//        // this checks if the buffer is empty
//        public boolean isEmpty() {
//            return buffer.isEmpty();
//        }
//    }
//
//    public class AudioPlayer extends AbstractMediaPlayer {
//
//        private StreamBuffer streamBuffer;
//        private String audioFormat;
//
//        public AudioPlayer(String mediaTittle, String audioFormat) {
//            super(mediaTittle);
//            this.audioFormat = audioFormat;
//            this.streamBuffer = new StreamBuffer();
//        }
//
//        @Override
//        protected void loadStream() {
//            System.out.println("Loading stream[" + mediaTittle + "]" + audioFormat);
//            playerState = PlayerState.BUFFERING;
//
//            for (int i=0; i<5; i++) {
//                byte[] chunk = new byte[128];
//                buffer.addChunk(chunk);
//            }
//        }
//
//        @Override
//        protected void releaseStream() {
//            System.out.println("Releasing audio for:" + mediaTittle);
//        }
//
//        @Override
//        public void play() {
//            if (playerState == PlayerState.PLAYING) {
//                System.out.println("Playing audio for:" + mediaTittle);
//                return;
//            }
//            loadStream();
//
//            if (streamBuffer==isPlaying()) {
//                playerState = PlayerState.PLAYING;
//                isPlaying = true;
//                System.out.println("audio is playing: " + mediaTittle);
//
//            }else  {
//                System.out.println("Buffering... please wait");
//            }
//        }
//
//        @Override
//        public void pause() {
//            if (playerState == PlayerState.PAUSED) {
//                System.out.println("audio paused for:" + mediaTittle);
//                return;
//            }
//            loadStream();
//
//            if (streamBuffer==null) {
//                playerState = PlayerState.PAUSED;
//                System.out.println("audio is paused: " + mediaTittle);
//
//            }else {
//                System.out.println("Buffering... please wait");
//            }
//        }
//
//        @Override
//        public void stop() {
//
//        }
//
//        @Override
//        public void seek(int seconds) {
//
//        }
//
//        @Override
//        public void volume(int volume) {
//
//        }
//
//
//    }
//
//
//    public class StreamingPlatform {
//
//    }
