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
public final class CopilotGenerateResponse {
    @JsonProperty("model")
    private String model;

    @JsonProperty("notes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> notes = JsonField.missing();

    @JsonProperty("widgets")
    private List<CopilotWidgetProposal> widgets;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CopilotGenerateResponse() {}

    private CopilotGenerateResponse(Builder builder) {
        this.model = builder.model;
        this.notes = builder.notes;
        this.widgets = Utils.copyList(builder.widgets);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CopilotGenerateResponse}.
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
        builder.notes = notes;
        builder.widgets = Utils.mutableList(widgets);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Model that produced the proposals.
     *
     * @return the value, never null
     */
    public String model() {
        return Utils.required(model, "model");
    }

    /**
     * Copilot commentary shown in the chat (assumptions, caveats).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> notes() {
        return notes.asOptional();
    }

    /**
     * The {@code widgets} property.
     *
     * @return the value, never null
     */
    public List<CopilotWidgetProposal> widgets() {
        return Utils.required(widgets, "widgets");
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
        CopilotGenerateResponse that = (CopilotGenerateResponse) o;
        return Objects.equals(model, that.model)
                && Objects.equals(notes, that.notes)
                && Objects.equals(widgets, that.widgets)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(model, notes, widgets, additionalProperties);
    }

    @Override
    public String toString() {
        return "CopilotGenerateResponse{"
                + "model="
                + model
                + ", notes="
                + notes
                + ", widgets="
                + widgets
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CopilotGenerateResponse}. */
    public static final class Builder {
        private String model;
        private JsonField<String> notes = JsonField.missing();
        private List<CopilotWidgetProposal> widgets;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Model that produced the proposals.
         *
         * @param model the value
         * @return this builder
         */
        public Builder model(String model) {
            this.model = model;
            return this;
        }

        /**
         * Copilot commentary shown in the chat (assumptions, caveats).
         *
         * @param notes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder notes(String notes) {
            this.notes = JsonField.ofNullable(notes);
            return this;
        }

        /**
         * The {@code widgets} property.
         *
         * @param widgets the value
         * @return this builder
         */
        public Builder widgets(List<CopilotWidgetProposal> widgets) {
            this.widgets = Utils.mutableList(widgets);
            return this;
        }

        /**
         * Adds an item to {@code widgets}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addWidgetsItem(CopilotWidgetProposal item) {
            if (this.widgets == null) {
                this.widgets = new ArrayList<>();
            }
            this.widgets.add(item);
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
         * The {@code CopilotGenerateResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CopilotGenerateResponse build() {
            Utils.checkRequired(model, "model");
            Utils.checkRequired(widgets, "widgets");
            return new CopilotGenerateResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code CopilotGenerateResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CopilotGenerateResponse fromJson(String json) {
        return Utils.parse(json, CopilotGenerateResponse.class);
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
