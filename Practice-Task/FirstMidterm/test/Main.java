package FirstMidterm.test;

import java.util.Scanner;

class DLLNode<E> {
    protected E element;
    protected DLLNode<E> pred, succ;

    public DLLNode(E elem, DLLNode<E> pred, DLLNode<E> succ) {
        this.element = elem;
        this.pred = pred;
        this.succ = succ;
    }

    @Override
    public String toString() {
        return element.toString();
    }
}

class DLL<E> {
    private DLLNode<E> first, last;

    public DLL() {
        this.first = null;
        this.last = null;
    }

    public DLLNode<E> getFirst() {
        return first;
    }

    public DLLNode<E> getLast() {
        return last;
    }

    public void insertFirst(E o) {
        DLLNode<E> ins = new DLLNode<E>(o, null, first);
        if (first == null)
            last = ins;
        else
            first.pred = ins;
        first = ins;
    }

    public void insertLast(E o) {
        if (first == null)
            insertFirst(o);
        else {
            DLLNode<E> ins = new DLLNode<E>(o, last, null);
            last.succ = ins;
            last = ins;
        }
    }

    @Override
    public String toString() {
        StringBuilder ret = new StringBuilder();
        if (first != null) {
            DLLNode<E> tmp = first;
            ret.append(tmp);
            while (tmp.succ != null) {
                tmp = tmp.succ;
                ret.append("<->").append(tmp);
            }
        } else {
            ret.append("Prazna lista!!!");
        }
        return ret.toString();
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;

        int n = sc.nextInt();
        DLL<Integer> list = new DLL<>();
        for (int i = 0; i < n; i++) {
            list.insertLast(sc.nextInt());
        }
        sc.close();

        DLLNode<Integer> oddNode = list.getFirst();
        int oddPos = 0;

        while (oddNode != null && oddNode.element % 2 == 0) {
            oddNode = oddNode.succ;
            oddPos++;
        }

        DLLNode<Integer> evenNode = list.getLast();
        int evenPos = n - 1;
        while(evenNode != null && evenNode.element % 2 != 0) {
            evenNode = evenNode.pred;
            evenPos--;
        }

        if(oddNode != null && evenNode != null){
            System.out.println(oddNode.element + " " + oddPos + " \n" + evenNode.element + " " + evenPos);

            Integer temp = oddNode.element;
            oddNode.element = evenNode.element;
            evenNode.element = temp;
        }

        System.out.println(list.toString());
    }
}

