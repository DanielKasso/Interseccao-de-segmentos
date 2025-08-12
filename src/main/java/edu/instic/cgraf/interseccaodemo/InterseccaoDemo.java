/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package edu.instic.cgraf.interseccaodemo;

import java.awt.Point;



/**
 *
 * @author D.N.Kasso
 */
public class InterseccaoDemo {

    public static void main(String[] args) {
        
        Point p1 = new Point(2, 4);
        Point p2 = new Point(-4, 3);
        Point p3 = new Point(6, -4);
        Point p4 = new Point(-4, 5);
        if(segmentsIntersect(p1, p2, p3, p4))
            System.out.println("Ha interseccao entre os segmentos");
        else
            System.out.println("Nao ha interseccao entre os segmentos");
    }
    
    public static int direction(Point p1, Point p2, Point p3){
        return (int)Math.signum( (p3.x - p1.x) * (p2.y - p1.y) - (p2.x - p1.x) * (p3.y - p1.y) );
    }
    public static boolean segmentsIntersect(Point p1, Point p2, Point p3, Point p4){
        int d1 = direction(p3, p4, p1);
        int d2 = direction(p3, p4, p2);
        int d3 = direction(p1, p2, p3);
        int d4 = direction(p1, p2, p4);
        
        if( d1 * d2 < 0 && d3 * d4 < 0 )     return true;
        if(d1 == 0 && onSegment(p3, p4, p1)) return true;
        if(d2 == 0 && onSegment(p3, p4, p2)) return true;
        if(d3 == 0 && onSegment(p1, p2, p3)) return true;
        return d4 == 0 && onSegment(p1, p2, p4);
    }
    
    public static boolean onSegment(Point p1, Point p2, Point p3){
        float xk = p3.x;
        float minP1P2 = Math.min(p1.x, p2.x);
        float maxP1P2 = Math.max(p1.x, p2.x);
        float minY = Math.min(p1.y, p2.y);
        float yk = p3.y;
        float maxY = Math.max(p1.y, p2.y); 
        return minP1P2 <= xk && xk <= maxP1P2 && minY <= yk && yk <= maxY;
    }
}
