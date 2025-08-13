package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.entity.Retail;
import com.util.DBConnection;

public class RetailDAO {

	private Connection con;

	public RetailDAO() {
		this.con = DBConnection.getCon();
	}

	
	public void addProduct(Retail product) {
		try (PreparedStatement ps = con.prepareStatement("INSERT INTO retail(prod_name, prod_quantity, "
				+ "manf_date, exp_date) VALUES (?, ?, ?, ?)")) {
			ps.setString(1, product.getProd_name());
			ps.setInt(2, product.getProd_id());
			ps.setDate(3, product.getManf_date());
			ps.setDate(4, product.getExp_date());
					
			ps.executeUpdate();
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}


	public void updateProductQuantity(int productId, int newQuantity) {
		
		
		try (PreparedStatement ps = con.prepareStatement("UPDATE retail SET prod_quantity = ? WHERE prod_id = ?")) {
			ps.setInt(1, newQuantity);
			ps.setInt(2, productId);

			ps.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}


	public void removeProduct(int productId) {
		try (PreparedStatement ps = con.prepareStatement("DELETE FROM retail WHERE prod_id = ?")) {
			
			ps.setInt(1, productId);
			ps.executeUpdate();
			
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	
	public List<Retail> getAllProducts() {
		List<Retail> productList = new ArrayList<>();
		try (PreparedStatement ps = con.prepareStatement("SELECT * FROM retail");
		     ResultSet rs = ps.executeQuery()) {

			while (rs.next()) {
				Retail product = new Retail(
					rs.getInt("prod_id"),
					rs.getString("prod_name"),
					rs.getInt("prod_quantity"),
					rs.getDate("manf_date"),
					rs.getDate("exp_date")
				);
				productList.add(product);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return productList;
	}
}