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

/**
 * The verdict for one checked pair (echoed back so the client can map results).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AccessCheckResult {
    @JsonProperty("action")
    private PermissionKey action;

    @JsonProperty("allowed")
    private Boolean allowed;

    @JsonProperty("resource_id")
    private String resourceId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AccessCheckResult() {}

    private AccessCheckResult(Builder builder) {
        this.action = builder.action;
        this.allowed = builder.allowed;
        this.resourceId = builder.resourceId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AccessCheckResult}.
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
        builder.allowed = allowed;
        builder.resourceId = resourceId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code action} property.
     *
     * @return the value, never null
     */
    public PermissionKey action() {
        return Utils.required(action, "action");
    }

    /**
     * The {@code allowed} property.
     *
     * @return the value, never null
     */
    public Boolean allowed() {
        return Utils.required(allowed, "allowed");
    }

    /**
     * The {@code resource_id} property.
     *
     * @return the value, never null
     */
    public String resourceId() {
        return Utils.required(resourceId, "resource_id");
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
        AccessCheckResult that = (AccessCheckResult) o;
        return Objects.equals(action, that.action)
                && Objects.equals(allowed, that.allowed)
                && Objects.equals(resourceId, that.resourceId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(action, allowed, resourceId, additionalProperties);
    }

    @Override
    public String toString() {
        return "AccessCheckResult{"
                + "action="
                + action
                + ", allowed="
                + allowed
                + ", resourceId="
                + resourceId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AccessCheckResult}. */
    public static final class Builder {
        private PermissionKey action;
        private Boolean allowed;
        private String resourceId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code action} property.
         *
         * @param action the value
         * @return this builder
         */
        public Builder action(PermissionKey action) {
            this.action = action;
            return this;
        }

        /**
         * The {@code allowed} property.
         *
         * @param allowed the value
         * @return this builder
         */
        public Builder allowed(Boolean allowed) {
            this.allowed = allowed;
            return this;
        }

        /**
         * The {@code resource_id} property.
         *
         * @param resourceId the value
         * @return this builder
         */
        public Builder resourceId(String resourceId) {
            this.resourceId = resourceId;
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
         * The {@code AccessCheckResult}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AccessCheckResult build() {
            Utils.checkRequired(action, "action");
            Utils.checkRequired(allowed, "allowed");
            Utils.checkRequired(resourceId, "resource_id");
            return new AccessCheckResult(this);
        }
    }

    /**
     * Parse {@code json} as {@code AccessCheckResult}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AccessCheckResult fromJson(String json) {
        return Utils.parse(json, AccessCheckResult.class);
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
