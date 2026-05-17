package com.rpg.main;

import com.rpg.entitas.Monster;   // Import kelas Monster dari package entitas
import com.rpg.entitas.Pahlawan;  // Import kelas Pahlawan dari package entitas
import java.util.Scanner;

public class GameEngine {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input nama Pahlawan
        System.out.print("Masukkan nama Pahlawan Anda: ");
        String namaHero = scanner.nextLine();
        
        // Inisialisasi Pahlawan (Nama, HP=150, BaseDamage=20, Mana=50, Level=1)
        Pahlawan pahlawan = new Pahlawan(namaHero, 150, 15, 50, 1);

        // Tipe data Array berisi 3 buah objek Monster untuk (Mode Survival)
        Monster[] daftarMonster = new Monster[3];
        daftarMonster[0] = new Monster("Turtle", 40, 10, "Normal");
        daftarMonster[1] = new Monster("Minions", 70, 15, "Elite");
        daftarMonster[2] = new Monster("Lord", 120, 25, "Boss");

        System.out.println("\nGame dimulai! Masuk Dungeon Survival...");

        // memanggil monster satu per satu dari Array
        for (int i = 0; i < daftarMonster.length; i++) {
            Monster monsterSaatIni = daftarMonster[i];
            System.out.println("MONSTER BARU MUNCUL: " + monsterSaatIni.getNama());

            // Battle Loop selama HP Pahlawan > 0 DAN HP Monster > 0
            while (pahlawan.getHp() > 0 && monsterSaatIni.getHp() > 0) {
                pahlawan.tampilkanStatus();
                monsterSaatIni.tampilkanStatus();

                // Opsi aksi untuk pemain
                System.out.println("\nPilih Aksi:");
                System.out.println("1. Serang Biasa");
                System.out.println("2. Gunakan Skill (Cost: 20 Mana, Damage x2)");
                System.out.println("3. Bertahan / Heal (+30 HP)");
                System.out.print("Pilihan Anda (1-3): ");
                int pilihan = scanner.nextInt();

                int damageKeMonster = 0;

                //Switch-Case untuk skill dan aksi yang dilakukan Pahlawan
                switch (pilihan) {
                    case 1:
                        damageKeMonster = pahlawan.serang();
                        System.out.println(pahlawan.getNama() + " menyerang biasa menghasilkan " + damageKeMonster + " damage.");
                        break;
                    case 2:
                        damageKeMonster = pahlawan.serang("Tebasan Maut", 20);
                        break;
                    case 3:
                        pahlawan.bertahan();
                        pahlawan.gunakanItem();
                        break;
                    default:
                        System.out.println("Pilihan tidak valid! Anda melewatkan giliran.");
                        break;
                }

                // Berikan damage dari Pahlawan ke Monster kalau ada serangan
                if (damageKeMonster > 0) {
                    monsterSaatIni.terimaDamage(damageKeMonster);
                }

                //kalau monsternya masih hidup setelah diserang, monsternya serang balik
                if (monsterSaatIni.getHp() > 0) {
                    System.out.println("\n--- Giliran Monster Membalas ---");
                    
                    //Monster punya 20% peluang untuk bertahan, sisanya serang 
                    if (Math.random() < 0.2) {
                        monsterSaatIni.bertahan();
                    } else {
                        int damageKePahlawan = monsterSaatIni.serang();
                        System.out.println(monsterSaatIni.getNama() + " menyerang balik!");
                        pahlawan.terimaDamage(damageKePahlawan);
                    }
                } else {
                    System.out.println("\n" + monsterSaatIni.getNama() + " telah dikalahkan!");
                }
            }

            //kalo di tengah jalan Pahlawannya mati, langsung hentikan for-loop monster
            if (pahlawan.getHp() <= 0) {
                break;
            }
        }

        //Kondisi Akhir setelah keluar dari looping utama
        if (pahlawan.getHp() > 0) {
            System.out.println("SELAMAT! " + pahlawan.getNama() + " berhasil mengalahkan semua monster dan MENAMATKAN DUNGEON!");
        } else {
            System.out.println("GAME OVER! " + pahlawan.getNama() + " gugur di dalam Dungeon.");
        }

        scanner.close();
    }
}