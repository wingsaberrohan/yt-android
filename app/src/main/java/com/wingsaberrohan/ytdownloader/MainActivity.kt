package com.wingsaberrohan.ytdownloader

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.wingsaberrohan.ytdownloader.databinding.ActivityMainBinding

/**
 * Main screen: paste URL, choose format (Audio/Video), and download.
 * Shares the same concept as the desktop YouTube Downloader; actual download
 * implementation can use a backend or an Android-compatible library.
 */
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupFormatSpinner()
        handleSharedUrl(intent)
        binding.downloadButton.setOnClickListener { onDownloadClicked() }
        binding.pasteButton.setOnClickListener { pasteFromClipboard() }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        handleSharedUrl(intent)
    }

    private fun setupFormatSpinner() {
        val formats = listOf(
            getString(R.string.format_audio_mp3),
            getString(R.string.format_video_mp4)
        )
        binding.formatSpinner.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            formats
        )
    }

    private fun handleSharedUrl(intent: Intent?) {
        if (intent?.action != Intent.ACTION_SEND || intent.type != "text/plain") return
        val shared = intent.getStringExtra(Intent.EXTRA_TEXT)
        if (!shared.isNullOrBlank()) {
            binding.urlInput.setText(shared.trim())
        }
    }

    private fun pasteFromClipboard() {
        val clip = getSystemService(android.content.ClipboardManager::class.java)?.primaryClip
        val text = clip?.takeIf { it.itemCount > 0 }?.getItemAt(0)?.text?.toString()
        if (!text.isNullOrBlank()) {
            binding.urlInput.setText(text.trim())
            Toast.makeText(this, R.string.pasted, Toast.LENGTH_SHORT).show()
        } else {
            Toast.makeText(this, R.string.clipboard_empty, Toast.LENGTH_SHORT).show()
        }
    }

    private fun onDownloadClicked() {
        val url = binding.urlInput.text?.toString()?.trim()
        if (url.isNullOrBlank()) {
            Toast.makeText(this, R.string.enter_url, Toast.LENGTH_SHORT).show()
            return
        }
        if (!url.startsWith("http://") && !url.startsWith("https://")) {
            Toast.makeText(this, R.string.invalid_url, Toast.LENGTH_SHORT).show()
            return
        }
        // TODO: integrate your download logic (backend API or Android library).
        // For now, show a placeholder message.
        binding.statusText.append(getString(R.string.ready_to_download, url) + "\n")
        Toast.makeText(this, R.string.placeholder_download, Toast.LENGTH_LONG).show()
    }
}
