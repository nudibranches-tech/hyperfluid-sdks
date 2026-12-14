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
 * What the runs say about one Example of a Spec version.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ExampleState {
    @JsonProperty("check")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ExampleCheck> check = JsonField.missing();

    @JsonProperty("evidence")
    private ExampleEvidence evidence;

    @JsonProperty("id")
    private String id;

    @JsonProperty("release")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> release = JsonField.missing();

    @JsonProperty("state")
    private CheckState state;

    @JsonProperty("test")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ExampleTest> test = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ExampleState() {}

    private ExampleState(Builder builder) {
        this.check = builder.check;
        this.evidence = builder.evidence;
        this.id = builder.id;
        this.release = builder.release;
        this.state = builder.state;
        this.test = builder.test;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ExampleState}.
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
        builder.check = check;
        builder.evidence = evidence;
        builder.id = id;
        builder.release = release;
        builder.state = state;
        builder.test = test;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code check} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ExampleCheck> check() {
        return check.asOptional();
    }

    /**
     * The {@code evidence} property.
     *
     * @return the value, never null
     */
    public ExampleEvidence evidence() {
        return Utils.required(evidence, "evidence");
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
     * The release of Preview the run was made against.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> release() {
        return release.asOptional();
    }

    /**
     * The {@code state} property.
     *
     * @return the value, never null
     */
    public CheckState state() {
        return Utils.required(state, "state");
    }

    /**
     * The {@code test} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ExampleTest> test() {
        return test.asOptional();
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
        ExampleState that = (ExampleState) o;
        return Objects.equals(check, that.check)
                && Objects.equals(evidence, that.evidence)
                && Objects.equals(id, that.id)
                && Objects.equals(release, that.release)
                && Objects.equals(state, that.state)
                && Objects.equals(test, that.test)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(check, evidence, id, release, state, test, additionalProperties);
    }

    @Override
    public String toString() {
        return "ExampleState{"
                + "check="
                + check
                + ", evidence="
                + evidence
                + ", id="
                + id
                + ", release="
                + release
                + ", state="
                + state
                + ", test="
                + test
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ExampleState}. */
    public static final class Builder {
        private JsonField<ExampleCheck> check = JsonField.missing();
        private ExampleEvidence evidence;
        private String id;
        private JsonField<Integer> release = JsonField.missing();
        private CheckState state;
        private JsonField<ExampleTest> test = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code check} property.
         *
         * @param check the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder check(ExampleCheck check) {
            this.check = JsonField.ofNullable(check);
            return this;
        }

        /**
         * The {@code evidence} property.
         *
         * @param evidence the value
         * @return this builder
         */
        public Builder evidence(ExampleEvidence evidence) {
            this.evidence = evidence;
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
         * The release of Preview the run was made against.
         *
         * @param release the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder release(Integer release) {
            this.release = JsonField.ofNullable(release);
            return this;
        }

        /**
         * The {@code state} property.
         *
         * @param state the value
         * @return this builder
         */
        public Builder state(CheckState state) {
            this.state = state;
            return this;
        }

        /**
         * The {@code test} property.
         *
         * @param test the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder test(ExampleTest test) {
            this.test = JsonField.ofNullable(test);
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
         * The {@code ExampleState}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ExampleState build() {
            Utils.checkRequired(evidence, "evidence");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(state, "state");
            return new ExampleState(this);
        }
    }

    /**
     * Parse {@code json} as {@code ExampleState}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ExampleState fromJson(String json) {
        return Utils.parse(json, ExampleState.class);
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
