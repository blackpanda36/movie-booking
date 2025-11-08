package com.filmbook.controller;

import java.io.IOException;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.filmbook.request.MovieRequest;
import com.filmbook.response.MovieResponse;
import com.filmbook.services.MovieService;
import com.filmbook.services.StorageService;

@RestController
@RequestMapping("/movie")
@CrossOrigin(origins = "http://localhost:5173")
public class MovieController {
	@Autowired
	MovieService movieService;
	
	private static final String UPLOAD_DIR = "uploads/";
	@PostMapping("/addNew")
	public ResponseEntity<String> addMovie(@RequestBody MovieRequest movieRequest){
		try {
		String result = movieService.addMovie(movieRequest);
		return new ResponseEntity<>(result,HttpStatus.CREATED);
		}
		catch(Exception e) {
			return new ResponseEntity<String>(e.getMessage(),HttpStatus.BAD_REQUEST);
		}
	}
	
	@GetMapping("/getMovies")
	public List<MovieResponse> getMovies(){
		return movieService.getMovies();
	}
	
	@PostMapping("/uploadPoster")
	public ResponseEntity<String> uploadMoviePoster(@RequestParam("file") MultipartFile file){
		try {
			Path path = Paths.get(UPLOAD_DIR+ file.getOriginalFilename());
			Files.copy(file.getInputStream(),path,StandardCopyOption.REPLACE_EXISTING);
			return new ResponseEntity<String>("file uploaded sucessfully!",HttpStatus.ACCEPTED);
		}
		catch(Exception e) {
			return new ResponseEntity<String>(e.getMessage()+"--upload faild!",HttpStatus.BAD_REQUEST);
		}
		
	}
	@Autowired
	private StorageService storageServie;
	@GetMapping("/getMoviePoster/{imageName}")
	public ResponseEntity<?> getMoviePoster(@PathVariable String imageName) throws IOException{
		byte[] imageData = storageServie.getImage(imageName);
		return ResponseEntity.status(HttpStatus.OK).contentType(MediaType.valueOf("image/png")).body(imageData);
	}
}
