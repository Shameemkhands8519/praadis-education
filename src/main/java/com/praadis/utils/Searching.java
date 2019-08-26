/**
 * 
 */
package com.praadis.utils;

import java.util.List;

import javafx.collections.transformation.FilteredList;
import javafx.scene.control.TextField;

/**
 * @author shameem
 *
 */
public final class Searching {
	
	
//	searchingBillFunction(billItemData, textField)

	/*
	 * private <T> List<T> searchingBillFunction(List<T> List, TextField textField)
	 * { FilteredList<T> filterdList = new FilteredList(List, p -> true);
	 * textField.setOnKeyReleased(keyEvent -> {
	 * textField.textProperty().addListener((observable, oldValue, newValue) -> {
	 * filterdList.setPredicate(p -> { if (newValue == null || newValue.isEmpty()) {
	 * return true; } String lowerCaseFilter = newValue.toLowerCase(); try { if
	 * (p.toLowerCase().contains(lowerCaseFilter)) { return true; } else if
	 * (p.getPaymentStatus().toLowerCase().contains(lowerCaseFilter)) { return true;
	 * } else if (p.getCustName().toLowerCase().contains(lowerCaseFilter)) { return
	 * true; } } catch (Exception e) { } return false; }); }); }); return
	 * (java.util.List<T>) filterdList; }
	 */
}
