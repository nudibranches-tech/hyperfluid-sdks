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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpsertOptimizeConfigRequest {
    @JsonProperty("analyze_statistics_enabled")
    private Boolean analyzeStatisticsEnabled;

    @JsonProperty("compact_files_enabled")
    private Boolean compactFilesEnabled;

    @JsonProperty("compact_files_size_threshold")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> compactFilesSizeThreshold = JsonField.missing();

    @JsonProperty("exclude_patterns")
    private List<String> excludePatterns;

    @JsonProperty("expire_snapshots_enabled")
    private Boolean expireSnapshotsEnabled;

    @JsonProperty("expire_snapshots_retention")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> expireSnapshotsRetention = JsonField.missing();

    @JsonProperty("include_patterns")
    private List<String> includePatterns;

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

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpsertOptimizeConfigRequest() {}

    private UpsertOptimizeConfigRequest(Builder builder) {
        this.analyzeStatisticsEnabled = builder.analyzeStatisticsEnabled;
        this.compactFilesEnabled = builder.compactFilesEnabled;
        this.compactFilesSizeThreshold = builder.compactFilesSizeThreshold;
        this.excludePatterns = Utils.copyList(builder.excludePatterns);
        this.expireSnapshotsEnabled = builder.expireSnapshotsEnabled;
        this.expireSnapshotsRetention = builder.expireSnapshotsRetention;
        this.includePatterns = Utils.copyList(builder.includePatterns);
        this.maxDurationMinutes = builder.maxDurationMinutes;
        this.maxParallelTables = builder.maxParallelTables;
        this.removeOrphanFilesEnabled = builder.removeOrphanFilesEnabled;
        this.removeOrphanFilesRetention = builder.removeOrphanFilesRetention;
        this.schedule = builder.schedule;
        this.skipUnchanged = builder.skipUnchanged;
        this.suspend = builder.suspend;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpsertOptimizeConfigRequest}.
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
        builder.excludePatterns = Utils.mutableList(excludePatterns);
        builder.expireSnapshotsEnabled = expireSnapshotsEnabled;
        builder.expireSnapshotsRetention = expireSnapshotsRetention;
        builder.includePatterns = Utils.mutableList(includePatterns);
        builder.maxDurationMinutes = maxDurationMinutes;
        builder.maxParallelTables = maxParallelTables;
        builder.removeOrphanFilesEnabled = removeOrphanFilesEnabled;
        builder.removeOrphanFilesRetention = removeOrphanFilesRetention;
        builder.schedule = schedule;
        builder.skipUnchanged = skipUnchanged;
        builder.suspend = suspend;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Collect table statistics with <code>ANALYZE</code> on every run. Off by default.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> analyzeStatisticsEnabled() {
        return Optional.ofNullable(analyzeStatisticsEnabled);
    }

    /**
     * The {@code compact_files_enabled} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> compactFilesEnabled() {
        return Optional.ofNullable(compactFilesEnabled);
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
     * The {@code exclude_patterns} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> excludePatterns() {
        return Optional.ofNullable(excludePatterns);
    }

    /**
     * The {@code expire_snapshots_enabled} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> expireSnapshotsEnabled() {
        return Optional.ofNullable(expireSnapshotsEnabled);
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
     * The {@code include_patterns} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> includePatterns() {
        return Optional.ofNullable(includePatterns);
    }

    /**
     * The {@code max_duration_minutes} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> maxDurationMinutes() {
        return maxDurationMinutes.asOptional();
    }

    /**
     * The {@code max_parallel_tables} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> maxParallelTables() {
        return Optional.ofNullable(maxParallelTables);
    }

    /**
     * The {@code remove_orphan_files_enabled} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> removeOrphanFilesEnabled() {
        return Optional.ofNullable(removeOrphanFilesEnabled);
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
     * @return the value, empty when unset
     */
    public Optional<String> schedule() {
        return Optional.ofNullable(schedule);
    }

    /**
     * The {@code skip_unchanged} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> skipUnchanged() {
        return Optional.ofNullable(skipUnchanged);
    }

    /**
     * The {@code suspend} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> suspend() {
        return Optional.ofNullable(suspend);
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
        UpsertOptimizeConfigRequest that = (UpsertOptimizeConfigRequest) o;
        return Objects.equals(analyzeStatisticsEnabled, that.analyzeStatisticsEnabled)
                && Objects.equals(compactFilesEnabled, that.compactFilesEnabled)
                && Objects.equals(compactFilesSizeThreshold, that.compactFilesSizeThreshold)
                && Objects.equals(excludePatterns, that.excludePatterns)
                && Objects.equals(expireSnapshotsEnabled, that.expireSnapshotsEnabled)
                && Objects.equals(expireSnapshotsRetention, that.expireSnapshotsRetention)
                && Objects.equals(includePatterns, that.includePatterns)
                && Objects.equals(maxDurationMinutes, that.maxDurationMinutes)
                && Objects.equals(maxParallelTables, that.maxParallelTables)
                && Objects.equals(removeOrphanFilesEnabled, that.removeOrphanFilesEnabled)
                && Objects.equals(removeOrphanFilesRetention, that.removeOrphanFilesRetention)
                && Objects.equals(schedule, that.schedule)
                && Objects.equals(skipUnchanged, that.skipUnchanged)
                && Objects.equals(suspend, that.suspend)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                analyzeStatisticsEnabled,
                compactFilesEnabled,
                compactFilesSizeThreshold,
                excludePatterns,
                expireSnapshotsEnabled,
                expireSnapshotsRetention,
                includePatterns,
                maxDurationMinutes,
                maxParallelTables,
                removeOrphanFilesEnabled,
                removeOrphanFilesRetention,
                schedule,
                skipUnchanged,
                suspend,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "UpsertOptimizeConfigRequest{"
                + "analyzeStatisticsEnabled="
                + analyzeStatisticsEnabled
                + ", compactFilesEnabled="
                + compactFilesEnabled
                + ", compactFilesSizeThreshold="
                + compactFilesSizeThreshold
                + ", excludePatterns="
                + excludePatterns
                + ", expireSnapshotsEnabled="
                + expireSnapshotsEnabled
                + ", expireSnapshotsRetention="
                + expireSnapshotsRetention
                + ", includePatterns="
                + includePatterns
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
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpsertOptimizeConfigRequest}. */
    public static final class Builder {
        private Boolean analyzeStatisticsEnabled;
        private Boolean compactFilesEnabled;
        private JsonField<String> compactFilesSizeThreshold = JsonField.missing();
        private List<String> excludePatterns;
        private Boolean expireSnapshotsEnabled;
        private JsonField<String> expireSnapshotsRetention = JsonField.missing();
        private List<String> includePatterns;
        private JsonField<Integer> maxDurationMinutes = JsonField.missing();
        private Integer maxParallelTables;
        private Boolean removeOrphanFilesEnabled;
        private JsonField<String> removeOrphanFilesRetention = JsonField.missing();
        private String schedule;
        private Boolean skipUnchanged;
        private Boolean suspend;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Collect table statistics with <code>ANALYZE</code> on every run. Off by default.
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
         * The {@code exclude_patterns} property.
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
         * The {@code include_patterns} property.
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
         * The {@code max_duration_minutes} property.
         *
         * @param maxDurationMinutes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder maxDurationMinutes(Integer maxDurationMinutes) {
            this.maxDurationMinutes = JsonField.ofNullable(maxDurationMinutes);
            return this;
        }

        /**
         * The {@code max_parallel_tables} property.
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
         * The {@code skip_unchanged} property.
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
         * The {@code UpsertOptimizeConfigRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpsertOptimizeConfigRequest build() {
            return new UpsertOptimizeConfigRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpsertOptimizeConfigRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UpsertOptimizeConfigRequest fromJson(String json) {
        return Utils.parse(json, UpsertOptimizeConfigRequest.class);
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
