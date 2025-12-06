package model;

public class Prescription {
    private final String patientName;
    private final String medicine;
    private final String instruction;
    private final String doctorSign;

    // === PATTERN: Builder ===
    private Prescription(Builder builder) {
        this.patientName = builder.patientName;
        this.medicine = builder.medicine;
        this.instruction = builder.instruction;
        this.doctorSign = builder.doctorSign;
    }

    @Override
    public String toString() {
        return "РЕЦЕПТ | Пацієнт: " + patientName +
                " | Ліки: " + medicine +
                (instruction != null ? " (" + instruction + ")" : "") +
                " | Підпис: " + doctorSign;
    }

    public static class Builder {
        private final String patientName;
        private final String medicine;
        private String instruction;
        private String doctorSign;

        public Builder(String patientName, String medicine) {
            this.patientName = patientName;
            this.medicine = medicine;
        }

        public Builder setInstruction(String instruction) {
            this.instruction = instruction;
            return this;
        }

        public Builder sign(String doctorName) {
            this.doctorSign = doctorName;
            return this;
        }

        public Prescription build() {
            return new Prescription(this);
        }
    }
}