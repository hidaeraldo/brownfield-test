package com.nativebrownfield

import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import com.asavault.rnbrownfieldlibrary.RNViewFactory
class RNAppFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View? =
        this.context?.let {
            RNViewFactory.createFrameLayout(
                context = it,
                activity = requireActivity(),
                initialParams = arguments
            )
        }
}