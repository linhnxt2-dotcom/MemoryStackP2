/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.memorystackp2;

/**
 *
 * @author NXTL
 */
public class MemoryStackP2 {

    public static void main(String[] args) {
        System.out.println("--- MEMORY STACK EXECUTION TRACE ---");
        int exponent = 3;
        System.out.println("Starting calculation for 2^" + exponent + "\n");
        
        // Initial function call
        int finalResult = power(exponent);
        
        System.out.println("\nFinal Result: 2^" + exponent + " = " + finalResult);
    }
    public static int power(int n) {
        System.out.println("[PUSH] Pushing stack frame: power(" + n + ")");
        
        // Base cases
        if (n == 0) {
            System.out.println("    -> [BASE CASE] Reached power(0). Returning 1.");
            return 1;
        }
        if (n == 1) {
            System.out.println("    -> [BASE CASE] Reached power(1). Returning 2.");
            return 2;
        }
        
        // Recursive call
        System.out.println("    -> Executing: 2 * power(" + (n - 1) + ") -> Waiting for result...");
        int result = 2 * power(n - 1);
        
        // Returning phase
        System.out.println("[POP] Popping stack frame: power(" + n + ") | Returning value: " + result);
        return result;
    }
}
