package ArrayAndList.task11;

import java.util.Scanner;

public class Main {
    public static class DLLNode<E>{
        protected E element;
        protected DLLNode<E> nextNode;
        protected DLLNode<E> prevNode;

        public DLLNode(E element, DLLNode<E> prevNode, DLLNode<E> nextNode){
            this.element = element;
            this.nextNode = nextNode;
            this.prevNode = prevNode;
        }

        public String toString(){
            return element.toString();
        }
    }

    public static class DLL<E>{
        private DLLNode<E> firstNode;
        private DLLNode<E> lastNode;

        public DLL(){
            this.firstNode = null;
            this.lastNode = null;
        }

        public DLLNode<E> getFirstNode(){
            return this.firstNode;
        }

        public DLLNode<E> getLastNode(){
            return this.lastNode;
        }

        public void insertFirst(E value){
            DLLNode<E> newNode = new DLLNode<E>(value, null, this.firstNode);
            if(this.firstNode == null){
                this.lastNode = newNode;
            } else {
                this.firstNode.prevNode = newNode;
            }
            this.firstNode = newNode;
        }

        public void insertLast(E value){
            if(this.firstNode == null){
                insertFirst(value);
            } else {
                DLLNode<E> newNode = new DLLNode<E>(value, this.lastNode, null);
                this.lastNode.nextNode = newNode;
                this.lastNode = newNode;
            }
        }

        public void insertBefore(E value, DLLNode<E> beforeNode){
            if(beforeNode == this.firstNode){
                insertFirst(value);
                return;
            }
            DLLNode<E> newNode = new DLLNode<E>(value, beforeNode.prevNode, beforeNode);
            beforeNode.prevNode.nextNode = newNode;
            beforeNode.prevNode = newNode;
        }

        public E deleteFirst(){
            if(this.firstNode != null){
                DLLNode<E> tempNode = this.firstNode;
                this.firstNode = firstNode.nextNode;
                if(this.firstNode != null){
                    this.firstNode.prevNode = null;
                }
                if(this.firstNode == null){
                    this.lastNode = null;
                }
                return tempNode.element;
            } else{
                return null;
            }
        }

        public E deleteLast(){
            if(this.firstNode != null){
                if(this.firstNode.nextNode == null){
                    return deleteFirst();
                } else {
                    DLLNode<E> tempNode = this.lastNode;
                    this.lastNode = lastNode.prevNode;
                    this.lastNode.nextNode = null;
                    return tempNode.element;
                }
            } else {
                return null;
            }
        }
        public E deleteNode(DLLNode<E> node){
            if(node == this.firstNode){
                return deleteFirst();
            }
            if(node == this.lastNode){
                return deleteLast();
            }
            node.prevNode.nextNode = node.nextNode;
            node.nextNode.prevNode = node.prevNode;
            return node.element;
        }

        public DLLNode<E> findNode(E value){
            if(this.firstNode != null){
                DLLNode<E> currentNode = this.firstNode;
                while(currentNode != null && !currentNode.element.equals(value)){
                    currentNode = currentNode.nextNode;
                }
                return currentNode;
            }
            return null;
        }

        @Override
        public String toString(){
            StringBuilder sb = new StringBuilder();
            DLLNode<E> currentNode = this.firstNode;
            while(currentNode != null){
                sb.append(currentNode.element);
                if(currentNode.nextNode != null){
                    sb.append("<->");
                }
                currentNode = currentNode.nextNode;
            }
            return sb.toString();
        }

    }

    public static void moveToFront(DLL<Integer> list, int k){
        for(int i = 0; i < k; i++){
            Integer last = list.deleteLast();
            if(last == null){ return; }
            list.insertFirst(last);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        DLL<Integer> list = new DLL<>();
        for(int i = 0; i < num; i++){
            list.insertLast(sc.nextInt());
        }

        System.out.println(list.toString());
        moveToFront(list, sc.nextInt());
        System.out.println(list.toString());

        sc.close();
    }
}
