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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class FlinkAutoscalerDto {
    @JsonProperty("max_parallelism")
    private Integer maxParallelism;

    @JsonProperty("min_parallelism")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> minParallelism = JsonField.missing();

    @JsonProperty("target_utilization_percent")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> targetUtilizationPercent = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private FlinkAutoscalerDto() {}

    private FlinkAutoscalerDto(Builder builder) {
        this.maxParallelism = builder.maxParallelism;
        this.minParallelism = builder.minParallelism;
        this.targetUtilizationPercent = builder.targetUtilizationPercent;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code FlinkAutoscalerDto}.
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
        builder.maxParallelism = maxParallelism;
        builder.minParallelism = minParallelism;
        builder.targetUtilizationPercent = targetUtilizationPercent;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code max_parallelism} property.
     *
     * @return the value, never null
     */
    public Integer maxParallelism() {
        return Utils.required(maxParallelism, "max_parallelism");
    }

    /**
     * The {@code min_parallelism} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> minParallelism() {
        return minParallelism.asOptional();
    }

    /**
     * The {@code target_utilization_percent} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> targetUtilizationPercent() {
        return targetUtilizationPercent.asOptional();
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
        FlinkAutoscalerDto that = (FlinkAutoscalerDto) o;
        return Objects.equals(maxParallelism, that.maxParallelism)
                && Objects.equals(minParallelism, that.minParallelism)
                && Objects.equals(targetUtilizationPercent, that.targetUtilizationPercent)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                maxParallelism, minParallelism, targetUtilizationPercent, additionalProperties);
    }

    @Override
    public String toString() {
        return "FlinkAutoscalerDto{"
                + "maxParallelism="
                + maxParallelism
                + ", minParallelism="
                + minParallelism
                + ", targetUtilizationPercent="
                + targetUtilizationPercent
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link FlinkAutoscalerDto}. */
    public static final class Builder {
        private Integer maxParallelism;
        private JsonField<Integer> minParallelism = JsonField.missing();
        private JsonField<Integer> targetUtilizationPercent = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code max_parallelism} property.
         *
         * @param maxParallelism the value
         * @return this builder
         */
        public Builder maxParallelism(Integer maxParallelism) {
            this.maxParallelism = maxParallelism;
            return this;
        }

        /**
         * The {@code min_parallelism} property.
         *
         * @param minParallelism the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder minParallelism(Integer minParallelism) {
            this.minParallelism = JsonField.ofNullable(minParallelism);
            return this;
        }

        /**
         * The {@code target_utilization_percent} property.
         *
         * @param targetUtilizationPercent the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder targetUtilizationPercent(Integer targetUtilizationPercent) {
            this.targetUtilizationPercent = JsonField.ofNullable(targetUtilizationPercent);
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
         * The {@code FlinkAutoscalerDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public FlinkAutoscalerDto build() {
            Utils.checkRequired(maxParallelism, "max_parallelism");
            return new FlinkAutoscalerDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code FlinkAutoscalerDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static FlinkAutoscalerDto fromJson(String json) {
        return Utils.parse(json, FlinkAutoscalerDto.class);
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
