package com.tibafit.fourm.model;

import java.io.Serializable;

public class ArticleQueryVO implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String keyWords;
//	private Integer type;
	private Integer pageNum;
	private Integer pageSize;
	public ArticleQueryVO(String keyWords, Integer pageNum, Integer pageSize) {
		super();
		this.keyWords = keyWords;
		this.pageNum = pageNum;
		this.pageSize = pageSize;
	}
	public ArticleQueryVO() {
		super();
	}
	public String getKeyWords() {
		return keyWords;
	}
	public void setKeyWords(String keyWords) {
		this.keyWords = keyWords;
	}
//	public Integer getType() {
//		return type;
//	}
//	public void setType(Integer type) {
//		this.type = type;
//	}
	public Integer getPageNum() {
		return pageNum;
	}
	public void setPageNum(Integer pageNum) {
		this.pageNum = pageNum;
	}
	public Integer getPageSize() {
		return pageSize;
	}
	public void setPageSize(Integer pageSize) {
		this.pageSize = pageSize;
	}
	
}
