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
import java.util.UUID;

/**
 * Create a SharePoint connector: copy files from a SharePoint document library into an S3 bucket,
 * optionally extracting their text into an Iceberg table.
 *
 * <p>The extraction block is [<code>GDriveExtractionConfig</code>], reused rather than copied.
 * Nothing in it is specific to Google Drive — it is "the extraction step a file connector appends",
 * with the same two variants and the same OCR configuration — and the name lags for the reason [
 * <code>api_key::ApiKey</code>]'s does: renaming it would churn the OpenAPI schema, the generated
 * console client and the CLI's progenitor types for no behavioural gain.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateSharePointPipelineRequest {
    @JsonProperty("bucket_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> bucketName = JsonField.missing();

    @JsonProperty("decision")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<DecideStepConfig> decision = JsonField.missing();

    @JsonProperty("destination_prefix")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> destinationPrefix = JsonField.missing();

    @JsonProperty("external_destination")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ExternalS3Bucket> externalDestination = JsonField.missing();

    @JsonProperty("extraction")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<GDriveExtractionConfig> extraction = JsonField.missing();

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("pipeline")
    private PipelineMetadata pipeline;

    @JsonProperty("source")
    private SharePointSourceConfig source;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateSharePointPipelineRequest() {}

    private CreateSharePointPipelineRequest(Builder builder) {
        this.bucketName = builder.bucketName;
        this.decision = builder.decision;
        this.destinationPrefix = builder.destinationPrefix;
        this.externalDestination = builder.externalDestination;
        this.extraction = builder.extraction;
        this.harborId = builder.harborId;
        this.pipeline = builder.pipeline;
        this.source = builder.source;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateSharePointPipelineRequest}.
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
        builder.decision = decision;
        builder.destinationPrefix = destinationPrefix;
        builder.externalDestination = externalDestination;
        builder.extraction = extraction;
        builder.harborId = harborId;
        builder.pipeline = pipeline;
        builder.source = source;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * HFBucket CRD name (must be Ready). Exactly one of <code>bucket_name</code> and <code>
     * external_destination</code> is required.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> bucketName() {
        return bucketName.asOptional();
    }

    /**
     * The {@code decision} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<DecideStepConfig> decision() {
        return decision.asOptional();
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
     * The {@code extraction} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<GDriveExtractionConfig> extraction() {
        return extraction.asOptional();
    }

    /**
     * Harbor UUID that owns the destination bucket
     *
     * @return the value, never null
     */
    public UUID harborId() {
        return Utils.required(harborId, "harbor_id");
    }

    /**
     * The {@code pipeline} property.
     *
     * @return the value, never null
     */
    public PipelineMetadata pipeline() {
        return Utils.required(pipeline, "pipeline");
    }

    /**
     * The {@code source} property.
     *
     * @return the value, never null
     */
    public SharePointSourceConfig source() {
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
        CreateSharePointPipelineRequest that = (CreateSharePointPipelineRequest) o;
        return Objects.equals(bucketName, that.bucketName)
                && Objects.equals(decision, that.decision)
                && Objects.equals(destinationPrefix, that.destinationPrefix)
                && Objects.equals(externalDestination, that.externalDestination)
                && Objects.equals(extraction, that.extraction)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(pipeline, that.pipeline)
                && Objects.equals(source, that.source)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                bucketName,
                decision,
                destinationPrefix,
                externalDestination,
                extraction,
                harborId,
                pipeline,
                source,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateSharePointPipelineRequest{"
                + "bucketName="
                + bucketName
                + ", decision="
                + decision
                + ", destinationPrefix="
                + destinationPrefix
                + ", externalDestination="
                + externalDestination
                + ", extraction="
                + extraction
                + ", harborId="
                + harborId
                + ", pipeline="
                + pipeline
                + ", source="
                + source
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateSharePointPipelineRequest}. */
    public static final class Builder {
        private JsonField<String> bucketName = JsonField.missing();
        private JsonField<DecideStepConfig> decision = JsonField.missing();
        private JsonField<String> destinationPrefix = JsonField.missing();
        private JsonField<ExternalS3Bucket> externalDestination = JsonField.missing();
        private JsonField<GDriveExtractionConfig> extraction = JsonField.missing();
        private UUID harborId;
        private PipelineMetadata pipeline;
        private SharePointSourceConfig source;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * HFBucket CRD name (must be Ready). Exactly one of <code>bucket_name</code> and <code>
         * external_destination</code> is required.
         *
         * @param bucketName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder bucketName(String bucketName) {
            this.bucketName = JsonField.ofNullable(bucketName);
            return this;
        }

        /**
         * The {@code decision} property.
         *
         * @param decision the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder decision(DecideStepConfig decision) {
            this.decision = JsonField.ofNullable(decision);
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
         * The {@code extraction} property.
         *
         * @param extraction the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder extraction(GDriveExtractionConfig extraction) {
            this.extraction = JsonField.ofNullable(extraction);
            return this;
        }

        /**
         * Harbor UUID that owns the destination bucket
         *
         * @param harborId the value
         * @return this builder
         */
        public Builder harborId(UUID harborId) {
            this.harborId = harborId;
            return this;
        }

        /**
         * The {@code pipeline} property.
         *
         * @param pipeline the value
         * @return this builder
         */
        public Builder pipeline(PipelineMetadata pipeline) {
            this.pipeline = pipeline;
            return this;
        }

        /**
         * The {@code source} property.
         *
         * @param source the value
         * @return this builder
         */
        public Builder source(SharePointSourceConfig source) {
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
         * The {@code CreateSharePointPipelineRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateSharePointPipelineRequest build() {
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(pipeline, "pipeline");
            Utils.checkRequired(source, "source");
            return new CreateSharePointPipelineRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateSharePointPipelineRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateSharePointPipelineRequest fromJson(String json) {
        return Utils.parse(json, CreateSharePointPipelineRequest.class);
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
