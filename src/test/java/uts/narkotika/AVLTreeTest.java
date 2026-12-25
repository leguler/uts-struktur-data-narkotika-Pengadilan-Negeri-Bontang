package uts.narkotika;

import org.junit.jupiter.api.Test;
import uts.narkotika.struktur.AVLTree;
import static org.junit.jupiter.api.Assertions.*;

public class AVLTreeTest {

    @Test
    void testRotasiLLdanRR() {
        AVLTree<Integer> ll = new AVLTree<>();
        ll.insert(30);
        ll.insert(20);
        ll.insert(10);
        assertTrue(ll.isBalanced());
        assertEquals(2, ll.getHeight());

        AVLTree<Integer> rr = new AVLTree<>();
        rr.insert(10);
        rr.insert(20);
        rr.insert(30);
        assertTrue(rr.isBalanced());
        assertEquals(2, rr.getHeight());
    }

    @Test
    void testRotasiLRdanRL() {
        AVLTree<Integer> lr = new AVLTree<>();
        lr.insert(30);
        lr.insert(10);
        lr.insert(20);
        assertTrue(lr.isBalanced());
        assertTrue(lr.search(20));
        assertEquals(2, lr.getHeight());

        AVLTree<Integer> rl = new AVLTree<>();
        rl.insert(10);
        rl.insert(30);
        rl.insert(20);
        assertTrue(rl.isBalanced());
        assertTrue(rl.search(20));
        assertEquals(2, rl.getHeight());
    }
}