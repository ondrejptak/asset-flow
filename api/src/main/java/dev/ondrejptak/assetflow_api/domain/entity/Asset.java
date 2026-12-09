package dev.ondrejptak.assetflow_api.domain.entity;

import dev.ondrejptak.assetflow_api.domain.enums.AssetStatus;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(name = "assets")
public class Asset extends Auditable {

	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	@Column(name = "id", updatable = false, nullable = false)
	private UUID id;

	@Setter
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "organization_id", nullable = false)
	private Organization organization;

	@Setter
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "asset_type_id", nullable = false)
	private AssetType assetType;

	@Setter
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "location_id")
	private Location location;

	@Setter
	@Column(name = "asset_tag", nullable = false)
	private String assetTag;

	@Setter
	@Column(name = "name", nullable = false)
	private String name;

	@Setter
	@Column(name = "description", nullable = false)
	private String description;

	@Setter
	@Column(name = "serial_number", nullable = false)
	private String serialNumber;

	@Setter
	@Enumerated(EnumType.STRING)
	@Column(name = "status", nullable = false)
	private AssetStatus status;

	@Setter
	@Column(name = "purchase_date", nullable = false)
	private LocalDate purchaseDate;

	@Setter
	@Column(name = "purchase_price", precision = 19, scale = 2, nullable = false)
	private BigDecimal purchasePrice;

	@Version
	private Integer version;
}