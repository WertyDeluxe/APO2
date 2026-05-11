package structures;
import java.util.ArrayList;
import java.util.List;
public class BST<T extends Comparable<T>> {

    private Node<T> root;

    public void add(T element){
        Node<T> node = new Node<>(element);
        // Caso Base: el árbol esta vacio
        if(root == null){
            root = node;
        }
        else {
            // El valor a agregar es menor que la raiz
            if(root.getLeft() == null && root.getValue().compareTo(element) > 0){
                root.setLeft(node);
            }
            else if(root.getLeft() != null && root.getValue().compareTo(element) > 0){
                // llamado al método privado
                add(root.getLeft(), node);
            }
            // El valor a agregar es mayor que la raíz
            else if(root.getRight() == null && root.getValue().compareTo(element) < 0){
                root.setRight(node);
            }
            else if(root.getRight() != null && root.getValue().compareTo(element) < 0){
                add(root.getRight(), node);
            }
            // si es igual
            else {
                // No se agrega
                // EXception (Por ejemplo)
            }
        }
    }

    private void add(Node<T> current, Node<T> node){
        // El valor del Node es menor que el valor del nodo
        // actual, se agrega a la izquierda
        if (current.getValue().compareTo(node.getValue()) > 0){
            // Caso Base: la izquierda es Null
            if(current.getLeft() == null){
                current.setLeft(node);
            }
            // Caso Recursivo: Se debe seguir buscando
            else {
                add(current.getLeft(), node);
            }
        }
        // El valor del Node es mayor que el valor del nodo actual (current)
        // se agrega a la derecha del current
        else if(current.getValue().compareTo(node.getValue()) < 0){
            if(current.getRight() == null){
                current.setRight(node);
            }
            else {
                add(current.getRight(), node);
            }
        }
        else {
            // No agregamos el nodo
        }

    }

    public boolean search(T element){
        boolean found = false;
        // Caso Base : is empty tree
        if(root == null){
            found = false;
        }
        // Caso recursivo
        else{
            search(root, element);
        }
        return found;
    }

    private boolean search(Node<T> current, T element){
        boolean found = false;
        if(current != null){
            if (current.getValue() == element){
                found = true;
            }
            else if(current.getValue().compareTo(element) > 0){
                found = search(current.getLeft(), element);
            }
            else if (current.getValue().compareTo(element) < 0){
                found = search(current.getRight(), element);
            }
        }

        return found;
    }

    public void delete(T element){

    }

    public String inOrder(){
        String msj = "";

        if (root != null){
            msj = inOrder(root);
        }
        else {
            msj = "Is empty tree";
        }
        return msj;
    }

    private String inOrder(Node<T> curent){
        // Caso recursivo
        if(curent != null){
            // Recorrido por izquerda           |   Valor actual          |     Recorrido por derecha
            return inOrder(curent.getLeft()) + " " + curent.getValue() + " " + inOrder(curent.getRight());
        }
        // Caso base
        else {
            return "";
        }
    }

    public int countNodes(){
        int contador = 0;
        if(root != null){
            contador = countNodes(root, contador);
        }
        return contador;
    }

    // Método privado RECURSIVO para contar nodos
    private int countNodes(Node<T> current, int contador){
        // Caso base: si el nodo es null
        if(current == null){
            return contador;
        }
        // Contar el nodo actual (preincremento)
        ++contador;
        // Contar nodos en subárbol izquierdo
        contador = countNodes(current.getLeft(), contador);
        // Contar nodos en subárbol derecho
        contador = countNodes(current.getRight(), contador);

        return contador;
    }

    // Método público para contar HOJAS
    public int contarHojas(){
        int contador = 0;
        if(root != null){
            contador = contarHojas(root, contador);
        }
        return contador;
    }

    // Método privado RECURSIVO para contar hojas
    private int contarHojas(Node<T> current, int contador){
        // Caso base: si el nodo es null
        if(current == null){
            return contador;
        }

        // Si es una hoja (no tiene hijos)
        if(current.getLeft() == null && current.getRight() == null){
            ++contador; // Contar esta hoja (preincremento)
            return contador;
        }

        // Si no es hoja, seguir buscando hojas en subárboles
        contador = contarHojas(current.getLeft(), contador);
        contador = contarHojas(current.getRight(), contador);

        return contador;
    }
    // Método público para obtener lista de TODOS los nodos
    public ArrayList<T> listaNodos(){
        ArrayList<T> lista = new ArrayList<>();
        if(root != null){
            listaNodos(root, lista);
        }
        return lista;
    }

    // Método privado RECURSIVO para agregar nodos a la lista
    private void listaNodos(Node<T> current, ArrayList<T> lista){
        // Caso base: si el nodo es null
        if(current == null){
            return;
        }

        // Agregar el nodo actual a la lista
        lista.add(current.getValue());

        // Agregar nodos del subárbol izquierdo
        listaNodos(current.getLeft(), lista);

        // Agregar nodos del subárbol derecho
        listaNodos(current.getRight(), lista);
    }

    // Método público para obtener lista de HOJAS
    public ArrayList<T> listaHojas(){
        ArrayList<T> lista = new ArrayList<>();
        if(root != null){
            listaHojas(root, lista);
        }
        return lista;
    }

    // Método privado RECURSIVO para agregar hojas a la lista
    private void listaHojas(Node<T> current, ArrayList<T> lista){
        // Caso base: si el nodo es null
        if(current == null){
            return;
        }

        // Si es una hoja (no tiene hijos)
        if(current.getLeft() == null && current.getRight() == null){
            lista.add(current.getValue());
            return;
        }

        // Si no es hoja, seguir buscando en subárboles
        listaHojas(current.getLeft(), lista);
        listaHojas(current.getRight(), lista);
    }
}