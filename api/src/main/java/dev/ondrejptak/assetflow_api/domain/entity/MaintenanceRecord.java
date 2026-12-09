package dev.ondrejptak.assetflow_api.domain.entity;

import dev.ondrejptak.assetflow_api.domain.enums.MaintenancePriority;
import dev.ondrejptak.assetflow_api.domain.enums.MaintenanceStatus;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(name = "maintenance_records")
public class MaintenanceRecord extends Auditable {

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
	@JoinColumn(name = "asset_id", nullable = false)
	private Asset asset;

	@Setter
	@Column(name = "title", nullable = false)
	private String title;

	@Setter
	@Column(name = "description", nullable = false)
	private String description;

	@Setter
	@Enumerated(EnumType.STRING)
	@Column(name = "status", nullable = false)
	private MaintenanceStatus status;

	@Setter
	@Enumerated(EnumType.STRING)
	@Column(name = "priority", nullable = false)
	private MaintenancePriority priority;

	@Setter
	@Column(name = "cost", nullable = false)
	private BigDecimal cost;

	@Setter
	@Column(name = "started_at")
	private Instant startedAt;

	@Setter
	@Column(name = "completed_at")
	private Instant completedAt;

	@Setter
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "created_by", nullable = false)
	private User createdBy;

	@Setter
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "assigned_to", nullable = false)
	private User assignedTo;

	@Version
	private Integer version;
}
