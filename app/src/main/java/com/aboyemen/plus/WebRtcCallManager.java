package com.aboyemen.plus;

import android.content.Context;
import org.webrtc.AudioSource;
import org.webrtc.AudioTrack;
import org.webrtc.PeerConnectionFactory;

/** WebRTC media layer. Supabase Realtime signaling is connected in the next integration step. */
public final class WebRtcCallManager {
    private PeerConnectionFactory factory;
    private AudioSource audioSource;
    private AudioTrack audioTrack;

    public void start(Context context) {
        PeerConnectionFactory.initialize(PeerConnectionFactory.InitializationOptions.builder(context).createInitializationOptions());
        factory = PeerConnectionFactory.builder().createPeerConnectionFactory();
        audioSource = factory.createAudioSource(new org.webrtc.MediaConstraints());
        audioTrack = factory.createAudioTrack("abu-yemen-audio", audioSource);
    }

    public AudioTrack getAudioTrack() { return audioTrack; }

    public void close() {
        if (audioTrack != null) audioTrack.dispose();
        if (audioSource != null) audioSource.dispose();
        if (factory != null) factory.dispose();
        audioTrack = null; audioSource = null; factory = null;
    }
}
