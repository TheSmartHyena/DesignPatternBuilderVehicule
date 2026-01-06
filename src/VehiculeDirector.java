public class VehiculeDirector {
    public static Vehicule makeClioBasique() {
        return new Vehicule.VehiculeBuilder(EMotorisation.ESSENCE, "Clio 1").setClim(true).build();
    }
}
