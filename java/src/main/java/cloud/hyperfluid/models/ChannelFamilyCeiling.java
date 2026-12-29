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
 * One family under the ceiling of the installation and the platform.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ChannelFamilyCeiling {
    @JsonProperty("allowed")
    private Boolean allowed;

    @JsonProperty("closed_by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<CeilingLayer> closedBy = JsonField.missing();

    @JsonProperty("family")
    private ChannelFamily family;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ChannelFamilyCeiling() {}

    private ChannelFamilyCeiling(Builder builder) {
        this.allowed = builder.allowed;
        this.closedBy = builder.closedBy;
        this.family = builder.family;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ChannelFamilyCeiling}.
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
        builder.allowed = allowed;
        builder.closedBy = closedBy;
        builder.family = family;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Both layers offer it: the organization may allow it.
     *
     * @return the value, never null
     */
    public Boolean allowed() {
        return Utils.required(allowed, "allowed");
    }

    /**
     * The {@code closed_by} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<CeilingLayer> closedBy() {
        return closedBy.asOptional();
    }

    /**
     * The {@code family} property.
     *
     * @return the value, never null
     */
    public ChannelFamily family() {
        return Utils.required(family, "family");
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
        ChannelFamilyCeiling that = (ChannelFamilyCeiling) o;
        return Objects.equals(allowed, that.allowed)
                && Objects.equals(closedBy, that.closedBy)
                && Objects.equals(family, that.family)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(allowed, closedBy, family, additionalProperties);
    }

    @Override
    public String toString() {
        return "ChannelFamilyCeiling{"
                + "allowed="
                + allowed
                + ", closedBy="
                + closedBy
                + ", family="
                + family
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ChannelFamilyCeiling}. */
    public static final class Builder {
        private Boolean allowed;
        private JsonField<CeilingLayer> closedBy = JsonField.missing();
        private ChannelFamily family;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Both layers offer it: the organization may allow it.
         *
         * @param allowed the value
         * @return this builder
         */
        public Builder allowed(Boolean allowed) {
            this.allowed = allowed;
            return this;
        }

        /**
         * The {@code closed_by} property.
         *
         * @param closedBy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder closedBy(CeilingLayer closedBy) {
            this.closedBy = JsonField.ofNullable(closedBy);
            return this;
        }

        /**
         * The {@code family} property.
         *
         * @param family the value
         * @return this builder
         */
        public Builder family(ChannelFamily family) {
            this.family = family;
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
         * The {@code ChannelFamilyCeiling}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ChannelFamilyCeiling build() {
            Utils.checkRequired(allowed, "allowed");
            Utils.checkRequired(family, "family");
            return new ChannelFamilyCeiling(this);
        }
    }

    /**
     * Parse {@code json} as {@code ChannelFamilyCeiling}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ChannelFamilyCeiling fromJson(String json) {
        return Utils.parse(json, ChannelFamilyCeiling.class);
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
