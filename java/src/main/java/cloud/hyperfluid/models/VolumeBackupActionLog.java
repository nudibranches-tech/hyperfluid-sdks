// This file is @generated
package cloud.hyperfluid.models;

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
import java.util.UUID;

/**
 * Audit payload for a volume backup action that gives up data: a restore's hold released, or an app
 * or workstation deleted without its final point. The actor is the enclosing request's <code>
 * oauth_id</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class VolumeBackupActionLog {
    @JsonProperty("action")
    private String action;

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("resource_kind")
    private String resourceKind;

    @JsonProperty("resource_name")
    private String resourceName;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private VolumeBackupActionLog() {}

    private VolumeBackupActionLog(Builder builder) {
        this.action = builder.action;
        this.harborId = builder.harborId;
        this.resourceKind = builder.resourceKind;
        this.resourceName = builder.resourceName;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code VolumeBackupActionLog}.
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
        builder.action = action;
        builder.harborId = harborId;
        builder.resourceKind = resourceKind;
        builder.resourceName = resourceName;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>release_restore_hold</code> or <code>skip_final_backup</code>.
     *
     * @return the value, never null
     */
    public String action() {
        return Utils.required(action, "action");
    }

    /**
     * The {@code harbor_id} property.
     *
     * @return the value, never null
     */
    public UUID harborId() {
        return Utils.required(harborId, "harbor_id");
    }

    /**
     * <code>VolumeRestore</code>, <code>ContainerApp</code> or <code>DevWorkstation</code>.
     *
     * @return the value, never null
     */
    public String resourceKind() {
        return Utils.required(resourceKind, "resource_kind");
    }

    /**
     * The {@code resource_name} property.
     *
     * @return the value, never null
     */
    public String resourceName() {
        return Utils.required(resourceName, "resource_name");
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
        VolumeBackupActionLog that = (VolumeBackupActionLog) o;
        return Objects.equals(action, that.action)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(resourceKind, that.resourceKind)
                && Objects.equals(resourceName, that.resourceName)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(action, harborId, resourceKind, resourceName, additionalProperties);
    }

    @Override
    public String toString() {
        return "VolumeBackupActionLog{"
                + "action="
                + action
                + ", harborId="
                + harborId
                + ", resourceKind="
                + resourceKind
                + ", resourceName="
                + resourceName
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link VolumeBackupActionLog}. */
    public static final class Builder {
        private String action;
        private UUID harborId;
        private String resourceKind;
        private String resourceName;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>release_restore_hold</code> or <code>skip_final_backup</code>.
         *
         * @param action the value
         * @return this builder
         */
        public Builder action(String action) {
            this.action = action;
            return this;
        }

        /**
         * The {@code harbor_id} property.
         *
         * @param harborId the value
         * @return this builder
         */
        public Builder harborId(UUID harborId) {
            this.harborId = harborId;
            return this;
        }

        /**
         * <code>VolumeRestore</code>, <code>ContainerApp</code> or <code>DevWorkstation</code>.
         *
         * @param resourceKind the value
         * @return this builder
         */
        public Builder resourceKind(String resourceKind) {
            this.resourceKind = resourceKind;
            return this;
        }

        /**
         * The {@code resource_name} property.
         *
         * @param resourceName the value
         * @return this builder
         */
        public Builder resourceName(String resourceName) {
            this.resourceName = resourceName;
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
         * The {@code VolumeBackupActionLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public VolumeBackupActionLog build() {
            Utils.checkRequired(action, "action");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(resourceKind, "resource_kind");
            Utils.checkRequired(resourceName, "resource_name");
            return new VolumeBackupActionLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code VolumeBackupActionLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static VolumeBackupActionLog fromJson(String json) {
        return Utils.parse(json, VolumeBackupActionLog.class);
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
