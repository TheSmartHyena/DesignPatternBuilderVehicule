void main() {
    Vehicule clioBasique = VehiculeDirector.makeClioBasique();
    Vehicule clioMieux = new Vehicule.VehiculeBuilder(EMotorisation.HYBRIDE, "Clio 4").setClim(true).setSiegeChauffant(true).build();

    System.out.println(clioBasique);
    System.out.println(clioMieux);
}
