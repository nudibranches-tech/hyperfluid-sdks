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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * Inbound email pipeline request: extract attachments from incoming emails and land to S3.
 * Transport-agnostic — the <code>source</code> config determines how emails are received (IMAP,
 * SMTP, etc.)
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateInboundEmailPipelineRequest {
    @JsonProperty("allowed_senders")
    private List<SenderPattern> allowedSenders;

    @JsonProperty("decision")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<DecideStepConfig> decision = JsonField.missing();

    @JsonProperty("destination")
    private InboundEmailDestinationConfig destination;

    @JsonProperty("extraction")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<InboundEmailExtractionConfig> extraction = JsonField.missing();

    @JsonProperty("pipeline")
    private PipelineMetadata pipeline;

    @JsonProperty("security")
    private InboundEmailSecurityConfig security;

    @JsonProperty("source")
    private InboundEmailSourceConfig source;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateInboundEmailPipelineRequest() {}

    private CreateInboundEmailPipelineRequest(Builder builder) {
        this.allowedSenders = Utils.copyList(builder.allowedSenders);
        this.decision = builder.decision;
        this.destination = builder.destination;
        this.extraction = builder.extraction;
        this.pipeline = builder.pipeline;
        this.security = builder.security;
        this.source = builder.source;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateInboundEmailPipelineRequest}.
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
        builder.allowedSenders = Utils.mutableList(allowedSenders);
        builder.decision = decision;
        builder.destination = destination;
        builder.extraction = extraction;
        builder.pipeline = pipeline;
        builder.security = security;
        builder.source = source;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Optional allowlist of sender patterns. When non-empty, only emails whose <code>From</code>
     * address matches at least one pattern are processed; all others are skipped and marked as seen
     * without uploading attachments.
     *
     * @return the value, empty when unset
     */
    public Optional<List<SenderPattern>> allowedSenders() {
        return Optional.ofNullable(allowedSenders);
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
     * The {@code destination} property.
     *
     * @return the value, never null
     */
    public InboundEmailDestinationConfig destination() {
        return Utils.required(destination, "destination");
    }

    /**
     * The {@code extraction} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<InboundEmailExtractionConfig> extraction() {
        return extraction.asOptional();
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
     * The {@code security} property.
     *
     * @return the value, empty when unset
     */
    public Optional<InboundEmailSecurityConfig> security() {
        return Optional.ofNullable(security);
    }

    /**
     * The {@code source} property.
     *
     * @return the value, never null
     */
    public InboundEmailSourceConfig source() {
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
        CreateInboundEmailPipelineRequest that = (CreateInboundEmailPipelineRequest) o;
        return Objects.equals(allowedSenders, that.allowedSenders)
                && Objects.equals(decision, that.decision)
                && Objects.equals(destination, that.destination)
                && Objects.equals(extraction, that.extraction)
                && Objects.equals(pipeline, that.pipeline)
                && Objects.equals(security, that.security)
                && Objects.equals(source, that.source)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                allowedSenders,
                decision,
                destination,
                extraction,
                pipeline,
                security,
                source,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateInboundEmailPipelineRequest{"
                + "allowedSenders="
                + allowedSenders
                + ", decision="
                + decision
                + ", destination="
                + destination
                + ", extraction="
                + extraction
                + ", pipeline="
                + pipeline
                + ", security="
                + security
                + ", source="
                + source
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateInboundEmailPipelineRequest}. */
    public static final class Builder {
        private List<SenderPattern> allowedSenders;
        private JsonField<DecideStepConfig> decision = JsonField.missing();
        private InboundEmailDestinationConfig destination;
        private JsonField<InboundEmailExtractionConfig> extraction = JsonField.missing();
        private PipelineMetadata pipeline;
        private InboundEmailSecurityConfig security;
        private InboundEmailSourceConfig source;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Optional allowlist of sender patterns. When non-empty, only emails whose <code>From
         * </code> address matches at least one pattern are processed; all others are skipped and
         * marked as seen without uploading attachments.
         *
         * @param allowedSenders the value
         * @return this builder
         */
        public Builder allowedSenders(List<SenderPattern> allowedSenders) {
            this.allowedSenders = Utils.mutableList(allowedSenders);
            return this;
        }

        /**
         * Adds an item to {@code allowed_senders}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAllowedSendersItem(SenderPattern item) {
            if (this.allowedSenders == null) {
                this.allowedSenders = new ArrayList<>();
            }
            this.allowedSenders.add(item);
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
         * The {@code destination} property.
         *
         * @param destination the value
         * @return this builder
         */
        public Builder destination(InboundEmailDestinationConfig destination) {
            this.destination = destination;
            return this;
        }

        /**
         * The {@code extraction} property.
         *
         * @param extraction the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder extraction(InboundEmailExtractionConfig extraction) {
            this.extraction = JsonField.ofNullable(extraction);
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
         * The {@code security} property.
         *
         * @param security the value
         * @return this builder
         */
        public Builder security(InboundEmailSecurityConfig security) {
            this.security = security;
            return this;
        }

        /**
         * The {@code source} property.
         *
         * @param source the value
         * @return this builder
         */
        public Builder source(InboundEmailSourceConfig source) {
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
         * The {@code CreateInboundEmailPipelineRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateInboundEmailPipelineRequest build() {
            Utils.checkRequired(destination, "destination");
            Utils.checkRequired(pipeline, "pipeline");
            Utils.checkRequired(source, "source");
            return new CreateInboundEmailPipelineRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateInboundEmailPipelineRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateInboundEmailPipelineRequest fromJson(String json) {
        return Utils.parse(json, CreateInboundEmailPipelineRequest.class);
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
