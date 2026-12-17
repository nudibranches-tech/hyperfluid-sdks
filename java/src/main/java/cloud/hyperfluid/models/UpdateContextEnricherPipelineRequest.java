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
 * Edit a ContextEnricher pipeline.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpdateContextEnricherPipelineRequest {
    @JsonProperty("classification")
    private ClassificationConfig classification;

    @JsonProperty("destination")
    private MetadataStorageConfig destination;

    @JsonProperty("max_duration_minutes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> maxDurationMinutes = JsonField.missing();

    @JsonProperty("schedule")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> schedule = JsonField.missing();

    @JsonProperty("source")
    private MetadataStorageConfig source;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateContextEnricherPipelineRequest() {}

    private UpdateContextEnricherPipelineRequest(Builder builder) {
        this.classification = builder.classification;
        this.destination = builder.destination;
        this.maxDurationMinutes = builder.maxDurationMinutes;
        this.schedule = builder.schedule;
        this.source = builder.source;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateContextEnricherPipelineRequest}.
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
        builder.classification = classification;
        builder.destination = destination;
        builder.maxDurationMinutes = maxDurationMinutes;
        builder.schedule = schedule;
        builder.source = source;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code classification} property.
     *
     * @return the value, never null
     */
    public ClassificationConfig classification() {
        return Utils.required(classification, "classification");
    }

    /**
     * The {@code destination} property.
     *
     * @return the value, never null
     */
    public MetadataStorageConfig destination() {
        return Utils.required(destination, "destination");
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
     * The {@code schedule} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> schedule() {
        return schedule.asOptional();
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
        UpdateContextEnricherPipelineRequest that = (UpdateContextEnricherPipelineRequest) o;
        return Objects.equals(classification, that.classification)
                && Objects.equals(destination, that.destination)
                && Objects.equals(maxDurationMinutes, that.maxDurationMinutes)
                && Objects.equals(schedule, that.schedule)
                && Objects.equals(source, that.source)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                classification,
                destination,
                maxDurationMinutes,
                schedule,
                source,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateContextEnricherPipelineRequest{"
                + "classification="
                + classification
                + ", destination="
                + destination
                + ", maxDurationMinutes="
                + maxDurationMinutes
                + ", schedule="
                + schedule
                + ", source="
                + source
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdateContextEnricherPipelineRequest}. */
    public static final class Builder {
        private ClassificationConfig classification;
        private MetadataStorageConfig destination;
        private JsonField<Integer> maxDurationMinutes = JsonField.missing();
        private JsonField<String> schedule = JsonField.missing();
        private MetadataStorageConfig source;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code classification} property.
         *
         * @param classification the value
         * @return this builder
         */
        public Builder classification(ClassificationConfig classification) {
            this.classification = classification;
            return this;
        }

        /**
         * The {@code destination} property.
         *
         * @param destination the value
         * @return this builder
         */
        public Builder destination(MetadataStorageConfig destination) {
            this.destination = destination;
            return this;
        }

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
         * The {@code UpdateContextEnricherPipelineRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateContextEnricherPipelineRequest build() {
            Utils.checkRequired(classification, "classification");
            Utils.checkRequired(destination, "destination");
            Utils.checkRequired(source, "source");
            return new UpdateContextEnricherPipelineRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateContextEnricherPipelineRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UpdateContextEnricherPipelineRequest fromJson(String json) {
        return Utils.parse(json, UpdateContextEnricherPipelineRequest.class);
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
