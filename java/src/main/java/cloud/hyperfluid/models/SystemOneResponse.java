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
 * TypeSafe's <code>SystemOneResponse</code>, plus Hyperfluid's <code>id</code>, <code>object</code>
 * and <code>usage.decisions</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SystemOneResponse {
    @JsonProperty("answers")
    private Map<String, SystemOneAnswer> answers;

    @JsonProperty("id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> id = JsonField.missing();

    @JsonProperty("model")
    private String model;

    @JsonProperty("object")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> object = JsonField.missing();

    @JsonProperty("usage")
    private SystemOneUsage usage;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SystemOneResponse() {}

    private SystemOneResponse(Builder builder) {
        this.answers = Utils.copyMap(builder.answers);
        this.id = builder.id;
        this.model = builder.model;
        this.object = builder.object;
        this.usage = builder.usage;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SystemOneResponse}.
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
        builder.answers = Utils.mutableMap(answers);
        builder.id = id;
        builder.model = model;
        builder.object = object;
        builder.usage = usage;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Keyed by question name, in request order.
     *
     * @return the value, never null
     */
    public Map<String, SystemOneAnswer> answers() {
        return Utils.required(answers, "answers");
    }

    /**
     * Hyperfluid: <code>dec-&lt;uuid v4&gt;</code>, the gateway request id.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> id() {
        return id.asOptional();
    }

    /**
     * The {@code model} property.
     *
     * @return the value, never null
     */
    public String model() {
        return Utils.required(model, "model");
    }

    /**
     * Hyperfluid: always <code>decision</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> object() {
        return object.asOptional();
    }

    /**
     * The {@code usage} property.
     *
     * @return the value, never null
     */
    public SystemOneUsage usage() {
        return Utils.required(usage, "usage");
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
        SystemOneResponse that = (SystemOneResponse) o;
        return Objects.equals(answers, that.answers)
                && Objects.equals(id, that.id)
                && Objects.equals(model, that.model)
                && Objects.equals(object, that.object)
                && Objects.equals(usage, that.usage)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(answers, id, model, object, usage, additionalProperties);
    }

    @Override
    public String toString() {
        return "SystemOneResponse{"
                + "answers="
                + answers
                + ", id="
                + id
                + ", model="
                + model
                + ", object="
                + object
                + ", usage="
                + usage
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SystemOneResponse}. */
    public static final class Builder {
        private Map<String, SystemOneAnswer> answers;
        private JsonField<String> id = JsonField.missing();
        private String model;
        private JsonField<String> object = JsonField.missing();
        private SystemOneUsage usage;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Keyed by question name, in request order.
         *
         * @param answers the value
         * @return this builder
         */
        public Builder answers(Map<String, SystemOneAnswer> answers) {
            this.answers = Utils.mutableMap(answers);
            return this;
        }

        /**
         * Puts an entry in {@code answers}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putAnswersItem(String key, SystemOneAnswer item) {
            if (this.answers == null) {
                this.answers = new LinkedHashMap<>();
            }
            this.answers.put(key, item);
            return this;
        }

        /**
         * Hyperfluid: <code>dec-&lt;uuid v4&gt;</code>, the gateway request id.
         *
         * @param id the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder id(String id) {
            this.id = JsonField.ofNullable(id);
            return this;
        }

        /**
         * The {@code model} property.
         *
         * @param model the value
         * @return this builder
         */
        public Builder model(String model) {
            this.model = model;
            return this;
        }

        /**
         * Hyperfluid: always <code>decision</code>.
         *
         * @param object the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder object(String object) {
            this.object = JsonField.ofNullable(object);
            return this;
        }

        /**
         * The {@code usage} property.
         *
         * @param usage the value
         * @return this builder
         */
        public Builder usage(SystemOneUsage usage) {
            this.usage = usage;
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
         * The {@code SystemOneResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SystemOneResponse build() {
            Utils.checkRequired(answers, "answers");
            Utils.checkRequired(model, "model");
            Utils.checkRequired(usage, "usage");
            return new SystemOneResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code SystemOneResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SystemOneResponse fromJson(String json) {
        return Utils.parse(json, SystemOneResponse.class);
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
