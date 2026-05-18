/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Tugas8;

/**
 *
 * @author HYPE AMD
 */
public abstract class Zombie implements Destroyable {
    protected int health;
    protected int level;

    public abstract void heal();
    public abstract void destroyed();
    public abstract String getZombieInfo();
}
