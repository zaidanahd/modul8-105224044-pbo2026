package com.rpg.arena;

public abstract class Karakter implements AksiBertarung {
    protected String nama;
    protected int hp;
    protected int baseDamage;
    protected boolean isDefending;

    public Karakter(String nama, int hp, int baseDamage){
        this.nama = nama;
        this.hp = hp;
        this.baseDamage = baseDamage;
        this.isDefending = false;//default bernilai false
    }
    // Metode untuk menerima damage pakai logika pertahanan
    public void terimaDamage(int damage) {
        if (isDefending) {
            this.hp -= (damage / 2);
            System.out.println(this.nama + " Defend! Damage berkurang setengah menjadi " + (damage / 2) + ".");
            this.isDefending = false; // Kembalikan status ke false setelah bertahan
        } else {
            this.hp -= damage;
            System.out.println(this.nama + " terkena damage sebesar " + damage + ".");
        }

        // Jika HP di bawah nol pastikan mentok di angka nol
        if (this.hp < 0) {
            this.hp = 0;
        }
    }
    public abstract void tampilkanStatus();

    public String getNama(){ 
        return nama; 
    }
    public void setNama(String nama){ 
        this.nama = nama; 
    }

    public int getHp(){ 
        return hp; 
    }
    public void setHp(int hp){ 
        this.hp = hp; 
    }

    public int getBaseDamage(){ 
        return baseDamage; 
    }
    public void setBaseDamage(int baseDamage){ 
        this.baseDamage = baseDamage; 
    }

    public boolean isDefending(){ 
        return isDefending; 
    }
    public void setDefending(boolean defending){ 
        isDefending = defending; 
    }
}
