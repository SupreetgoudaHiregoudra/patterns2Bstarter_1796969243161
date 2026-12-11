
package com.upgrad.patterns.Service;

import com.upgrad.patterns.Constants.SourceType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DiseaseCountFacade {

    private final IndiaDiseaseStatFactory diseaseStatFactory;

    @Autowired
    public DiseaseCountFacade(IndiaDiseaseStatFactory diseaseStatFactory) {
        this.diseaseStatFactory = diseaseStatFactory;
    }

    public Object getDiseaseShCount() {
        return diseaseStatFactory
                .GetInstance(SourceType.DiseaseSh)
                .GetActiveCount();
    }

    public Object getJohnHopkinCount() {
        return diseaseStatFactory
                .GetInstance(SourceType.JohnHopkins)
                .GetActiveCount();
    }

    public Object getInfectedRatio(String sourceType)
            throws IllegalArgumentException {

        try {
            SourceType selectedSource = SourceType.valueOf(sourceType);

            String activeCount = diseaseStatFactory
                    .GetInstance(selectedSource)
                    .GetActiveCount();

            float population = 900000000F;
            float infectedPercentage =
                    (Float.parseFloat(activeCount) / population) * 100;

            return String.format("%.3f", infectedPercentage);

        } catch (Exception exception) {
            throw new IllegalArgumentException(
                    String.format(
                            "Invalid source type specified. Available source type (%s, %s)",
                            SourceType.DiseaseSh,
                            SourceType.JohnHopkins
                    )
            );
        }
    }
}
