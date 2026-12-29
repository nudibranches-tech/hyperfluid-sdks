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
public final class OrganizationEgressEntryDto {
    @JsonProperty("applied")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> applied = JsonField.missing();

    @JsonProperty("expires_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> expiresAt = JsonField.missing();

    @JsonProperty("platform_rule")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> platformRule = JsonField.missing();

    @JsonProperty("rule")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<EgressRuleDto> rule = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private OrganizationEgressEntryDto() {}

    private OrganizationEgressEntryDto(Builder builder) {
        this.applied = builder.applied;
        this.expiresAt = builder.expiresAt;
        this.platformRule = builder.platformRule;
        this.rule = builder.rule;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code OrganizationEgressEntryDto}.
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
        builder.applied = applied;
        builder.expiresAt = expiresAt;
        builder.platformRule = platformRule;
        builder.rule = rule;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Absent keeps the stored flag of the same entry (a new entry: available).
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> applied() {
        return applied.asOptional();
    }

    /**
     * RFC 3339, in the future: the entry stops opening anything then.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> expiresAt() {
        return expiresAt.asOptional();
    }

    /**
     * A platform rule taken by reference (all its rules).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> platformRule() {
        return platformRule.asOptional();
    }

    /**
     * The {@code rule} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<EgressRuleDto> rule() {
        return rule.asOptional();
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
        OrganizationEgressEntryDto that = (OrganizationEgressEntryDto) o;
        return Objects.equals(applied, that.applied)
                && Objects.equals(expiresAt, that.expiresAt)
                && Objects.equals(platformRule, that.platformRule)
                && Objects.equals(rule, that.rule)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(applied, expiresAt, platformRule, rule, additionalProperties);
    }

    @Override
    public String toString() {
        return "OrganizationEgressEntryDto{"
                + "applied="
                + applied
                + ", expiresAt="
                + expiresAt
                + ", platformRule="
                + platformRule
                + ", rule="
                + rule
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link OrganizationEgressEntryDto}. */
    public static final class Builder {
        private JsonField<Boolean> applied = JsonField.missing();
        private JsonField<String> expiresAt = JsonField.missing();
        private JsonField<String> platformRule = JsonField.missing();
        private JsonField<EgressRuleDto> rule = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Absent keeps the stored flag of the same entry (a new entry: available).
         *
         * @param applied the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder applied(Boolean applied) {
            this.applied = JsonField.ofNullable(applied);
            return this;
        }

        /**
         * RFC 3339, in the future: the entry stops opening anything then.
         *
         * @param expiresAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder expiresAt(String expiresAt) {
            this.expiresAt = JsonField.ofNullable(expiresAt);
            return this;
        }

        /**
         * A platform rule taken by reference (all its rules).
         *
         * @param platformRule the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder platformRule(String platformRule) {
            this.platformRule = JsonField.ofNullable(platformRule);
            return this;
        }

        /**
         * The {@code rule} property.
         *
         * @param rule the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder rule(EgressRuleDto rule) {
            this.rule = JsonField.ofNullable(rule);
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
         * The {@code OrganizationEgressEntryDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public OrganizationEgressEntryDto build() {
            return new OrganizationEgressEntryDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code OrganizationEgressEntryDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static OrganizationEgressEntryDto fromJson(String json) {
        return Utils.parse(json, OrganizationEgressEntryDto.class);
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
