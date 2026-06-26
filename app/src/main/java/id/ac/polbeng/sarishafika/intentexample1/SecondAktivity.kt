package id.ac.polbeng.sarishafika.intentexample1

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import id.ac.polbeng.sarishafika.intentexample1.databinding.AktivitySecondBinding
import java.util.logging.Logger

class SecondActivity : AppCompatActivity() {

    private val log = Logger.getLogger(SecondActivity::class.java.name)
    private lateinit var binding: AktivitySecondBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = AktivitySecondBinding.inflate(layoutInflater)
        setContentView(binding.root)

        log.info("onCreate")

        binding.btnExitActivity.setOnClickListener {
            finish()
        }
    }

    override fun onStart() {
        super.onStart()
        log.info("onStart")
    }

    override fun onStop() {
        super.onStop()
        log.info("onStop")
    }
}