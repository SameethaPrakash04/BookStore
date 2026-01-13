package com.example.bookStore.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Book {
	
	@Id
     private String id;
     private String title;
     private String author;
     private String language;
     private int availableCopies;
     private float price;
     private float rating;
     private String description;
     private  String pathImg;
     private String offer;
     
	 public Book() {
	
	 }

	 public Book(String id, String title, String author, String language, int availableCopies, float price, float rating,
			String description, String pathImg, String offer) {
		super();
		this.id = id;
		this.title = title;
		this.author = author;
		this.language = language;
		this.availableCopies = availableCopies;
		this.price = price;
		this.rating = rating;
		this.description = description;
		this.pathImg = pathImg;
		this.offer = offer;
	 }

	 public String getId() {
		 return id;
	 }

	 public void setId(String id) {
		 this.id = id;
	 }

	 public String getTitle() {
		 return title;
	 }

	 public void setTitle(String title) {
		 this.title = title;
	 }

	 public String getAuthor() {
		 return author;
	 }

	 public void setAuthor(String author) {
		 this.author = author;
	 }

	 public String getLanguage() {
		 return language;
	 }

	 public void setLanguage(String language) {
		 this.language = language;
	 }

	 public int getAvailableCopies() {
		 return availableCopies;
	 }

	 public void setAvailableCopies(int availableCopies) {
		 this.availableCopies = availableCopies;
	 }

	 public float getPrice() {
		 return price;
	 }

	 public void setPrice(float price) {
		 this.price = price;
	 }

	 public float getRating() {
		 return rating;
	 }

	 public void setRating(float rating) {
		 this.rating = rating;
	 }

	 public String getDescription() {
		 return description;
	 }

	 public void setDescription(String description) {
		 this.description = description;
	 }

	 public String getPathImg() {
		 return pathImg;
	 }

	 public void setPathImg(String pathImg) {
		 this.pathImg = pathImg;
	 }

	 public String getOffer() {
		 return offer;
	 }

	 public void setOffer(String offer) {
		 this.offer = offer;
	 }

	 @Override
	 public String toString() {
		return "Book [id=" + id + ", title=" + title + ", author=" + author + ", language=" + language
				+ ", availableCopies=" + availableCopies + ", price=" + price + ", rating=" + rating + ", description="
				+ description + ", pathImg=" + pathImg + ", offer=" + offer + "]";
	 }
	 
     
     
}
