package com.nit.Entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Entity
@Data
@RequiredArgsConstructor
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "CALLER_TUNE_INFO")
public class CallerTune {
	@Id
	@SequenceGenerator(name = "gen1", sequenceName = "TUNEID", initialValue = 1, allocationSize = 1)
	@GeneratedValue(generator = "gen1", strategy = GenerationType.SEQUENCE)
	@Column(name = "TUNE_ID", length = 25)
	private Integer tuneid;
	@Column(name = "TUNENAME", length = 25)
	@NonNull
	private String tuneName;
	@Column(name = "MOVIENAME", length = 25)
	@NonNull
	private String movieName;
	@Version
	@Column(name = "UPDATED_COUNT", length = 25)
	private Integer updatedCount;
	@Column(name = "SERVICE_ON", length = 25)
	@CreationTimestamp
	private LocalDateTime serviceOn;
	@Column(name = "LASTLY_UPDATED", length = 25)
	@UpdateTimestamp
	private LocalDateTime lastUpdatedon;

}
