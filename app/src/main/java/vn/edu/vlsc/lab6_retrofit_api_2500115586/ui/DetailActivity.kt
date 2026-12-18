package vn.edu.vlsc.lab6_retrofit_api_2500115586.ui

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import coil.load
import vn.edu.vlsc.lab6_retrofit_api_2500115586.R
import vn.edu.vlsc.lab6_retrofit_api_2500115586.databinding.ActivityDetailBinding
import vn.edu.vlsc.lab6_retrofit_api_2500115586.viewmodel.ProductDetailViewModel

class DetailActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_PRODUCT_ID = "extra_product_id"
    }

    private lateinit var binding: ActivityDetailBinding
    private val viewModel: ProductDetailViewModel by viewModels()

    private var productId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        applyWindowInsets()

        productId = intent.getIntExtra(EXTRA_PRODUCT_ID, -1)
        if (productId != -1) {
            viewModel.loadProductDetail(productId)
        } else {
            binding.tvDetailError.text = getString(R.string.error_network_prefix, "ID sản phẩm không hợp lệ")
            binding.detailLayoutError.visibility = View.VISIBLE
            binding.scrollView.visibility = View.GONE
        }

        observeViewModel()

        binding.btnDetailRetry.setOnClickListener {
            if (productId != -1) {
                viewModel.loadProductDetail(productId)
            }
        }
    }

    private fun applyWindowInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.detailMain) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun observeViewModel() {
        viewModel.product.observe(this) { product ->
            if (product != null) {
                binding.apply {
                    tvDetailTitle.text = product.title
                    tvDetailPrice.text = getString(R.string.product_price, product.price)
                    tvDetailCategory.text = getString(R.string.product_category, product.category ?: "N/A")
                    tvDetailDescription.text = product.description ?: "Chưa có mô tả."

                    product.rating?.let { rating ->
                        tvDetailRating.text = getString(R.string.product_rating, rating.rate, rating.count)
                        tvDetailRating.visibility = View.VISIBLE
                    } ?: run {
                        tvDetailRating.visibility = View.GONE
                    }

                    imgDetailProduct.load(product.imageUrl) {
                        crossfade(true)
                    }
                    imgDetailProduct.contentDescription = getString(R.string.product_image_desc, product.title)

                    scrollView.visibility = View.VISIBLE
                    detailLayoutError.visibility = View.GONE
                }
            }
        }

        viewModel.isLoading.observe(this) { isLoading ->
            binding.detailProgressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        }

        viewModel.errorMessage.observe(this) { errorMsg ->
            if (errorMsg != null) {
                binding.tvDetailError.text = getString(R.string.error_network_prefix, errorMsg)
                binding.detailLayoutError.visibility = View.VISIBLE
                binding.scrollView.visibility = View.GONE
            }
        }
    }
}