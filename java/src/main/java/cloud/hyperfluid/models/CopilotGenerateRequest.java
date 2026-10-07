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
import java.util.UUID;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CopilotGenerateRequest {
    @JsonProperty("current_widget")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<DashboardWidget> currentWidget = JsonField.missing();

    @JsonProperty("data_dock_id")
    private UUID dataDockId;

    @JsonProperty("existing_widget_titles")
    private List<String> existingWidgetTitles;

    @JsonProperty("history")
    private List<CopilotTurn> history;

    @JsonProperty("model")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> model = JsonField.missing();

    @JsonProperty("prompt")
    private String prompt;

    @JsonProperty("repair")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<CopilotRepairContext> repair = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CopilotGenerateRequest() {}

    private CopilotGenerateRequest(Builder builder) {
        this.currentWidget = builder.currentWidget;
        this.dataDockId = builder.dataDockId;
        this.existingWidgetTitles = Utils.copyList(builder.existingWidgetTitles);
        this.history = Utils.copyList(builder.history);
        this.model = builder.model;
        this.prompt = builder.prompt;
        this.repair = builder.repair;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CopilotGenerateRequest}.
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
        builder.currentWidget = currentWidget;
        builder.dataDockId = dataDockId;
        builder.existingWidgetTitles = Utils.mutableList(existingWidgetTitles);
        builder.history = Utils.mutableList(history);
        builder.model = model;
        builder.prompt = prompt;
        builder.repair = repair;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code current_widget} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<DashboardWidget> currentWidget() {
        return currentWidget.asOptional();
    }

    /**
     * Data Dock whose schema grounds the generation.
     *
     * @return the value, never null
     */
    public UUID dataDockId() {
        return Utils.required(dataDockId, "data_dock_id");
    }

    /**
     * Titles of widgets already on the dashboard, so the copilot avoids duplicates and builds
     * complementary ones (issue #2955).
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> existingWidgetTitles() {
        return Optional.ofNullable(existingWidgetTitles);
    }

    /**
     * Prior conversation turns for context (issue #2955). Bounded server-side.
     *
     * @return the value, empty when unset
     */
    public Optional<List<CopilotTurn>> history() {
        return Optional.ofNullable(history);
    }

    /**
     * Model override; defaults to the platform's generation model.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> model() {
        return model.asOptional();
    }

    /**
     * The user's natural-language ask ("bed occupancy by service, monthly"). May be empty when
     * <code>repair</code> drives the request.
     *
     * @return the value, empty when unset
     */
    public Optional<String> prompt() {
        return Optional.ofNullable(prompt);
    }

    /**
     * The {@code repair} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<CopilotRepairContext> repair() {
        return repair.asOptional();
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
        CopilotGenerateRequest that = (CopilotGenerateRequest) o;
        return Objects.equals(currentWidget, that.currentWidget)
                && Objects.equals(dataDockId, that.dataDockId)
                && Objects.equals(existingWidgetTitles, that.existingWidgetTitles)
                && Objects.equals(history, that.history)
                && Objects.equals(model, that.model)
                && Objects.equals(prompt, that.prompt)
                && Objects.equals(repair, that.repair)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                currentWidget,
                dataDockId,
                existingWidgetTitles,
                history,
                model,
                prompt,
                repair,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CopilotGenerateRequest{"
                + "currentWidget="
                + currentWidget
                + ", dataDockId="
                + dataDockId
                + ", existingWidgetTitles="
                + existingWidgetTitles
                + ", history="
                + history
                + ", model="
                + model
                + ", prompt="
                + prompt
                + ", repair="
                + repair
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CopilotGenerateRequest}. */
    public static final class Builder {
        private JsonField<DashboardWidget> currentWidget = JsonField.missing();
        private UUID dataDockId;
        private List<String> existingWidgetTitles;
        private List<CopilotTurn> history;
        private JsonField<String> model = JsonField.missing();
        private String prompt;
        private JsonField<CopilotRepairContext> repair = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code current_widget} property.
         *
         * @param currentWidget the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder currentWidget(DashboardWidget currentWidget) {
            this.currentWidget = JsonField.ofNullable(currentWidget);
            return this;
        }

        /**
         * Data Dock whose schema grounds the generation.
         *
         * @param dataDockId the value
         * @return this builder
         */
        public Builder dataDockId(UUID dataDockId) {
            this.dataDockId = dataDockId;
            return this;
        }

        /**
         * Titles of widgets already on the dashboard, so the copilot avoids duplicates and builds
         * complementary ones (issue #2955).
         *
         * @param existingWidgetTitles the value
         * @return this builder
         */
        public Builder existingWidgetTitles(List<String> existingWidgetTitles) {
            this.existingWidgetTitles = Utils.mutableList(existingWidgetTitles);
            return this;
        }

        /**
         * Adds an item to {@code existing_widget_titles}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addExistingWidgetTitlesItem(String item) {
            if (this.existingWidgetTitles == null) {
                this.existingWidgetTitles = new ArrayList<>();
            }
            this.existingWidgetTitles.add(item);
            return this;
        }

        /**
         * Prior conversation turns for context (issue #2955). Bounded server-side.
         *
         * @param history the value
         * @return this builder
         */
        public Builder history(List<CopilotTurn> history) {
            this.history = Utils.mutableList(history);
            return this;
        }

        /**
         * Adds an item to {@code history}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addHistoryItem(CopilotTurn item) {
            if (this.history == null) {
                this.history = new ArrayList<>();
            }
            this.history.add(item);
            return this;
        }

        /**
         * Model override; defaults to the platform's generation model.
         *
         * @param model the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder model(String model) {
            this.model = JsonField.ofNullable(model);
            return this;
        }

        /**
         * The user's natural-language ask ("bed occupancy by service, monthly"). May be empty when
         * <code>repair</code> drives the request.
         *
         * @param prompt the value
         * @return this builder
         */
        public Builder prompt(String prompt) {
            this.prompt = prompt;
            return this;
        }

        /**
         * The {@code repair} property.
         *
         * @param repair the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder repair(CopilotRepairContext repair) {
            this.repair = JsonField.ofNullable(repair);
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
         * The {@code CopilotGenerateRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CopilotGenerateRequest build() {
            Utils.checkRequired(dataDockId, "data_dock_id");
            return new CopilotGenerateRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code CopilotGenerateRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CopilotGenerateRequest fromJson(String json) {
        return Utils.parse(json, CopilotGenerateRequest.class);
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
