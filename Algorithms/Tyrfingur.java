package Algorithms;

import java.util.*;

//plan; prenta hidden numbers i increasing order með þvi að senda commands a domara
//< - smaller value - left
//> - larger - right
//^ upp til parent
//p print current & ! end
//Binary search tree, vitum ekki structure, þurfum að finna það ut með þvi að færa okkur
//Non recursive in-order traversal
//nota stack of directions til að muna path að rótinni
//left subtree - node - right subtree

public class Tyrfingur {
    static Kattio io = new Kattio(System.in, System.out);

    public static void main(String[] args) {
        Deque<Character> path = new ArrayDeque<>(); //stack til að tracka hvort eg fer left eða right

        goLeftMax(path); //sendir < þangað til judge segir 0(no more left child) og bætir L á stack i hvert skipti
        printNode(); //sendir p til að prenta current node val

        while (true) {
            if (moveRight(path)) { //Ef hægra subtree exists,go there
                goLeftMax(path);//og eins langt til vinstri og hægt er
                printNode();//&prenta
                continue;
            }
            while (true) {
                if (path.isEmpty()) { end(); return; }
                char came = path.removeLast();
                moveUp(); //ef ekkert hægra subtré þá klifra upp                   
                if (came == 'L') {  //ef við komum fra left, prenta parent and check its right subtree         
                    printNode();
                    if (moveRight(path)) { //ef við komum fra hægri
                        goLeftMax(path); //klifra þangað til við finnum parent we came to from the left
                        //eða stack verður tómur
                        printNode();
                        break;
                    }
                    continue;
                }
                
            }
        }
    }

    static void goLeftMax(Deque<Character> path) { //nota eins og stack til að muna path back to root
        while (moveLeft()) path.addLast('L'); //kallar aftur & aftur until no left child
    }

    
    static boolean moveLeft() { return sendMove("<") == 1; } //sendir cmd ef svar 1, success,ef svar 0=noleftchild

    static boolean moveRight(Deque<Character> path) {
        if (sendMove(">") == 1) { path.addLast('R'); return true; } //if reply is 1, you moved right and R is pushed on the stack
        return false; //returns 0, no right child
    }

    static void moveUp() { sendMove("^"); } //move up to parent, svar 1 ef valid move
    //en stack passar að kalla bara i move up þegar það er parent

    static void printNode() { sendPrint(); } //notar p cmd til að prenta val at curr node

    static void end() { io.println("!"); io.flush(); }   //end

    
    static int sendMove(String cmd) {     //core communication helper for movement cmd
        io.println(cmd); io.flush();  //print flush so its seen right away 
        return io.getInt();                //les einn int fra judge
    }

    static void sendPrint() {              //sendir p to curr node
        io.println("p"); io.flush();
        int r = io.getInt();            //les reply fra judge, ef 1 accepted   
        if (r == 0) System.exit(0); //ef 0 þá rangt traversal, out of order - exit
    }
}
