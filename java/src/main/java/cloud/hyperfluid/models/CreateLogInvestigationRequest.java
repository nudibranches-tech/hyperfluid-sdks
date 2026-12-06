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
public final class CreateLogInvestigationRequest {
    @JsonProperty("lines")
    private List<SelectedLogLine> lines;

    @JsonProperty("model")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> model = JsonField.missing();

    @JsonProperty("question")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> question = JsonField.missing();

    @JsonProperty("subject")
    private InvestigationSubject subject;

    @JsonProperty("view")
    private LogView view;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateLogInvestigationRequest() {}

    private CreateLogInvestigationRequest(Builder builder) {
        this.lines = Utils.copyList(builder.lines);
        this.model = builder.model;
        this.question = builder.question;
        this.subject = builder.subject;
        this.view = builder.view;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateLogInvestigationRequest}.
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
        builder.lines = Utils.mutableList(lines);
        builder.model = model;
        builder.question = question;
        builder.subject = subject;
        builder.view = view;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * 1 to 50 lines, at most 2000 characters each.
     *
     * @return the value, never null
     */
    public List<SelectedLogLine> lines() {
        return Utils.required(lines, "lines");
    }

    /**
     * <code>sapience-logs</code> (the default) or <code>sapience-logs&#64;next</code>; anything
     * else is refused with <code>MODEL_NOT_ALLOWED_FOR_LOGS</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> model() {
        return model.asOptional();
    }

    /**
     * At most 2000 characters.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> question() {
        return question.asOptional();
    }

    /**
     * The {@code subject} property.
     *
     * @return the value, never null
     */
    public InvestigationSubject subject() {
        return Utils.required(subject, "subject");
    }

    /**
     * The {@code view} property.
     *
     * @return the value, never null
     */
    public LogView view() {
        return Utils.required(view, "view");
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
        CreateLogInvestigationRequest that = (CreateLogInvestigationRequest) o;
        return Objects.equals(lines, that.lines)
                && Objects.equals(model, that.model)
                && Objects.equals(question, that.question)
                && Objects.equals(subject, that.subject)
                && Objects.equals(view, that.view)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(lines, model, question, subject, view, additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateLogInvestigationRequest{"
                + "lines="
                + lines
                + ", model="
                + model
                + ", question="
                + question
                + ", subject="
                + subject
                + ", view="
                + view
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateLogInvestigationRequest}. */
    public static final class Builder {
        private List<SelectedLogLine> lines;
        private JsonField<String> model = JsonField.missing();
        private JsonField<String> question = JsonField.missing();
        private InvestigationSubject subject;
        private LogView view;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * 1 to 50 lines, at most 2000 characters each.
         *
         * @param lines the value
         * @return this builder
         */
        public Builder lines(List<SelectedLogLine> lines) {
            this.lines = Utils.mutableList(lines);
            return this;
        }

        /**
         * Adds an item to {@code lines}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addLinesItem(SelectedLogLine item) {
            if (this.lines == null) {
                this.lines = new ArrayList<>();
            }
            this.lines.add(item);
            return this;
        }

        /**
         * <code>sapience-logs</code> (the default) or <code>sapience-logs&#64;next</code>; anything
         * else is refused with <code>MODEL_NOT_ALLOWED_FOR_LOGS</code>.
         *
         * @param model the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder model(String model) {
            this.model = JsonField.ofNullable(model);
            return this;
        }

        /**
         * At most 2000 characters.
         *
         * @param question the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder question(String question) {
            this.question = JsonField.ofNullable(question);
            return this;
        }

        /**
         * The {@code subject} property.
         *
         * @param subject the value
         * @return this builder
         */
        public Builder subject(InvestigationSubject subject) {
            this.subject = subject;
            return this;
        }

        /**
         * The {@code view} property.
         *
         * @param view the value
         * @return this builder
         */
        public Builder view(LogView view) {
            this.view = view;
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
         * The {@code CreateLogInvestigationRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateLogInvestigationRequest build() {
            Utils.checkRequired(lines, "lines");
            Utils.checkRequired(subject, "subject");
            Utils.checkRequired(view, "view");
            return new CreateLogInvestigationRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateLogInvestigationRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateLogInvestigationRequest fromJson(String json) {
        return Utils.parse(json, CreateLogInvestigationRequest.class);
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
