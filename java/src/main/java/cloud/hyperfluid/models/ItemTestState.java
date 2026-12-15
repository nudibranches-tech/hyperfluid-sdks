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
 * What the tests of a Build say about one Spec item.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ItemTestState {
    @JsonProperty("key")
    private String key;

    @JsonProperty("state")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<BuildTestState> state = JsonField.missing();

    @JsonProperty("test")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> test = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ItemTestState() {}

    private ItemTestState(Builder builder) {
        this.key = builder.key;
        this.state = builder.state;
        this.test = builder.test;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ItemTestState}.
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
        builder.key = key;
        builder.state = state;
        builder.test = test;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>&lt;node&gt;/&lt;kind&gt;/&lt;id&gt;</code>.
     *
     * @return the value, never null
     */
    public String key() {
        return Utils.required(key, "key");
    }

    /**
     * The {@code state} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<BuildTestState> state() {
        return state.asOptional();
    }

    /**
     * The first test that says so.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> test() {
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
        ItemTestState that = (ItemTestState) o;
        return Objects.equals(key, that.key)
                && Objects.equals(state, that.state)
                && Objects.equals(test, that.test)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(key, state, test, additionalProperties);
    }

    @Override
    public String toString() {
        return "ItemTestState{"
                + "key="
                + key
                + ", state="
                + state
                + ", test="
                + test
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ItemTestState}. */
    public static final class Builder {
        private String key;
        private JsonField<BuildTestState> state = JsonField.missing();
        private JsonField<String> test = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>&lt;node&gt;/&lt;kind&gt;/&lt;id&gt;</code>.
         *
         * @param key the value
         * @return this builder
         */
        public Builder key(String key) {
            this.key = key;
            return this;
        }

        /**
         * The {@code state} property.
         *
         * @param state the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder state(BuildTestState state) {
            this.state = JsonField.ofNullable(state);
            return this;
        }

        /**
         * The first test that says so.
         *
         * @param test the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder test(String test) {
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
         * The {@code ItemTestState}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ItemTestState build() {
            Utils.checkRequired(key, "key");
            return new ItemTestState(this);
        }
    }

    /**
     * Parse {@code json} as {@code ItemTestState}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ItemTestState fromJson(String json) {
        return Utils.parse(json, ItemTestState.class);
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
