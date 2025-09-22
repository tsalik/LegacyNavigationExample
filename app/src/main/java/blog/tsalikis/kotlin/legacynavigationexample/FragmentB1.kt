package blog.tsalikis.kotlin.legacynavigationexample

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment

class FragmentB1 : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_b1, container, false)

        val textView = view.findViewById<TextView>(R.id.text_fragment_b1)
        textView.text =
            "Fragment B1 - Legacy Navigation Example\nThis is Fragment B1 in Activity B (Kotlin)"

        return view
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        // Handle any fragment-specific deep linking logic here
    }
}
