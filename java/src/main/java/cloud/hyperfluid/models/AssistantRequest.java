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
 * A natural-language question about the org's ontology. The assistant is grounded ONLY on the
 * semantic definitions (object types, properties, links, actions) — pure console-DB metadata, no
 * Trino — so it can answer "how do Patient and Encounter relate?" or "what can I do to an
 * Encounter?" and point the user at the right object type / action to open next. It resolves no
 * instances itself; navigating to real rows stays the (JWT-governed) instance layer's job.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AssistantRequest {
    @JsonProperty("model")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> model = JsonField.missing();

    @JsonProperty("question")
    private String question;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AssistantRequest() {}

    private AssistantRequest(Builder builder) {
        this.model = builder.model;
        this.question = builder.question;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AssistantRequest}.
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
        builder.model = model;
        builder.question = question;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Model override, same contract as [<code>GenerateOntologyRequest::model</code>]; <code>None
     * </code> uses the deployment's configured copilot model.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> model() {
        return model.asOptional();
    }

    /**
     * The {@code question} property.
     *
     * @return the value, never null
     */
    public String question() {
        return Utils.required(question, "question");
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
        AssistantRequest that = (AssistantRequest) o;
        return Objects.equals(model, that.model)
                && Objects.equals(question, that.question)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(model, question, additionalProperties);
    }

    @Override
    public String toString() {
        return "AssistantRequest{"
                + "model="
                + model
                + ", question="
                + question
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AssistantRequest}. */
    public static final class Builder {
        private JsonField<String> model = JsonField.missing();
        private String question;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Model override, same contract as [<code>GenerateOntologyRequest::model</code>]; <code>
         * None</code> uses the deployment's configured copilot model.
         *
         * @param model the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder model(String model) {
            this.model = JsonField.ofNullable(model);
            return this;
        }

        /**
         * The {@code question} property.
         *
         * @param question the value
         * @return this builder
         */
        public Builder question(String question) {
            this.question = question;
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
         * The {@code AssistantRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AssistantRequest build() {
            Utils.checkRequired(question, "question");
            return new AssistantRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code AssistantRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AssistantRequest fromJson(String json) {
        return Utils.parse(json, AssistantRequest.class);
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
