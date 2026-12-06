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
 * Update a GDrive connector's settings. Same contract as [<code>UpdateSharePointPipelineRequest
 * </code>] - see it for what is and is not editable and why; the two connectors share one pipeline
 * shape ([<code>Self</code>]'s sibling <code>create_gdrive_pipeline_crd</code>/<code>
 * create_sharepoint_pipeline_crd</code> are deliberately identical, differing only in <code>source
 * </code>).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpdateGDrivePipelineRequest {
    @JsonProperty("bucket_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> bucketName = JsonField.missing();

    @JsonProperty("destination_prefix")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> destinationPrefix = JsonField.missing();

    @JsonProperty("external_destination")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ExternalS3Bucket> externalDestination = JsonField.missing();

    @JsonProperty("schedule")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> schedule = JsonField.missing();

    @JsonProperty("source")
    private UpdateGDriveSourceConfig source;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateGDrivePipelineRequest() {}

    private UpdateGDrivePipelineRequest(Builder builder) {
        this.bucketName = builder.bucketName;
        this.destinationPrefix = builder.destinationPrefix;
        this.externalDestination = builder.externalDestination;
        this.schedule = builder.schedule;
        this.source = builder.source;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateGDrivePipelineRequest}.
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
        builder.bucketName = bucketName;
        builder.destinationPrefix = destinationPrefix;
        builder.externalDestination = externalDestination;
        builder.schedule = schedule;
        builder.source = source;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * HFBucket CRD name (must be Ready). The destination is resolved in the harbor that owns the
     * bucket, which may differ from the pipeline's. Exactly one of <code>bucket_name</code> and
     * <code>external_destination</code> is required.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> bucketName() {
        return bucketName.asOptional();
    }

    /**
     * Optional prefix path within the destination bucket
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> destinationPrefix() {
        return destinationPrefix.asOptional();
    }

    /**
     * The {@code external_destination} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ExternalS3Bucket> externalDestination() {
        return externalDestination.asOptional();
    }

    /**
     * New cron expression or <code>"one_off"</code>. Omit to leave the schedule unchanged; see [
     * <code>UpdateSharePointPipelineRequest::schedule</code>] for why a one-off/recurring switch is
     * refused.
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
    public UpdateGDriveSourceConfig source() {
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
        UpdateGDrivePipelineRequest that = (UpdateGDrivePipelineRequest) o;
        return Objects.equals(bucketName, that.bucketName)
                && Objects.equals(destinationPrefix, that.destinationPrefix)
                && Objects.equals(externalDestination, that.externalDestination)
                && Objects.equals(schedule, that.schedule)
                && Objects.equals(source, that.source)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                bucketName,
                destinationPrefix,
                externalDestination,
                schedule,
                source,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateGDrivePipelineRequest{"
                + "bucketName="
                + bucketName
                + ", destinationPrefix="
                + destinationPrefix
                + ", externalDestination="
                + externalDestination
                + ", schedule="
                + schedule
                + ", source="
                + source
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdateGDrivePipelineRequest}. */
    public static final class Builder {
        private JsonField<String> bucketName = JsonField.missing();
        private JsonField<String> destinationPrefix = JsonField.missing();
        private JsonField<ExternalS3Bucket> externalDestination = JsonField.missing();
        private JsonField<String> schedule = JsonField.missing();
        private UpdateGDriveSourceConfig source;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * HFBucket CRD name (must be Ready). The destination is resolved in the harbor that owns
         * the bucket, which may differ from the pipeline's. Exactly one of <code>bucket_name</code>
         * and <code>external_destination</code> is required.
         *
         * @param bucketName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder bucketName(String bucketName) {
            this.bucketName = JsonField.ofNullable(bucketName);
            return this;
        }

        /**
         * Optional prefix path within the destination bucket
         *
         * @param destinationPrefix the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder destinationPrefix(String destinationPrefix) {
            this.destinationPrefix = JsonField.ofNullable(destinationPrefix);
            return this;
        }

        /**
         * The {@code external_destination} property.
         *
         * @param externalDestination the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder externalDestination(ExternalS3Bucket externalDestination) {
            this.externalDestination = JsonField.ofNullable(externalDestination);
            return this;
        }

        /**
         * New cron expression or <code>"one_off"</code>. Omit to leave the schedule unchanged; see
         * [<code>UpdateSharePointPipelineRequest::schedule</code>] for why a one-off/recurring
         * switch is refused.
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
        public Builder source(UpdateGDriveSourceConfig source) {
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
         * The {@code UpdateGDrivePipelineRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateGDrivePipelineRequest build() {
            Utils.checkRequired(source, "source");
            return new UpdateGDrivePipelineRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateGDrivePipelineRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UpdateGDrivePipelineRequest fromJson(String json) {
        return Utils.parse(json, UpdateGDrivePipelineRequest.class);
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
