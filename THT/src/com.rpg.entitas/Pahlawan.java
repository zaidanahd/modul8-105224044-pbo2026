package com.rpg.entitas;

import com.rpg.arena.Karakter; // Import karena Karakter ada di package berbeda

public class Pahlawan extends Karakter{
    private int mana;
    private int level;

    public Pahlawan(int nama, int hp, int baseDamage, int mana, int level){
        super(nama, hp, baseDamage); //manggil constructor punya parent (Karakter)
        this.mana = mana;
        this.level = level;
    }

    @Override
    public int serang(){
        return this.baseDamage * this.level;
    }

    public int serang(String namaSkill, int manaCost) {
        if (this.mana >= manaCost) {
            this.mana -= manaCost;
            System.out.println(this.nama + " menggunakan skill [" + namaSkill + "]!");
            return this.baseDamage * this.level * 2; // Damage besar
        } else {
            System.out.println("Mana tidak cukup untuk pakai skill " + namaSkill + "!");
            return 0;
        }
    }

    @Override
    public void gunakanItem() {
        this.hp += 30;
        System.out.println(this.nama + " pakai Potion! HP nambah 30.");
    }

    @Override
    public void tampilkanStatus() { //untuk menampilkan status pahlawan
        System.out.println("\n=== STATUS PAHLAWAN ===");
        System.out.println("Nama  : " + this.nama);
        System.out.println("HP    : " + this.hp);
        System.out.println("Mana  : " + this.mana);
        System.out.println("Level : " + this.level);
    }

    public int getMana(){ 
        return mana; //untuk mengambil nilai mana
    }
    public void setMana(int mana){ 
        this.mana = mana; //untuk ubah nilai mana
    }

    public int getLevel(){ 
        return level; //untuk mengambil nilai level
    }
    public void setLevel(int level){ 
        this.level = level; //untuk mengubah nilai level
    }
}
