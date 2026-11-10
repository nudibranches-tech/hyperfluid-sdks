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
public final class DecisionResponse {
    @JsonProperty("answers")
    private List<DecisionAnswer> answers;

    @JsonProperty("id")
    private String id;

    @JsonProperty("model")
    private String model;

    @JsonProperty("object")
    private String object;

    @JsonProperty("usage")
    private DecisionUsage usage;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DecisionResponse() {}

    private DecisionResponse(Builder builder) {
        this.answers = Utils.copyList(builder.answers);
        this.id = builder.id;
        this.model = builder.model;
        this.object = builder.object;
        this.usage = builder.usage;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DecisionResponse}.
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
        builder.answers = Utils.mutableList(answers);
        builder.id = id;
        builder.model = model;
        builder.object = object;
        builder.usage = usage;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * One per question, in request order.
     *
     * @return the value, never null
     */
    public List<DecisionAnswer> answers() {
        return Utils.required(answers, "answers");
    }

    /**
     * <code>dec-&lt;uuid v4&gt;</code> (the gateway request id).
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * The name the caller addressed (flavor or model).
     *
     * @return the value, never null
     */
    public String model() {
        return Utils.required(model, "model");
    }

    /**
     * Always <code>decision</code>.
     *
     * @return the value, never null
     */
    public String object() {
        return Utils.required(object, "object");
    }

    /**
     * The {@code usage} property.
     *
     * @return the value, never null
     */
    public DecisionUsage usage() {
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
        DecisionResponse that = (DecisionResponse) o;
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
        return "DecisionResponse{"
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

    /** Builds {@link DecisionResponse}. */
    public static final class Builder {
        private List<DecisionAnswer> answers;
        private String id;
        private String model;
        private String object;
        private DecisionUsage usage;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * One per question, in request order.
         *
         * @param answers the value
         * @return this builder
         */
        public Builder answers(List<DecisionAnswer> answers) {
            this.answers = Utils.mutableList(answers);
            return this;
        }

        /**
         * Adds an item to {@code answers}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAnswersItem(DecisionAnswer item) {
            if (this.answers == null) {
                this.answers = new ArrayList<>();
            }
            this.answers.add(item);
            return this;
        }

        /**
         * <code>dec-&lt;uuid v4&gt;</code> (the gateway request id).
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * The name the caller addressed (flavor or model).
         *
         * @param model the value
         * @return this builder
         */
        public Builder model(String model) {
            this.model = model;
            return this;
        }

        /**
         * Always <code>decision</code>.
         *
         * @param object the value
         * @return this builder
         */
        public Builder object(String object) {
            this.object = object;
            return this;
        }

        /**
         * The {@code usage} property.
         *
         * @param usage the value
         * @return this builder
         */
        public Builder usage(DecisionUsage usage) {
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
         * The {@code DecisionResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DecisionResponse build() {
            Utils.checkRequired(answers, "answers");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(model, "model");
            Utils.checkRequired(object, "object");
            Utils.checkRequired(usage, "usage");
            return new DecisionResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code DecisionResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DecisionResponse fromJson(String json) {
        return Utils.parse(json, DecisionResponse.class);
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
