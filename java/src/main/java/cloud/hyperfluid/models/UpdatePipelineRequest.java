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
 * Request body for PATCH /organizations/{org_id}/pipelines/{pipeline_id}
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpdatePipelineRequest {
    @JsonProperty("max_duration_minutes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> maxDurationMinutes = JsonField.missing();

    @JsonProperty("suspend")
    private Boolean suspend;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdatePipelineRequest() {}

    private UpdatePipelineRequest(Builder builder) {
        this.maxDurationMinutes = builder.maxDurationMinutes;
        this.suspend = builder.suspend;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdatePipelineRequest}.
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
        builder.suspend = suspend;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Wall-clock budget for one run, in minutes (1..=1440), or <code>null</code> to hand the budget
     * back to the schedule — three times its interval, clamped into 15 minutes ..= 6 hours.
     *
     * <p>Applied as stated rather than as a patch, like <code>suspend</code> beside it: this is the
     * value the pipeline should end up with. An omitted field therefore means "automatic", which is
     * what every pipeline had before the column existed, so a caller written against the older
     * shape is unaffected.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> maxDurationMinutes() {
        return maxDurationMinutes.asOptional();
    }

    /**
     * When true the underlying CronJob is suspended (no new runs will be scheduled).
     *
     * @return the value, never null
     */
    public Boolean suspend() {
        return Utils.required(suspend, "suspend");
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
        UpdatePipelineRequest that = (UpdatePipelineRequest) o;
        return Objects.equals(maxDurationMinutes, that.maxDurationMinutes)
                && Objects.equals(suspend, that.suspend)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(maxDurationMinutes, suspend, additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdatePipelineRequest{"
                + "maxDurationMinutes="
                + maxDurationMinutes
                + ", suspend="
                + suspend
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdatePipelineRequest}. */
    public static final class Builder {
        private JsonField<Integer> maxDurationMinutes = JsonField.missing();
        private Boolean suspend;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Wall-clock budget for one run, in minutes (1..=1440), or <code>null</code> to hand the
         * budget back to the schedule — three times its interval, clamped into 15 minutes ..= 6
         * hours.
         *
         * <p>Applied as stated rather than as a patch, like <code>suspend</code> beside it: this is
         * the value the pipeline should end up with. An omitted field therefore means "automatic",
         * which is what every pipeline had before the column existed, so a caller written against
         * the older shape is unaffected.
         *
         * @param maxDurationMinutes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder maxDurationMinutes(Integer maxDurationMinutes) {
            this.maxDurationMinutes = JsonField.ofNullable(maxDurationMinutes);
            return this;
        }

        /**
         * When true the underlying CronJob is suspended (no new runs will be scheduled).
         *
         * @param suspend the value
         * @return this builder
         */
        public Builder suspend(Boolean suspend) {
            this.suspend = suspend;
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
         * The {@code UpdatePipelineRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdatePipelineRequest build() {
            Utils.checkRequired(suspend, "suspend");
            return new UpdatePipelineRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdatePipelineRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UpdatePipelineRequest fromJson(String json) {
        return Utils.parse(json, UpdatePipelineRequest.class);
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
