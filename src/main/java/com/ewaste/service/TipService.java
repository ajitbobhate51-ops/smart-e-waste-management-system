package com.ewaste.service;

// ✅ YE IMPORT DALO
import com.ewaste.model.RecyclingTip;
import com.ewaste.repository.TipRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TipService {

    @Autowired
    private TipRepository tipRepository;

    public List<RecyclingTip> getAllTips() {
        return tipRepository.findAll();
    }

    public RecyclingTip getTipById(Long id) {
        return tipRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tip not found"));
    }

    public RecyclingTip createTip(RecyclingTip tip) {
        return tipRepository.save(tip);
    }

    public RecyclingTip updateTip(Long id, RecyclingTip tipDetails) {
        RecyclingTip tip = getTipById(id);
        tip.setTitle(tipDetails.getTitle());
        tip.setContent(tipDetails.getContent());
        return tipRepository.save(tip);
    }

    public void deleteTip(Long id) {
        tipRepository.deleteById(id);
    }
}