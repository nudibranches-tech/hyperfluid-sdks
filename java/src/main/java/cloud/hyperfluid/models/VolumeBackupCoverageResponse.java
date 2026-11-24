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
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * Backup state of one volume.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class VolumeBackupCoverageResponse {
    @JsonProperty("backup_target")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> backupTarget = JsonField.missing();

    @JsonProperty("claim_name")
    private String claimName;

    @JsonProperty("consecutive_failures")
    private Integer consecutiveFailures;

    @JsonProperty("coverage")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<VolumeBackupCoverageState> coverage = JsonField.missing();

    @JsonProperty("in_flight")
    private Boolean inFlight;

    @JsonProperty("last_success_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> lastSuccessAt = JsonField.missing();

    @JsonProperty("location_kind")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<VolumeBackupLocationKind> locationKind = JsonField.missing();

    @JsonProperty("next_run_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> nextRunAt = JsonField.missing();

    @JsonProperty("point_count")
    private Integer pointCount;

    @JsonProperty("source_kind")
    private VolumeBackupSourceKind sourceKind;

    @JsonProperty("source_name")
    private String sourceName;

    @JsonProperty("uncovered_reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<VolumeBackupUncoveredReason> uncoveredReason = JsonField.missing();

    @JsonProperty("workspace")
    private Boolean workspace;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private VolumeBackupCoverageResponse() {}

    private VolumeBackupCoverageResponse(Builder builder) {
        this.backupTarget = builder.backupTarget;
        this.claimName = builder.claimName;
        this.consecutiveFailures = builder.consecutiveFailures;
        this.coverage = builder.coverage;
        this.inFlight = builder.inFlight;
        this.lastSuccessAt = builder.lastSuccessAt;
        this.locationKind = builder.locationKind;
        this.nextRunAt = builder.nextRunAt;
        this.pointCount = builder.pointCount;
        this.sourceKind = builder.sourceKind;
        this.sourceName = builder.sourceName;
        this.uncoveredReason = builder.uncoveredReason;
        this.workspace = builder.workspace;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code VolumeBackupCoverageResponse}.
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
        builder.backupTarget = backupTarget;
        builder.claimName = claimName;
        builder.consecutiveFailures = consecutiveFailures;
        builder.coverage = coverage;
        builder.inFlight = inFlight;
        builder.lastSuccessAt = lastSuccessAt;
        builder.locationKind = locationKind;
        builder.nextRunAt = nextRunAt;
        builder.pointCount = pointCount;
        builder.sourceKind = sourceKind;
        builder.sourceName = sourceName;
        builder.uncoveredReason = uncoveredReason;
        builder.workspace = workspace;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The backup target's name while the points go to the one the app or workstation picked.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> backupTarget() {
        return backupTarget.asOptional();
    }

    /**
     * The {@code claim_name} property.
     *
     * @return the value, never null
     */
    public String claimName() {
        return Utils.required(claimName, "claim_name");
    }

    /**
     * Scheduled runs that failed in a row.
     *
     * @return the value, never null
     */
    public Integer consecutiveFailures() {
        return Utils.required(consecutiveFailures, "consecutive_failures");
    }

    /**
     * The {@code coverage} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<VolumeBackupCoverageState> coverage() {
        return coverage.asOptional();
    }

    /**
     * A point of this volume is being taken.
     *
     * @return the value, never null
     */
    public Boolean inFlight() {
        return Utils.required(inFlight, "in_flight");
    }

    /**
     * The {@code last_success_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> lastSuccessAt() {
        return lastSuccessAt.asOptional();
    }

    /**
     * The {@code location_kind} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<VolumeBackupLocationKind> locationKind() {
        return locationKind.asOptional();
    }

    /**
     * The {@code next_run_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> nextRunAt() {
        return nextRunAt.asOptional();
    }

    /**
     * Completed points of this volume name, deleted ones of earlier volumes included.
     *
     * @return the value, never null
     */
    public Integer pointCount() {
        return Utils.required(pointCount, "point_count");
    }

    /**
     * The {@code source_kind} property.
     *
     * @return the value, never null
     */
    public VolumeBackupSourceKind sourceKind() {
        return Utils.required(sourceKind, "source_kind");
    }

    /**
     * The {@code source_name} property.
     *
     * @return the value, never null
     */
    public String sourceName() {
        return Utils.required(sourceName, "source_name");
    }

    /**
     * The {@code uncovered_reason} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<VolumeBackupUncoveredReason> uncoveredReason() {
        return uncoveredReason.asOptional();
    }

    /**
     * A workstation's volume: only its owner sees it.
     *
     * @return the value, never null
     */
    public Boolean workspace() {
        return Utils.required(workspace, "workspace");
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
        VolumeBackupCoverageResponse that = (VolumeBackupCoverageResponse) o;
        return Objects.equals(backupTarget, that.backupTarget)
                && Objects.equals(claimName, that.claimName)
                && Objects.equals(consecutiveFailures, that.consecutiveFailures)
                && Objects.equals(coverage, that.coverage)
                && Objects.equals(inFlight, that.inFlight)
                && Objects.equals(lastSuccessAt, that.lastSuccessAt)
                && Objects.equals(locationKind, that.locationKind)
                && Objects.equals(nextRunAt, that.nextRunAt)
                && Objects.equals(pointCount, that.pointCount)
                && Objects.equals(sourceKind, that.sourceKind)
                && Objects.equals(sourceName, that.sourceName)
                && Objects.equals(uncoveredReason, that.uncoveredReason)
                && Objects.equals(workspace, that.workspace)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                backupTarget,
                claimName,
                consecutiveFailures,
                coverage,
                inFlight,
                lastSuccessAt,
                locationKind,
                nextRunAt,
                pointCount,
                sourceKind,
                sourceName,
                uncoveredReason,
                workspace,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "VolumeBackupCoverageResponse{"
                + "backupTarget="
                + backupTarget
                + ", claimName="
                + claimName
                + ", consecutiveFailures="
                + consecutiveFailures
                + ", coverage="
                + coverage
                + ", inFlight="
                + inFlight
                + ", lastSuccessAt="
                + lastSuccessAt
                + ", locationKind="
                + locationKind
                + ", nextRunAt="
                + nextRunAt
                + ", pointCount="
                + pointCount
                + ", sourceKind="
                + sourceKind
                + ", sourceName="
                + sourceName
                + ", uncoveredReason="
                + uncoveredReason
                + ", workspace="
                + workspace
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link VolumeBackupCoverageResponse}. */
    public static final class Builder {
        private JsonField<String> backupTarget = JsonField.missing();
        private String claimName;
        private Integer consecutiveFailures;
        private JsonField<VolumeBackupCoverageState> coverage = JsonField.missing();
        private Boolean inFlight;
        private JsonField<OffsetDateTime> lastSuccessAt = JsonField.missing();
        private JsonField<VolumeBackupLocationKind> locationKind = JsonField.missing();
        private JsonField<OffsetDateTime> nextRunAt = JsonField.missing();
        private Integer pointCount;
        private VolumeBackupSourceKind sourceKind;
        private String sourceName;
        private JsonField<VolumeBackupUncoveredReason> uncoveredReason = JsonField.missing();
        private Boolean workspace;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The backup target's name while the points go to the one the app or workstation picked.
         *
         * @param backupTarget the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder backupTarget(String backupTarget) {
            this.backupTarget = JsonField.ofNullable(backupTarget);
            return this;
        }

        /**
         * The {@code claim_name} property.
         *
         * @param claimName the value
         * @return this builder
         */
        public Builder claimName(String claimName) {
            this.claimName = claimName;
            return this;
        }

        /**
         * Scheduled runs that failed in a row.
         *
         * @param consecutiveFailures the value
         * @return this builder
         */
        public Builder consecutiveFailures(Integer consecutiveFailures) {
            this.consecutiveFailures = consecutiveFailures;
            return this;
        }

        /**
         * The {@code coverage} property.
         *
         * @param coverage the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder coverage(VolumeBackupCoverageState coverage) {
            this.coverage = JsonField.ofNullable(coverage);
            return this;
        }

        /**
         * A point of this volume is being taken.
         *
         * @param inFlight the value
         * @return this builder
         */
        public Builder inFlight(Boolean inFlight) {
            this.inFlight = inFlight;
            return this;
        }

        /**
         * The {@code last_success_at} property.
         *
         * @param lastSuccessAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastSuccessAt(OffsetDateTime lastSuccessAt) {
            this.lastSuccessAt = JsonField.ofNullable(lastSuccessAt);
            return this;
        }

        /**
         * The {@code location_kind} property.
         *
         * @param locationKind the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder locationKind(VolumeBackupLocationKind locationKind) {
            this.locationKind = JsonField.ofNullable(locationKind);
            return this;
        }

        /**
         * The {@code next_run_at} property.
         *
         * @param nextRunAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder nextRunAt(OffsetDateTime nextRunAt) {
            this.nextRunAt = JsonField.ofNullable(nextRunAt);
            return this;
        }

        /**
         * Completed points of this volume name, deleted ones of earlier volumes included.
         *
         * @param pointCount the value
         * @return this builder
         */
        public Builder pointCount(Integer pointCount) {
            this.pointCount = pointCount;
            return this;
        }

        /**
         * The {@code source_kind} property.
         *
         * @param sourceKind the value
         * @return this builder
         */
        public Builder sourceKind(VolumeBackupSourceKind sourceKind) {
            this.sourceKind = sourceKind;
            return this;
        }

        /**
         * The {@code source_name} property.
         *
         * @param sourceName the value
         * @return this builder
         */
        public Builder sourceName(String sourceName) {
            this.sourceName = sourceName;
            return this;
        }

        /**
         * The {@code uncovered_reason} property.
         *
         * @param uncoveredReason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder uncoveredReason(VolumeBackupUncoveredReason uncoveredReason) {
            this.uncoveredReason = JsonField.ofNullable(uncoveredReason);
            return this;
        }

        /**
         * A workstation's volume: only its owner sees it.
         *
         * @param workspace the value
         * @return this builder
         */
        public Builder workspace(Boolean workspace) {
            this.workspace = workspace;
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
         * The {@code VolumeBackupCoverageResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public VolumeBackupCoverageResponse build() {
            Utils.checkRequired(claimName, "claim_name");
            Utils.checkRequired(consecutiveFailures, "consecutive_failures");
            Utils.checkRequired(inFlight, "in_flight");
            Utils.checkRequired(pointCount, "point_count");
            Utils.checkRequired(sourceKind, "source_kind");
            Utils.checkRequired(sourceName, "source_name");
            Utils.checkRequired(workspace, "workspace");
            return new VolumeBackupCoverageResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code VolumeBackupCoverageResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static VolumeBackupCoverageResponse fromJson(String json) {
        return Utils.parse(json, VolumeBackupCoverageResponse.class);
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
