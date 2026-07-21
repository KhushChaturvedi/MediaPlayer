package com.kc.mediaplayer

import android.media.MediaPlayer
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.kc.mediaplayer.databinding.ActivityMainBinding
import android.os.Handler
import android.os.Looper
import android.widget.SeekBar

class MainActivity : AppCompatActivity(){
        private lateinit var binding: ActivityMainBinding
        private lateinit var mediaPlayer: MediaPlayer

        private val songList = arrayOf(R.raw.song , R.raw.song2)

        private val coverlist = arrayOf(R.drawable.cover1 , R.drawable.cover2)

        private val handler = Handler(Looper.getMainLooper())

        private var currentIndex = 0

    override fun onCreate(savedInstanceState : Bundle?){
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        mediaPlayer = MediaPlayer.create(this,R.raw.song)
        binding.ivCover.setImageResource(coverlist[currentIndex])

        binding.btnPlay.setOnClickListener {
            mediaPlayer.start()
            binding.tvStatus.text = "Status : Playing"
            updateSeekBar()
        }

        binding.seekBar.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener{
            override fun onProgressChanged(seekBar: SeekBar, progress: Int, fromUser: Boolean) {
                if(fromUser){
                    mediaPlayer.seekTo(progress)
                }
            }

            override fun onStartTrackingTouch(seekBar: SeekBar) {}
            override fun onStopTrackingTouch(seekBar: SeekBar) {}
        })

        binding.btnPause.setOnClickListener {
            mediaPlayer.pause()
            binding.tvStatus.text = "Status : Paused"
        }

        binding.btnStop.setOnClickListener {
            mediaPlayer.stop()
            mediaPlayer.prepare()
            binding.tvStatus.text = "Status : Stopped"
        }

        binding.prevBtn.setOnClickListener {
            currentIndex = if(currentIndex - 1 < 0) songList.size - 1 else currentIndex - 1
            playSong(currentIndex)
        }

        binding.nextBtn.setOnClickListener {
            currentIndex = (currentIndex + 1 ) % songList.size
            playSong(currentIndex)
        }
        }
    private fun  playSong(index: Int){
        mediaPlayer.release()

        mediaPlayer = MediaPlayer.create(this,songList[index])
        mediaPlayer.start()
        binding.tvStatus.text = "Status:Playing"

        binding.ivCover.setImageResource(coverlist[index])

    }

    private fun updateSeekBar(){
        binding.seekBar.max = mediaPlayer.duration
        binding.seekBar.progress = mediaPlayer.currentPosition
        handler.postDelayed({updateSeekBar()} , 500)
    }

    override fun onDestroy(){
        super.onDestroy()
        mediaPlayer.release()
    }
}
