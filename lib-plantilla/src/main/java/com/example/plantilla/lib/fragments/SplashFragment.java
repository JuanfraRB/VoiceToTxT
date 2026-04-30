package com.example.plantilla.lib.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AnticipateOvershootInterpolator;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;

import com.example.plantilla.lib.R;
import com.example.plantilla.lib.databinding.LibFragmentSplashBinding;

public class SplashFragment extends Fragment {

    private LibFragmentSplashBinding binding;

    public SplashFragment() {
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
       binding = LibFragmentSplashBinding.inflate(inflater, container, false);
       return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        startAnimations();

        binding.button.setOnClickListener(v -> {
            NavController navController = Navigation.findNavController(v);
            // El ID de navegación debe coincidir con el del grafo que incluiremos
            navController.navigate(R.id.action_splashFragment_to_aboutFragment);
        });
    }

    private void startAnimations() {
        if (binding == null) return;

        binding.logoIntro.animate()
                .alpha(1f)
                .scaleX(1f)
                .scaleY(1f)
                .setDuration(800)
                .setInterpolator(new AnticipateOvershootInterpolator())
                .start();

        binding.splashAppTitle.animate()
                .alpha(1f)
                .setDuration(600)
                .setStartDelay(400)
                .start();

        binding.authorText.animate()
                .alpha(1f)
                .setDuration(600)
                .setStartDelay(600)
                .start();

        binding.disclaimerCard.animate()
                .alpha(1f)
                .translationY(0)
                .setDuration(800)
                .setStartDelay(800)
                .setInterpolator(new AccelerateDecelerateInterpolator())
                .start();

        binding.button.animate()
                .alpha(1f)
                .setDuration(500)
                .setStartDelay(1200)
                .start();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
