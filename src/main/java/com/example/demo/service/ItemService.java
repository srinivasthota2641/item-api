package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Item;

@Service
public class ItemService {

	private List<Item> items = new ArrayList<>();
	private long counter = 1;

	// ADD ITEM
	public Item addItem(Item item) {

		item.setId(counter);
		counter++;

		items.add(item);
		return item;
	}

	// GET BY ID
	public Item getItemById(Long id) {

        for (Item item : items) {
            if (item.getId().equals(id)) {
                return item;
            }
        }
        return null;
    }
}
