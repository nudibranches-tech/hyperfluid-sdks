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
 * Edit a DecisionScan pipeline.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpdateDecisionScanPipelineRequest {
    @JsonProperty("max_duration_minutes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> maxDurationMinutes = JsonField.missing();

    @JsonProperty("questions")
    private Map<String, SystemOneQuestion> questions;

    @JsonProperty("sample_rows")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> sampleRows = JsonField.missing();

    @JsonProperty("schedule")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> schedule = JsonField.missing();

    @JsonProperty("sensitivity")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<DecideSensitivity> sensitivity = JsonField.missing();

    @JsonProperty("source")
    private MetadataStorageConfig source;

    @JsonProperty("url")
    private String url;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateDecisionScanPipelineRequest() {}

    private UpdateDecisionScanPipelineRequest(Builder builder) {
        this.maxDurationMinutes = builder.maxDurationMinutes;
        this.questions = Utils.copyMap(builder.questions);
        this.sampleRows = builder.sampleRows;
        this.schedule = builder.schedule;
        this.sensitivity = builder.sensitivity;
        this.source = builder.source;
        this.url = builder.url;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateDecisionScanPipelineRequest}.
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
        builder.maxDurationMinutes = maxDurationMinutes;
        builder.questions = Utils.mutableMap(questions);
        builder.sampleRows = sampleRows;
        builder.schedule = schedule;
        builder.sensitivity = sensitivity;
        builder.source = source;
        builder.url = url;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code max_duration_minutes} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> maxDurationMinutes() {
        return maxDurationMinutes.asOptional();
    }

    /**
     * The {@code questions} property.
     *
     * @return the value, never null
     */
    public Map<String, SystemOneQuestion> questions() {
        return Utils.required(questions, "questions");
    }

    /**
     * The {@code sample_rows} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> sampleRows() {
        return sampleRows.asOptional();
    }

    /**
     * The {@code schedule} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> schedule() {
        return schedule.asOptional();
    }

    /**
     * The {@code sensitivity} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<DecideSensitivity> sensitivity() {
        return sensitivity.asOptional();
    }

    /**
     * The {@code source} property.
     *
     * @return the value, never null
     */
    public MetadataStorageConfig source() {
        return Utils.required(source, "source");
    }

    /**
     * The {@code url} property.
     *
     * @return the value, never null
     */
    public String url() {
        return Utils.required(url, "url");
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
        UpdateDecisionScanPipelineRequest that = (UpdateDecisionScanPipelineRequest) o;
        return Objects.equals(maxDurationMinutes, that.maxDurationMinutes)
                && Objects.equals(questions, that.questions)
                && Objects.equals(sampleRows, that.sampleRows)
                && Objects.equals(schedule, that.schedule)
                && Objects.equals(sensitivity, that.sensitivity)
                && Objects.equals(source, that.source)
                && Objects.equals(url, that.url)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                maxDurationMinutes,
                questions,
                sampleRows,
                schedule,
                sensitivity,
                source,
                url,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateDecisionScanPipelineRequest{"
                + "maxDurationMinutes="
                + maxDurationMinutes
                + ", questions="
                + questions
                + ", sampleRows="
                + sampleRows
                + ", schedule="
                + schedule
                + ", sensitivity="
                + sensitivity
                + ", source="
                + source
                + ", url="
                + url
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdateDecisionScanPipelineRequest}. */
    public static final class Builder {
        private JsonField<Integer> maxDurationMinutes = JsonField.missing();
        private Map<String, SystemOneQuestion> questions;
        private JsonField<Integer> sampleRows = JsonField.missing();
        private JsonField<String> schedule = JsonField.missing();
        private JsonField<DecideSensitivity> sensitivity = JsonField.missing();
        private MetadataStorageConfig source;
        private String url;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code max_duration_minutes} property.
         *
         * @param maxDurationMinutes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder maxDurationMinutes(Integer maxDurationMinutes) {
            this.maxDurationMinutes = JsonField.ofNullable(maxDurationMinutes);
            return this;
        }

        /**
         * The {@code questions} property.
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
         * The {@code sample_rows} property.
         *
         * @param sampleRows the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sampleRows(Integer sampleRows) {
            this.sampleRows = JsonField.ofNullable(sampleRows);
            return this;
        }

        /**
         * The {@code schedule} property.
         *
         * @param schedule the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder schedule(String schedule) {
            this.schedule = JsonField.ofNullable(schedule);
            return this;
        }

        /**
         * The {@code sensitivity} property.
         *
         * @param sensitivity the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sensitivity(DecideSensitivity sensitivity) {
            this.sensitivity = JsonField.ofNullable(sensitivity);
            return this;
        }

        /**
         * The {@code source} property.
         *
         * @param source the value
         * @return this builder
         */
        public Builder source(MetadataStorageConfig source) {
            this.source = source;
            return this;
        }

        /**
         * The {@code url} property.
         *
         * @param url the value
         * @return this builder
         */
        public Builder url(String url) {
            this.url = url;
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
         * The {@code UpdateDecisionScanPipelineRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateDecisionScanPipelineRequest build() {
            Utils.checkRequired(questions, "questions");
            Utils.checkRequired(source, "source");
            Utils.checkRequired(url, "url");
            return new UpdateDecisionScanPipelineRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateDecisionScanPipelineRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UpdateDecisionScanPipelineRequest fromJson(String json) {
        return Utils.parse(json, UpdateDecisionScanPipelineRequest.class);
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
