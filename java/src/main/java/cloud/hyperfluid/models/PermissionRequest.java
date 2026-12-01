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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PermissionRequest {
    @JsonProperty("duration_hours")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> durationHours = JsonField.missing();

    @JsonProperty("resource_type")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> resourceType = JsonField.missing();

    @JsonProperty("resource_uuid")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> resourceUuid = JsonField.missing();

    @JsonProperty("scope_path")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> scopePath = JsonField.missing();

    @JsonProperty("target")
    private PermissionTarget target;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PermissionRequest() {}

    private PermissionRequest(Builder builder) {
        this.durationHours = builder.durationHours;
        this.resourceType = builder.resourceType;
        this.resourceUuid = builder.resourceUuid;
        this.scopePath = builder.scopePath;
        this.target = builder.target;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PermissionRequest}.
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
        builder.durationHours = durationHours;
        builder.resourceType = resourceType;
        builder.resourceUuid = resourceUuid;
        builder.scopePath = scopePath;
        builder.target = target;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Hours the access lasts once applied, 1 to 720; absent means it does not expire. An
     * organization-wide role cannot expire.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> durationHours() {
        return durationHours.asOptional();
    }

    /**
     * The {@code resource_type} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> resourceType() {
        return resourceType.asOptional();
    }

    /**
     * Pins the access to one resource, as the Access view of that resource does.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> resourceUuid() {
        return resourceUuid.asOptional();
    }

    /**
     * Resource-tree path the access is limited to; absent means the whole organization.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> scopePath() {
        return scopePath.asOptional();
    }

    /**
     * The {@code target} property.
     *
     * @return the value, never null
     */
    public PermissionTarget target() {
        return Utils.required(target, "target");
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
        PermissionRequest that = (PermissionRequest) o;
        return Objects.equals(durationHours, that.durationHours)
                && Objects.equals(resourceType, that.resourceType)
                && Objects.equals(resourceUuid, that.resourceUuid)
                && Objects.equals(scopePath, that.scopePath)
                && Objects.equals(target, that.target)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                durationHours, resourceType, resourceUuid, scopePath, target, additionalProperties);
    }

    @Override
    public String toString() {
        return "PermissionRequest{"
                + "durationHours="
                + durationHours
                + ", resourceType="
                + resourceType
                + ", resourceUuid="
                + resourceUuid
                + ", scopePath="
                + scopePath
                + ", target="
                + target
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PermissionRequest}. */
    public static final class Builder {
        private JsonField<Integer> durationHours = JsonField.missing();
        private JsonField<String> resourceType = JsonField.missing();
        private JsonField<UUID> resourceUuid = JsonField.missing();
        private JsonField<String> scopePath = JsonField.missing();
        private PermissionTarget target;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Hours the access lasts once applied, 1 to 720; absent means it does not expire. An
         * organization-wide role cannot expire.
         *
         * @param durationHours the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder durationHours(Integer durationHours) {
            this.durationHours = JsonField.ofNullable(durationHours);
            return this;
        }

        /**
         * The {@code resource_type} property.
         *
         * @param resourceType the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder resourceType(String resourceType) {
            this.resourceType = JsonField.ofNullable(resourceType);
            return this;
        }

        /**
         * Pins the access to one resource, as the Access view of that resource does.
         *
         * @param resourceUuid the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder resourceUuid(UUID resourceUuid) {
            this.resourceUuid = JsonField.ofNullable(resourceUuid);
            return this;
        }

        /**
         * Resource-tree path the access is limited to; absent means the whole organization.
         *
         * @param scopePath the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder scopePath(String scopePath) {
            this.scopePath = JsonField.ofNullable(scopePath);
            return this;
        }

        /**
         * The {@code target} property.
         *
         * @param target the value
         * @return this builder
         */
        public Builder target(PermissionTarget target) {
            this.target = target;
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
         * The {@code PermissionRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PermissionRequest build() {
            Utils.checkRequired(target, "target");
            return new PermissionRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code PermissionRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PermissionRequest fromJson(String json) {
        return Utils.parse(json, PermissionRequest.class);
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
