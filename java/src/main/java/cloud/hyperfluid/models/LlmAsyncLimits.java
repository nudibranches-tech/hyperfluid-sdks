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
 * The limits the plane runs under, as the console config holds them. Read-only here: the console
 * shows them next to the live counts. <code>Default</code> is the fallback values only.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class LlmAsyncLimits {
    @JsonProperty("max_batch_lines")
    private Integer maxBatchLines;

    @JsonProperty("max_completion_window_hours")
    private Integer maxCompletionWindowHours;

    @JsonProperty("max_file_bytes")
    private Long maxFileBytes;

    @JsonProperty("max_queued_items_per_org")
    private Integer maxQueuedItemsPerOrg;

    @JsonProperty("max_stored_bytes_per_org")
    private Long maxStoredBytesPerOrg;

    @JsonProperty("metadata_retention_days")
    private Integer metadataRetentionDays;

    @JsonProperty("per_org_in_flight")
    private Integer perOrgInFlight;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private LlmAsyncLimits() {}

    private LlmAsyncLimits(Builder builder) {
        this.maxBatchLines = builder.maxBatchLines;
        this.maxCompletionWindowHours = builder.maxCompletionWindowHours;
        this.maxFileBytes = builder.maxFileBytes;
        this.maxQueuedItemsPerOrg = builder.maxQueuedItemsPerOrg;
        this.maxStoredBytesPerOrg = builder.maxStoredBytesPerOrg;
        this.metadataRetentionDays = builder.metadataRetentionDays;
        this.perOrgInFlight = builder.perOrgInFlight;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code LlmAsyncLimits}.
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
        builder.maxBatchLines = maxBatchLines;
        builder.maxCompletionWindowHours = maxCompletionWindowHours;
        builder.maxFileBytes = maxFileBytes;
        builder.maxQueuedItemsPerOrg = maxQueuedItemsPerOrg;
        builder.maxStoredBytesPerOrg = maxStoredBytesPerOrg;
        builder.metadataRetentionDays = metadataRetentionDays;
        builder.perOrgInFlight = perOrgInFlight;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code max_batch_lines} property.
     *
     * @return the value, never null
     */
    public Integer maxBatchLines() {
        return Utils.required(maxBatchLines, "max_batch_lines");
    }

    /**
     * The {@code max_completion_window_hours} property.
     *
     * @return the value, never null
     */
    public Integer maxCompletionWindowHours() {
        return Utils.required(maxCompletionWindowHours, "max_completion_window_hours");
    }

    /**
     * The {@code max_file_bytes} property.
     *
     * @return the value, never null
     */
    public Long maxFileBytes() {
        return Utils.required(maxFileBytes, "max_file_bytes");
    }

    /**
     * The {@code max_queued_items_per_org} property.
     *
     * @return the value, never null
     */
    public Integer maxQueuedItemsPerOrg() {
        return Utils.required(maxQueuedItemsPerOrg, "max_queued_items_per_org");
    }

    /**
     * The {@code max_stored_bytes_per_org} property.
     *
     * @return the value, never null
     */
    public Long maxStoredBytesPerOrg() {
        return Utils.required(maxStoredBytesPerOrg, "max_stored_bytes_per_org");
    }

    /**
     * The {@code metadata_retention_days} property.
     *
     * @return the value, never null
     */
    public Integer metadataRetentionDays() {
        return Utils.required(metadataRetentionDays, "metadata_retention_days");
    }

    /**
     * The {@code per_org_in_flight} property.
     *
     * @return the value, never null
     */
    public Integer perOrgInFlight() {
        return Utils.required(perOrgInFlight, "per_org_in_flight");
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
        LlmAsyncLimits that = (LlmAsyncLimits) o;
        return Objects.equals(maxBatchLines, that.maxBatchLines)
                && Objects.equals(maxCompletionWindowHours, that.maxCompletionWindowHours)
                && Objects.equals(maxFileBytes, that.maxFileBytes)
                && Objects.equals(maxQueuedItemsPerOrg, that.maxQueuedItemsPerOrg)
                && Objects.equals(maxStoredBytesPerOrg, that.maxStoredBytesPerOrg)
                && Objects.equals(metadataRetentionDays, that.metadataRetentionDays)
                && Objects.equals(perOrgInFlight, that.perOrgInFlight)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                maxBatchLines,
                maxCompletionWindowHours,
                maxFileBytes,
                maxQueuedItemsPerOrg,
                maxStoredBytesPerOrg,
                metadataRetentionDays,
                perOrgInFlight,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "LlmAsyncLimits{"
                + "maxBatchLines="
                + maxBatchLines
                + ", maxCompletionWindowHours="
                + maxCompletionWindowHours
                + ", maxFileBytes="
                + maxFileBytes
                + ", maxQueuedItemsPerOrg="
                + maxQueuedItemsPerOrg
                + ", maxStoredBytesPerOrg="
                + maxStoredBytesPerOrg
                + ", metadataRetentionDays="
                + metadataRetentionDays
                + ", perOrgInFlight="
                + perOrgInFlight
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link LlmAsyncLimits}. */
    public static final class Builder {
        private Integer maxBatchLines;
        private Integer maxCompletionWindowHours;
        private Long maxFileBytes;
        private Integer maxQueuedItemsPerOrg;
        private Long maxStoredBytesPerOrg;
        private Integer metadataRetentionDays;
        private Integer perOrgInFlight;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code max_batch_lines} property.
         *
         * @param maxBatchLines the value
         * @return this builder
         */
        public Builder maxBatchLines(Integer maxBatchLines) {
            this.maxBatchLines = maxBatchLines;
            return this;
        }

        /**
         * The {@code max_completion_window_hours} property.
         *
         * @param maxCompletionWindowHours the value
         * @return this builder
         */
        public Builder maxCompletionWindowHours(Integer maxCompletionWindowHours) {
            this.maxCompletionWindowHours = maxCompletionWindowHours;
            return this;
        }

        /**
         * The {@code max_file_bytes} property.
         *
         * @param maxFileBytes the value
         * @return this builder
         */
        public Builder maxFileBytes(Long maxFileBytes) {
            this.maxFileBytes = maxFileBytes;
            return this;
        }

        /**
         * The {@code max_queued_items_per_org} property.
         *
         * @param maxQueuedItemsPerOrg the value
         * @return this builder
         */
        public Builder maxQueuedItemsPerOrg(Integer maxQueuedItemsPerOrg) {
            this.maxQueuedItemsPerOrg = maxQueuedItemsPerOrg;
            return this;
        }

        /**
         * The {@code max_stored_bytes_per_org} property.
         *
         * @param maxStoredBytesPerOrg the value
         * @return this builder
         */
        public Builder maxStoredBytesPerOrg(Long maxStoredBytesPerOrg) {
            this.maxStoredBytesPerOrg = maxStoredBytesPerOrg;
            return this;
        }

        /**
         * The {@code metadata_retention_days} property.
         *
         * @param metadataRetentionDays the value
         * @return this builder
         */
        public Builder metadataRetentionDays(Integer metadataRetentionDays) {
            this.metadataRetentionDays = metadataRetentionDays;
            return this;
        }

        /**
         * The {@code per_org_in_flight} property.
         *
         * @param perOrgInFlight the value
         * @return this builder
         */
        public Builder perOrgInFlight(Integer perOrgInFlight) {
            this.perOrgInFlight = perOrgInFlight;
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
         * The {@code LlmAsyncLimits}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public LlmAsyncLimits build() {
            Utils.checkRequired(maxBatchLines, "max_batch_lines");
            Utils.checkRequired(maxCompletionWindowHours, "max_completion_window_hours");
            Utils.checkRequired(maxFileBytes, "max_file_bytes");
            Utils.checkRequired(maxQueuedItemsPerOrg, "max_queued_items_per_org");
            Utils.checkRequired(maxStoredBytesPerOrg, "max_stored_bytes_per_org");
            Utils.checkRequired(metadataRetentionDays, "metadata_retention_days");
            Utils.checkRequired(perOrgInFlight, "per_org_in_flight");
            return new LlmAsyncLimits(this);
        }
    }

    /**
     * Parse {@code json} as {@code LlmAsyncLimits}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static LlmAsyncLimits fromJson(String json) {
        return Utils.parse(json, LlmAsyncLimits.class);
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
