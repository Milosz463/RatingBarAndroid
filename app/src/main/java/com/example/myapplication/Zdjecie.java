package com.example.myapplication;

import java.util.ArrayList;
//public static private abstract protected poliformizm
public class Zdjecie {
 private int idZdjecia;
 private String opisZdjeica;
 private ArrayList<Integer>polubienia;
 private int pobrania;

    public Zdjecie(int idZdjecia, String opisZdjeica) {
        this.idZdjecia = idZdjecia;
        this.opisZdjeica = opisZdjeica;
        pobrania=0;
        polubienia=new ArrayList<>();
    }

    public double sredniaPolubien(){
        double srednia=1.0;
        int suma=0;
        if(polubienia.size()==0){
            return 0;
        }
        for(int i=0;i<polubienia.size();i++){
            suma+=polubienia.get(i);

        }
        srednia=suma/(double)polubienia.size();
        return srednia;
    }
    public void dodajPolubienie(int polub){
        polubienia.add(polub);
    }
    public void dodajPobrania(){
        pobrania++;
    }

    public int getIdZdjecia() {
        return idZdjecia;
    }

    public void setIdZdjecia(int idZdjecia) {
        this.idZdjecia = idZdjecia;
    }

    public String getOpisZdjeica() {
        return opisZdjeica;
    }

    public void setOpisZdjeica(String opisZdjeica) {
        this.opisZdjeica = opisZdjeica;
    }

    public ArrayList<Integer> getPolubienia() {
        return polubienia;
    }

    public void setPolubienia(ArrayList<Integer> polubienia) {
        this.polubienia = polubienia;
    }

    public int getPobrania() {
        return pobrania;
    }

    public void setPobrania(int pobrania) {
        this.pobrania = pobrania;
    }
}
