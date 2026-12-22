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

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * The retention of deferred content for one organization: what applies, where it comes from, and
 * the bounds a new value must stay within.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class LlmAsyncRetentionView {
    @JsonProperty("available")
    private Boolean available;

    @JsonProperty("default_hours")
    private Integer defaultHours;

    @JsonProperty("hours")
    private Integer hours;

    @JsonProperty("max_hours")
    private Integer maxHours;

    @JsonProperty("min_hours")
    private Integer minHours;

    @JsonProperty("organization_hours")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> organizationHours = JsonField.missing();

    @JsonProperty("source")
    private LlmAsyncRetentionSource source;

    @JsonProperty("updated_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> updatedAt = JsonField.missing();

    @JsonProperty("updated_by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> updatedBy = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private LlmAsyncRetentionView() {}

    private LlmAsyncRetentionView(Builder builder) {
        this.available = builder.available;
        this.defaultHours = builder.defaultHours;
        this.hours = builder.hours;
        this.maxHours = builder.maxHours;
        this.minHours = builder.minHours;
        this.organizationHours = builder.organizationHours;
        this.source = builder.source;
        this.updatedAt = builder.updatedAt;
        this.updatedBy = builder.updatedBy;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code LlmAsyncRetentionView}.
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
        builder.available = available;
        builder.defaultHours = defaultHours;
        builder.hours = hours;
        builder.maxHours = maxHours;
        builder.minHours = minHours;
        builder.organizationHours = organizationHours;
        builder.source = source;
        builder.updatedAt = updatedAt;
        builder.updatedBy = updatedBy;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Whether the plane runs on this platform: off, the rule cannot be set.
     *
     * @return the value, never null
     */
    public Boolean available() {
        return Utils.required(available, "available");
    }

    /**
     * What applies without the organization's value: the platform default, else the built-in value.
     *
     * @return the value, never null
     */
    public Integer defaultHours() {
        return Utils.required(defaultHours, "default_hours");
    }

    /**
     * Hours the content of a batch or an async request is kept after it ends, for jobs that end
     * from now on.
     *
     * @return the value, never null
     */
    public Integer hours() {
        return Utils.required(hours, "hours");
    }

    /**
     * The {@code max_hours} property.
     *
     * @return the value, never null
     */
    public Integer maxHours() {
        return Utils.required(maxHours, "max_hours");
    }

    /**
     * The {@code min_hours} property.
     *
     * @return the value, never null
     */
    public Integer minHours() {
        return Utils.required(minHours, "min_hours");
    }

    /**
     * The organization's own value, when it set one.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> organizationHours() {
        return organizationHours.asOptional();
    }

    /**
     * The {@code source} property.
     *
     * @return the value, never null
     */
    public LlmAsyncRetentionSource source() {
        return Utils.required(source, "source");
    }

    /**
     * When the organization's value was last set.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> updatedAt() {
        return updatedAt.asOptional();
    }

    /**
     * Who set the organization's value (an email, or a service account's client id).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> updatedBy() {
        return updatedBy.asOptional();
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
        LlmAsyncRetentionView that = (LlmAsyncRetentionView) o;
        return Objects.equals(available, that.available)
                && Objects.equals(defaultHours, that.defaultHours)
                && Objects.equals(hours, that.hours)
                && Objects.equals(maxHours, that.maxHours)
                && Objects.equals(minHours, that.minHours)
                && Objects.equals(organizationHours, that.organizationHours)
                && Objects.equals(source, that.source)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(updatedBy, that.updatedBy)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                available,
                defaultHours,
                hours,
                maxHours,
                minHours,
                organizationHours,
                source,
                updatedAt,
                updatedBy,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "LlmAsyncRetentionView{"
                + "available="
                + available
                + ", defaultHours="
                + defaultHours
                + ", hours="
                + hours
                + ", maxHours="
                + maxHours
                + ", minHours="
                + minHours
                + ", organizationHours="
                + organizationHours
                + ", source="
                + source
                + ", updatedAt="
                + updatedAt
                + ", updatedBy="
                + updatedBy
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link LlmAsyncRetentionView}. */
    public static final class Builder {
        private Boolean available;
        private Integer defaultHours;
        private Integer hours;
        private Integer maxHours;
        private Integer minHours;
        private JsonField<Integer> organizationHours = JsonField.missing();
        private LlmAsyncRetentionSource source;
        private JsonField<OffsetDateTime> updatedAt = JsonField.missing();
        private JsonField<String> updatedBy = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Whether the plane runs on this platform: off, the rule cannot be set.
         *
         * @param available the value
         * @return this builder
         */
        public Builder available(Boolean available) {
            this.available = available;
            return this;
        }

        /**
         * What applies without the organization's value: the platform default, else the built-in
         * value.
         *
         * @param defaultHours the value
         * @return this builder
         */
        public Builder defaultHours(Integer defaultHours) {
            this.defaultHours = defaultHours;
            return this;
        }

        /**
         * Hours the content of a batch or an async request is kept after it ends, for jobs that end
         * from now on.
         *
         * @param hours the value
         * @return this builder
         */
        public Builder hours(Integer hours) {
            this.hours = hours;
            return this;
        }

        /**
         * The {@code max_hours} property.
         *
         * @param maxHours the value
         * @return this builder
         */
        public Builder maxHours(Integer maxHours) {
            this.maxHours = maxHours;
            return this;
        }

        /**
         * The {@code min_hours} property.
         *
         * @param minHours the value
         * @return this builder
         */
        public Builder minHours(Integer minHours) {
            this.minHours = minHours;
            return this;
        }

        /**
         * The organization's own value, when it set one.
         *
         * @param organizationHours the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder organizationHours(Integer organizationHours) {
            this.organizationHours = JsonField.ofNullable(organizationHours);
            return this;
        }

        /**
         * The {@code source} property.
         *
         * @param source the value
         * @return this builder
         */
        public Builder source(LlmAsyncRetentionSource source) {
            this.source = source;
            return this;
        }

        /**
         * When the organization's value was last set.
         *
         * @param updatedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = JsonField.ofNullable(updatedAt);
            return this;
        }

        /**
         * Who set the organization's value (an email, or a service account's client id).
         *
         * @param updatedBy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder updatedBy(String updatedBy) {
            this.updatedBy = JsonField.ofNullable(updatedBy);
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
         * The {@code LlmAsyncRetentionView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public LlmAsyncRetentionView build() {
            Utils.checkRequired(available, "available");
            Utils.checkRequired(defaultHours, "default_hours");
            Utils.checkRequired(hours, "hours");
            Utils.checkRequired(maxHours, "max_hours");
            Utils.checkRequired(minHours, "min_hours");
            Utils.checkRequired(source, "source");
            return new LlmAsyncRetentionView(this);
        }
    }

    /**
     * Parse {@code json} as {@code LlmAsyncRetentionView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static LlmAsyncRetentionView fromJson(String json) {
        return Utils.parse(json, LlmAsyncRetentionView.class);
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
