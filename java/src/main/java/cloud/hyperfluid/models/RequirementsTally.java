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
 * The evidence a release holds for its Spec's Examples, counted from what was recorded, never
 * assumed. A count that was not recorded is absent (the console shows "—"), never 0 and never
 * "all".
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RequirementsTally {
    @JsonProperty("accepted_unchecked")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> acceptedUnchecked = JsonField.missing();

    @JsonProperty("checked_on_staging")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> checkedOnStaging = JsonField.missing();

    @JsonProperty("examples")
    private Integer examples;

    @JsonProperty("passing_on_staging")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> passingOnStaging = JsonField.missing();

    @JsonProperty("passing_tests")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> passingTests = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RequirementsTally() {}

    private RequirementsTally(Builder builder) {
        this.acceptedUnchecked = builder.acceptedUnchecked;
        this.checkedOnStaging = builder.checkedOnStaging;
        this.examples = builder.examples;
        this.passingOnStaging = builder.passingOnStaging;
        this.passingTests = builder.passingTests;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RequirementsTally}.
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
        builder.acceptedUnchecked = acceptedUnchecked;
        builder.checkedOnStaging = checkedOnStaging;
        builder.examples = examples;
        builder.passingOnStaging = passingOnStaging;
        builder.passingTests = passingTests;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Examples the sign-off accepted without a check; absent before the sign-off.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> acceptedUnchecked() {
        return acceptedUnchecked.asOptional();
    }

    /**
     * Examples a Staging check ran against this release, and how many of them passed; absent when
     * no run of this release was recorded.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> checkedOnStaging() {
        return checkedOnStaging.asOptional();
    }

    /**
     * The Examples of the Spec version the release is made of.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> examples() {
        return Optional.ofNullable(examples);
    }

    /**
     * The {@code passing_on_staging} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> passingOnStaging() {
        return passingOnStaging.asOptional();
    }

    /**
     * Examples with a passing test in the release's Build (W1-C binds tests to Examples; absent
     * until then).
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> passingTests() {
        return passingTests.asOptional();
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
        RequirementsTally that = (RequirementsTally) o;
        return Objects.equals(acceptedUnchecked, that.acceptedUnchecked)
                && Objects.equals(checkedOnStaging, that.checkedOnStaging)
                && Objects.equals(examples, that.examples)
                && Objects.equals(passingOnStaging, that.passingOnStaging)
                && Objects.equals(passingTests, that.passingTests)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                acceptedUnchecked,
                checkedOnStaging,
                examples,
                passingOnStaging,
                passingTests,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "RequirementsTally{"
                + "acceptedUnchecked="
                + acceptedUnchecked
                + ", checkedOnStaging="
                + checkedOnStaging
                + ", examples="
                + examples
                + ", passingOnStaging="
                + passingOnStaging
                + ", passingTests="
                + passingTests
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RequirementsTally}. */
    public static final class Builder {
        private JsonField<Integer> acceptedUnchecked = JsonField.missing();
        private JsonField<Integer> checkedOnStaging = JsonField.missing();
        private Integer examples;
        private JsonField<Integer> passingOnStaging = JsonField.missing();
        private JsonField<Integer> passingTests = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Examples the sign-off accepted without a check; absent before the sign-off.
         *
         * @param acceptedUnchecked the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder acceptedUnchecked(Integer acceptedUnchecked) {
            this.acceptedUnchecked = JsonField.ofNullable(acceptedUnchecked);
            return this;
        }

        /**
         * Examples a Staging check ran against this release, and how many of them passed; absent
         * when no run of this release was recorded.
         *
         * @param checkedOnStaging the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder checkedOnStaging(Integer checkedOnStaging) {
            this.checkedOnStaging = JsonField.ofNullable(checkedOnStaging);
            return this;
        }

        /**
         * The Examples of the Spec version the release is made of.
         *
         * @param examples the value
         * @return this builder
         */
        public Builder examples(Integer examples) {
            this.examples = examples;
            return this;
        }

        /**
         * The {@code passing_on_staging} property.
         *
         * @param passingOnStaging the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder passingOnStaging(Integer passingOnStaging) {
            this.passingOnStaging = JsonField.ofNullable(passingOnStaging);
            return this;
        }

        /**
         * Examples with a passing test in the release's Build (W1-C binds tests to Examples; absent
         * until then).
         *
         * @param passingTests the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder passingTests(Integer passingTests) {
            this.passingTests = JsonField.ofNullable(passingTests);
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
         * The {@code RequirementsTally}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RequirementsTally build() {
            return new RequirementsTally(this);
        }
    }

    /**
     * Parse {@code json} as {@code RequirementsTally}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RequirementsTally fromJson(String json) {
        return Utils.parse(json, RequirementsTally.class);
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
