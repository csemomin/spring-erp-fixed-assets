package com.csemomin.fixedassets.asset;

import com.csemomin.fixedassets.api.ApiException;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AssetService {

	private final AssetRepository assets;

	public AssetService(AssetRepository assets) {
		this.assets = assets;
	}

	@Transactional(readOnly = true)
	public List<AssetResponse> list() {
		return assets.findAllByOrderByCodeAsc().stream().map(AssetResponse::from).toList();
	}

	@Transactional
	public AssetResponse create(CreateAssetRequest request) {
		if (request.costMinor() < request.residualMinor()) {
			throw new ApiException(HttpStatus.BAD_REQUEST, "Cost must be at least the residual value");
		}
		if (assets.findByCode(request.code()).isPresent()) {
			throw new ApiException(HttpStatus.CONFLICT, "Asset code already exists");
		}
		Asset asset = new Asset(
				UUID.randomUUID(),
				request.code(),
				request.name(),
				request.costMinor(),
				request.residualMinor(),
				request.usefulLifeMonths(),
				request.acquiredOn());
		return AssetResponse.from(assets.save(asset));
	}
}
