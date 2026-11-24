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
 * One restore point.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class VolumeBackupResponse {
    @JsonProperty("claim_name")
    private String claimName;

    @JsonProperty("completed_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> completedAt = JsonField.missing();

    @JsonProperty("created_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> createdAt = JsonField.missing();

    @JsonProperty("error")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> error = JsonField.missing();

    @JsonProperty("in_flight")
    private Boolean inFlight;

    @JsonProperty("location_kind")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<VolumeBackupLocationKind> locationKind = JsonField.missing();

    @JsonProperty("locked_until")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> lockedUntil = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("origin")
    private VolumeBackupPointOrigin origin;

    @JsonProperty("phase")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<VolumeBackupPointPhase> phase = JsonField.missing();

    @JsonProperty("restore_size_bytes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> restoreSizeBytes = JsonField.missing();

    @JsonProperty("size_bytes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> sizeBytes = JsonField.missing();

    @JsonProperty("snapshot_time")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> snapshotTime = JsonField.missing();

    @JsonProperty("source_kind")
    private VolumeBackupSourceKind sourceKind;

    @JsonProperty("source_name")
    private String sourceName;

    @JsonProperty("workspace")
    private Boolean workspace;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private VolumeBackupResponse() {}

    private VolumeBackupResponse(Builder builder) {
        this.claimName = builder.claimName;
        this.completedAt = builder.completedAt;
        this.createdAt = builder.createdAt;
        this.error = builder.error;
        this.inFlight = builder.inFlight;
        this.locationKind = builder.locationKind;
        this.lockedUntil = builder.lockedUntil;
        this.name = builder.name;
        this.origin = builder.origin;
        this.phase = builder.phase;
        this.restoreSizeBytes = builder.restoreSizeBytes;
        this.sizeBytes = builder.sizeBytes;
        this.snapshotTime = builder.snapshotTime;
        this.sourceKind = builder.sourceKind;
        this.sourceName = builder.sourceName;
        this.workspace = builder.workspace;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code VolumeBackupResponse}.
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
        builder.claimName = claimName;
        builder.completedAt = completedAt;
        builder.createdAt = createdAt;
        builder.error = error;
        builder.inFlight = inFlight;
        builder.locationKind = locationKind;
        builder.lockedUntil = lockedUntil;
        builder.name = name;
        builder.origin = origin;
        builder.phase = phase;
        builder.restoreSizeBytes = restoreSizeBytes;
        builder.sizeBytes = sizeBytes;
        builder.snapshotTime = snapshotTime;
        builder.sourceKind = sourceKind;
        builder.sourceName = sourceName;
        builder.workspace = workspace;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The volume (<code>PersistentVolumeClaim</code>) it was taken from. Points of a volume deleted
     * and re-created under the same name share it.
     *
     * @return the value, never null
     */
    public String claimName() {
        return Utils.required(claimName, "claim_name");
    }

    /**
     * The {@code completed_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> completedAt() {
        return completedAt.asOptional();
    }

    /**
     * The {@code created_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> createdAt() {
        return createdAt.asOptional();
    }

    /**
     * Why a failed point failed, in plain words.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> error() {
        return error.asOptional();
    }

    /**
     * The point is not finished yet.
     *
     * @return the value, never null
     */
    public Boolean inFlight() {
        return Utils.required(inFlight, "in_flight");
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
     * External points cannot be deleted before this time.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> lockedUntil() {
        return lockedUntil.asOptional();
    }

    /**
     * The point's name, unique in its environment.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code origin} property.
     *
     * @return the value, never null
     */
    public VolumeBackupPointOrigin origin() {
        return Utils.required(origin, "origin");
    }

    /**
     * The {@code phase} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<VolumeBackupPointPhase> phase() {
        return phase.asOptional();
    }

    /**
     * Size of the volume a restore needs.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> restoreSizeBytes() {
        return restoreSizeBytes.asOptional();
    }

    /**
     * Bytes the point holds.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> sizeBytes() {
        return sizeBytes.asOptional();
    }

    /**
     * When the volume was captured.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> snapshotTime() {
        return snapshotTime.asOptional();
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
     * The app or workstation, which may no longer exist.
     *
     * @return the value, never null
     */
    public String sourceName() {
        return Utils.required(sourceName, "source_name");
    }

    /**
     * A workstation's point: only its owner sees it.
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
        VolumeBackupResponse that = (VolumeBackupResponse) o;
        return Objects.equals(claimName, that.claimName)
                && Objects.equals(completedAt, that.completedAt)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(error, that.error)
                && Objects.equals(inFlight, that.inFlight)
                && Objects.equals(locationKind, that.locationKind)
                && Objects.equals(lockedUntil, that.lockedUntil)
                && Objects.equals(name, that.name)
                && Objects.equals(origin, that.origin)
                && Objects.equals(phase, that.phase)
                && Objects.equals(restoreSizeBytes, that.restoreSizeBytes)
                && Objects.equals(sizeBytes, that.sizeBytes)
                && Objects.equals(snapshotTime, that.snapshotTime)
                && Objects.equals(sourceKind, that.sourceKind)
                && Objects.equals(sourceName, that.sourceName)
                && Objects.equals(workspace, that.workspace)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                claimName,
                completedAt,
                createdAt,
                error,
                inFlight,
                locationKind,
                lockedUntil,
                name,
                origin,
                phase,
                restoreSizeBytes,
                sizeBytes,
                snapshotTime,
                sourceKind,
                sourceName,
                workspace,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "VolumeBackupResponse{"
                + "claimName="
                + claimName
                + ", completedAt="
                + completedAt
                + ", createdAt="
                + createdAt
                + ", error="
                + error
                + ", inFlight="
                + inFlight
                + ", locationKind="
                + locationKind
                + ", lockedUntil="
                + lockedUntil
                + ", name="
                + name
                + ", origin="
                + origin
                + ", phase="
                + phase
                + ", restoreSizeBytes="
                + restoreSizeBytes
                + ", sizeBytes="
                + sizeBytes
                + ", snapshotTime="
                + snapshotTime
                + ", sourceKind="
                + sourceKind
                + ", sourceName="
                + sourceName
                + ", workspace="
                + workspace
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link VolumeBackupResponse}. */
    public static final class Builder {
        private String claimName;
        private JsonField<OffsetDateTime> completedAt = JsonField.missing();
        private JsonField<OffsetDateTime> createdAt = JsonField.missing();
        private JsonField<String> error = JsonField.missing();
        private Boolean inFlight;
        private JsonField<VolumeBackupLocationKind> locationKind = JsonField.missing();
        private JsonField<OffsetDateTime> lockedUntil = JsonField.missing();
        private String name;
        private VolumeBackupPointOrigin origin;
        private JsonField<VolumeBackupPointPhase> phase = JsonField.missing();
        private JsonField<Long> restoreSizeBytes = JsonField.missing();
        private JsonField<Long> sizeBytes = JsonField.missing();
        private JsonField<OffsetDateTime> snapshotTime = JsonField.missing();
        private VolumeBackupSourceKind sourceKind;
        private String sourceName;
        private Boolean workspace;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The volume (<code>PersistentVolumeClaim</code>) it was taken from. Points of a volume
         * deleted and re-created under the same name share it.
         *
         * @param claimName the value
         * @return this builder
         */
        public Builder claimName(String claimName) {
            this.claimName = claimName;
            return this;
        }

        /**
         * The {@code completed_at} property.
         *
         * @param completedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder completedAt(OffsetDateTime completedAt) {
            this.completedAt = JsonField.ofNullable(completedAt);
            return this;
        }

        /**
         * The {@code created_at} property.
         *
         * @param createdAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = JsonField.ofNullable(createdAt);
            return this;
        }

        /**
         * Why a failed point failed, in plain words.
         *
         * @param error the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder error(String error) {
            this.error = JsonField.ofNullable(error);
            return this;
        }

        /**
         * The point is not finished yet.
         *
         * @param inFlight the value
         * @return this builder
         */
        public Builder inFlight(Boolean inFlight) {
            this.inFlight = inFlight;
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
         * External points cannot be deleted before this time.
         *
         * @param lockedUntil the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lockedUntil(OffsetDateTime lockedUntil) {
            this.lockedUntil = JsonField.ofNullable(lockedUntil);
            return this;
        }

        /**
         * The point's name, unique in its environment.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code origin} property.
         *
         * @param origin the value
         * @return this builder
         */
        public Builder origin(VolumeBackupPointOrigin origin) {
            this.origin = origin;
            return this;
        }

        /**
         * The {@code phase} property.
         *
         * @param phase the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder phase(VolumeBackupPointPhase phase) {
            this.phase = JsonField.ofNullable(phase);
            return this;
        }

        /**
         * Size of the volume a restore needs.
         *
         * @param restoreSizeBytes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder restoreSizeBytes(Long restoreSizeBytes) {
            this.restoreSizeBytes = JsonField.ofNullable(restoreSizeBytes);
            return this;
        }

        /**
         * Bytes the point holds.
         *
         * @param sizeBytes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sizeBytes(Long sizeBytes) {
            this.sizeBytes = JsonField.ofNullable(sizeBytes);
            return this;
        }

        /**
         * When the volume was captured.
         *
         * @param snapshotTime the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder snapshotTime(OffsetDateTime snapshotTime) {
            this.snapshotTime = JsonField.ofNullable(snapshotTime);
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
         * The app or workstation, which may no longer exist.
         *
         * @param sourceName the value
         * @return this builder
         */
        public Builder sourceName(String sourceName) {
            this.sourceName = sourceName;
            return this;
        }

        /**
         * A workstation's point: only its owner sees it.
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
         * The {@code VolumeBackupResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public VolumeBackupResponse build() {
            Utils.checkRequired(claimName, "claim_name");
            Utils.checkRequired(inFlight, "in_flight");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(origin, "origin");
            Utils.checkRequired(sourceKind, "source_kind");
            Utils.checkRequired(sourceName, "source_name");
            Utils.checkRequired(workspace, "workspace");
            return new VolumeBackupResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code VolumeBackupResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static VolumeBackupResponse fromJson(String json) {
        return Utils.parse(json, VolumeBackupResponse.class);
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
