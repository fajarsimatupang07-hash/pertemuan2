public class Main {
    public static void main(String[] args) {
       
        Hero heroSatu = new Hero();
        heroSatu.name = "Fajar";
        heroSatu.level = 15;
        heroSatu.hp = 100;
        
        
        Weapon senjataUtama = new Weapon();
        senjataUtama.name = "Muramasa Katana"; 
        senjataUtama.damage = 185;

        
        System.out.println("=== STATUS KARAKTER ===");
        heroSatu.showProfile();
        
        System.out.println("\n=== STATUS SENJATA ===");
        senjataUtama.showWeapon();
    }
}