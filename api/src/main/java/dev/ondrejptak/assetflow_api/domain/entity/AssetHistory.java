package dev.ondrejptak.assetflow_api.domain.entity;

import dev.ondrejptak.assetflow_api.domain.enums.AssetEventType;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.Map;
import java.util.UUID;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(name = "asset_history")
public class AssetHistory extends CreatedAuditable {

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
	@Enumerated(EnumType.STRING)
	@Column(name = "event_type", nullable = false)
	private AssetEventType eventType;

	@Setter
	@Column(name = "description", nullable = false)
	private String description;

	@Setter
	@JdbcTypeCode(SqlTypes.JSON)
	@Column(columnDefinition = "jsonb")
	private Map<String, Object> payload;

	@Setter
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "performed_by", nullable = false)
	private User performedBy;
}
