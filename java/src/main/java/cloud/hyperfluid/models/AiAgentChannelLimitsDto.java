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
 * Limits the agent enforces on its channels (<code>widget</code>, <code>matrix</code>, <code>slack
 * </code>, <code>discord</code>). Each unset field is the runtime's default and is never stored.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AiAgentChannelLimitsDto {
    @JsonProperty("max_concurrent")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> maxConcurrent = JsonField.missing();

    @JsonProperty("max_question_length")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> maxQuestionLength = JsonField.missing();

    @JsonProperty("per_sender_burst")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> perSenderBurst = JsonField.missing();

    @JsonProperty("per_sender_refill_seconds")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> perSenderRefillSeconds = JsonField.missing();

    @JsonProperty("questions_per_day")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> questionsPerDay = JsonField.missing();

    @JsonProperty("questions_per_hour")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> questionsPerHour = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AiAgentChannelLimitsDto() {}

    private AiAgentChannelLimitsDto(Builder builder) {
        this.maxConcurrent = builder.maxConcurrent;
        this.maxQuestionLength = builder.maxQuestionLength;
        this.perSenderBurst = builder.perSenderBurst;
        this.perSenderRefillSeconds = builder.perSenderRefillSeconds;
        this.questionsPerDay = builder.questionsPerDay;
        this.questionsPerHour = builder.questionsPerHour;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AiAgentChannelLimitsDto}.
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
        builder.maxConcurrent = maxConcurrent;
        builder.maxQuestionLength = maxQuestionLength;
        builder.perSenderBurst = perSenderBurst;
        builder.perSenderRefillSeconds = perSenderRefillSeconds;
        builder.questionsPerDay = questionsPerDay;
        builder.questionsPerHour = questionsPerHour;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Channel questions answered at once. Default 4.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> maxConcurrent() {
        return maxConcurrent.asOptional();
    }

    /**
     * Longest channel question, in characters, at most 4000. Default 2000.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> maxQuestionLength() {
        return maxQuestionLength.asOptional();
    }

    /**
     * Questions one sender may ask back to back. Default 6.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> perSenderBurst() {
        return perSenderBurst.asOptional();
    }

    /**
     * Seconds for one sender to earn one more question. Default 20.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> perSenderRefillSeconds() {
        return perSenderRefillSeconds.asOptional();
    }

    /**
     * Questions answered per sliding 24 hours, per pool. Default 1000.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> questionsPerDay() {
        return questionsPerDay.asOptional();
    }

    /**
     * Questions answered per sliding hour, per pool (the widget's, and the chat channels'
     * together). Default 200.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> questionsPerHour() {
        return questionsPerHour.asOptional();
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
        AiAgentChannelLimitsDto that = (AiAgentChannelLimitsDto) o;
        return Objects.equals(maxConcurrent, that.maxConcurrent)
                && Objects.equals(maxQuestionLength, that.maxQuestionLength)
                && Objects.equals(perSenderBurst, that.perSenderBurst)
                && Objects.equals(perSenderRefillSeconds, that.perSenderRefillSeconds)
                && Objects.equals(questionsPerDay, that.questionsPerDay)
                && Objects.equals(questionsPerHour, that.questionsPerHour)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                maxConcurrent,
                maxQuestionLength,
                perSenderBurst,
                perSenderRefillSeconds,
                questionsPerDay,
                questionsPerHour,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AiAgentChannelLimitsDto{"
                + "maxConcurrent="
                + maxConcurrent
                + ", maxQuestionLength="
                + maxQuestionLength
                + ", perSenderBurst="
                + perSenderBurst
                + ", perSenderRefillSeconds="
                + perSenderRefillSeconds
                + ", questionsPerDay="
                + questionsPerDay
                + ", questionsPerHour="
                + questionsPerHour
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AiAgentChannelLimitsDto}. */
    public static final class Builder {
        private JsonField<Integer> maxConcurrent = JsonField.missing();
        private JsonField<Integer> maxQuestionLength = JsonField.missing();
        private JsonField<Integer> perSenderBurst = JsonField.missing();
        private JsonField<Integer> perSenderRefillSeconds = JsonField.missing();
        private JsonField<Integer> questionsPerDay = JsonField.missing();
        private JsonField<Integer> questionsPerHour = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Channel questions answered at once. Default 4.
         *
         * @param maxConcurrent the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder maxConcurrent(Integer maxConcurrent) {
            this.maxConcurrent = JsonField.ofNullable(maxConcurrent);
            return this;
        }

        /**
         * Longest channel question, in characters, at most 4000. Default 2000.
         *
         * @param maxQuestionLength the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder maxQuestionLength(Integer maxQuestionLength) {
            this.maxQuestionLength = JsonField.ofNullable(maxQuestionLength);
            return this;
        }

        /**
         * Questions one sender may ask back to back. Default 6.
         *
         * @param perSenderBurst the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder perSenderBurst(Integer perSenderBurst) {
            this.perSenderBurst = JsonField.ofNullable(perSenderBurst);
            return this;
        }

        /**
         * Seconds for one sender to earn one more question. Default 20.
         *
         * @param perSenderRefillSeconds the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder perSenderRefillSeconds(Integer perSenderRefillSeconds) {
            this.perSenderRefillSeconds = JsonField.ofNullable(perSenderRefillSeconds);
            return this;
        }

        /**
         * Questions answered per sliding 24 hours, per pool. Default 1000.
         *
         * @param questionsPerDay the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder questionsPerDay(Integer questionsPerDay) {
            this.questionsPerDay = JsonField.ofNullable(questionsPerDay);
            return this;
        }

        /**
         * Questions answered per sliding hour, per pool (the widget's, and the chat channels'
         * together). Default 200.
         *
         * @param questionsPerHour the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder questionsPerHour(Integer questionsPerHour) {
            this.questionsPerHour = JsonField.ofNullable(questionsPerHour);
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
         * The {@code AiAgentChannelLimitsDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AiAgentChannelLimitsDto build() {
            return new AiAgentChannelLimitsDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code AiAgentChannelLimitsDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AiAgentChannelLimitsDto fromJson(String json) {
        return Utils.parse(json, AiAgentChannelLimitsDto.class);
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
