package com.filmbook.services;

import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

import org.springframework.stereotype.Service;

@Service
public class StorageService {
	public byte[] getImage(String imageName) throws IOException {
		String imagePath = "E:/movie-booking/uploads/"+imageName;
		 BufferedImage bufferedImage = ImageIO.read(new File(imagePath));
         ByteArrayOutputStream baos = new ByteArrayOutputStream();
         ImageIO.write(bufferedImage, "png", baos);
         byte[] image = baos.toByteArray();
		return image;
	}
}
