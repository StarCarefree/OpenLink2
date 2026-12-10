package cn.scarefree.openlink2.api.exceptions;

public class PlatformNotSupportedException extends RuntimeException {
	public PlatformNotSupportedException(String platformId) {
		super("Platform not supported: " + platformId);
	}
}
