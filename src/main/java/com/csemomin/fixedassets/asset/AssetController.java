package com.csemomin.fixedassets.asset;

import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/assets")
public class AssetController {

	private final AssetService assets;

	public AssetController(AssetService assets) {
		this.assets = assets;
	}

	@GetMapping
	public List<AssetResponse> list() {
		return assets.list();
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public AssetResponse create(@Valid @RequestBody CreateAssetRequest request) {
		return assets.create(request);
	}
}
