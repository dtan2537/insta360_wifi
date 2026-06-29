package com.arashivision.sdk.demo.ui.capture

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.arashivision.sdk.demo.databinding.DialogFragmentYashsStabilizationSettingBinding
import com.arashivision.sdk.demo.ui.capture.adapter.StabilizationAdapter
import com.arashivision.sdkmedia.player.config.InstaStabType
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

class YashsStabilizationDialogFragment : BottomSheetDialogFragment() {

    private var _binding: DialogFragmentYashsStabilizationSettingBinding? = null
    private val binding get() = _binding!!

    private var onStabilizationSelected: ((Int) -> Unit)? = null

    companion object {
        fun newInstance(onSelected: (Int) -> Unit): YashsStabilizationDialogFragment {
            return YashsStabilizationDialogFragment().apply {
                onStabilizationSelected = onSelected
            }
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = DialogFragmentYashsStabilizationSettingBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val options = listOf(
            StabilizationOption(
                InstaStabType.STAB_TYPE_PANORAMA,
                "Panorama",
                "Point and rotation lock."
            ),
            StabilizationOption(
                InstaStabType.STAB_TYPE_FOOTAGE_MOTION_SMOOTH,
                "Motion Smooth",
                "Point and rotation lock."
            ),
            StabilizationOption(
                InstaStabType.STAB_TYPE_OFF,
                "Off",
                "No stabilization applied"
            ),
            StabilizationOption(
                InstaStabType.STAB_TYPE_CALIBRATE_HORIZON,
                "Horizon Lock",
                "Roll is locked; horizon stays flat. Pitch and yaw move with camera."
            )
        )

        val adapter = StabilizationAdapter(options) { selectedOption ->
            onStabilizationSelected?.invoke(selectedOption.type)
            dismiss()
        }

        binding.rvStabilizationOption.layoutManager = LinearLayoutManager(requireContext())
        binding.rvStabilizationOption.adapter = adapter

        binding.ivClose.setOnClickListener {
            dismiss()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}