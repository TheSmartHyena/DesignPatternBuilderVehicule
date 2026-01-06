public class Vehicule {
    private String modele = "";
    private EMotorisation motorisation;
    private boolean clim = false;
    private boolean siegeChauffant = false;

    private Vehicule(VehiculeBuilder builder) {
        this.modele = builder.modele;
        this.motorisation = builder.motorisation;
        this.clim = builder.clim;
        this.siegeChauffant = builder.siegeChauffant;
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();

        result
            .append("Modele: ").append(this.modele).append(", ")
            .append("Motorisation: ").append(this.motorisation)
            .append("Clim: ").append(this.clim ? "Oui" : "Non").append(", ")
            .append("Siège Chauffant: ").append(this.siegeChauffant ? "Oui" : "Non");

        return result.toString();
    }

    public static class VehiculeBuilder {
        private String modele = "";
        private EMotorisation motorisation;
        private boolean clim = false;
        private boolean siegeChauffant = false;

        public VehiculeBuilder(EMotorisation type, String modele) {
            this.motorisation = type;
            this.modele = modele;
        }

        public VehiculeBuilder setClim(boolean value) {
            this.clim = value;
            return this;
        }

        public VehiculeBuilder setSiegeChauffant(boolean value) {
            this.siegeChauffant = value;
            return this;
        }

        public Vehicule build() {
            return new Vehicule(this);
        }
    }
}
