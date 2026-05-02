package ao.catimba.ecommerce.repository;

import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class GenericRepository<T extends Serializable> {
    private final String FILE_PATH;

    public GenericRepository(String FILE_PATH){
        this.FILE_PATH = FILE_PATH;
    }

    public void addEntity(String key, T entity){
        Map<String, T> entities = loadFromDisk();
        entities.put(key, entity);
        save(entities);
    }

    private Map<String, T> loadFromDisk(){
        File file = new File(FILE_PATH);

        if (!file.exists()){
            return new HashMap<>();
        }

        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))){
            return (Map<String, T>) ois.readObject();
        } catch (IOException | ClassNotFoundException e){
           return new HashMap<>();
        }
    }

    private void save(Map<String, T> entities){
        File file = new File(FILE_PATH);

        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))){
            oos.writeObject(entities);
        } catch(IOException e){
            System.out.println("Erro grave ao ler o arquivo "+FILE_PATH);
        }
    }

    public T getById(String id){
        return this.loadFromDisk().get(id);
    }

    public Map<String, T> findAll(){
        return this.loadFromDisk();
    }

    public void update(String key, T entity){
        Map<String, T> entities = loadFromDisk();
        entities.put(key, entity);
        save(entities);
    }

    public void clear() {
        save(new HashMap<>());
    }

    public void delete(String key) {
        Map<String, T> entities = loadFromDisk();
        entities.remove(key);
        save(entities);
    }
}
