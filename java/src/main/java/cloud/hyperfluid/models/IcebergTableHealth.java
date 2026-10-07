// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.JsonField;
import cloud.hyperfluid.internal.Utils;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * One table, measured and graded.
 *
 * <p>The raw measurement travels with the verdict on purpose: a badge nobody can check is a badge
 * nobody believes, and the numbers are what make "compact this" an argument rather than an
 * instruction.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class IcebergTableHealth {
    @JsonProperty("avg_data_file_bytes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> avgDataFileBytes = JsonField.missing();

    @JsonProperty("compacted_file_estimate")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> compactedFileEstimate = JsonField.missing();

    @JsonProperty("data_bytes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> dataBytes = JsonField.missing();

    @JsonProperty("data_file_count")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> dataFileCount = JsonField.missing();

    @JsonProperty("delete_bytes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> deleteBytes = JsonField.missing();

    @JsonProperty("delete_file_count")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> deleteFileCount = JsonField.missing();

    @JsonProperty("file_count")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> fileCount = JsonField.missing();

    @JsonProperty("findings")
    private List<TableHealthFinding> findings;

    @JsonProperty("in_maintenance_scope")
    private Boolean inMaintenanceScope;

    @JsonProperty("last_commit_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> lastCommitAt = JsonField.missing();

    @JsonProperty("max_data_file_bytes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> maxDataFileBytes = JsonField.missing();

    @JsonProperty("measured_at")
    private OffsetDateTime measuredAt;

    @JsonProperty("measured_by")
    private String measuredBy;

    @JsonProperty("min_data_file_bytes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> minDataFileBytes = JsonField.missing();

    @JsonProperty("oldest_snapshot_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> oldestSnapshotAt = JsonField.missing();

    @JsonProperty("partial_measurement")
    private Boolean partialMeasurement;

    @JsonProperty("record_count")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> recordCount = JsonField.missing();

    @JsonProperty("schema_name")
    private String schemaName;

    @JsonProperty("severity")
    private TableHealthSeverity severity;

    @JsonProperty("short_name")
    private String shortName;

    @JsonProperty("small_data_file_count")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> smallDataFileCount = JsonField.missing();

    @JsonProperty("small_file_ratio")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Double> smallFileRatio = JsonField.missing();

    @JsonProperty("small_file_threshold_bytes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> smallFileThresholdBytes = JsonField.missing();

    @JsonProperty("snapshot_count")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> snapshotCount = JsonField.missing();

    @JsonProperty("table_name")
    private String tableName;

    @JsonProperty("total_bytes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> totalBytes = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private IcebergTableHealth() {}

    private IcebergTableHealth(Builder builder) {
        this.avgDataFileBytes = builder.avgDataFileBytes;
        this.compactedFileEstimate = builder.compactedFileEstimate;
        this.dataBytes = builder.dataBytes;
        this.dataFileCount = builder.dataFileCount;
        this.deleteBytes = builder.deleteBytes;
        this.deleteFileCount = builder.deleteFileCount;
        this.fileCount = builder.fileCount;
        this.findings = Utils.copyList(builder.findings);
        this.inMaintenanceScope = builder.inMaintenanceScope;
        this.lastCommitAt = builder.lastCommitAt;
        this.maxDataFileBytes = builder.maxDataFileBytes;
        this.measuredAt = builder.measuredAt;
        this.measuredBy = builder.measuredBy;
        this.minDataFileBytes = builder.minDataFileBytes;
        this.oldestSnapshotAt = builder.oldestSnapshotAt;
        this.partialMeasurement = builder.partialMeasurement;
        this.recordCount = builder.recordCount;
        this.schemaName = builder.schemaName;
        this.severity = builder.severity;
        this.shortName = builder.shortName;
        this.smallDataFileCount = builder.smallDataFileCount;
        this.smallFileRatio = builder.smallFileRatio;
        this.smallFileThresholdBytes = builder.smallFileThresholdBytes;
        this.snapshotCount = builder.snapshotCount;
        this.tableName = builder.tableName;
        this.totalBytes = builder.totalBytes;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code IcebergTableHealth}.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * A builder starting from this value.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.avgDataFileBytes = avgDataFileBytes;
        builder.compactedFileEstimate = compactedFileEstimate;
        builder.dataBytes = dataBytes;
        builder.dataFileCount = dataFileCount;
        builder.deleteBytes = deleteBytes;
        builder.deleteFileCount = deleteFileCount;
        builder.fileCount = fileCount;
        builder.findings = Utils.mutableList(findings);
        builder.inMaintenanceScope = inMaintenanceScope;
        builder.lastCommitAt = lastCommitAt;
        builder.maxDataFileBytes = maxDataFileBytes;
        builder.measuredAt = measuredAt;
        builder.measuredBy = measuredBy;
        builder.minDataFileBytes = minDataFileBytes;
        builder.oldestSnapshotAt = oldestSnapshotAt;
        builder.partialMeasurement = partialMeasurement;
        builder.recordCount = recordCount;
        builder.schemaName = schemaName;
        builder.severity = severity;
        builder.shortName = shortName;
        builder.smallDataFileCount = smallDataFileCount;
        builder.smallFileRatio = smallFileRatio;
        builder.smallFileThresholdBytes = smallFileThresholdBytes;
        builder.snapshotCount = snapshotCount;
        builder.tableName = tableName;
        builder.totalBytes = totalBytes;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Mean data file size — the number the compaction target is set against.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> avgDataFileBytes() {
        return avgDataFileBytes.asOptional();
    }

    /**
     * Roughly how few data files compaction could leave behind. A floor, not a promise: Iceberg
     * will not merge across partitions.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> compactedFileEstimate() {
        return compactedFileEstimate.asOptional();
    }

    /**
     * The {@code data_bytes} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> dataBytes() {
        return dataBytes.asOptional();
    }

    /**
     * The {@code data_file_count} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> dataFileCount() {
        return dataFileCount.asOptional();
    }

    /**
     * The {@code delete_bytes} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> deleteBytes() {
        return deleteBytes.asOptional();
    }

    /**
     * The {@code delete_file_count} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> deleteFileCount() {
        return deleteFileCount.asOptional();
    }

    /**
     * The {@code file_count} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> fileCount() {
        return fileCount.asOptional();
    }

    /**
     * The {@code findings} property.
     *
     * @return the value, never null
     */
    public List<TableHealthFinding> findings() {
        return Utils.required(findings, "findings");
    }

    /**
     * Whether the catalog's maintenance schedule would touch this table.
     *
     * <p>A fragmented table its own schedule excludes is the finding nobody goes looking for: the
     * maintenance page says everything succeeded, because everything it was allowed to touch did.
     *
     * @return the value, never null
     */
    public Boolean inMaintenanceScope() {
        return Utils.required(inMaintenanceScope, "in_maintenance_scope");
    }

    /**
     * The {@code last_commit_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> lastCommitAt() {
        return lastCommitAt.asOptional();
    }

    /**
     * The {@code max_data_file_bytes} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> maxDataFileBytes() {
        return maxDataFileBytes.asOptional();
    }

    /**
     * The {@code measured_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime measuredAt() {
        return Utils.required(measuredAt, "measured_at");
    }

    /**
     * <code>scan</code> (an on-demand sweep) or <code>run</code> (a maintenance run reporting the
     * state it left the table in).
     *
     * @return the value, never null
     */
    public String measuredBy() {
        return Utils.required(measuredBy, "measured_by");
    }

    /**
     * The {@code min_data_file_bytes} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> minDataFileBytes() {
        return minDataFileBytes.asOptional();
    }

    /**
     * The {@code oldest_snapshot_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> oldestSnapshotAt() {
        return oldestSnapshotAt.asOptional();
    }

    /**
     * True when only the basic <code>$files</code> aggregate could be read, so
     * file-content-dependent findings could not be evaluated at all. The severity then covers less
     * than it appears to, and the UI says so.
     *
     * @return the value, never null
     */
    public Boolean partialMeasurement() {
        return Utils.required(partialMeasurement, "partial_measurement");
    }

    /**
     * The {@code record_count} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> recordCount() {
        return recordCount.asOptional();
    }

    /**
     * The {@code schema_name} property.
     *
     * @return the value, never null
     */
    public String schemaName() {
        return Utils.required(schemaName, "schema_name");
    }

    /**
     * The {@code severity} property.
     *
     * @return the value, never null
     */
    public TableHealthSeverity severity() {
        return Utils.required(severity, "severity");
    }

    /**
     * Bare table name, split out so the UI does not have to parse the FQN.
     *
     * @return the value, never null
     */
    public String shortName() {
        return Utils.required(shortName, "short_name");
    }

    /**
     * The {@code small_data_file_count} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> smallDataFileCount() {
        return smallDataFileCount.asOptional();
    }

    /**
     * Share of data files below the threshold, <code>0..1</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Double> smallFileRatio() {
        return smallFileRatio.asOptional();
    }

    /**
     * The threshold this measurement's small-file count was taken against. Shown so a reader can
     * tell a stale grading from a current one.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> smallFileThresholdBytes() {
        return smallFileThresholdBytes.asOptional();
    }

    /**
     * The {@code snapshot_count} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> snapshotCount() {
        return snapshotCount.asOptional();
    }

    /**
     * <code>catalog.schema.table</code> — the same string a maintenance run reports.
     *
     * @return the value, never null
     */
    public String tableName() {
        return Utils.required(tableName, "table_name");
    }

    /**
     * The {@code total_bytes} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> totalBytes() {
        return totalBytes.asOptional();
    }

    /**
     * Properties this version of the SDK does not know, kept as received and sent back.
     *
     * @return the properties by name, unmodifiable
     */
    public Map<String, JsonNode> additionalProperties() {
        return Collections.unmodifiableMap(additionalProperties);
    }

    @JsonAnyGetter
    private Map<String, JsonNode> anyProperties() {
        return additionalProperties;
    }

    @JsonAnySetter
    private void putAnyProperty(String name, JsonNode value) {
        additionalProperties.put(name, value);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        IcebergTableHealth that = (IcebergTableHealth) o;
        return Objects.equals(avgDataFileBytes, that.avgDataFileBytes)
                && Objects.equals(compactedFileEstimate, that.compactedFileEstimate)
                && Objects.equals(dataBytes, that.dataBytes)
                && Objects.equals(dataFileCount, that.dataFileCount)
                && Objects.equals(deleteBytes, that.deleteBytes)
                && Objects.equals(deleteFileCount, that.deleteFileCount)
                && Objects.equals(fileCount, that.fileCount)
                && Objects.equals(findings, that.findings)
                && Objects.equals(inMaintenanceScope, that.inMaintenanceScope)
                && Objects.equals(lastCommitAt, that.lastCommitAt)
                && Objects.equals(maxDataFileBytes, that.maxDataFileBytes)
                && Objects.equals(measuredAt, that.measuredAt)
                && Objects.equals(measuredBy, that.measuredBy)
                && Objects.equals(minDataFileBytes, that.minDataFileBytes)
                && Objects.equals(oldestSnapshotAt, that.oldestSnapshotAt)
                && Objects.equals(partialMeasurement, that.partialMeasurement)
                && Objects.equals(recordCount, that.recordCount)
                && Objects.equals(schemaName, that.schemaName)
                && Objects.equals(severity, that.severity)
                && Objects.equals(shortName, that.shortName)
                && Objects.equals(smallDataFileCount, that.smallDataFileCount)
                && Objects.equals(smallFileRatio, that.smallFileRatio)
                && Objects.equals(smallFileThresholdBytes, that.smallFileThresholdBytes)
                && Objects.equals(snapshotCount, that.snapshotCount)
                && Objects.equals(tableName, that.tableName)
                && Objects.equals(totalBytes, that.totalBytes)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                avgDataFileBytes,
                compactedFileEstimate,
                dataBytes,
                dataFileCount,
                deleteBytes,
                deleteFileCount,
                fileCount,
                findings,
                inMaintenanceScope,
                lastCommitAt,
                maxDataFileBytes,
                measuredAt,
                measuredBy,
                minDataFileBytes,
                oldestSnapshotAt,
                partialMeasurement,
                recordCount,
                schemaName,
                severity,
                shortName,
                smallDataFileCount,
                smallFileRatio,
                smallFileThresholdBytes,
                snapshotCount,
                tableName,
                totalBytes,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "IcebergTableHealth{"
                + "avgDataFileBytes="
                + avgDataFileBytes
                + ", compactedFileEstimate="
                + compactedFileEstimate
                + ", dataBytes="
                + dataBytes
                + ", dataFileCount="
                + dataFileCount
                + ", deleteBytes="
                + deleteBytes
                + ", deleteFileCount="
                + deleteFileCount
                + ", fileCount="
                + fileCount
                + ", findings="
                + findings
                + ", inMaintenanceScope="
                + inMaintenanceScope
                + ", lastCommitAt="
                + lastCommitAt
                + ", maxDataFileBytes="
                + maxDataFileBytes
                + ", measuredAt="
                + measuredAt
                + ", measuredBy="
                + measuredBy
                + ", minDataFileBytes="
                + minDataFileBytes
                + ", oldestSnapshotAt="
                + oldestSnapshotAt
                + ", partialMeasurement="
                + partialMeasurement
                + ", recordCount="
                + recordCount
                + ", schemaName="
                + schemaName
                + ", severity="
                + severity
                + ", shortName="
                + shortName
                + ", smallDataFileCount="
                + smallDataFileCount
                + ", smallFileRatio="
                + smallFileRatio
                + ", smallFileThresholdBytes="
                + smallFileThresholdBytes
                + ", snapshotCount="
                + snapshotCount
                + ", tableName="
                + tableName
                + ", totalBytes="
                + totalBytes
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link IcebergTableHealth}. */
    public static final class Builder {
        private JsonField<Long> avgDataFileBytes = JsonField.missing();
        private JsonField<Long> compactedFileEstimate = JsonField.missing();
        private JsonField<Long> dataBytes = JsonField.missing();
        private JsonField<Long> dataFileCount = JsonField.missing();
        private JsonField<Long> deleteBytes = JsonField.missing();
        private JsonField<Long> deleteFileCount = JsonField.missing();
        private JsonField<Long> fileCount = JsonField.missing();
        private List<TableHealthFinding> findings;
        private Boolean inMaintenanceScope;
        private JsonField<OffsetDateTime> lastCommitAt = JsonField.missing();
        private JsonField<Long> maxDataFileBytes = JsonField.missing();
        private OffsetDateTime measuredAt;
        private String measuredBy;
        private JsonField<Long> minDataFileBytes = JsonField.missing();
        private JsonField<OffsetDateTime> oldestSnapshotAt = JsonField.missing();
        private Boolean partialMeasurement;
        private JsonField<Long> recordCount = JsonField.missing();
        private String schemaName;
        private TableHealthSeverity severity;
        private String shortName;
        private JsonField<Long> smallDataFileCount = JsonField.missing();
        private JsonField<Double> smallFileRatio = JsonField.missing();
        private JsonField<Long> smallFileThresholdBytes = JsonField.missing();
        private JsonField<Long> snapshotCount = JsonField.missing();
        private String tableName;
        private JsonField<Long> totalBytes = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Mean data file size — the number the compaction target is set against.
         *
         * @param avgDataFileBytes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder avgDataFileBytes(Long avgDataFileBytes) {
            this.avgDataFileBytes = JsonField.ofNullable(avgDataFileBytes);
            return this;
        }

        /**
         * Roughly how few data files compaction could leave behind. A floor, not a promise: Iceberg
         * will not merge across partitions.
         *
         * @param compactedFileEstimate the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder compactedFileEstimate(Long compactedFileEstimate) {
            this.compactedFileEstimate = JsonField.ofNullable(compactedFileEstimate);
            return this;
        }

        /**
         * The {@code data_bytes} property.
         *
         * @param dataBytes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder dataBytes(Long dataBytes) {
            this.dataBytes = JsonField.ofNullable(dataBytes);
            return this;
        }

        /**
         * The {@code data_file_count} property.
         *
         * @param dataFileCount the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder dataFileCount(Long dataFileCount) {
            this.dataFileCount = JsonField.ofNullable(dataFileCount);
            return this;
        }

        /**
         * The {@code delete_bytes} property.
         *
         * @param deleteBytes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder deleteBytes(Long deleteBytes) {
            this.deleteBytes = JsonField.ofNullable(deleteBytes);
            return this;
        }

        /**
         * The {@code delete_file_count} property.
         *
         * @param deleteFileCount the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder deleteFileCount(Long deleteFileCount) {
            this.deleteFileCount = JsonField.ofNullable(deleteFileCount);
            return this;
        }

        /**
         * The {@code file_count} property.
         *
         * @param fileCount the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder fileCount(Long fileCount) {
            this.fileCount = JsonField.ofNullable(fileCount);
            return this;
        }

        /**
         * The {@code findings} property.
         *
         * @param findings the value
         * @return this builder
         */
        public Builder findings(List<TableHealthFinding> findings) {
            this.findings = Utils.mutableList(findings);
            return this;
        }

        /**
         * Adds an item to {@code findings}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addFindingsItem(TableHealthFinding item) {
            if (this.findings == null) {
                this.findings = new ArrayList<>();
            }
            this.findings.add(item);
            return this;
        }

        /**
         * Whether the catalog's maintenance schedule would touch this table.
         *
         * <p>A fragmented table its own schedule excludes is the finding nobody goes looking for:
         * the maintenance page says everything succeeded, because everything it was allowed to
         * touch did.
         *
         * @param inMaintenanceScope the value
         * @return this builder
         */
        public Builder inMaintenanceScope(Boolean inMaintenanceScope) {
            this.inMaintenanceScope = inMaintenanceScope;
            return this;
        }

        /**
         * The {@code last_commit_at} property.
         *
         * @param lastCommitAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastCommitAt(OffsetDateTime lastCommitAt) {
            this.lastCommitAt = JsonField.ofNullable(lastCommitAt);
            return this;
        }

        /**
         * The {@code max_data_file_bytes} property.
         *
         * @param maxDataFileBytes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder maxDataFileBytes(Long maxDataFileBytes) {
            this.maxDataFileBytes = JsonField.ofNullable(maxDataFileBytes);
            return this;
        }

        /**
         * The {@code measured_at} property.
         *
         * @param measuredAt the value
         * @return this builder
         */
        public Builder measuredAt(OffsetDateTime measuredAt) {
            this.measuredAt = measuredAt;
            return this;
        }

        /**
         * <code>scan</code> (an on-demand sweep) or <code>run</code> (a maintenance run reporting
         * the state it left the table in).
         *
         * @param measuredBy the value
         * @return this builder
         */
        public Builder measuredBy(String measuredBy) {
            this.measuredBy = measuredBy;
            return this;
        }

        /**
         * The {@code min_data_file_bytes} property.
         *
         * @param minDataFileBytes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder minDataFileBytes(Long minDataFileBytes) {
            this.minDataFileBytes = JsonField.ofNullable(minDataFileBytes);
            return this;
        }

        /**
         * The {@code oldest_snapshot_at} property.
         *
         * @param oldestSnapshotAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder oldestSnapshotAt(OffsetDateTime oldestSnapshotAt) {
            this.oldestSnapshotAt = JsonField.ofNullable(oldestSnapshotAt);
            return this;
        }

        /**
         * True when only the basic <code>$files</code> aggregate could be read, so
         * file-content-dependent findings could not be evaluated at all. The severity then covers
         * less than it appears to, and the UI says so.
         *
         * @param partialMeasurement the value
         * @return this builder
         */
        public Builder partialMeasurement(Boolean partialMeasurement) {
            this.partialMeasurement = partialMeasurement;
            return this;
        }

        /**
         * The {@code record_count} property.
         *
         * @param recordCount the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder recordCount(Long recordCount) {
            this.recordCount = JsonField.ofNullable(recordCount);
            return this;
        }

        /**
         * The {@code schema_name} property.
         *
         * @param schemaName the value
         * @return this builder
         */
        public Builder schemaName(String schemaName) {
            this.schemaName = schemaName;
            return this;
        }

        /**
         * The {@code severity} property.
         *
         * @param severity the value
         * @return this builder
         */
        public Builder severity(TableHealthSeverity severity) {
            this.severity = severity;
            return this;
        }

        /**
         * Bare table name, split out so the UI does not have to parse the FQN.
         *
         * @param shortName the value
         * @return this builder
         */
        public Builder shortName(String shortName) {
            this.shortName = shortName;
            return this;
        }

        /**
         * The {@code small_data_file_count} property.
         *
         * @param smallDataFileCount the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder smallDataFileCount(Long smallDataFileCount) {
            this.smallDataFileCount = JsonField.ofNullable(smallDataFileCount);
            return this;
        }

        /**
         * Share of data files below the threshold, <code>0..1</code>.
         *
         * @param smallFileRatio the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder smallFileRatio(Double smallFileRatio) {
            this.smallFileRatio = JsonField.ofNullable(smallFileRatio);
            return this;
        }

        /**
         * The threshold this measurement's small-file count was taken against. Shown so a reader
         * can tell a stale grading from a current one.
         *
         * @param smallFileThresholdBytes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder smallFileThresholdBytes(Long smallFileThresholdBytes) {
            this.smallFileThresholdBytes = JsonField.ofNullable(smallFileThresholdBytes);
            return this;
        }

        /**
         * The {@code snapshot_count} property.
         *
         * @param snapshotCount the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder snapshotCount(Long snapshotCount) {
            this.snapshotCount = JsonField.ofNullable(snapshotCount);
            return this;
        }

        /**
         * <code>catalog.schema.table</code> — the same string a maintenance run reports.
         *
         * @param tableName the value
         * @return this builder
         */
        public Builder tableName(String tableName) {
            this.tableName = tableName;
            return this;
        }

        /**
         * The {@code total_bytes} property.
         *
         * @param totalBytes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder totalBytes(Long totalBytes) {
            this.totalBytes = JsonField.ofNullable(totalBytes);
            return this;
        }

        /**
         * A property the SDK does not know, sent along.
         *
         * @param name the property name
         * @param value the JSON value
         * @return this builder
         */
        public Builder putAdditionalProperty(String name, JsonNode value) {
            additionalProperties.put(name, value);
            return this;
        }

        /**
         * Properties the SDK does not know, sent along.
         *
         * @param additionalProperties the properties by name
         * @return this builder
         */
        public Builder putAllAdditionalProperties(Map<String, JsonNode> additionalProperties) {
            this.additionalProperties.putAll(additionalProperties);
            return this;
        }

        /**
         * Leaves out a property the SDK does not know.
         *
         * @param name the property name
         * @return this builder
         */
        public Builder removeAdditionalProperty(String name) {
            additionalProperties.remove(name);
            return this;
        }

        /**
         * The {@code IcebergTableHealth}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public IcebergTableHealth build() {
            Utils.checkRequired(findings, "findings");
            Utils.checkRequired(inMaintenanceScope, "in_maintenance_scope");
            Utils.checkRequired(measuredAt, "measured_at");
            Utils.checkRequired(measuredBy, "measured_by");
            Utils.checkRequired(partialMeasurement, "partial_measurement");
            Utils.checkRequired(schemaName, "schema_name");
            Utils.checkRequired(severity, "severity");
            Utils.checkRequired(shortName, "short_name");
            Utils.checkRequired(tableName, "table_name");
            return new IcebergTableHealth(this);
        }
    }

    /**
     * Parse {@code json} as {@code IcebergTableHealth}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static IcebergTableHealth fromJson(String json) {
        return Utils.parse(json, IcebergTableHealth.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }
}
