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
 * A state of a Screen: how it is reached, its renders, its test and its findings.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DesignState {
    @JsonProperty("as")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> as = JsonField.missing();

    @JsonProperty("fail")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> fail = JsonField.missing();

    @JsonProperty("findings")
    private List<DesignFinding> findings;

    @JsonProperty("given")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> given = JsonField.missing();

    @JsonProperty("renders")
    private List<DesignRender> renders;

    @JsonProperty("state")
    private String state;

    @JsonProperty("test")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ScreenTest> test = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DesignState() {}

    private DesignState(Builder builder) {
        this.as = builder.as;
        this.fail = builder.fail;
        this.findings = Utils.copyList(builder.findings);
        this.given = builder.given;
        this.renders = Utils.copyList(builder.renders);
        this.state = builder.state;
        this.test = builder.test;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DesignState}.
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
        builder.as = as;
        builder.fail = fail;
        builder.findings = Utils.mutableList(findings);
        builder.given = given;
        builder.renders = Utils.mutableList(renders);
        builder.state = state;
        builder.test = test;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The Role it is seen as.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> as() {
        return as.asOptional();
    }

    /**
     * The {@code fail} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> fail() {
        return fail.asOptional();
    }

    /**
     * The {@code findings} property.
     *
     * @return the value, never null
     */
    public List<DesignFinding> findings() {
        return Utils.required(findings, "findings");
    }

    /**
     * The {@code given} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> given() {
        return given.asOptional();
    }

    /**
     * One per width the Screen renders at, widest first.
     *
     * @return the value, never null
     */
    public List<DesignRender> renders() {
        return Utils.required(renders, "renders");
    }

    /**
     * The {@code state} property.
     *
     * @return the value, never null
     */
    public String state() {
        return Utils.required(state, "state");
    }

    /**
     * The {@code test} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ScreenTest> test() {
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
        DesignState that = (DesignState) o;
        return Objects.equals(as, that.as)
                && Objects.equals(fail, that.fail)
                && Objects.equals(findings, that.findings)
                && Objects.equals(given, that.given)
                && Objects.equals(renders, that.renders)
                && Objects.equals(state, that.state)
                && Objects.equals(test, that.test)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(as, fail, findings, given, renders, state, test, additionalProperties);
    }

    @Override
    public String toString() {
        return "DesignState{"
                + "as="
                + as
                + ", fail="
                + fail
                + ", findings="
                + findings
                + ", given="
                + given
                + ", renders="
                + renders
                + ", state="
                + state
                + ", test="
                + test
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DesignState}. */
    public static final class Builder {
        private JsonField<String> as = JsonField.missing();
        private JsonField<String> fail = JsonField.missing();
        private List<DesignFinding> findings;
        private JsonField<String> given = JsonField.missing();
        private List<DesignRender> renders;
        private String state;
        private JsonField<ScreenTest> test = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The Role it is seen as.
         *
         * @param as the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder as(String as) {
            this.as = JsonField.ofNullable(as);
            return this;
        }

        /**
         * The {@code fail} property.
         *
         * @param fail the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder fail(String fail) {
            this.fail = JsonField.ofNullable(fail);
            return this;
        }

        /**
         * The {@code findings} property.
         *
         * @param findings the value
         * @return this builder
         */
        public Builder findings(List<DesignFinding> findings) {
            this.findings = Utils.mutableList(findings);
            return this;
        }

        /**
         * Adds an item to {@code findings}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addFindingsItem(DesignFinding item) {
            if (this.findings == null) {
                this.findings = new ArrayList<>();
            }
            this.findings.add(item);
            return this;
        }

        /**
         * The {@code given} property.
         *
         * @param given the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder given(String given) {
            this.given = JsonField.ofNullable(given);
            return this;
        }

        /**
         * One per width the Screen renders at, widest first.
         *
         * @param renders the value
         * @return this builder
         */
        public Builder renders(List<DesignRender> renders) {
            this.renders = Utils.mutableList(renders);
            return this;
        }

        /**
         * Adds an item to {@code renders}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRendersItem(DesignRender item) {
            if (this.renders == null) {
                this.renders = new ArrayList<>();
            }
            this.renders.add(item);
            return this;
        }

        /**
         * The {@code state} property.
         *
         * @param state the value
         * @return this builder
         */
        public Builder state(String state) {
            this.state = state;
            return this;
        }

        /**
         * The {@code test} property.
         *
         * @param test the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder test(ScreenTest test) {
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
         * The {@code DesignState}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DesignState build() {
            Utils.checkRequired(findings, "findings");
            Utils.checkRequired(renders, "renders");
            Utils.checkRequired(state, "state");
            return new DesignState(this);
        }
    }

    /**
     * Parse {@code json} as {@code DesignState}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DesignState fromJson(String json) {
        return Utils.parse(json, DesignState.class);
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
