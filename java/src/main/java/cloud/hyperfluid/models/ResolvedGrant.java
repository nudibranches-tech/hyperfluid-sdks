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
 * One fully-resolved effective permission for a principal: a permission the principal can exercise
 * — directly, expanded from a role bundle, or inherited through a group — together with the scope
 * it applies at and its effect. This is the exact projection the OPA enforcement reads, filtered to
 * one subject, so the "resolved access" preview can never drift from what is enforced.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ResolvedGrant {
    @JsonProperty("conditional")
    private Boolean conditional;

    @JsonProperty("effect")
    private String effect;

    @JsonProperty("permission_key")
    private String permissionKey;

    @JsonProperty("resource_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> resourceId = JsonField.missing();

    @JsonProperty("resource_type")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> resourceType = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ResolvedGrant() {}

    private ResolvedGrant(Builder builder) {
        this.conditional = builder.conditional;
        this.effect = builder.effect;
        this.permissionKey = builder.permissionKey;
        this.resourceId = builder.resourceId;
        this.resourceType = builder.resourceType;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ResolvedGrant}.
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
        builder.conditional = conditional;
        builder.effect = effect;
        builder.permissionKey = permissionKey;
        builder.resourceId = resourceId;
        builder.resourceType = resourceType;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>true</code> when the grant carries a principal-attribute condition, so the effective
     * access is conditional rather than unconditional.
     *
     * @return the value, never null
     */
    public Boolean conditional() {
        return Utils.required(conditional, "conditional");
    }

    /**
     * <code>"allow"</code> | <code>"deny"</code>.
     *
     * @return the value, never null
     */
    public String effect() {
        return Utils.required(effect, "effect");
    }

    /**
     * <code>resource:action</code> permission key.
     *
     * @return the value, never null
     */
    public String permissionKey() {
        return Utils.required(permissionKey, "permission_key");
    }

    /**
     * Scope key within the family (a harbor slug, a folder path, or a <code>*</code> wildcard);
     * <code>None</code> with <code>resource_type</code> = organization-wide.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> resourceId() {
        return resourceId.asOptional();
    }

    /**
     * Resource family the scope targets; <code>None</code> = organization-wide.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> resourceType() {
        return resourceType.asOptional();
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
        ResolvedGrant that = (ResolvedGrant) o;
        return Objects.equals(conditional, that.conditional)
                && Objects.equals(effect, that.effect)
                && Objects.equals(permissionKey, that.permissionKey)
                && Objects.equals(resourceId, that.resourceId)
                && Objects.equals(resourceType, that.resourceType)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                conditional, effect, permissionKey, resourceId, resourceType, additionalProperties);
    }

    @Override
    public String toString() {
        return "ResolvedGrant{"
                + "conditional="
                + conditional
                + ", effect="
                + effect
                + ", permissionKey="
                + permissionKey
                + ", resourceId="
                + resourceId
                + ", resourceType="
                + resourceType
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ResolvedGrant}. */
    public static final class Builder {
        private Boolean conditional;
        private String effect;
        private String permissionKey;
        private JsonField<String> resourceId = JsonField.missing();
        private JsonField<String> resourceType = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>true</code> when the grant carries a principal-attribute condition, so the
         * effective access is conditional rather than unconditional.
         *
         * @param conditional the value
         * @return this builder
         */
        public Builder conditional(Boolean conditional) {
            this.conditional = conditional;
            return this;
        }

        /**
         * <code>"allow"</code> | <code>"deny"</code>.
         *
         * @param effect the value
         * @return this builder
         */
        public Builder effect(String effect) {
            this.effect = effect;
            return this;
        }

        /**
         * <code>resource:action</code> permission key.
         *
         * @param permissionKey the value
         * @return this builder
         */
        public Builder permissionKey(String permissionKey) {
            this.permissionKey = permissionKey;
            return this;
        }

        /**
         * Scope key within the family (a harbor slug, a folder path, or a <code>*</code> wildcard);
         * <code>None</code> with <code>resource_type</code> = organization-wide.
         *
         * @param resourceId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder resourceId(String resourceId) {
            this.resourceId = JsonField.ofNullable(resourceId);
            return this;
        }

        /**
         * Resource family the scope targets; <code>None</code> = organization-wide.
         *
         * @param resourceType the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder resourceType(String resourceType) {
            this.resourceType = JsonField.ofNullable(resourceType);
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
         * The {@code ResolvedGrant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ResolvedGrant build() {
            Utils.checkRequired(conditional, "conditional");
            Utils.checkRequired(effect, "effect");
            Utils.checkRequired(permissionKey, "permission_key");
            return new ResolvedGrant(this);
        }
    }

    /**
     * Parse {@code json} as {@code ResolvedGrant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ResolvedGrant fromJson(String json) {
        return Utils.parse(json, ResolvedGrant.class);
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
