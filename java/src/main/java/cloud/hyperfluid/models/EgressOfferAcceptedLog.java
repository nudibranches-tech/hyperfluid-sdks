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
 * A reviewer accepted an offer of the platform: the platform rule is enabled for the organization
 * by reference.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class EgressOfferAcceptedLog {
    @JsonProperty("platform_rule")
    private String platformRule;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private EgressOfferAcceptedLog() {}

    private EgressOfferAcceptedLog(Builder builder) {
        this.platformRule = builder.platformRule;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code EgressOfferAcceptedLog}.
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
        builder.platformRule = platformRule;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code platform_rule} property.
     *
     * @return the value, never null
     */
    public String platformRule() {
        return Utils.required(platformRule, "platform_rule");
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
        EgressOfferAcceptedLog that = (EgressOfferAcceptedLog) o;
        return Objects.equals(platformRule, that.platformRule)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(platformRule, additionalProperties);
    }

    @Override
    public String toString() {
        return "EgressOfferAcceptedLog{"
                + "platformRule="
                + platformRule
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link EgressOfferAcceptedLog}. */
    public static final class Builder {
        private String platformRule;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code platform_rule} property.
         *
         * @param platformRule the value
         * @return this builder
         */
        public Builder platformRule(String platformRule) {
            this.platformRule = platformRule;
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
         * The {@code EgressOfferAcceptedLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public EgressOfferAcceptedLog build() {
            Utils.checkRequired(platformRule, "platform_rule");
            return new EgressOfferAcceptedLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code EgressOfferAcceptedLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static EgressOfferAcceptedLog fromJson(String json) {
        return Utils.parse(json, EgressOfferAcceptedLog.class);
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
