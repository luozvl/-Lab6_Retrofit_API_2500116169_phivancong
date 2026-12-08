package vn.edu.vlsc.lab6.ui

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import coil.load
import vn.edu.vlsc.lab6.R
import vn.edu.vlsc.lab6.databinding.ActivityDetailBinding
import vn.edu.vlsc.lab6.viewmodel.ProductViewModel

class DetailActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_PRODUCT_ID = "extra_product_id"
    }

    private lateinit var binding: ActivityDetailBinding
    private val viewModel: ProductViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.detailMain) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.btnBack.setOnClickListener {
            finish()
        }

        val productId = intent.getIntExtra(EXTRA_PRODUCT_ID, -1)
        if (productId != -1) {
            observeViewModel()
            viewModel.loadProductDetail(productId)
        } else {
            binding.tvDetailError.text = "Không tìm thấy mã sản phẩm"
            binding.tvDetailError.visibility = View.VISIBLE
        }
    }

    private fun observeViewModel() {
        viewModel.productDetail.observe(this) { product ->
            binding.scrollContent.visibility = View.VISIBLE
            binding.tvDetailError.visibility = View.GONE

            binding.tvDetailTitle.text = product.title
            binding.tvDetailPrice.text = getString(R.string.product_price, product.price)
            binding.tvDetailDescription.text = product.description

            val rate = product.rating?.rate ?: 0.0
            val count = product.rating?.count ?: 0
            binding.tvDetailRating.text = "Đánh giá: $rate / 5.0 ($count lượt)"

            binding.imgDetail.load(product.imageUrl) {
                crossfade(true)
            }
        }

        viewModel.isLoading.observe(this) { isLoading ->
            binding.progressBarDetail.visibility = if (isLoading) View.VISIBLE else View.GONE
        }

        viewModel.errorMessage.observe(this) { errorMsg ->
            if (errorMsg != null) {
                binding.tvDetailError.text = getString(R.string.error_network_prefix, errorMsg)
                binding.tvDetailError.visibility = View.VISIBLE
                binding.scrollContent.visibility = View.GONE
            }
        }
    }
}