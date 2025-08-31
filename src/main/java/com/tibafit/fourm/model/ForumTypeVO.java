package com.tibafit.fourm.model;

public class ForumTypeVO {
	private Integer forum_type_id;
	private String forum_type_name;
	public Integer getForum_type_id() {
		return forum_type_id;
	}
	public void setForum_type_id(Integer forum_type_id) {
		this.forum_type_id = forum_type_id;
	}
	public String getForum_type_name() {
		return forum_type_name;
	}
	public void setForum_type_name(String forum_type_name) {
		this.forum_type_name = forum_type_name;
	}
	public ForumTypeVO(Integer forum_type_id, String forum_type_name) {
		super();
		this.forum_type_id = forum_type_id;
		this.forum_type_name = forum_type_name;
	}
	public ForumTypeVO() {
		super();
	}
	
	@Override
	public String toString() {
		return "ForumTypeVO [forum_type_id=" + forum_type_id + ", forum_type_name=" + forum_type_name + "]";
	}
}
