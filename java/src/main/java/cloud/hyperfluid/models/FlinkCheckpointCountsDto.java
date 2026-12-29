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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class FlinkCheckpointCountsDto {
    @JsonProperty("completed")
    private Long completed;

    @JsonProperty("failed")
    private Long failed;

    @JsonProperty("in_progress")
    private Long inProgress;

    @JsonProperty("restored")
    private Long restored;

    @JsonProperty("total")
    private Long total;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private FlinkCheckpointCountsDto() {}

    private FlinkCheckpointCountsDto(Builder builder) {
        this.completed = builder.completed;
        this.failed = builder.failed;
        this.inProgress = builder.inProgress;
        this.restored = builder.restored;
        this.total = builder.total;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code FlinkCheckpointCountsDto}.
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
        builder.completed = completed;
        builder.failed = failed;
        builder.inProgress = inProgress;
        builder.restored = restored;
        builder.total = total;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code completed} property.
     *
     * @return the value, never null
     */
    public Long completed() {
        return Utils.required(completed, "completed");
    }

    /**
     * The {@code failed} property.
     *
     * @return the value, never null
     */
    public Long failed() {
        return Utils.required(failed, "failed");
    }

    /**
     * The {@code in_progress} property.
     *
     * @return the value, never null
     */
    public Long inProgress() {
        return Utils.required(inProgress, "in_progress");
    }

    /**
     * The {@code restored} property.
     *
     * @return the value, never null
     */
    public Long restored() {
        return Utils.required(restored, "restored");
    }

    /**
     * The {@code total} property.
     *
     * @return the value, never null
     */
    public Long total() {
        return Utils.required(total, "total");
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
        FlinkCheckpointCountsDto that = (FlinkCheckpointCountsDto) o;
        return Objects.equals(completed, that.completed)
                && Objects.equals(failed, that.failed)
                && Objects.equals(inProgress, that.inProgress)
                && Objects.equals(restored, that.restored)
                && Objects.equals(total, that.total)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(completed, failed, inProgress, restored, total, additionalProperties);
    }

    @Override
    public String toString() {
        return "FlinkCheckpointCountsDto{"
                + "completed="
                + completed
                + ", failed="
                + failed
                + ", inProgress="
                + inProgress
                + ", restored="
                + restored
                + ", total="
                + total
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link FlinkCheckpointCountsDto}. */
    public static final class Builder {
        private Long completed;
        private Long failed;
        private Long inProgress;
        private Long restored;
        private Long total;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code completed} property.
         *
         * @param completed the value
         * @return this builder
         */
        public Builder completed(Long completed) {
            this.completed = completed;
            return this;
        }

        /**
         * The {@code failed} property.
         *
         * @param failed the value
         * @return this builder
         */
        public Builder failed(Long failed) {
            this.failed = failed;
            return this;
        }

        /**
         * The {@code in_progress} property.
         *
         * @param inProgress the value
         * @return this builder
         */
        public Builder inProgress(Long inProgress) {
            this.inProgress = inProgress;
            return this;
        }

        /**
         * The {@code restored} property.
         *
         * @param restored the value
         * @return this builder
         */
        public Builder restored(Long restored) {
            this.restored = restored;
            return this;
        }

        /**
         * The {@code total} property.
         *
         * @param total the value
         * @return this builder
         */
        public Builder total(Long total) {
            this.total = total;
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
         * The {@code FlinkCheckpointCountsDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public FlinkCheckpointCountsDto build() {
            Utils.checkRequired(completed, "completed");
            Utils.checkRequired(failed, "failed");
            Utils.checkRequired(inProgress, "in_progress");
            Utils.checkRequired(restored, "restored");
            Utils.checkRequired(total, "total");
            return new FlinkCheckpointCountsDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code FlinkCheckpointCountsDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static FlinkCheckpointCountsDto fromJson(String json) {
        return Utils.parse(json, FlinkCheckpointCountsDto.class);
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
