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
public final class FunctionalSpec {
    @JsonProperty("access")
    private List<AccessEntry> access;

    @JsonProperty("examples")
    private List<Example> examples;

    @JsonProperty("needs")
    private List<Need> needs;

    @JsonProperty("purpose")
    private Purpose purpose;

    @JsonProperty("rules")
    private List<YggRule> rules;

    @JsonProperty("screens")
    private List<Screen> screens;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private FunctionalSpec() {}

    private FunctionalSpec(Builder builder) {
        this.access = Utils.copyList(builder.access);
        this.examples = Utils.copyList(builder.examples);
        this.needs = Utils.copyList(builder.needs);
        this.purpose = builder.purpose;
        this.rules = Utils.copyList(builder.rules);
        this.screens = Utils.copyList(builder.screens);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code FunctionalSpec}.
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
        builder.access = Utils.mutableList(access);
        builder.examples = Utils.mutableList(examples);
        builder.needs = Utils.mutableList(needs);
        builder.purpose = purpose;
        builder.rules = Utils.mutableList(rules);
        builder.screens = Utils.mutableList(screens);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code access} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<AccessEntry>> access() {
        return Optional.ofNullable(access);
    }

    /**
     * The {@code examples} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<Example>> examples() {
        return Optional.ofNullable(examples);
    }

    /**
     * The {@code needs} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<Need>> needs() {
        return Optional.ofNullable(needs);
    }

    /**
     * The {@code purpose} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Purpose> purpose() {
        return Optional.ofNullable(purpose);
    }

    /**
     * The {@code rules} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<YggRule>> rules() {
        return Optional.ofNullable(rules);
    }

    /**
     * The {@code screens} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<Screen>> screens() {
        return Optional.ofNullable(screens);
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
        FunctionalSpec that = (FunctionalSpec) o;
        return Objects.equals(access, that.access)
                && Objects.equals(examples, that.examples)
                && Objects.equals(needs, that.needs)
                && Objects.equals(purpose, that.purpose)
                && Objects.equals(rules, that.rules)
                && Objects.equals(screens, that.screens)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(access, examples, needs, purpose, rules, screens, additionalProperties);
    }

    @Override
    public String toString() {
        return "FunctionalSpec{"
                + "access="
                + access
                + ", examples="
                + examples
                + ", needs="
                + needs
                + ", purpose="
                + purpose
                + ", rules="
                + rules
                + ", screens="
                + screens
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link FunctionalSpec}. */
    public static final class Builder {
        private List<AccessEntry> access;
        private List<Example> examples;
        private List<Need> needs;
        private Purpose purpose;
        private List<YggRule> rules;
        private List<Screen> screens;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code access} property.
         *
         * @param access the value
         * @return this builder
         */
        public Builder access(List<AccessEntry> access) {
            this.access = Utils.mutableList(access);
            return this;
        }

        /**
         * Adds an item to {@code access}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAccessItem(AccessEntry item) {
            if (this.access == null) {
                this.access = new ArrayList<>();
            }
            this.access.add(item);
            return this;
        }

        /**
         * The {@code examples} property.
         *
         * @param examples the value
         * @return this builder
         */
        public Builder examples(List<Example> examples) {
            this.examples = Utils.mutableList(examples);
            return this;
        }

        /**
         * Adds an item to {@code examples}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addExamplesItem(Example item) {
            if (this.examples == null) {
                this.examples = new ArrayList<>();
            }
            this.examples.add(item);
            return this;
        }

        /**
         * The {@code needs} property.
         *
         * @param needs the value
         * @return this builder
         */
        public Builder needs(List<Need> needs) {
            this.needs = Utils.mutableList(needs);
            return this;
        }

        /**
         * Adds an item to {@code needs}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addNeedsItem(Need item) {
            if (this.needs == null) {
                this.needs = new ArrayList<>();
            }
            this.needs.add(item);
            return this;
        }

        /**
         * The {@code purpose} property.
         *
         * @param purpose the value
         * @return this builder
         */
        public Builder purpose(Purpose purpose) {
            this.purpose = purpose;
            return this;
        }

        /**
         * The {@code rules} property.
         *
         * @param rules the value
         * @return this builder
         */
        public Builder rules(List<YggRule> rules) {
            this.rules = Utils.mutableList(rules);
            return this;
        }

        /**
         * Adds an item to {@code rules}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRulesItem(YggRule item) {
            if (this.rules == null) {
                this.rules = new ArrayList<>();
            }
            this.rules.add(item);
            return this;
        }

        /**
         * The {@code screens} property.
         *
         * @param screens the value
         * @return this builder
         */
        public Builder screens(List<Screen> screens) {
            this.screens = Utils.mutableList(screens);
            return this;
        }

        /**
         * Adds an item to {@code screens}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addScreensItem(Screen item) {
            if (this.screens == null) {
                this.screens = new ArrayList<>();
            }
            this.screens.add(item);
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
         * The {@code FunctionalSpec}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public FunctionalSpec build() {
            return new FunctionalSpec(this);
        }
    }

    /**
     * Parse {@code json} as {@code FunctionalSpec}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static FunctionalSpec fromJson(String json) {
        return Utils.parse(json, FunctionalSpec.class);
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
