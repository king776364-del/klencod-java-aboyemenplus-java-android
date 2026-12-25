package com.aboyemen.plus;

import android.content.Context;
import android.media.MediaRecorder;
import java.io.File;

public final class VoiceRecorder {
    private MediaRecorder recorder;
    private File output;

    public File start(Context context) throws Exception {
        output = new File(context.getCacheDir(), "voice_" + System.currentTimeMillis() + ".m4a");
        recorder = new MediaRecorder();
        recorder.setAudioSource(MediaRecorder.AudioSource.MIC);
        recorder.setOutputFormat(MediaRecorder.OutputFormat.MPEG_4);
        recorder.setAudioEncoder(MediaRecorder.AudioEncoder.AAC);
        recorder.setOutputFile(output.getAbsolutePath());
        recorder.prepare();
        recorder.start();
        return output;
    }

    public File stop() {
        if (recorder == null) return null;
        try { recorder.stop(); } catch (RuntimeException ignored) { }
        recorder.release(); recorder = null;
        return output;
    }

    public boolean isRecording() { return recorder != null; }
}
