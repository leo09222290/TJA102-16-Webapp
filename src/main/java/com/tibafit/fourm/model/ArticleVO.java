package com.tibafit.fourm.model;

import java.sql.Timestamp;

public class ArticleVO {
	private Integer article_id;
	private Integer user_id;
	private Integer forum_type_id;
	private String title;
	private String content;
	private String cover_image_url;
	private String article_attribute; // '一般文章' 或 '公告'
	private Integer is_pinned; // 0/1
	private Integer is_deleted; // 0/1
	private Timestamp create_time;
	private Timestamp update_time;
	public Integer getArticle_id() {
		return article_id;
	}
	public void setArticle_id(Integer article_id) {
		this.article_id = article_id;
	}
	public Integer getUser_id() {
		return user_id;
	}
	public void setUser_id(Integer user_id) {
		this.user_id = user_id;
	}
	public Integer getForum_type_id() {
		return forum_type_id;
	}
	public void setForum_type_id(Integer forum_type_id) {
		this.forum_type_id = forum_type_id;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getContent() {
		return content;
	}
	public void setContent(String content) {
		this.content = content;
	}
	public String getCover_image_url() {
		return cover_image_url;
	}
	public void setCover_image_url(String cover_image_url) {
		this.cover_image_url = cover_image_url;
	}
	public String getArticle_attribute() {
		return article_attribute;
	}
	public void setArticle_attribute(String article_attribute) {
		this.article_attribute = article_attribute;
	}
	public Integer getIs_pinned() {
		return is_pinned;
	}
	public void setIs_pinned(Integer is_pinned) {
		this.is_pinned = is_pinned;
	}
	public Integer getIs_deleted() {
		return is_deleted;
	}
	public void setIs_deleted(Integer is_deleted) {
		this.is_deleted = is_deleted;
	}
	public Timestamp getCreate_time() {
		return create_time;
	}
	public void setCreate_time(Timestamp create_time) {
		this.create_time = create_time;
	}
	public Timestamp getUpdate_time() {
		return update_time;
	}
	public void setUpdate_time(Timestamp update_time) {
		this.update_time = update_time;
	}
	public ArticleVO(Integer article_id, Integer user_id, Integer forum_type_id, String title, String content,
			String cover_image_url, String article_attribute, Integer is_pinned, Integer is_deleted,
			Timestamp create_time, Timestamp update_time) {
		super();
		this.article_id = article_id;
		this.user_id = user_id;
		this.forum_type_id = forum_type_id;
		this.title = title;
		this.content = content;
		this.cover_image_url = cover_image_url;
		this.article_attribute = article_attribute;
		this.is_pinned = is_pinned;
		this.is_deleted = is_deleted;
		this.create_time = create_time;
		this.update_time = update_time;
	}
	public ArticleVO() {
		super();
	}
	@Override
	public String toString() {
		return "ArticleVO [article_id=" + article_id + ", user_id=" + user_id + ", forum_type_id=" + forum_type_id
				+ ", title=" + title + ", content=" + content + ", cover_image_url=" + cover_image_url
				+ ", article_attribute=" + article_attribute + ", is_pinned=" + is_pinned + ", is_deleted=" + is_deleted
				+ ", create_time=" + create_time + ", update_time=" + update_time + "]";
	}
	
	
	
	

	
	
}
