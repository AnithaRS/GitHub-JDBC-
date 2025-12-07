package services;

import java.util.List;

import model.Encap;

public interface Interfa {

	void create();
	void update();
    void delete(int id);
	void read(int id);
	List<Encap> readAll();
	
}
