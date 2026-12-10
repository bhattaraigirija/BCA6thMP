package com.mobile.bca6th;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.materialswitch.MaterialSwitch;

public class ProfileFragment extends Fragment {

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_profile, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Edit Avatar FAB
        view.findViewById(R.id.fabEditAvatar).setOnClickListener(v ->
                Toast.makeText(requireContext(), "Edit Profile Picture", Toast.LENGTH_SHORT).show()
        );

        // Push Notifications Switch
        MaterialSwitch switchNotifications = view.findViewById(R.id.switchNotifications);
        if (switchNotifications != null) {
            switchNotifications.setOnCheckedChangeListener((buttonView, isChecked) -> {
                String status = isChecked ? "Notifications Enabled" : "Notifications Disabled";
                Toast.makeText(requireContext(), status, Toast.LENGTH_SHORT).show();
            });
        }

        // Dark Theme Row
        View rowDarkTheme = view.findViewById(R.id.rowDarkTheme);
        if (rowDarkTheme != null) {
            rowDarkTheme.setOnClickListener(v ->
                    Toast.makeText(requireContext(), "Opening Theme Preferences", Toast.LENGTH_SHORT).show()
            );
        }

        // Logout Button
        view.findViewById(R.id.btnLogout).setOnClickListener(v ->
                Toast.makeText(requireContext(), "Logging Out...", Toast.LENGTH_SHORT).show()
        );
    }
}