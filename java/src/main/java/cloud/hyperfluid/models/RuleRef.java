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
 * A rule at the version it was evaluated in: what the audit trail of an apply or a Production pin
 * records, so that a rule switched off then on around it shows.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RuleRef {
    @JsonProperty("rule_id")
    private UUID ruleId;

    @JsonProperty("rule_version")
    private Integer ruleVersion;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RuleRef() {}

    private RuleRef(Builder builder) {
        this.ruleId = builder.ruleId;
        this.ruleVersion = builder.ruleVersion;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RuleRef}.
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
        builder.ruleId = ruleId;
        builder.ruleVersion = ruleVersion;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code rule_id} property.
     *
     * @return the value, never null
     */
    public UUID ruleId() {
        return Utils.required(ruleId, "rule_id");
    }

    /**
     * The {@code rule_version} property.
     *
     * @return the value, never null
     */
    public Integer ruleVersion() {
        return Utils.required(ruleVersion, "rule_version");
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
        RuleRef that = (RuleRef) o;
        return Objects.equals(ruleId, that.ruleId)
                && Objects.equals(ruleVersion, that.ruleVersion)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ruleId, ruleVersion, additionalProperties);
    }

    @Override
    public String toString() {
        return "RuleRef{"
                + "ruleId="
                + ruleId
                + ", ruleVersion="
                + ruleVersion
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RuleRef}. */
    public static final class Builder {
        private UUID ruleId;
        private Integer ruleVersion;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code rule_id} property.
         *
         * @param ruleId the value
         * @return this builder
         */
        public Builder ruleId(UUID ruleId) {
            this.ruleId = ruleId;
            return this;
        }

        /**
         * The {@code rule_version} property.
         *
         * @param ruleVersion the value
         * @return this builder
         */
        public Builder ruleVersion(Integer ruleVersion) {
            this.ruleVersion = ruleVersion;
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
         * The {@code RuleRef}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RuleRef build() {
            Utils.checkRequired(ruleId, "rule_id");
            Utils.checkRequired(ruleVersion, "rule_version");
            return new RuleRef(this);
        }
    }

    /**
     * Parse {@code json} as {@code RuleRef}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RuleRef fromJson(String json) {
        return Utils.parse(json, RuleRef.class);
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
