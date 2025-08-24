package com.example.hotel.entity.roomDetails;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "specificationList")
public class SpecificationList {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long specificationListId;
	private Long specificationId;
	private boolean deleted;
	 @ManyToOne
	    @JoinColumn(name = "roomId", referencedColumnName = "roomId")
	    private AddRooms addRoom;
	 public Long getSpecificationListId() {
		 return specificationListId;
	 }
	 public void setSpecificationListId(Long specificationListId) {
		 this.specificationListId = specificationListId;
	 }
	 public Long getSpecificationId() {
		 return specificationId;
	 }
	 public void setSpecificationId(Long specificationId) {
		 this.specificationId = specificationId;
	 }
	 public boolean isDeleted() {
		 return deleted;
	 }
	 public void setDeleted(boolean deleted) {
		 this.deleted = deleted;
	 }
	 public AddRooms getAddRoom() {
		 return addRoom;
	 }
	 public void setAddRoom(AddRooms addRoom) {
		 this.addRoom = addRoom;
	 }
	 
	 
	 

}
