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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Example {
    @JsonProperty("given")
    private String given;

    @JsonProperty("id")
    private String id;

    @JsonProperty("need")
    private String need;

    @JsonProperty("rules")
    private List<String> rules;

    @JsonProperty("then")
    private String then;

    @JsonProperty("when")
    private String when;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Example() {}

    private Example(Builder builder) {
        this.given = builder.given;
        this.id = builder.id;
        this.need = builder.need;
        this.rules = Utils.copyList(builder.rules);
        this.then = builder.then;
        this.when = builder.when;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Example}.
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
        builder.given = given;
        builder.id = id;
        builder.need = need;
        builder.rules = Utils.mutableList(rules);
        builder.then = then;
        builder.when = when;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code given} property.
     *
     * @return the value, never null
     */
    public String given() {
        return Utils.required(given, "given");
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * The need this example shows.
     *
     * @return the value, never null
     */
    public String need() {
        return Utils.required(need, "need");
    }

    /**
     * The rules it exercises.
     *
     * @return the value, never null
     */
    public List<String> rules() {
        return Utils.required(rules, "rules");
    }

    /**
     * The {@code then} property.
     *
     * @return the value, never null
     */
    public String then() {
        return Utils.required(then, "then");
    }

    /**
     * The {@code when} property.
     *
     * @return the value, never null
     */
    public String when() {
        return Utils.required(when, "when");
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
        Example that = (Example) o;
        return Objects.equals(given, that.given)
                && Objects.equals(id, that.id)
                && Objects.equals(need, that.need)
                && Objects.equals(rules, that.rules)
                && Objects.equals(then, that.then)
                && Objects.equals(when, that.when)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(given, id, need, rules, then, when, additionalProperties);
    }

    @Override
    public String toString() {
        return "Example{"
                + "given="
                + given
                + ", id="
                + id
                + ", need="
                + need
                + ", rules="
                + rules
                + ", then="
                + then
                + ", when="
                + when
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Example}. */
    public static final class Builder {
        private String given;
        private String id;
        private String need;
        private List<String> rules;
        private String then;
        private String when;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code given} property.
         *
         * @param given the value
         * @return this builder
         */
        public Builder given(String given) {
            this.given = given;
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * The need this example shows.
         *
         * @param need the value
         * @return this builder
         */
        public Builder need(String need) {
            this.need = need;
            return this;
        }

        /**
         * The rules it exercises.
         *
         * @param rules the value
         * @return this builder
         */
        public Builder rules(List<String> rules) {
            this.rules = Utils.mutableList(rules);
            return this;
        }

        /**
         * Adds an item to {@code rules}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRulesItem(String item) {
            if (this.rules == null) {
                this.rules = new ArrayList<>();
            }
            this.rules.add(item);
            return this;
        }

        /**
         * The {@code then} property.
         *
         * @param then the value
         * @return this builder
         */
        public Builder then(String then) {
            this.then = then;
            return this;
        }

        /**
         * The {@code when} property.
         *
         * @param when the value
         * @return this builder
         */
        public Builder when(String when) {
            this.when = when;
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
         * The {@code Example}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Example build() {
            Utils.checkRequired(given, "given");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(need, "need");
            Utils.checkRequired(rules, "rules");
            Utils.checkRequired(then, "then");
            Utils.checkRequired(when, "when");
            return new Example(this);
        }
    }

    /**
     * Parse {@code json} as {@code Example}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static Example fromJson(String json) {
        return Utils.parse(json, Example.class);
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
