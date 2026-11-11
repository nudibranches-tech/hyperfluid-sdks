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
 * TypeSafe's <code>SystemOneRequest</code>: named questions about one state.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SystemOneRequest {
    @JsonProperty("assets")
    private Object assets;

    @JsonProperty("model")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> model = JsonField.missing();

    @JsonProperty("questions")
    private Map<String, SystemOneQuestion> questions;

    @JsonProperty("state")
    private Object state;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SystemOneRequest() {}

    private SystemOneRequest(Builder builder) {
        this.assets = builder.assets;
        this.model = builder.model;
        this.questions = Utils.copyMap(builder.questions);
        this.state = builder.state;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SystemOneRequest}.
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
        builder.assets = assets;
        builder.model = model;
        builder.questions = Utils.mutableMap(questions);
        builder.state = state;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Not supported: a request carrying assets is refused.
     *
     * @return the value, empty when unset
     */
    public Optional<Object> assets() {
        return Optional.ofNullable(assets);
    }

    /**
     * Required on the org-scoped surface; ignored on per-model routes.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> model() {
        return model.asOptional();
    }

    /**
     * Question name → question, asked and answered in this order.
     *
     * @return the value, never null
     */
    public Map<String, SystemOneQuestion> questions() {
        return Utils.required(questions, "questions");
    }

    /**
     * A string, or an object or array sent to the model as its JSON text.
     *
     * @return the value, never null
     */
    public Object state() {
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
        SystemOneRequest that = (SystemOneRequest) o;
        return Objects.equals(assets, that.assets)
                && Objects.equals(model, that.model)
                && Objects.equals(questions, that.questions)
                && Objects.equals(state, that.state)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(assets, model, questions, state, additionalProperties);
    }

    @Override
    public String toString() {
        return "SystemOneRequest{"
                + "assets="
                + assets
                + ", model="
                + model
                + ", questions="
                + questions
                + ", state="
                + state
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SystemOneRequest}. */
    public static final class Builder {
        private Object assets;
        private JsonField<String> model = JsonField.missing();
        private Map<String, SystemOneQuestion> questions;
        private Object state;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Not supported: a request carrying assets is refused.
         *
         * @param assets the value
         * @return this builder
         */
        public Builder assets(Object assets) {
            this.assets = assets;
            return this;
        }

        /**
         * Required on the org-scoped surface; ignored on per-model routes.
         *
         * @param model the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder model(String model) {
            this.model = JsonField.ofNullable(model);
            return this;
        }

        /**
         * Question name → question, asked and answered in this order.
         *
         * @param questions the value
         * @return this builder
         */
        public Builder questions(Map<String, SystemOneQuestion> questions) {
            this.questions = Utils.mutableMap(questions);
            return this;
        }

        /**
         * Puts an entry in {@code questions}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putQuestionsItem(String key, SystemOneQuestion item) {
            if (this.questions == null) {
                this.questions = new LinkedHashMap<>();
            }
            this.questions.put(key, item);
            return this;
        }

        /**
         * A string, or an object or array sent to the model as its JSON text.
         *
         * @param state the value
         * @return this builder
         */
        public Builder state(Object state) {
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
         * The {@code SystemOneRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SystemOneRequest build() {
            Utils.checkRequired(questions, "questions");
            Utils.checkRequired(state, "state");
            return new SystemOneRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code SystemOneRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SystemOneRequest fromJson(String json) {
        return Utils.parse(json, SystemOneRequest.class);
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
