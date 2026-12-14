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

/**
 * What a version needs before it is put in use, and the facts it was read from. <code>needed</code>
 * empty: no approval needed.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RulesEvaluation {
    @JsonProperty("facts")
    private VersionFacts facts;

    @JsonProperty("in_use")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<InUseVersion> inUse = JsonField.missing();

    @JsonProperty("needed")
    private List<NeededApproval> needed;

    @JsonProperty("partial")
    private Boolean partial;

    @JsonProperty("rules")
    private List<RuleRef> rules;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RulesEvaluation() {}

    private RulesEvaluation(Builder builder) {
        this.facts = builder.facts;
        this.inUse = builder.inUse;
        this.needed = Utils.copyList(builder.needed);
        this.partial = builder.partial;
        this.rules = Utils.copyList(builder.rules);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RulesEvaluation}.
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
        builder.facts = facts;
        builder.inUse = inUse;
        builder.needed = Utils.mutableList(needed);
        builder.partial = partial;
        builder.rules = Utils.mutableList(rules);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code facts} property.
     *
     * @return the value, never null
     */
    public VersionFacts facts() {
        return Utils.required(facts, "facts");
    }

    /**
     * The {@code in_use} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<InUseVersion> inUse() {
        return inUse.asOptional();
    }

    /**
     * The {@code needed} property.
     *
     * @return the value, never null
     */
    public List<NeededApproval> needed() {
        return Utils.required(needed, "needed");
    }

    /**
     * The organization's models could not be read: every model counts as outside, so the evaluation
     * may ask more than it would.
     *
     * @return the value, never null
     */
    public Boolean partial() {
        return Utils.required(partial, "partial");
    }

    /**
     * The rules evaluated (the enabled ones), at their versions.
     *
     * @return the value, never null
     */
    public List<RuleRef> rules() {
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
        RulesEvaluation that = (RulesEvaluation) o;
        return Objects.equals(facts, that.facts)
                && Objects.equals(inUse, that.inUse)
                && Objects.equals(needed, that.needed)
                && Objects.equals(partial, that.partial)
                && Objects.equals(rules, that.rules)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(facts, inUse, needed, partial, rules, additionalProperties);
    }

    @Override
    public String toString() {
        return "RulesEvaluation{"
                + "facts="
                + facts
                + ", inUse="
                + inUse
                + ", needed="
                + needed
                + ", partial="
                + partial
                + ", rules="
                + rules
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RulesEvaluation}. */
    public static final class Builder {
        private VersionFacts facts;
        private JsonField<InUseVersion> inUse = JsonField.missing();
        private List<NeededApproval> needed;
        private Boolean partial;
        private List<RuleRef> rules;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code facts} property.
         *
         * @param facts the value
         * @return this builder
         */
        public Builder facts(VersionFacts facts) {
            this.facts = facts;
            return this;
        }

        /**
         * The {@code in_use} property.
         *
         * @param inUse the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder inUse(InUseVersion inUse) {
            this.inUse = JsonField.ofNullable(inUse);
            return this;
        }

        /**
         * The {@code needed} property.
         *
         * @param needed the value
         * @return this builder
         */
        public Builder needed(List<NeededApproval> needed) {
            this.needed = Utils.mutableList(needed);
            return this;
        }

        /**
         * Adds an item to {@code needed}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addNeededItem(NeededApproval item) {
            if (this.needed == null) {
                this.needed = new ArrayList<>();
            }
            this.needed.add(item);
            return this;
        }

        /**
         * The organization's models could not be read: every model counts as outside, so the
         * evaluation may ask more than it would.
         *
         * @param partial the value
         * @return this builder
         */
        public Builder partial(Boolean partial) {
            this.partial = partial;
            return this;
        }

        /**
         * The rules evaluated (the enabled ones), at their versions.
         *
         * @param rules the value
         * @return this builder
         */
        public Builder rules(List<RuleRef> rules) {
            this.rules = Utils.mutableList(rules);
            return this;
        }

        /**
         * Adds an item to {@code rules}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRulesItem(RuleRef item) {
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
         * The {@code RulesEvaluation}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RulesEvaluation build() {
            Utils.checkRequired(facts, "facts");
            Utils.checkRequired(needed, "needed");
            Utils.checkRequired(partial, "partial");
            Utils.checkRequired(rules, "rules");
            return new RulesEvaluation(this);
        }
    }

    /**
     * Parse {@code json} as {@code RulesEvaluation}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RulesEvaluation fromJson(String json) {
        return Utils.parse(json, RulesEvaluation.class);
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
