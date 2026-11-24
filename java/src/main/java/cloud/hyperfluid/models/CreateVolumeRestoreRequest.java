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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * <code>POST /volume-restores</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateVolumeRestoreRequest {
    @JsonProperty("align_database")
    private Boolean alignDatabase;

    @JsonProperty("backup_name")
    private String backupName;

    @JsonProperty("consumer_kind")
    private VolumeBackupSourceKind consumerKind;

    @JsonProperty("consumer_name")
    private String consumerName;

    @JsonProperty("mode")
    private VolumeRestoreMode mode;

    @JsonProperty("safety_backup")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> safetyBackup = JsonField.missing();

    @JsonProperty("volume_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> volumeName = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateVolumeRestoreRequest() {}

    private CreateVolumeRestoreRequest(Builder builder) {
        this.alignDatabase = builder.alignDatabase;
        this.backupName = builder.backupName;
        this.consumerKind = builder.consumerKind;
        this.consumerName = builder.consumerName;
        this.mode = builder.mode;
        this.safetyBackup = builder.safetyBackup;
        this.volumeName = builder.volumeName;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateVolumeRestoreRequest}.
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
        builder.alignDatabase = alignDatabase;
        builder.backupName = backupName;
        builder.consumerKind = consumerKind;
        builder.consumerName = consumerName;
        builder.mode = mode;
        builder.safetyBackup = safetyBackup;
        builder.volumeName = volumeName;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The platform forge only, <code>InPlace</code>: its database comes back to the point's time
     * with the volume. The forge is stopped by the restore and started again after it.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> alignDatabase() {
        return Optional.ofNullable(alignDatabase);
    }

    /**
     * The restore point to bring back.
     *
     * @return the value, never null
     */
    public String backupName() {
        return Utils.required(backupName, "backup_name");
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
     * The app or workstation. <code>InPlace</code>: the app the point was taken from.
     *
     * @return the value, never null
     */
    public String consumerName() {
        return Utils.required(consumerName, "consumer_name");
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
     * <code>InPlace</code> only: <code>false</code> skips the point taken before the volume is
     * replaced. Omitted, it is taken.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> safetyBackup() {
        return safetyBackup.asOptional();
    }

    /**
     * An app's <code>NewClaim</code>: the name of the new persistence entry, whose volume is <code>
     * &lt;app&gt;-&lt;volume_name&gt;</code>. Ignored otherwise.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> volumeName() {
        return volumeName.asOptional();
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
        CreateVolumeRestoreRequest that = (CreateVolumeRestoreRequest) o;
        return Objects.equals(alignDatabase, that.alignDatabase)
                && Objects.equals(backupName, that.backupName)
                && Objects.equals(consumerKind, that.consumerKind)
                && Objects.equals(consumerName, that.consumerName)
                && Objects.equals(mode, that.mode)
                && Objects.equals(safetyBackup, that.safetyBackup)
                && Objects.equals(volumeName, that.volumeName)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                alignDatabase,
                backupName,
                consumerKind,
                consumerName,
                mode,
                safetyBackup,
                volumeName,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateVolumeRestoreRequest{"
                + "alignDatabase="
                + alignDatabase
                + ", backupName="
                + backupName
                + ", consumerKind="
                + consumerKind
                + ", consumerName="
                + consumerName
                + ", mode="
                + mode
                + ", safetyBackup="
                + safetyBackup
                + ", volumeName="
                + volumeName
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateVolumeRestoreRequest}. */
    public static final class Builder {
        private Boolean alignDatabase;
        private String backupName;
        private VolumeBackupSourceKind consumerKind;
        private String consumerName;
        private VolumeRestoreMode mode;
        private JsonField<Boolean> safetyBackup = JsonField.missing();
        private JsonField<String> volumeName = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The platform forge only, <code>InPlace</code>: its database comes back to the point's
         * time with the volume. The forge is stopped by the restore and started again after it.
         *
         * @param alignDatabase the value
         * @return this builder
         */
        public Builder alignDatabase(Boolean alignDatabase) {
            this.alignDatabase = alignDatabase;
            return this;
        }

        /**
         * The restore point to bring back.
         *
         * @param backupName the value
         * @return this builder
         */
        public Builder backupName(String backupName) {
            this.backupName = backupName;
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
         * The app or workstation. <code>InPlace</code>: the app the point was taken from.
         *
         * @param consumerName the value
         * @return this builder
         */
        public Builder consumerName(String consumerName) {
            this.consumerName = consumerName;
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
         * <code>InPlace</code> only: <code>false</code> skips the point taken before the volume is
         * replaced. Omitted, it is taken.
         *
         * @param safetyBackup the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder safetyBackup(Boolean safetyBackup) {
            this.safetyBackup = JsonField.ofNullable(safetyBackup);
            return this;
        }

        /**
         * An app's <code>NewClaim</code>: the name of the new persistence entry, whose volume is
         * <code>&lt;app&gt;-&lt;volume_name&gt;</code>. Ignored otherwise.
         *
         * @param volumeName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder volumeName(String volumeName) {
            this.volumeName = JsonField.ofNullable(volumeName);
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
         * The {@code CreateVolumeRestoreRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateVolumeRestoreRequest build() {
            Utils.checkRequired(backupName, "backup_name");
            Utils.checkRequired(consumerKind, "consumer_kind");
            Utils.checkRequired(consumerName, "consumer_name");
            Utils.checkRequired(mode, "mode");
            return new CreateVolumeRestoreRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateVolumeRestoreRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateVolumeRestoreRequest fromJson(String json) {
        return Utils.parse(json, CreateVolumeRestoreRequest.class);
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
