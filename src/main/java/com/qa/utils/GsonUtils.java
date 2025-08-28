package com.qa.utils;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class GsonUtils {

	private static final Gson gson = new GsonBuilder().serializeNulls().setPrettyPrinting().create();

	public static String toJson(Object s) {
		return gson.toJson(s);
	}

	public static <T> T fromJson(String Json, Class<T> clazz) {
		return gson.fromJson(Json, clazz);

	}
}
