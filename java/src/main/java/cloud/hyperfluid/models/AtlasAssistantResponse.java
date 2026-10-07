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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AtlasAssistantResponse {
    @JsonProperty("answer")
    private String answer;

    @JsonProperty("model")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> model = JsonField.missing();

    @JsonProperty("sources")
    private List<AtlasAssistantSource> sources;

    @JsonProperty("status")
    private AtlasAssistantStatus status;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AtlasAssistantResponse() {}

    private AtlasAssistantResponse(Builder builder) {
        this.answer = builder.answer;
        this.model = builder.model;
        this.sources = Utils.copyList(builder.sources);
        this.status = builder.status;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AtlasAssistantResponse}.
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
        builder.answer = answer;
        builder.model = model;
        builder.sources = Utils.mutableList(sources);
        builder.status = status;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code answer} property.
     *
     * @return the value, never null
     */
    public String answer() {
        return Utils.required(answer, "answer");
    }

    /**
     * The {@code model} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> model() {
        return model.asOptional();
    }

    /**
     * The {@code sources} property.
     *
     * @return the value, never null
     */
    public List<AtlasAssistantSource> sources() {
        return Utils.required(sources, "sources");
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public AtlasAssistantStatus status() {
        return Utils.required(status, "status");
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
        AtlasAssistantResponse that = (AtlasAssistantResponse) o;
        return Objects.equals(answer, that.answer)
                && Objects.equals(model, that.model)
                && Objects.equals(sources, that.sources)
                && Objects.equals(status, that.status)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(answer, model, sources, status, additionalProperties);
    }

    @Override
    public String toString() {
        return "AtlasAssistantResponse{"
                + "answer="
                + answer
                + ", model="
                + model
                + ", sources="
                + sources
                + ", status="
                + status
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AtlasAssistantResponse}. */
    public static final class Builder {
        private String answer;
        private JsonField<String> model = JsonField.missing();
        private List<AtlasAssistantSource> sources;
        private AtlasAssistantStatus status;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code answer} property.
         *
         * @param answer the value
         * @return this builder
         */
        public Builder answer(String answer) {
            this.answer = answer;
            return this;
        }

        /**
         * The {@code model} property.
         *
         * @param model the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder model(String model) {
            this.model = JsonField.ofNullable(model);
            return this;
        }

        /**
         * The {@code sources} property.
         *
         * @param sources the value
         * @return this builder
         */
        public Builder sources(List<AtlasAssistantSource> sources) {
            this.sources = Utils.mutableList(sources);
            return this;
        }

        /**
         * Adds an item to {@code sources}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addSourcesItem(AtlasAssistantSource item) {
            if (this.sources == null) {
                this.sources = new ArrayList<>();
            }
            this.sources.add(item);
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(AtlasAssistantStatus status) {
            this.status = status;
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
         * The {@code AtlasAssistantResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AtlasAssistantResponse build() {
            Utils.checkRequired(answer, "answer");
            Utils.checkRequired(sources, "sources");
            Utils.checkRequired(status, "status");
            return new AtlasAssistantResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code AtlasAssistantResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AtlasAssistantResponse fromJson(String json) {
        return Utils.parse(json, AtlasAssistantResponse.class);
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
