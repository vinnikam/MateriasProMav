package co.vinni.gestion;

import java.util.List;

public interface Almacenar<T> {
    public boolean guardar(T elemento);
    public List<T> recuperar();
}
