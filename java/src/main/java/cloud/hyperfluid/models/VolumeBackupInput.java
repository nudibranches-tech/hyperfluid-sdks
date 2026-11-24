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
import java.util.UUID;

/**
 * Whether the volumes of an app or a workstation are backed up. At creation, omitting it creates
 * the resource without backups (with them while the <code>volume_backups_required</code> rule is
 * on); on an edit, omitting it leaves the choice unchanged.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class VolumeBackupInput {
    @JsonProperty("backup_target_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> backupTargetId = JsonField.missing();

    @JsonProperty("enabled")
    private Boolean enabled;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private VolumeBackupInput() {}

    private VolumeBackupInput(Builder builder) {
        this.backupTargetId = builder.backupTargetId;
        this.enabled = builder.enabled;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code VolumeBackupInput}.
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
        builder.backupTargetId = backupTargetId;
        builder.enabled = enabled;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * A backup target of the same environment the points go to: ready, the organization's own (not
     * the environment's default or the platform's), with TLS verified, and on port 443 or 80 for an
     * explicit endpoint. Omitted: the platform's placement. The whole choice is replaced on an
     * edit, so omitting it there moves the points back to the platform.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> backupTargetId() {
        return backupTargetId.asOptional();
    }

    /**
     * <code>true</code> backs the volumes up. <code>false</code> is refused while the
     * organization's <code>volume_backups_required</code> security rule is on.
     *
     * @return the value, never null
     */
    public Boolean enabled() {
        return Utils.required(enabled, "enabled");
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
        VolumeBackupInput that = (VolumeBackupInput) o;
        return Objects.equals(backupTargetId, that.backupTargetId)
                && Objects.equals(enabled, that.enabled)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(backupTargetId, enabled, additionalProperties);
    }

    @Override
    public String toString() {
        return "VolumeBackupInput{"
                + "backupTargetId="
                + backupTargetId
                + ", enabled="
                + enabled
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link VolumeBackupInput}. */
    public static final class Builder {
        private JsonField<UUID> backupTargetId = JsonField.missing();
        private Boolean enabled;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * A backup target of the same environment the points go to: ready, the organization's own
         * (not the environment's default or the platform's), with TLS verified, and on port 443 or
         * 80 for an explicit endpoint. Omitted: the platform's placement. The whole choice is
         * replaced on an edit, so omitting it there moves the points back to the platform.
         *
         * @param backupTargetId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder backupTargetId(UUID backupTargetId) {
            this.backupTargetId = JsonField.ofNullable(backupTargetId);
            return this;
        }

        /**
         * <code>true</code> backs the volumes up. <code>false</code> is refused while the
         * organization's <code>volume_backups_required</code> security rule is on.
         *
         * @param enabled the value
         * @return this builder
         */
        public Builder enabled(Boolean enabled) {
            this.enabled = enabled;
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
         * The {@code VolumeBackupInput}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public VolumeBackupInput build() {
            Utils.checkRequired(enabled, "enabled");
            return new VolumeBackupInput(this);
        }
    }

    /**
     * Parse {@code json} as {@code VolumeBackupInput}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static VolumeBackupInput fromJson(String json) {
        return Utils.parse(json, VolumeBackupInput.class);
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
