package sg.edu.nus.iss.viewbinding.workshop

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import sg.edu.nus.iss.viewbinding.workshop.databinding.ActivityMainBinding
class MainActivity : AppCompatActivity() {
    // References to UI binding class, auto generated from the XML layout
    private lateinit var binding: ActivityMainBinding
    // Counter value
    private var count = 0
    public override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
// Retrieve references to UI binding class
// and set its root the this activity's content view
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
// Do NOT need to retrieve references to UI views any more
        initButtons()
        initUIs()
    }
    private fun initButtons() {
        binding.countButton.setOnClickListener {
            if (binding.upRadioButton.isChecked) { // Counting up
                if (binding.tenCheckbox.isChecked) {
                    count += 10
                } else {
                    count++
                }
            } else if (binding.downRadioButton.isChecked) { // Counting down
                if (binding.tenCheckbox.isChecked) {
                    count -= 10
                } else {
                    count--
                }
            } else {
                System.err.println("Something wrong with the program")
            }
            binding.counterTextview.text = count.toString()
        }
    }
    private fun initUIs() {
        binding.counterTextview.text = count.toString()
    }
}