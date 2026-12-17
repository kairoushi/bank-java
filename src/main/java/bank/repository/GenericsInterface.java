package bank.repository;

public interface GenericsInterface <T,I> {

    public boolean update(T t,I i);

    public void delete(I i);

    public T get(I i);

    public void add (T t);

    public boolean exists(I i);
}
