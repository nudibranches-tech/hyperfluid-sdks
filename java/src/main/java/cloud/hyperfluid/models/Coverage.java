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
 * "Examples passing p / n": how many Examples the latest evidence at the Spec version (the
 * version's Build tests and the Staging checks) passes, fails, or never ran; beside it, the Rules
 * no Example exercises and no hook enforces, and the Access entries nothing enforces.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Coverage {
    @JsonProperty("access_not_enforced")
    private Integer accessNotEnforced;

    @JsonProperty("examples")
    private Integer examples;

    @JsonProperty("failing")
    private Integer failing;

    @JsonProperty("not_tested")
    private Integer notTested;

    @JsonProperty("passing")
    private Integer passing;

    @JsonProperty("rules_not_covered")
    private Integer rulesNotCovered;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Coverage() {}

    private Coverage(Builder builder) {
        this.accessNotEnforced = builder.accessNotEnforced;
        this.examples = builder.examples;
        this.failing = builder.failing;
        this.notTested = builder.notTested;
        this.passing = builder.passing;
        this.rulesNotCovered = builder.rulesNotCovered;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Coverage}.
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
        builder.accessNotEnforced = accessNotEnforced;
        builder.examples = examples;
        builder.failing = failing;
        builder.notTested = notTested;
        builder.passing = passing;
        builder.rulesNotCovered = rulesNotCovered;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code access_not_enforced} property.
     *
     * @return the value, never null
     */
    public Integer accessNotEnforced() {
        return Utils.required(accessNotEnforced, "access_not_enforced");
    }

    /**
     * The {@code examples} property.
     *
     * @return the value, never null
     */
    public Integer examples() {
        return Utils.required(examples, "examples");
    }

    /**
     * The {@code failing} property.
     *
     * @return the value, never null
     */
    public Integer failing() {
        return Utils.required(failing, "failing");
    }

    /**
     * The {@code not_tested} property.
     *
     * @return the value, never null
     */
    public Integer notTested() {
        return Utils.required(notTested, "not_tested");
    }

    /**
     * The {@code passing} property.
     *
     * @return the value, never null
     */
    public Integer passing() {
        return Utils.required(passing, "passing");
    }

    /**
     * The {@code rules_not_covered} property.
     *
     * @return the value, never null
     */
    public Integer rulesNotCovered() {
        return Utils.required(rulesNotCovered, "rules_not_covered");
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
        Coverage that = (Coverage) o;
        return Objects.equals(accessNotEnforced, that.accessNotEnforced)
                && Objects.equals(examples, that.examples)
                && Objects.equals(failing, that.failing)
                && Objects.equals(notTested, that.notTested)
                && Objects.equals(passing, that.passing)
                && Objects.equals(rulesNotCovered, that.rulesNotCovered)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                accessNotEnforced,
                examples,
                failing,
                notTested,
                passing,
                rulesNotCovered,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "Coverage{"
                + "accessNotEnforced="
                + accessNotEnforced
                + ", examples="
                + examples
                + ", failing="
                + failing
                + ", notTested="
                + notTested
                + ", passing="
                + passing
                + ", rulesNotCovered="
                + rulesNotCovered
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Coverage}. */
    public static final class Builder {
        private Integer accessNotEnforced;
        private Integer examples;
        private Integer failing;
        private Integer notTested;
        private Integer passing;
        private Integer rulesNotCovered;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code access_not_enforced} property.
         *
         * @param accessNotEnforced the value
         * @return this builder
         */
        public Builder accessNotEnforced(Integer accessNotEnforced) {
            this.accessNotEnforced = accessNotEnforced;
            return this;
        }

        /**
         * The {@code examples} property.
         *
         * @param examples the value
         * @return this builder
         */
        public Builder examples(Integer examples) {
            this.examples = examples;
            return this;
        }

        /**
         * The {@code failing} property.
         *
         * @param failing the value
         * @return this builder
         */
        public Builder failing(Integer failing) {
            this.failing = failing;
            return this;
        }

        /**
         * The {@code not_tested} property.
         *
         * @param notTested the value
         * @return this builder
         */
        public Builder notTested(Integer notTested) {
            this.notTested = notTested;
            return this;
        }

        /**
         * The {@code passing} property.
         *
         * @param passing the value
         * @return this builder
         */
        public Builder passing(Integer passing) {
            this.passing = passing;
            return this;
        }

        /**
         * The {@code rules_not_covered} property.
         *
         * @param rulesNotCovered the value
         * @return this builder
         */
        public Builder rulesNotCovered(Integer rulesNotCovered) {
            this.rulesNotCovered = rulesNotCovered;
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
         * The {@code Coverage}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Coverage build() {
            Utils.checkRequired(accessNotEnforced, "access_not_enforced");
            Utils.checkRequired(examples, "examples");
            Utils.checkRequired(failing, "failing");
            Utils.checkRequired(notTested, "not_tested");
            Utils.checkRequired(passing, "passing");
            Utils.checkRequired(rulesNotCovered, "rules_not_covered");
            return new Coverage(this);
        }
    }

    /**
     * Parse {@code json} as {@code Coverage}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static Coverage fromJson(String json) {
        return Utils.parse(json, Coverage.class);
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
