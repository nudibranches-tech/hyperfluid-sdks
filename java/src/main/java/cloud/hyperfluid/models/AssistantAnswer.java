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
import java.util.Optional;

/**
 * The assistant's grounded answer plus machine-usable pointers the UI turns into one-click chips:
 * <code>suggested_object_types</code>/<code>suggested_actions</code> are <code>api_name</code>s
 * that MUST exist in the model (the server drops any the LLM invents before returning — same
 * defence-in-depth posture as <code>sanitize_proposal</code>).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AssistantAnswer {
    @JsonProperty("answer")
    private String answer;

    @JsonProperty("suggested_actions")
    private List<String> suggestedActions;

    @JsonProperty("suggested_object_types")
    private List<String> suggestedObjectTypes;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AssistantAnswer() {}

    private AssistantAnswer(Builder builder) {
        this.answer = builder.answer;
        this.suggestedActions = Utils.copyList(builder.suggestedActions);
        this.suggestedObjectTypes = Utils.copyList(builder.suggestedObjectTypes);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AssistantAnswer}.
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
        builder.suggestedActions = Utils.mutableList(suggestedActions);
        builder.suggestedObjectTypes = Utils.mutableList(suggestedObjectTypes);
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
     * The {@code suggested_actions} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> suggestedActions() {
        return Optional.ofNullable(suggestedActions);
    }

    /**
     * The {@code suggested_object_types} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> suggestedObjectTypes() {
        return Optional.ofNullable(suggestedObjectTypes);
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
        AssistantAnswer that = (AssistantAnswer) o;
        return Objects.equals(answer, that.answer)
                && Objects.equals(suggestedActions, that.suggestedActions)
                && Objects.equals(suggestedObjectTypes, that.suggestedObjectTypes)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(answer, suggestedActions, suggestedObjectTypes, additionalProperties);
    }

    @Override
    public String toString() {
        return "AssistantAnswer{"
                + "answer="
                + answer
                + ", suggestedActions="
                + suggestedActions
                + ", suggestedObjectTypes="
                + suggestedObjectTypes
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AssistantAnswer}. */
    public static final class Builder {
        private String answer;
        private List<String> suggestedActions;
        private List<String> suggestedObjectTypes;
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
         * The {@code suggested_actions} property.
         *
         * @param suggestedActions the value
         * @return this builder
         */
        public Builder suggestedActions(List<String> suggestedActions) {
            this.suggestedActions = Utils.mutableList(suggestedActions);
            return this;
        }

        /**
         * Adds an item to {@code suggested_actions}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addSuggestedActionsItem(String item) {
            if (this.suggestedActions == null) {
                this.suggestedActions = new ArrayList<>();
            }
            this.suggestedActions.add(item);
            return this;
        }

        /**
         * The {@code suggested_object_types} property.
         *
         * @param suggestedObjectTypes the value
         * @return this builder
         */
        public Builder suggestedObjectTypes(List<String> suggestedObjectTypes) {
            this.suggestedObjectTypes = Utils.mutableList(suggestedObjectTypes);
            return this;
        }

        /**
         * Adds an item to {@code suggested_object_types}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addSuggestedObjectTypesItem(String item) {
            if (this.suggestedObjectTypes == null) {
                this.suggestedObjectTypes = new ArrayList<>();
            }
            this.suggestedObjectTypes.add(item);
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
         * The {@code AssistantAnswer}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AssistantAnswer build() {
            Utils.checkRequired(answer, "answer");
            return new AssistantAnswer(this);
        }
    }

    /**
     * Parse {@code json} as {@code AssistantAnswer}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AssistantAnswer fromJson(String json) {
        return Utils.parse(json, AssistantAnswer.class);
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
