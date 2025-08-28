package com.mycompany.primerprograma;

public class PrimerPrograma {

    public static void main(String[] args) {
        int [][] matriz={
            {7,5,1},
            {6,4,9},
            {3,2,8}
        };
        
        int buscar=2;
        int[] pos=buscar(matriz,buscar);
        
        if(pos[0]!=-1){
            System.out.println("valor encontrado"); 
            System.out.println("Fila:"+pos[0]+", Columna:"+pos[1]);
        } else{
            System.out.println("valor no encontrado");    
        }
    }
    
    static int[]buscar(int[][]matriz,int valor){
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j]==valor){
                    return new int []{i,j};
                }   
            }
        }        
       return new int []{-1,-1};
        
    }
}
