
package com.upgrad.patterns.Service;

import com.upgrad.patterns.Constants.SourceType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DiseaseCountFacade {

    private IndiaDiseaseStatFactory indiaDiseaseStat;

    @Autowired
    public DiseaseCountFacade(IndiaDiseaseStatFactory indiaDiseaseStat) {
        this.indiaDiseaseStat = indiaDiseaseStat;
    }

    // Get disease count using DiseaseSh strategy
    public Object getDiseaseShCount() {

        Object response = indiaDiseaseStat
                .GetInstance(SourceType.DiseaseSh)
                .GetActiveCount();

        return response;
    }

    // Get disease count using John Hopkins strategy
    public Object getJohnHopkinCount() {

        Object response = indiaDiseaseStat
                .GetInstance(SourceType.JohnHopkins)
                .GetActiveCount();

        return response;
    }

    // Calculate infected ratio
    public Object getInfectedRatio(String sourceType)
            throws IllegalArgumentException {

        try {
            Float population = 900000000F;

            SourceType sourceEnum = SourceType.valueOf(sourceType);

            Float active = Float.valueOf(
                    indiaDiseaseStat.GetInstance(sourceEnum).GetActiveCount()
            );

            Float percent = Float.valueOf(active / population);

            return String.format("%.3f", percent * 100);

        } catch (Exception e) {

            String message = String.format(
                    "Invalid source type specified. Available source type (%s, %s)",
                    SourceType.DiseaseSh,
                    SourceType.JohnHopkins
            );

            throw new IllegalArgumentException(message);
        }
    }
}
