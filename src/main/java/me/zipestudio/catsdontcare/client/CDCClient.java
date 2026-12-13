package me.zipestudio.catsdontcare.client;

import me.zipestudio.catsdontcare.CatsDontCare;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CDCClient {

	public static Logger LOGGER = LoggerFactory.getLogger(CatsDontCare.MOD_NAME + "/Client");

	public static void onInitializeClient() {
		LOGGER.info("{} Client Initialized", CatsDontCare.MOD_NAME);
	}

}