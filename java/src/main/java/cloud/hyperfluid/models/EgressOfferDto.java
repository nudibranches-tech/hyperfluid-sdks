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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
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
public final class EgressOfferDto {
    @JsonProperty("applied")
    private Boolean applied;

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("platform_rule")
    private String platformRule;

    @JsonProperty("rules")
    private List<EgressRuleDto> rules;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private EgressOfferDto() {}

    private EgressOfferDto(Builder builder) {
        this.applied = builder.applied;
        this.description = builder.description;
        this.platformRule = builder.platformRule;
        this.rules = Utils.copyList(builder.rules);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code EgressOfferDto}.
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
        builder.description = description;
        builder.platformRule = platformRule;
        builder.rules = Utils.mutableList(rules);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code applied} property.
     *
     * @return the value, never null
     */
    public Boolean applied() {
        return Utils.required(applied, "applied");
    }

    /**
     * The {@code description} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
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
     * The {@code rules} property.
     *
     * @return the value, never null
     */
    public List<EgressRuleDto> rules() {
        return Utils.required(rules, "rules");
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
        EgressOfferDto that = (EgressOfferDto) o;
        return Objects.equals(applied, that.applied)
                && Objects.equals(description, that.description)
                && Objects.equals(platformRule, that.platformRule)
                && Objects.equals(rules, that.rules)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(applied, description, platformRule, rules, additionalProperties);
    }

    @Override
    public String toString() {
        return "EgressOfferDto{"
                + "applied="
                + applied
                + ", description="
                + description
                + ", platformRule="
                + platformRule
                + ", rules="
                + rules
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link EgressOfferDto}. */
    public static final class Builder {
        private Boolean applied;
        private JsonField<String> description = JsonField.missing();
        private String platformRule;
        private List<EgressRuleDto> rules;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code applied} property.
         *
         * @param applied the value
         * @return this builder
         */
        public Builder applied(Boolean applied) {
            this.applied = applied;
            return this;
        }

        /**
         * The {@code description} property.
         *
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
            return this;
        }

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
         * The {@code rules} property.
         *
         * @param rules the value
         * @return this builder
         */
        public Builder rules(List<EgressRuleDto> rules) {
            this.rules = Utils.mutableList(rules);
            return this;
        }

        /**
         * Adds an item to {@code rules}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRulesItem(EgressRuleDto item) {
            if (this.rules == null) {
                this.rules = new ArrayList<>();
            }
            this.rules.add(item);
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
         * The {@code EgressOfferDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public EgressOfferDto build() {
            Utils.checkRequired(applied, "applied");
            Utils.checkRequired(platformRule, "platform_rule");
            Utils.checkRequired(rules, "rules");
            return new EgressOfferDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code EgressOfferDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static EgressOfferDto fromJson(String json) {
        return Utils.parse(json, EgressOfferDto.class);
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
