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

/**
 * Aggregate token totals for a query window.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UsageSummary {
    @JsonProperty("audio_seconds")
    private Long audioSeconds;

    @JsonProperty("decisions")
    private Long decisions;

    @JsonProperty("input_tokens")
    private Long inputTokens;

    @JsonProperty("output_tokens")
    private Long outputTokens;

    @JsonProperty("request_count")
    private Long requestCount;

    @JsonProperty("source")
    private UsageSource source;

    @JsonProperty("total_tokens")
    private Long totalTokens;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UsageSummary() {}

    private UsageSummary(Builder builder) {
        this.audioSeconds = builder.audioSeconds;
        this.decisions = builder.decisions;
        this.inputTokens = builder.inputTokens;
        this.outputTokens = builder.outputTokens;
        this.requestCount = builder.requestCount;
        this.source = builder.source;
        this.totalTokens = builder.totalTokens;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UsageSummary}.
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
        builder.audioSeconds = audioSeconds;
        builder.decisions = decisions;
        builder.inputTokens = inputTokens;
        builder.outputTokens = outputTokens;
        builder.requestCount = requestCount;
        builder.source = source;
        builder.totalTokens = totalTokens;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Seconds of audio transcribed in the window.
     *
     * @return the value, never null
     */
    public Long audioSeconds() {
        return Utils.required(audioSeconds, "audio_seconds");
    }

    /**
     * Decisions answered in the window: one per question of a successful decision request.
     *
     * @return the value, never null
     */
    public Long decisions() {
        return Utils.required(decisions, "decisions");
    }

    /**
     * The {@code input_tokens} property.
     *
     * @return the value, never null
     */
    public Long inputTokens() {
        return Utils.required(inputTokens, "input_tokens");
    }

    /**
     * The {@code output_tokens} property.
     *
     * @return the value, never null
     */
    public Long outputTokens() {
        return Utils.required(outputTokens, "output_tokens");
    }

    /**
     * The {@code request_count} property.
     *
     * @return the value, never null
     */
    public Long requestCount() {
        return Utils.required(requestCount, "request_count");
    }

    /**
     * The {@code source} property.
     *
     * @return the value, never null
     */
    public UsageSource source() {
        return Utils.required(source, "source");
    }

    /**
     * The {@code total_tokens} property.
     *
     * @return the value, never null
     */
    public Long totalTokens() {
        return Utils.required(totalTokens, "total_tokens");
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
        UsageSummary that = (UsageSummary) o;
        return Objects.equals(audioSeconds, that.audioSeconds)
                && Objects.equals(decisions, that.decisions)
                && Objects.equals(inputTokens, that.inputTokens)
                && Objects.equals(outputTokens, that.outputTokens)
                && Objects.equals(requestCount, that.requestCount)
                && Objects.equals(source, that.source)
                && Objects.equals(totalTokens, that.totalTokens)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                audioSeconds,
                decisions,
                inputTokens,
                outputTokens,
                requestCount,
                source,
                totalTokens,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "UsageSummary{"
                + "audioSeconds="
                + audioSeconds
                + ", decisions="
                + decisions
                + ", inputTokens="
                + inputTokens
                + ", outputTokens="
                + outputTokens
                + ", requestCount="
                + requestCount
                + ", source="
                + source
                + ", totalTokens="
                + totalTokens
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UsageSummary}. */
    public static final class Builder {
        private Long audioSeconds;
        private Long decisions;
        private Long inputTokens;
        private Long outputTokens;
        private Long requestCount;
        private UsageSource source;
        private Long totalTokens;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Seconds of audio transcribed in the window.
         *
         * @param audioSeconds the value
         * @return this builder
         */
        public Builder audioSeconds(Long audioSeconds) {
            this.audioSeconds = audioSeconds;
            return this;
        }

        /**
         * Decisions answered in the window: one per question of a successful decision request.
         *
         * @param decisions the value
         * @return this builder
         */
        public Builder decisions(Long decisions) {
            this.decisions = decisions;
            return this;
        }

        /**
         * The {@code input_tokens} property.
         *
         * @param inputTokens the value
         * @return this builder
         */
        public Builder inputTokens(Long inputTokens) {
            this.inputTokens = inputTokens;
            return this;
        }

        /**
         * The {@code output_tokens} property.
         *
         * @param outputTokens the value
         * @return this builder
         */
        public Builder outputTokens(Long outputTokens) {
            this.outputTokens = outputTokens;
            return this;
        }

        /**
         * The {@code request_count} property.
         *
         * @param requestCount the value
         * @return this builder
         */
        public Builder requestCount(Long requestCount) {
            this.requestCount = requestCount;
            return this;
        }

        /**
         * The {@code source} property.
         *
         * @param source the value
         * @return this builder
         */
        public Builder source(UsageSource source) {
            this.source = source;
            return this;
        }

        /**
         * The {@code total_tokens} property.
         *
         * @param totalTokens the value
         * @return this builder
         */
        public Builder totalTokens(Long totalTokens) {
            this.totalTokens = totalTokens;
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
         * The {@code UsageSummary}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UsageSummary build() {
            Utils.checkRequired(audioSeconds, "audio_seconds");
            Utils.checkRequired(decisions, "decisions");
            Utils.checkRequired(inputTokens, "input_tokens");
            Utils.checkRequired(outputTokens, "output_tokens");
            Utils.checkRequired(requestCount, "request_count");
            Utils.checkRequired(source, "source");
            Utils.checkRequired(totalTokens, "total_tokens");
            return new UsageSummary(this);
        }
    }

    /**
     * Parse {@code json} as {@code UsageSummary}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UsageSummary fromJson(String json) {
        return Utils.parse(json, UsageSummary.class);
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
