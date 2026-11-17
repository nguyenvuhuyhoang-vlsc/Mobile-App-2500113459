package vn.edu.vlsc.lab3

import android.os.Bundle
import android.webkit.WebViewClient
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import vn.edu.vlsc.lab3.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { view, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }

        // Setup WebView
        setupWebView()

        // Button YouTube
        binding.btnYouTube.setOnClickListener {
            binding.webView.loadUrl("https://m.youtube.com")
        }

        // Button Facebook
        binding.btnFacebook.setOnClickListener {
            binding.webView.loadUrl("https://m.facebook.com")
        }
    }

    private fun setupWebView() {
        binding.webView.settings.apply {
            javaScriptEnabled = true
            domStorageEnabled = true
            loadsImagesAutomatically = true
        }
        binding.webView.webViewClient = WebViewClient()
        // Default load YouTube
        binding.webView.loadUrl("https://m.youtube.com")
    }
}
