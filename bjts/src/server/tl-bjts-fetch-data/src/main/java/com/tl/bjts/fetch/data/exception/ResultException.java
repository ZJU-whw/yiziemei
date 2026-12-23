package com.tl.bjts.fetch.data.exception;

public class ResultException extends RuntimeException
{

	private String code;

	public ResultException(String message)
	{
		super(message);
		code = "999";
	}

	public ResultException(String code, String message)
	{
		this(message);
		this.code = code;
	}

	public String getCode()
	{
		return code;
	}
}
