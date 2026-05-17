package com.rpg.entitas;

import com.rpg.arena.Karakter;

public class Monster extends Karakter {
    private String jenisMonster;

    // Constructor Monster
    public Monster(String nama, int hp, int baseDamage, String jenisMonster) {
        super(nama, hp, baseDamage);
        this.jenisMonster = jenisMonster;
    }

    @Override
    public int serang(){
        return this.baseDamage; // Hanya mengembalikan dari baseDamage saja
    }

    @Override
    public void bertahan(){
        // Monster memulihkan sedikit HP padahal mengurangi damage
        this.hp += 15; 
        System.out.println(this.nama + " (" + jenisMonster + ") bertahan dan nambah 15 HP!");
    }

    @Override
    public void gunakanItem(){
        System.out.println(this.nama + " tidak tau cara memakai item.");
    }

    @Override
    public void tampilkanStatus(){
        System.out.println("-> " + this.nama + " [" + jenisMonster + "] | HP: " + this.hp);
    }

    public String getJenisMonster(){ 
        return jenisMonster; 
    }
}
