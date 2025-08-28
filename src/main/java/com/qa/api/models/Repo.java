package com.qa.api.models;

import com.google.gson.annotations.SerializedName;

public class Repo {
	
	@SerializedName("name")
	private String name_local;
	
	@SerializedName("description")
	private String description_local;
	
	@SerializedName("private")
	private boolean _private;
	
	@SerializedName("auto_init")
	private boolean autoinit;

	public Repo(String name, String description, boolean privateValue, boolean autoinit) {
		this.name_local = name;
		this.description_local = description;
		this._private = privateValue;
		this.autoinit = autoinit;
	}

	public Repo() {
		// TODO Auto-generated constructor stub
	}

	public String getName_local() {
		return name_local;
	}

	public void setName_local(String name_local) {
		this.name_local = name_local;
	}

	public String getDescription_local() {
		return description_local;
	}

	public void setDescription_local(String description_local) {
		this.description_local = description_local;
	}

	public boolean get_private() {
		return _private;
	}

	public void set_private(boolean _private) {
		this._private = _private;
	}

	public boolean getAutoinit() {
		return autoinit;
	}

	public void setAutoinit(boolean autoinit) {
		this.autoinit = autoinit;
	}
	
	
}
