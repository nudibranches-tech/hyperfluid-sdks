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
import java.util.UUID;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class IcebergOptimizeConfig {
    @JsonProperty("analyze_statistics_enabled")
    private Boolean analyzeStatisticsEnabled;

    @JsonProperty("compact_files_enabled")
    private Boolean compactFilesEnabled;

    @JsonProperty("compact_files_size_threshold")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> compactFilesSizeThreshold = JsonField.missing();

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("data_container_id")
    private UUID dataContainerId;

    @JsonProperty("exclude_patterns")
    private List<String> excludePatterns;

    @JsonProperty("expire_snapshots_enabled")
    private Boolean expireSnapshotsEnabled;

    @JsonProperty("expire_snapshots_retention")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> expireSnapshotsRetention = JsonField.missing();

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("include_patterns")
    private List<String> includePatterns;

    @JsonProperty("last_run_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> lastRunAt = JsonField.missing();

    @JsonProperty("last_run_status")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> lastRunStatus = JsonField.missing();

    @JsonProperty("max_duration_minutes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> maxDurationMinutes = JsonField.missing();

    @JsonProperty("max_parallel_tables")
    private Integer maxParallelTables;

    @JsonProperty("remove_orphan_files_enabled")
    private Boolean removeOrphanFilesEnabled;

    @JsonProperty("remove_orphan_files_retention")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> removeOrphanFilesRetention = JsonField.missing();

    @JsonProperty("schedule")
    private String schedule;

    @JsonProperty("skip_unchanged")
    private Boolean skipUnchanged;

    @JsonProperty("suspend")
    private Boolean suspend;

    @JsonProperty("tables_optimized")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> tablesOptimized = JsonField.missing();

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private IcebergOptimizeConfig() {}

    private IcebergOptimizeConfig(Builder builder) {
        this.analyzeStatisticsEnabled = builder.analyzeStatisticsEnabled;
        this.compactFilesEnabled = builder.compactFilesEnabled;
        this.compactFilesSizeThreshold = builder.compactFilesSizeThreshold;
        this.createdAt = builder.createdAt;
        this.dataContainerId = builder.dataContainerId;
        this.excludePatterns = Utils.copyList(builder.excludePatterns);
        this.expireSnapshotsEnabled = builder.expireSnapshotsEnabled;
        this.expireSnapshotsRetention = builder.expireSnapshotsRetention;
        this.id = builder.id;
        this.includePatterns = Utils.copyList(builder.includePatterns);
        this.lastRunAt = builder.lastRunAt;
        this.lastRunStatus = builder.lastRunStatus;
        this.maxDurationMinutes = builder.maxDurationMinutes;
        this.maxParallelTables = builder.maxParallelTables;
        this.removeOrphanFilesEnabled = builder.removeOrphanFilesEnabled;
        this.removeOrphanFilesRetention = builder.removeOrphanFilesRetention;
        this.schedule = builder.schedule;
        this.skipUnchanged = builder.skipUnchanged;
        this.suspend = builder.suspend;
        this.tablesOptimized = builder.tablesOptimized;
        this.updatedAt = builder.updatedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code IcebergOptimizeConfig}.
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
        builder.analyzeStatisticsEnabled = analyzeStatisticsEnabled;
        builder.compactFilesEnabled = compactFilesEnabled;
        builder.compactFilesSizeThreshold = compactFilesSizeThreshold;
        builder.createdAt = createdAt;
        builder.dataContainerId = dataContainerId;
        builder.excludePatterns = Utils.mutableList(excludePatterns);
        builder.expireSnapshotsEnabled = expireSnapshotsEnabled;
        builder.expireSnapshotsRetention = expireSnapshotsRetention;
        builder.id = id;
        builder.includePatterns = Utils.mutableList(includePatterns);
        builder.lastRunAt = lastRunAt;
        builder.lastRunStatus = lastRunStatus;
        builder.maxDurationMinutes = maxDurationMinutes;
        builder.maxParallelTables = maxParallelTables;
        builder.removeOrphanFilesEnabled = removeOrphanFilesEnabled;
        builder.removeOrphanFilesRetention = removeOrphanFilesRetention;
        builder.schedule = schedule;
        builder.skipUnchanged = skipUnchanged;
        builder.suspend = suspend;
        builder.tablesOptimized = tablesOptimized;
        builder.updatedAt = updatedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code analyze_statistics_enabled} property.
     *
     * @return the value, never null
     */
    public Boolean analyzeStatisticsEnabled() {
        return Utils.required(analyzeStatisticsEnabled, "analyze_statistics_enabled");
    }

    /**
     * The {@code compact_files_enabled} property.
     *
     * @return the value, never null
     */
    public Boolean compactFilesEnabled() {
        return Utils.required(compactFilesEnabled, "compact_files_enabled");
    }

    /**
     * The {@code compact_files_size_threshold} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> compactFilesSizeThreshold() {
        return compactFilesSizeThreshold.asOptional();
    }

    /**
     * The {@code created_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
    }

    /**
     * The {@code data_container_id} property.
     *
     * @return the value, never null
     */
    public UUID dataContainerId() {
        return Utils.required(dataContainerId, "data_container_id");
    }

    /**
     * Glob patterns excluded after <code>include_patterns</code> has been applied.
     *
     * @return the value, never null
     */
    public List<String> excludePatterns() {
        return Utils.required(excludePatterns, "exclude_patterns");
    }

    /**
     * The {@code expire_snapshots_enabled} property.
     *
     * @return the value, never null
     */
    public Boolean expireSnapshotsEnabled() {
        return Utils.required(expireSnapshotsEnabled, "expire_snapshots_enabled");
    }

    /**
     * The {@code expire_snapshots_retention} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> expireSnapshotsRetention() {
        return expireSnapshotsRetention.asOptional();
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public UUID id() {
        return Utils.required(id, "id");
    }

    /**
     * Glob patterns matched against <code>schema.table</code>. Empty means every table.
     *
     * @return the value, never null
     */
    public List<String> includePatterns() {
        return Utils.required(includePatterns, "include_patterns");
    }

    /**
     * The {@code last_run_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> lastRunAt() {
        return lastRunAt.asOptional();
    }

    /**
     * The {@code last_run_status} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> lastRunStatus() {
        return lastRunStatus.asOptional();
    }

    /**
     * Wall-clock budget for a run. <code>None</code> means unbounded, which is also what every
     * pre-existing config has.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> maxDurationMinutes() {
        return maxDurationMinutes.asOptional();
    }

    /**
     * How many tables the runner may optimize concurrently.
     *
     * @return the value, never null
     */
    public Integer maxParallelTables() {
        return Utils.required(maxParallelTables, "max_parallel_tables");
    }

    /**
     * The {@code remove_orphan_files_enabled} property.
     *
     * @return the value, never null
     */
    public Boolean removeOrphanFilesEnabled() {
        return Utils.required(removeOrphanFilesEnabled, "remove_orphan_files_enabled");
    }

    /**
     * The {@code remove_orphan_files_retention} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> removeOrphanFilesRetention() {
        return removeOrphanFilesRetention.asOptional();
    }

    /**
     * The {@code schedule} property.
     *
     * @return the value, never null
     */
    public String schedule() {
        return Utils.required(schedule, "schedule");
    }

    /**
     * Skip a table whose current snapshot is the one a previous run already left it optimized at.
     *
     * @return the value, never null
     */
    public Boolean skipUnchanged() {
        return Utils.required(skipUnchanged, "skip_unchanged");
    }

    /**
     * The {@code suspend} property.
     *
     * @return the value, never null
     */
    public Boolean suspend() {
        return Utils.required(suspend, "suspend");
    }

    /**
     * The {@code tables_optimized} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> tablesOptimized() {
        return tablesOptimized.asOptional();
    }

    /**
     * The {@code updated_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime updatedAt() {
        return Utils.required(updatedAt, "updated_at");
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
        IcebergOptimizeConfig that = (IcebergOptimizeConfig) o;
        return Objects.equals(analyzeStatisticsEnabled, that.analyzeStatisticsEnabled)
                && Objects.equals(compactFilesEnabled, that.compactFilesEnabled)
                && Objects.equals(compactFilesSizeThreshold, that.compactFilesSizeThreshold)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(dataContainerId, that.dataContainerId)
                && Objects.equals(excludePatterns, that.excludePatterns)
                && Objects.equals(expireSnapshotsEnabled, that.expireSnapshotsEnabled)
                && Objects.equals(expireSnapshotsRetention, that.expireSnapshotsRetention)
                && Objects.equals(id, that.id)
                && Objects.equals(includePatterns, that.includePatterns)
                && Objects.equals(lastRunAt, that.lastRunAt)
                && Objects.equals(lastRunStatus, that.lastRunStatus)
                && Objects.equals(maxDurationMinutes, that.maxDurationMinutes)
                && Objects.equals(maxParallelTables, that.maxParallelTables)
                && Objects.equals(removeOrphanFilesEnabled, that.removeOrphanFilesEnabled)
                && Objects.equals(removeOrphanFilesRetention, that.removeOrphanFilesRetention)
                && Objects.equals(schedule, that.schedule)
                && Objects.equals(skipUnchanged, that.skipUnchanged)
                && Objects.equals(suspend, that.suspend)
                && Objects.equals(tablesOptimized, that.tablesOptimized)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                analyzeStatisticsEnabled,
                compactFilesEnabled,
                compactFilesSizeThreshold,
                createdAt,
                dataContainerId,
                excludePatterns,
                expireSnapshotsEnabled,
                expireSnapshotsRetention,
                id,
                includePatterns,
                lastRunAt,
                lastRunStatus,
                maxDurationMinutes,
                maxParallelTables,
                removeOrphanFilesEnabled,
                removeOrphanFilesRetention,
                schedule,
                skipUnchanged,
                suspend,
                tablesOptimized,
                updatedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "IcebergOptimizeConfig{"
                + "analyzeStatisticsEnabled="
                + analyzeStatisticsEnabled
                + ", compactFilesEnabled="
                + compactFilesEnabled
                + ", compactFilesSizeThreshold="
                + compactFilesSizeThreshold
                + ", createdAt="
                + createdAt
                + ", dataContainerId="
                + dataContainerId
                + ", excludePatterns="
                + excludePatterns
                + ", expireSnapshotsEnabled="
                + expireSnapshotsEnabled
                + ", expireSnapshotsRetention="
                + expireSnapshotsRetention
                + ", id="
                + id
                + ", includePatterns="
                + includePatterns
                + ", lastRunAt="
                + lastRunAt
                + ", lastRunStatus="
                + lastRunStatus
                + ", maxDurationMinutes="
                + maxDurationMinutes
                + ", maxParallelTables="
                + maxParallelTables
                + ", removeOrphanFilesEnabled="
                + removeOrphanFilesEnabled
                + ", removeOrphanFilesRetention="
                + removeOrphanFilesRetention
                + ", schedule="
                + schedule
                + ", skipUnchanged="
                + skipUnchanged
                + ", suspend="
                + suspend
                + ", tablesOptimized="
                + tablesOptimized
                + ", updatedAt="
                + updatedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link IcebergOptimizeConfig}. */
    public static final class Builder {
        private Boolean analyzeStatisticsEnabled;
        private Boolean compactFilesEnabled;
        private JsonField<String> compactFilesSizeThreshold = JsonField.missing();
        private OffsetDateTime createdAt;
        private UUID dataContainerId;
        private List<String> excludePatterns;
        private Boolean expireSnapshotsEnabled;
        private JsonField<String> expireSnapshotsRetention = JsonField.missing();
        private UUID id;
        private List<String> includePatterns;
        private JsonField<OffsetDateTime> lastRunAt = JsonField.missing();
        private JsonField<String> lastRunStatus = JsonField.missing();
        private JsonField<Integer> maxDurationMinutes = JsonField.missing();
        private Integer maxParallelTables;
        private Boolean removeOrphanFilesEnabled;
        private JsonField<String> removeOrphanFilesRetention = JsonField.missing();
        private String schedule;
        private Boolean skipUnchanged;
        private Boolean suspend;
        private JsonField<Integer> tablesOptimized = JsonField.missing();
        private OffsetDateTime updatedAt;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code analyze_statistics_enabled} property.
         *
         * @param analyzeStatisticsEnabled the value
         * @return this builder
         */
        public Builder analyzeStatisticsEnabled(Boolean analyzeStatisticsEnabled) {
            this.analyzeStatisticsEnabled = analyzeStatisticsEnabled;
            return this;
        }

        /**
         * The {@code compact_files_enabled} property.
         *
         * @param compactFilesEnabled the value
         * @return this builder
         */
        public Builder compactFilesEnabled(Boolean compactFilesEnabled) {
            this.compactFilesEnabled = compactFilesEnabled;
            return this;
        }

        /**
         * The {@code compact_files_size_threshold} property.
         *
         * @param compactFilesSizeThreshold the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder compactFilesSizeThreshold(String compactFilesSizeThreshold) {
            this.compactFilesSizeThreshold = JsonField.ofNullable(compactFilesSizeThreshold);
            return this;
        }

        /**
         * The {@code created_at} property.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * The {@code data_container_id} property.
         *
         * @param dataContainerId the value
         * @return this builder
         */
        public Builder dataContainerId(UUID dataContainerId) {
            this.dataContainerId = dataContainerId;
            return this;
        }

        /**
         * Glob patterns excluded after <code>include_patterns</code> has been applied.
         *
         * @param excludePatterns the value
         * @return this builder
         */
        public Builder excludePatterns(List<String> excludePatterns) {
            this.excludePatterns = Utils.mutableList(excludePatterns);
            return this;
        }

        /**
         * Adds an item to {@code exclude_patterns}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addExcludePatternsItem(String item) {
            if (this.excludePatterns == null) {
                this.excludePatterns = new ArrayList<>();
            }
            this.excludePatterns.add(item);
            return this;
        }

        /**
         * The {@code expire_snapshots_enabled} property.
         *
         * @param expireSnapshotsEnabled the value
         * @return this builder
         */
        public Builder expireSnapshotsEnabled(Boolean expireSnapshotsEnabled) {
            this.expireSnapshotsEnabled = expireSnapshotsEnabled;
            return this;
        }

        /**
         * The {@code expire_snapshots_retention} property.
         *
         * @param expireSnapshotsRetention the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder expireSnapshotsRetention(String expireSnapshotsRetention) {
            this.expireSnapshotsRetention = JsonField.ofNullable(expireSnapshotsRetention);
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        /**
         * Glob patterns matched against <code>schema.table</code>. Empty means every table.
         *
         * @param includePatterns the value
         * @return this builder
         */
        public Builder includePatterns(List<String> includePatterns) {
            this.includePatterns = Utils.mutableList(includePatterns);
            return this;
        }

        /**
         * Adds an item to {@code include_patterns}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addIncludePatternsItem(String item) {
            if (this.includePatterns == null) {
                this.includePatterns = new ArrayList<>();
            }
            this.includePatterns.add(item);
            return this;
        }

        /**
         * The {@code last_run_at} property.
         *
         * @param lastRunAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastRunAt(OffsetDateTime lastRunAt) {
            this.lastRunAt = JsonField.ofNullable(lastRunAt);
            return this;
        }

        /**
         * The {@code last_run_status} property.
         *
         * @param lastRunStatus the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastRunStatus(String lastRunStatus) {
            this.lastRunStatus = JsonField.ofNullable(lastRunStatus);
            return this;
        }

        /**
         * Wall-clock budget for a run. <code>None</code> means unbounded, which is also what every
         * pre-existing config has.
         *
         * @param maxDurationMinutes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder maxDurationMinutes(Integer maxDurationMinutes) {
            this.maxDurationMinutes = JsonField.ofNullable(maxDurationMinutes);
            return this;
        }

        /**
         * How many tables the runner may optimize concurrently.
         *
         * @param maxParallelTables the value
         * @return this builder
         */
        public Builder maxParallelTables(Integer maxParallelTables) {
            this.maxParallelTables = maxParallelTables;
            return this;
        }

        /**
         * The {@code remove_orphan_files_enabled} property.
         *
         * @param removeOrphanFilesEnabled the value
         * @return this builder
         */
        public Builder removeOrphanFilesEnabled(Boolean removeOrphanFilesEnabled) {
            this.removeOrphanFilesEnabled = removeOrphanFilesEnabled;
            return this;
        }

        /**
         * The {@code remove_orphan_files_retention} property.
         *
         * @param removeOrphanFilesRetention the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder removeOrphanFilesRetention(String removeOrphanFilesRetention) {
            this.removeOrphanFilesRetention = JsonField.ofNullable(removeOrphanFilesRetention);
            return this;
        }

        /**
         * The {@code schedule} property.
         *
         * @param schedule the value
         * @return this builder
         */
        public Builder schedule(String schedule) {
            this.schedule = schedule;
            return this;
        }

        /**
         * Skip a table whose current snapshot is the one a previous run already left it optimized
         * at.
         *
         * @param skipUnchanged the value
         * @return this builder
         */
        public Builder skipUnchanged(Boolean skipUnchanged) {
            this.skipUnchanged = skipUnchanged;
            return this;
        }

        /**
         * The {@code suspend} property.
         *
         * @param suspend the value
         * @return this builder
         */
        public Builder suspend(Boolean suspend) {
            this.suspend = suspend;
            return this;
        }

        /**
         * The {@code tables_optimized} property.
         *
         * @param tablesOptimized the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder tablesOptimized(Integer tablesOptimized) {
            this.tablesOptimized = JsonField.ofNullable(tablesOptimized);
            return this;
        }

        /**
         * The {@code updated_at} property.
         *
         * @param updatedAt the value
         * @return this builder
         */
        public Builder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = updatedAt;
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
         * The {@code IcebergOptimizeConfig}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public IcebergOptimizeConfig build() {
            Utils.checkRequired(analyzeStatisticsEnabled, "analyze_statistics_enabled");
            Utils.checkRequired(compactFilesEnabled, "compact_files_enabled");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(dataContainerId, "data_container_id");
            Utils.checkRequired(excludePatterns, "exclude_patterns");
            Utils.checkRequired(expireSnapshotsEnabled, "expire_snapshots_enabled");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(includePatterns, "include_patterns");
            Utils.checkRequired(maxParallelTables, "max_parallel_tables");
            Utils.checkRequired(removeOrphanFilesEnabled, "remove_orphan_files_enabled");
            Utils.checkRequired(schedule, "schedule");
            Utils.checkRequired(skipUnchanged, "skip_unchanged");
            Utils.checkRequired(suspend, "suspend");
            Utils.checkRequired(updatedAt, "updated_at");
            return new IcebergOptimizeConfig(this);
        }
    }

    /**
     * Parse {@code json} as {@code IcebergOptimizeConfig}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static IcebergOptimizeConfig fromJson(String json) {
        return Utils.parse(json, IcebergOptimizeConfig.class);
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
