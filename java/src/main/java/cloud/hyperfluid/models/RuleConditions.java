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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RuleConditions {
    @JsonProperty("findings")
    private FindingFilter findings;

    @JsonProperty("min_matches")
    private Integer minMatches;

    @JsonProperty("network")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<NetworkCondition> network = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RuleConditions() {}

    private RuleConditions(Builder builder) {
        this.findings = builder.findings;
        this.minMatches = builder.minMatches;
        this.network = builder.network;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RuleConditions}.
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
        builder.findings = findings;
        builder.minMatches = minMatches;
        builder.network = network;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code findings} property.
     *
     * @return the value, empty when unset
     */
    public Optional<FindingFilter> findings() {
        return Optional.ofNullable(findings);
    }

    /**
     * At least this many findings must count (default 1).
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> minMatches() {
        return Optional.ofNullable(minMatches);
    }

    /**
     * The {@code network} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<NetworkCondition> network() {
        return network.asOptional();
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
        RuleConditions that = (RuleConditions) o;
        return Objects.equals(findings, that.findings)
                && Objects.equals(minMatches, that.minMatches)
                && Objects.equals(network, that.network)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(findings, minMatches, network, additionalProperties);
    }

    @Override
    public String toString() {
        return "RuleConditions{"
                + "findings="
                + findings
                + ", minMatches="
                + minMatches
                + ", network="
                + network
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RuleConditions}. */
    public static final class Builder {
        private FindingFilter findings;
        private Integer minMatches;
        private JsonField<NetworkCondition> network = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code findings} property.
         *
         * @param findings the value
         * @return this builder
         */
        public Builder findings(FindingFilter findings) {
            this.findings = findings;
            return this;
        }

        /**
         * At least this many findings must count (default 1).
         *
         * @param minMatches the value
         * @return this builder
         */
        public Builder minMatches(Integer minMatches) {
            this.minMatches = minMatches;
            return this;
        }

        /**
         * The {@code network} property.
         *
         * @param network the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder network(NetworkCondition network) {
            this.network = JsonField.ofNullable(network);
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
         * The {@code RuleConditions}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RuleConditions build() {
            return new RuleConditions(this);
        }
    }

    /**
     * Parse {@code json} as {@code RuleConditions}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RuleConditions fromJson(String json) {
        return Utils.parse(json, RuleConditions.class);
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
