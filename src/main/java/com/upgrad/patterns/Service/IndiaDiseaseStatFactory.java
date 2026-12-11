
package com.upgrad.patterns.Service;

import com.upgrad.patterns.Constants.SourceType;
import com.upgrad.patterns.Interfaces.IndianDiseaseStat;
import com.upgrad.patterns.Strategies.DiseaseShStrategy;
import com.upgrad.patterns.Strategies.JohnHopkinsStrategy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class IndiaDiseaseStatFactory {

    private final IndianDiseaseStat diseaseShStrategy;
    private final IndianDiseaseStat johnHopkinsStrategy;

    @Autowired
    public IndiaDiseaseStatFactory(
            DiseaseShStrategy diseaseShStrategy,
            JohnHopkinsStrategy johnHopkinsStrategy) {

        this.diseaseShStrategy = diseaseShStrategy;
        this.johnHopkinsStrategy = johnHopkinsStrategy;
    }

    public IndianDiseaseStat GetInstance(SourceType sourceType) {

        if (sourceType == null) {
            throw new IllegalArgumentException("Source type cannot be null");
        }

        switch (sourceType) {
            case DiseaseSh:
                return diseaseShStrategy;

            case JohnHopkins:
                return johnHopkinsStrategy;

            default:
                throw new IllegalArgumentException(
                        "Unsupported disease source: " + sourceType
                );
        }
    }
}
