package dev.ondrejptak.assetflow_api.domain.entity;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "asset_types")
public class AssetType {

	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	@Column(name = "id", updatable = false, nullable = false)
	private UUID id;

	@Column(name = "name", nullable = false)
	private String name;

	@Column(name = "description", nullable = false)
	private String description;
}
