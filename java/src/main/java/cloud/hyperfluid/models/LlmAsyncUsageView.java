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
 * What an organization holds in the plane, against its limits.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class LlmAsyncUsageView {
    @JsonProperty("active_jobs")
    private Long activeJobs;

    @JsonProperty("limits")
    private LlmAsyncLimits limits;

    @JsonProperty("queued_items")
    private Long queuedItems;

    @JsonProperty("queued_items_limit")
    private Long queuedItemsLimit;

    @JsonProperty("retention_hours_default")
    private Integer retentionHoursDefault;

    @JsonProperty("stored_bytes")
    private Long storedBytes;

    @JsonProperty("stored_bytes_limit")
    private Long storedBytesLimit;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private LlmAsyncUsageView() {}

    private LlmAsyncUsageView(Builder builder) {
        this.activeJobs = builder.activeJobs;
        this.limits = builder.limits;
        this.queuedItems = builder.queuedItems;
        this.queuedItemsLimit = builder.queuedItemsLimit;
        this.retentionHoursDefault = builder.retentionHoursDefault;
        this.storedBytes = builder.storedBytes;
        this.storedBytesLimit = builder.storedBytesLimit;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code LlmAsyncUsageView}.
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
        builder.activeJobs = activeJobs;
        builder.limits = limits;
        builder.queuedItems = queuedItems;
        builder.queuedItemsLimit = queuedItemsLimit;
        builder.retentionHoursDefault = retentionHoursDefault;
        builder.storedBytes = storedBytes;
        builder.storedBytesLimit = storedBytesLimit;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Jobs in a non-terminal state.
     *
     * @return the value, never null
     */
    public Long activeJobs() {
        return Utils.required(activeJobs, "active_jobs");
    }

    /**
     * The {@code limits} property.
     *
     * @return the value, never null
     */
    public LlmAsyncLimits limits() {
        return Utils.required(limits, "limits");
    }

    /**
     * Items <code>pending</code> or <code>running</code>.
     *
     * @return the value, never null
     */
    public Long queuedItems() {
        return Utils.required(queuedItems, "queued_items");
    }

    /**
     * The {@code queued_items_limit} property.
     *
     * @return the value, never null
     */
    public Long queuedItemsLimit() {
        return Utils.required(queuedItemsLimit, "queued_items_limit");
    }

    /**
     * The retention rule's built-in value in hours (the organization's own rule applies to jobs
     * finishing after it changed).
     *
     * @return the value, never null
     */
    public Integer retentionHoursDefault() {
        return Utils.required(retentionHoursDefault, "retention_hours_default");
    }

    /**
     * Ciphertext and reserved bytes of its files and jobs not yet purged.
     *
     * @return the value, never null
     */
    public Long storedBytes() {
        return Utils.required(storedBytes, "stored_bytes");
    }

    /**
     * The {@code stored_bytes_limit} property.
     *
     * @return the value, never null
     */
    public Long storedBytesLimit() {
        return Utils.required(storedBytesLimit, "stored_bytes_limit");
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
        LlmAsyncUsageView that = (LlmAsyncUsageView) o;
        return Objects.equals(activeJobs, that.activeJobs)
                && Objects.equals(limits, that.limits)
                && Objects.equals(queuedItems, that.queuedItems)
                && Objects.equals(queuedItemsLimit, that.queuedItemsLimit)
                && Objects.equals(retentionHoursDefault, that.retentionHoursDefault)
                && Objects.equals(storedBytes, that.storedBytes)
                && Objects.equals(storedBytesLimit, that.storedBytesLimit)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                activeJobs,
                limits,
                queuedItems,
                queuedItemsLimit,
                retentionHoursDefault,
                storedBytes,
                storedBytesLimit,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "LlmAsyncUsageView{"
                + "activeJobs="
                + activeJobs
                + ", limits="
                + limits
                + ", queuedItems="
                + queuedItems
                + ", queuedItemsLimit="
                + queuedItemsLimit
                + ", retentionHoursDefault="
                + retentionHoursDefault
                + ", storedBytes="
                + storedBytes
                + ", storedBytesLimit="
                + storedBytesLimit
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link LlmAsyncUsageView}. */
    public static final class Builder {
        private Long activeJobs;
        private LlmAsyncLimits limits;
        private Long queuedItems;
        private Long queuedItemsLimit;
        private Integer retentionHoursDefault;
        private Long storedBytes;
        private Long storedBytesLimit;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Jobs in a non-terminal state.
         *
         * @param activeJobs the value
         * @return this builder
         */
        public Builder activeJobs(Long activeJobs) {
            this.activeJobs = activeJobs;
            return this;
        }

        /**
         * The {@code limits} property.
         *
         * @param limits the value
         * @return this builder
         */
        public Builder limits(LlmAsyncLimits limits) {
            this.limits = limits;
            return this;
        }

        /**
         * Items <code>pending</code> or <code>running</code>.
         *
         * @param queuedItems the value
         * @return this builder
         */
        public Builder queuedItems(Long queuedItems) {
            this.queuedItems = queuedItems;
            return this;
        }

        /**
         * The {@code queued_items_limit} property.
         *
         * @param queuedItemsLimit the value
         * @return this builder
         */
        public Builder queuedItemsLimit(Long queuedItemsLimit) {
            this.queuedItemsLimit = queuedItemsLimit;
            return this;
        }

        /**
         * The retention rule's built-in value in hours (the organization's own rule applies to jobs
         * finishing after it changed).
         *
         * @param retentionHoursDefault the value
         * @return this builder
         */
        public Builder retentionHoursDefault(Integer retentionHoursDefault) {
            this.retentionHoursDefault = retentionHoursDefault;
            return this;
        }

        /**
         * Ciphertext and reserved bytes of its files and jobs not yet purged.
         *
         * @param storedBytes the value
         * @return this builder
         */
        public Builder storedBytes(Long storedBytes) {
            this.storedBytes = storedBytes;
            return this;
        }

        /**
         * The {@code stored_bytes_limit} property.
         *
         * @param storedBytesLimit the value
         * @return this builder
         */
        public Builder storedBytesLimit(Long storedBytesLimit) {
            this.storedBytesLimit = storedBytesLimit;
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
         * The {@code LlmAsyncUsageView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public LlmAsyncUsageView build() {
            Utils.checkRequired(activeJobs, "active_jobs");
            Utils.checkRequired(limits, "limits");
            Utils.checkRequired(queuedItems, "queued_items");
            Utils.checkRequired(queuedItemsLimit, "queued_items_limit");
            Utils.checkRequired(retentionHoursDefault, "retention_hours_default");
            Utils.checkRequired(storedBytes, "stored_bytes");
            Utils.checkRequired(storedBytesLimit, "stored_bytes_limit");
            return new LlmAsyncUsageView(this);
        }
    }

    /**
     * Parse {@code json} as {@code LlmAsyncUsageView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static LlmAsyncUsageView fromJson(String json) {
        return Utils.parse(json, LlmAsyncUsageView.class);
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
