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
public final class FlinkCheckpointsResponse {
    @JsonProperty("counts")
    private FlinkCheckpointCountsDto counts;

    @JsonProperty("history")
    private List<FlinkCheckpointDto> history;

    @JsonProperty("latest_completed")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<FlinkCheckpointDto> latestCompleted = JsonField.missing();

    @JsonProperty("latest_failed")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<FlinkCheckpointDto> latestFailed = JsonField.missing();

    @JsonProperty("latest_savepoint")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<FlinkCheckpointDto> latestSavepoint = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private FlinkCheckpointsResponse() {}

    private FlinkCheckpointsResponse(Builder builder) {
        this.counts = builder.counts;
        this.history = Utils.copyList(builder.history);
        this.latestCompleted = builder.latestCompleted;
        this.latestFailed = builder.latestFailed;
        this.latestSavepoint = builder.latestSavepoint;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code FlinkCheckpointsResponse}.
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
        builder.counts = counts;
        builder.history = Utils.mutableList(history);
        builder.latestCompleted = latestCompleted;
        builder.latestFailed = latestFailed;
        builder.latestSavepoint = latestSavepoint;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code counts} property.
     *
     * @return the value, never null
     */
    public FlinkCheckpointCountsDto counts() {
        return Utils.required(counts, "counts");
    }

    /**
     * Flink's own history, most recent first, at most 50 entries.
     *
     * @return the value, never null
     */
    public List<FlinkCheckpointDto> history() {
        return Utils.required(history, "history");
    }

    /**
     * The {@code latest_completed} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<FlinkCheckpointDto> latestCompleted() {
        return latestCompleted.asOptional();
    }

    /**
     * The {@code latest_failed} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<FlinkCheckpointDto> latestFailed() {
        return latestFailed.asOptional();
    }

    /**
     * The {@code latest_savepoint} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<FlinkCheckpointDto> latestSavepoint() {
        return latestSavepoint.asOptional();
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
        FlinkCheckpointsResponse that = (FlinkCheckpointsResponse) o;
        return Objects.equals(counts, that.counts)
                && Objects.equals(history, that.history)
                && Objects.equals(latestCompleted, that.latestCompleted)
                && Objects.equals(latestFailed, that.latestFailed)
                && Objects.equals(latestSavepoint, that.latestSavepoint)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                counts,
                history,
                latestCompleted,
                latestFailed,
                latestSavepoint,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "FlinkCheckpointsResponse{"
                + "counts="
                + counts
                + ", history="
                + history
                + ", latestCompleted="
                + latestCompleted
                + ", latestFailed="
                + latestFailed
                + ", latestSavepoint="
                + latestSavepoint
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link FlinkCheckpointsResponse}. */
    public static final class Builder {
        private FlinkCheckpointCountsDto counts;
        private List<FlinkCheckpointDto> history;
        private JsonField<FlinkCheckpointDto> latestCompleted = JsonField.missing();
        private JsonField<FlinkCheckpointDto> latestFailed = JsonField.missing();
        private JsonField<FlinkCheckpointDto> latestSavepoint = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code counts} property.
         *
         * @param counts the value
         * @return this builder
         */
        public Builder counts(FlinkCheckpointCountsDto counts) {
            this.counts = counts;
            return this;
        }

        /**
         * Flink's own history, most recent first, at most 50 entries.
         *
         * @param history the value
         * @return this builder
         */
        public Builder history(List<FlinkCheckpointDto> history) {
            this.history = Utils.mutableList(history);
            return this;
        }

        /**
         * Adds an item to {@code history}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addHistoryItem(FlinkCheckpointDto item) {
            if (this.history == null) {
                this.history = new ArrayList<>();
            }
            this.history.add(item);
            return this;
        }

        /**
         * The {@code latest_completed} property.
         *
         * @param latestCompleted the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder latestCompleted(FlinkCheckpointDto latestCompleted) {
            this.latestCompleted = JsonField.ofNullable(latestCompleted);
            return this;
        }

        /**
         * The {@code latest_failed} property.
         *
         * @param latestFailed the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder latestFailed(FlinkCheckpointDto latestFailed) {
            this.latestFailed = JsonField.ofNullable(latestFailed);
            return this;
        }

        /**
         * The {@code latest_savepoint} property.
         *
         * @param latestSavepoint the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder latestSavepoint(FlinkCheckpointDto latestSavepoint) {
            this.latestSavepoint = JsonField.ofNullable(latestSavepoint);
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
         * The {@code FlinkCheckpointsResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public FlinkCheckpointsResponse build() {
            Utils.checkRequired(counts, "counts");
            Utils.checkRequired(history, "history");
            return new FlinkCheckpointsResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code FlinkCheckpointsResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static FlinkCheckpointsResponse fromJson(String json) {
        return Utils.parse(json, FlinkCheckpointsResponse.class);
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
