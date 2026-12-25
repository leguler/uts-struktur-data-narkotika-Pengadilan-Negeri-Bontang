package uts.narkotika;

import org.junit.jupiter.api.Test;
import uts.narkotika.struktur.BinarySearchTree;

import static org.junit.jupiter.api.Assertions.*;

class BinarySearchTreeTest {

    @Test
    void testInsertSearchDelete() {
        BinarySearchTree<Integer> bst = new BinarySearchTree<>(Integer::compareTo);
        bst.insert(10);
        bst.insert(5);
        bst.insert(15);

        assertEquals(3, bst.size());
        assertEquals(5, bst.search(5));
        assertNull(bst.search(99));
        assertTrue(bst.validateInvariant());

        bst.delete(10);
        assertEquals(2, bst.size());
        assertNull(bst.search(10));
        assertTrue(bst.validateInvariant());
    }

    @Test
    void testTraversalSize() {
        BinarySearchTree<Integer> bst = new BinarySearchTree<>(Integer::compareTo);
        bst.insert(20);
        bst.insert(10);
        bst.insert(30);

        assertEquals(3, bst.inorder().size());
        assertEquals(3, bst.preorder().size());
        assertEquals(3, bst.postorder().size());
    }
}