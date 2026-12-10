package com.mobile.bca6th;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class HomeFragment extends Fragment {

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_home, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Schedule Button
        view.findViewById(R.id.btnViewSchedule).setOnClickListener(v ->
                Toast.makeText(requireContext(), "Opening Today's Routine...", Toast.LENGTH_SHORT).show()
        );

        // Chips
        view.findViewById(R.id.chipNotices).setOnClickListener(v ->
                Toast.makeText(requireContext(), "Showing Latest Notices", Toast.LENGTH_SHORT).show()
        );
        view.findViewById(R.id.chipAssignments).setOnClickListener(v ->
                Toast.makeText(requireContext(), "Showing Pending Assignments", Toast.LENGTH_SHORT).show()
        );
        view.findViewById(R.id.chipCourses).setOnClickListener(v ->
                Toast.makeText(requireContext(), "Showing Enrolled Courses", Toast.LENGTH_SHORT).show()
        );
        view.findViewById(R.id.chipExams).setOnClickListener(v ->
                Toast.makeText(requireContext(), "Opening Exam Schedule", Toast.LENGTH_SHORT).show()
        );

        // Cards
        view.findViewById(R.id.cardMobileDev).setOnClickListener(v ->
                Toast.makeText(requireContext(), "Mobile Tech & Application Dev", Toast.LENGTH_SHORT).show()
        );
        view.findViewById(R.id.cardWebTech).setOnClickListener(v ->
                Toast.makeText(requireContext(), "Network Security & Lab", Toast.LENGTH_SHORT).show()
        );
        view.findViewById(R.id.cardAttendance).setOnClickListener(v ->
                Toast.makeText(requireContext(), "Attendance Detail: 92%", Toast.LENGTH_SHORT).show()
        );
        view.findViewById(R.id.cardProjectWork).setOnClickListener(v ->
                Toast.makeText(requireContext(), "Minor Project Phase II", Toast.LENGTH_SHORT).show()
        );
        view.findViewById(R.id.cardNotice).setOnClickListener(v ->
                Toast.makeText(requireContext(), "Opening Mid-Term Exam Notice", Toast.LENGTH_SHORT).show()
        );
    }
}