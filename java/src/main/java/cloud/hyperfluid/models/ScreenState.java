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
 * How a Screen looks in one situation, and how that situation is reached.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ScreenState {
    @JsonProperty("as")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> as = JsonField.missing();

    @JsonProperty("fail")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> fail = JsonField.missing();

    @JsonProperty("given")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> given = JsonField.missing();

    @JsonProperty("state")
    private String state;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ScreenState() {}

    private ScreenState(Builder builder) {
        this.as = builder.as;
        this.fail = builder.fail;
        this.given = builder.given;
        this.state = builder.state;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ScreenState}.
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
        builder.given = given;
        builder.state = state;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The Role id it is seen as (<code>read_only</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> as() {
        return as.asOptional();
    }

    /**
     * The API path that fails in this state.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> fail() {
        return fail.asOptional();
    }

    /**
     * The data it is shown with.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> given() {
        return given.asOptional();
    }

    /**
     * <code>default</code>, <code>empty</code>, <code>loading</code>, <code>error</code>, <code>
     * read_only</code> or a snake_case name.
     *
     * @return the value, never null
     */
    public String state() {
        return Utils.required(state, "state");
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
        ScreenState that = (ScreenState) o;
        return Objects.equals(as, that.as)
                && Objects.equals(fail, that.fail)
                && Objects.equals(given, that.given)
                && Objects.equals(state, that.state)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(as, fail, given, state, additionalProperties);
    }

    @Override
    public String toString() {
        return "ScreenState{"
                + "as="
                + as
                + ", fail="
                + fail
                + ", given="
                + given
                + ", state="
                + state
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ScreenState}. */
    public static final class Builder {
        private JsonField<String> as = JsonField.missing();
        private JsonField<String> fail = JsonField.missing();
        private JsonField<String> given = JsonField.missing();
        private String state;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The Role id it is seen as (<code>read_only</code>).
         *
         * @param as the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder as(String as) {
            this.as = JsonField.ofNullable(as);
            return this;
        }

        /**
         * The API path that fails in this state.
         *
         * @param fail the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder fail(String fail) {
            this.fail = JsonField.ofNullable(fail);
            return this;
        }

        /**
         * The data it is shown with.
         *
         * @param given the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder given(String given) {
            this.given = JsonField.ofNullable(given);
            return this;
        }

        /**
         * <code>default</code>, <code>empty</code>, <code>loading</code>, <code>error</code>,
         * <code>read_only</code> or a snake_case name.
         *
         * @param state the value
         * @return this builder
         */
        public Builder state(String state) {
            this.state = state;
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
         * The {@code ScreenState}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ScreenState build() {
            Utils.checkRequired(state, "state");
            return new ScreenState(this);
        }
    }

    /**
     * Parse {@code json} as {@code ScreenState}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ScreenState fromJson(String json) {
        return Utils.parse(json, ScreenState.class);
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
