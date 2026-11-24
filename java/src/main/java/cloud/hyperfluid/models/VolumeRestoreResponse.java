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
 * One restore.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class VolumeRestoreResponse {
    @JsonProperty("backup_name")
    private String backupName;

    @JsonProperty("claim_name")
    private String claimName;

    @JsonProperty("completed_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> completedAt = JsonField.missing();

    @JsonProperty("consumer_kind")
    private VolumeBackupSourceKind consumerKind;

    @JsonProperty("consumer_name")
    private String consumerName;

    @JsonProperty("created_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> createdAt = JsonField.missing();

    @JsonProperty("database_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> databaseName = JsonField.missing();

    @JsonProperty("database_target")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> databaseTarget = JsonField.missing();

    @JsonProperty("error")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> error = JsonField.missing();

    @JsonProperty("hold_retained")
    private Boolean holdRetained;

    @JsonProperty("in_flight")
    private Boolean inFlight;

    @JsonProperty("mode")
    private VolumeRestoreMode mode;

    @JsonProperty("name")
    private String name;

    @JsonProperty("phase")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<VolumeRestorePhase> phase = JsonField.missing();

    @JsonProperty("safety_backup_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> safetyBackupName = JsonField.missing();

    @JsonProperty("verification")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> verification = JsonField.missing();

    @JsonProperty("verified")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> verified = JsonField.missing();

    @JsonProperty("workspace")
    private Boolean workspace;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private VolumeRestoreResponse() {}

    private VolumeRestoreResponse(Builder builder) {
        this.backupName = builder.backupName;
        this.claimName = builder.claimName;
        this.completedAt = builder.completedAt;
        this.consumerKind = builder.consumerKind;
        this.consumerName = builder.consumerName;
        this.createdAt = builder.createdAt;
        this.databaseName = builder.databaseName;
        this.databaseTarget = builder.databaseTarget;
        this.error = builder.error;
        this.holdRetained = builder.holdRetained;
        this.inFlight = builder.inFlight;
        this.mode = builder.mode;
        this.name = builder.name;
        this.phase = builder.phase;
        this.safetyBackupName = builder.safetyBackupName;
        this.verification = builder.verification;
        this.verified = builder.verified;
        this.workspace = builder.workspace;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code VolumeRestoreResponse}.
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
        builder.backupName = backupName;
        builder.claimName = claimName;
        builder.completedAt = completedAt;
        builder.consumerKind = consumerKind;
        builder.consumerName = consumerName;
        builder.createdAt = createdAt;
        builder.databaseName = databaseName;
        builder.databaseTarget = databaseTarget;
        builder.error = error;
        builder.holdRetained = holdRetained;
        builder.inFlight = inFlight;
        builder.mode = mode;
        builder.name = name;
        builder.phase = phase;
        builder.safetyBackupName = safetyBackupName;
        builder.verification = verification;
        builder.verified = verified;
        builder.workspace = workspace;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The restore point it brings back.
     *
     * @return the value, never null
     */
    public String backupName() {
        return Utils.required(backupName, "backup_name");
    }

    /**
     * The volume (<code>PersistentVolumeClaim</code>) it creates or replaces.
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
     * The {@code consumer_kind} property.
     *
     * @return the value, never null
     */
    public VolumeBackupSourceKind consumerKind() {
        return Utils.required(consumerKind, "consumer_kind");
    }

    /**
     * The {@code consumer_name} property.
     *
     * @return the value, never null
     */
    public String consumerName() {
        return Utils.required(consumerName, "consumer_name");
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
     * The forge: its database, brought back with the volume.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> databaseName() {
        return databaseName.asOptional();
    }

    /**
     * The forge: the instant the volume and the database come back to.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> databaseTarget() {
        return databaseTarget.asOptional();
    }

    /**
     * Why a failed restore failed, in plain words.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> error() {
        return error.asOptional();
    }

    /**
     * The restore failed after the old volume was deleted: the volume stays held, and <code>
     * DELETE /volume-restores/{name}</code> releases it to start with an empty volume.
     *
     * @return the value, never null
     */
    public Boolean holdRetained() {
        return Utils.required(holdRetained, "hold_retained");
    }

    /**
     * The restore is not finished yet.
     *
     * @return the value, never null
     */
    public Boolean inFlight() {
        return Utils.required(inFlight, "in_flight");
    }

    /**
     * The {@code mode} property.
     *
     * @return the value, never null
     */
    public VolumeRestoreMode mode() {
        return Utils.required(mode, "mode");
    }

    /**
     * The restore's name, unique in its environment.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code phase} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<VolumeRestorePhase> phase() {
        return phase.asOptional();
    }

    /**
     * The point taken of the volume before an <code>InPlace</code> restore replaced it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> safetyBackupName() {
        return safetyBackupName.asOptional();
    }

    /**
     * The forge: what the check found when it did not pass.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> verification() {
        return verification.asOptional();
    }

    /**
     * The forge: whether <code>forgejo doctor</code> and <code>git fsck</code> passed; <code>null
     * </code> until checked.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> verified() {
        return verified.asOptional();
    }

    /**
     * A workstation's restore: only the user who asked sees it.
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
        VolumeRestoreResponse that = (VolumeRestoreResponse) o;
        return Objects.equals(backupName, that.backupName)
                && Objects.equals(claimName, that.claimName)
                && Objects.equals(completedAt, that.completedAt)
                && Objects.equals(consumerKind, that.consumerKind)
                && Objects.equals(consumerName, that.consumerName)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(databaseName, that.databaseName)
                && Objects.equals(databaseTarget, that.databaseTarget)
                && Objects.equals(error, that.error)
                && Objects.equals(holdRetained, that.holdRetained)
                && Objects.equals(inFlight, that.inFlight)
                && Objects.equals(mode, that.mode)
                && Objects.equals(name, that.name)
                && Objects.equals(phase, that.phase)
                && Objects.equals(safetyBackupName, that.safetyBackupName)
                && Objects.equals(verification, that.verification)
                && Objects.equals(verified, that.verified)
                && Objects.equals(workspace, that.workspace)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                backupName,
                claimName,
                completedAt,
                consumerKind,
                consumerName,
                createdAt,
                databaseName,
                databaseTarget,
                error,
                holdRetained,
                inFlight,
                mode,
                name,
                phase,
                safetyBackupName,
                verification,
                verified,
                workspace,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "VolumeRestoreResponse{"
                + "backupName="
                + backupName
                + ", claimName="
                + claimName
                + ", completedAt="
                + completedAt
                + ", consumerKind="
                + consumerKind
                + ", consumerName="
                + consumerName
                + ", createdAt="
                + createdAt
                + ", databaseName="
                + databaseName
                + ", databaseTarget="
                + databaseTarget
                + ", error="
                + error
                + ", holdRetained="
                + holdRetained
                + ", inFlight="
                + inFlight
                + ", mode="
                + mode
                + ", name="
                + name
                + ", phase="
                + phase
                + ", safetyBackupName="
                + safetyBackupName
                + ", verification="
                + verification
                + ", verified="
                + verified
                + ", workspace="
                + workspace
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link VolumeRestoreResponse}. */
    public static final class Builder {
        private String backupName;
        private String claimName;
        private JsonField<OffsetDateTime> completedAt = JsonField.missing();
        private VolumeBackupSourceKind consumerKind;
        private String consumerName;
        private JsonField<OffsetDateTime> createdAt = JsonField.missing();
        private JsonField<String> databaseName = JsonField.missing();
        private JsonField<OffsetDateTime> databaseTarget = JsonField.missing();
        private JsonField<String> error = JsonField.missing();
        private Boolean holdRetained;
        private Boolean inFlight;
        private VolumeRestoreMode mode;
        private String name;
        private JsonField<VolumeRestorePhase> phase = JsonField.missing();
        private JsonField<String> safetyBackupName = JsonField.missing();
        private JsonField<String> verification = JsonField.missing();
        private JsonField<Boolean> verified = JsonField.missing();
        private Boolean workspace;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The restore point it brings back.
         *
         * @param backupName the value
         * @return this builder
         */
        public Builder backupName(String backupName) {
            this.backupName = backupName;
            return this;
        }

        /**
         * The volume (<code>PersistentVolumeClaim</code>) it creates or replaces.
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
         * The {@code consumer_kind} property.
         *
         * @param consumerKind the value
         * @return this builder
         */
        public Builder consumerKind(VolumeBackupSourceKind consumerKind) {
            this.consumerKind = consumerKind;
            return this;
        }

        /**
         * The {@code consumer_name} property.
         *
         * @param consumerName the value
         * @return this builder
         */
        public Builder consumerName(String consumerName) {
            this.consumerName = consumerName;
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
         * The forge: its database, brought back with the volume.
         *
         * @param databaseName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder databaseName(String databaseName) {
            this.databaseName = JsonField.ofNullable(databaseName);
            return this;
        }

        /**
         * The forge: the instant the volume and the database come back to.
         *
         * @param databaseTarget the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder databaseTarget(OffsetDateTime databaseTarget) {
            this.databaseTarget = JsonField.ofNullable(databaseTarget);
            return this;
        }

        /**
         * Why a failed restore failed, in plain words.
         *
         * @param error the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder error(String error) {
            this.error = JsonField.ofNullable(error);
            return this;
        }

        /**
         * The restore failed after the old volume was deleted: the volume stays held, and <code>
         * DELETE /volume-restores/{name}</code> releases it to start with an empty volume.
         *
         * @param holdRetained the value
         * @return this builder
         */
        public Builder holdRetained(Boolean holdRetained) {
            this.holdRetained = holdRetained;
            return this;
        }

        /**
         * The restore is not finished yet.
         *
         * @param inFlight the value
         * @return this builder
         */
        public Builder inFlight(Boolean inFlight) {
            this.inFlight = inFlight;
            return this;
        }

        /**
         * The {@code mode} property.
         *
         * @param mode the value
         * @return this builder
         */
        public Builder mode(VolumeRestoreMode mode) {
            this.mode = mode;
            return this;
        }

        /**
         * The restore's name, unique in its environment.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code phase} property.
         *
         * @param phase the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder phase(VolumeRestorePhase phase) {
            this.phase = JsonField.ofNullable(phase);
            return this;
        }

        /**
         * The point taken of the volume before an <code>InPlace</code> restore replaced it.
         *
         * @param safetyBackupName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder safetyBackupName(String safetyBackupName) {
            this.safetyBackupName = JsonField.ofNullable(safetyBackupName);
            return this;
        }

        /**
         * The forge: what the check found when it did not pass.
         *
         * @param verification the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder verification(String verification) {
            this.verification = JsonField.ofNullable(verification);
            return this;
        }

        /**
         * The forge: whether <code>forgejo doctor</code> and <code>git fsck</code> passed; <code>
         * null</code> until checked.
         *
         * @param verified the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder verified(Boolean verified) {
            this.verified = JsonField.ofNullable(verified);
            return this;
        }

        /**
         * A workstation's restore: only the user who asked sees it.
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
         * The {@code VolumeRestoreResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public VolumeRestoreResponse build() {
            Utils.checkRequired(backupName, "backup_name");
            Utils.checkRequired(claimName, "claim_name");
            Utils.checkRequired(consumerKind, "consumer_kind");
            Utils.checkRequired(consumerName, "consumer_name");
            Utils.checkRequired(holdRetained, "hold_retained");
            Utils.checkRequired(inFlight, "in_flight");
            Utils.checkRequired(mode, "mode");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(workspace, "workspace");
            return new VolumeRestoreResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code VolumeRestoreResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static VolumeRestoreResponse fromJson(String json) {
        return Utils.parse(json, VolumeRestoreResponse.class);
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
