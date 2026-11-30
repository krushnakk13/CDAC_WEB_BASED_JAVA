package example.dao;

public interface AppDao<T,ID> {

	T getById(ID identity);
	
	//void create(T,t);
	//getAll();
	//Collection<T> getAll();
	//void deleteById(ID identity);
	//void  update(T updatedData);
	
	
}
