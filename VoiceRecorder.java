
import javax.sound.sampled.*;
import java.io.*;
import java.util.Scanner;

public class VoiceRecorder {
    private AudioFileFormat.Type fileType = AudioFileFormat.Type.WAVE;
    private TargetDataLine line;
    private AudioFormat format;
    private File audioFile;
    
    // Audio format configuration
    private static final float SAMPLE_RATE = 16000;
    private static final int SAMPLE_SIZE_IN_BITS = 16;
    private static final int CHANNELS = 1; // Mono
    private static final boolean SIGNED = true;
    private static final boolean BIG_ENDIAN = false;
    
    public VoiceRecorder() {
        // Define audio format
        format = new AudioFormat(SAMPLE_RATE, SAMPLE_SIZE_IN_BITS, 
                                CHANNELS, SIGNED, BIG_ENDIAN);
        audioFile = new File("recorded_audio.wav");
    }
    
    /**
     * Start recording audio from microphone
     */
    public void startRecording() {
        try {
            DataLine.Info info = new DataLine.Info(TargetDataLine.class, format);
            
            // Check if system supports the data line
            if (!AudioSystem.isLineSupported(info)) {
                System.out.println("Line not supported");
                return;
            }
            
            line = (TargetDataLine) AudioSystem.getLine(info);
            line.open(format);
            line.start();
            
            System.out.println("Recording started. Press Enter to stop...");
            
            // Start recording in a separate thread
            Thread recordingThread = new Thread(() -> {
                AudioInputStream ais = new AudioInputStream(line);
                try {
                    AudioSystem.write(ais, fileType, audioFile);
                } catch (IOException e) {
                    System.err.println("Error during recording: " + e.getMessage());
                }
            });
            
            recordingThread.start();
            
        } catch (LineUnavailableException e) {
            System.err.println("Audio line unavailable: " + e.getMessage());
        }
    }
    
    /**
     * Stop recording
     */
    public void stopRecording() {
        if (line != null) {
            line.stop();
            line.close();
            System.out.println("Recording stopped and saved to: " + audioFile.getName());
        }
    }
    
    /**
     * Play the recorded audio file
     */
    public void playRecording() {
        if (!audioFile.exists()) {
            System.out.println("No recording found. Please record first.");
            return;
        }
        
        try {
            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(audioFile);
            Clip clip = AudioSystem.getClip();
            clip.open(audioInputStream);
            
            System.out.println("Playing recording...");
            clip.start();
            
            // Wait for the clip to finish playing
            while (!clip.isRunning()) {
                Thread.sleep(10);
            }
            while (clip.isRunning()) {
                Thread.sleep(10);
            }
            
            clip.close();
            audioInputStream.close();
            System.out.println("Playback finished.");
            
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            System.err.println("Error during playback: " + e.getMessage());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Playback interrupted");
        }
    }
    
    /**
     * Play any audio file by path
     */
    public void playAudioFile(String filePath) {
        File file = new File(filePath);
        if (!file.exists()) {
            System.out.println("File not found: " + filePath);
            return;
        }
        
        try {
            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(file);
            Clip clip = AudioSystem.getClip();
            clip.open(audioInputStream);
            
            System.out.println("Playing: " + filePath);
            clip.start();
            
            // Wait for the clip to finish playing
            while (!clip.isRunning()) {
                Thread.sleep(10);
            }
            while (clip.isRunning()) {
                Thread.sleep(10);
            }
            
            clip.close();
            audioInputStream.close();
            System.out.println("Playback finished.");
            
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            System.err.println("Error playing file: " + e.getMessage());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Playback interrupted");
        }
    }
    
    /**
     * Display available audio mixers (input/output devices)
     */
    public void listAudioDevices() {
        System.out.println("\nAvailable Audio Mixers:");
        Mixer.Info[] mixerInfos = AudioSystem.getMixerInfo();
        for (int i = 0; i < mixerInfos.length; i++) {
            System.out.println(i + ": " + mixerInfos[i].getName() + 
                             " - " + mixerInfos[i].getDescription());
        }
        System.out.println();
    }
    
    public static void main(String[] args) {
        VoiceRecorder recorder = new VoiceRecorder();
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== Voice Recorder Application ===");
        System.out.println("Make sure your microphone is connected and working.");
        
        while (true) {
            System.out.println("\nChoose an option:");
            System.out.println("1. Start Recording");
            System.out.println("2. Play Last Recording");
            System.out.println("3. Play Audio File (by path)");
            System.out.println("4. List Audio Devices");
            System.out.println("5. Exit");
            System.out.print("Enter choice (1-5): ");
            
            String choice = scanner.nextLine();
            
            switch (choice) {
                case "1":
                    recorder.startRecording();
                    // Wait for user to press Enter to stop recording
                    scanner.nextLine();
                    recorder.stopRecording();
                    break;
                    
                case "2":
                    recorder.playRecording();
                    break;
                    
                case "3":
                    System.out.print("Enter audio file path: ");
                    String filePath = scanner.nextLine();
                    recorder.playAudioFile(filePath);
                    break;
                    
                case "4":
                    recorder.listAudioDevices();
                    break;
                    
                case "5":
                    System.out.println("Goodbye!");
                    scanner.close();
                    System.exit(0);
                    break;
                    
                default:
                    System.out.println("Invalid choice. Please enter 1-5.");
            }
        }
    }
}
