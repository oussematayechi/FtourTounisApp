
package eniso.gte2.ftourtounsiapp.ui.slideshow

import android.app.DatePickerDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.google.android.material.textfield.TextInputEditText
import eniso.gte2.ftourtounsiapp.R // <-- ADD THIS LINE
import java.util.Calendar

class SlideshowFragment : Fragment() {

    private lateinit var numberInput: TextInputEditText
    private lateinit var dateInput: TextInputEditText
    private lateinit var confirmButton: Button

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // This line will now work correctly
        val view = inflater.inflate(R.layout.fragment_slideshow, container, false)

        numberInput = view.findViewById(R.id.numberInput)
        dateInput = view.findViewById(R.id.dateInput)
        confirmButton = view.findViewById(R.id.confirmButton)

        setupDatePicker()
        setupConfirmButton()

        return view
    }


    private fun setupDatePicker() {
        dateInput.setOnClickListener {
            val calendar = Calendar.getInstance()
            val year = calendar.get(Calendar.YEAR)
            val month = calendar.get(Calendar.MONTH)
            val day = calendar.get(Calendar.DAY_OF_MONTH)

            val datePicker = DatePickerDialog(
                requireContext(),
                { _, selectedYear, selectedMonth, selectedDay ->
                    dateInput.setText("$selectedDay/${selectedMonth + 1}/$selectedYear")
                },
                year, month, day
            )

            datePicker.show()
        }
    }

    private fun setupConfirmButton() {
        confirmButton.setOnClickListener {
            val number = numberInput.text.toString().trim()
            val date = dateInput.text.toString().trim()

            if (number.isEmpty()) {
                Toast.makeText(requireContext(), "Please enter a number", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (date.isEmpty()) {
                Toast.makeText(requireContext(), "Please select a date", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            Toast.makeText(requireContext(),
                "Reservation confirme pour $number le $date",
                Toast.LENGTH_SHORT).show()
        }
    }
}
