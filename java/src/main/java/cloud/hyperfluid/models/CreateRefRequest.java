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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateRefRequest {
    @JsonProperty("key")
    private String key;

    @JsonProperty("pipeline_checksum")
    private String pipelineChecksum;

    @JsonProperty("pipeline_id")
    private UUID pipelineId;

    @JsonProperty("status")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<RefStatus> status = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateRefRequest() {}

    private CreateRefRequest(Builder builder) {
        this.key = builder.key;
        this.pipelineChecksum = builder.pipelineChecksum;
        this.pipelineId = builder.pipelineId;
        this.status = builder.status;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateRefRequest}.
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
        builder.key = key;
        builder.pipelineChecksum = pipelineChecksum;
        builder.pipelineId = pipelineId;
        builder.status = status;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code key} property.
     *
     * @return the value, never null
     */
    public String key() {
        return Utils.required(key, "key");
    }

    /**
     * The {@code pipeline_checksum} property.
     *
     * @return the value, never null
     */
    public String pipelineChecksum() {
        return Utils.required(pipelineChecksum, "pipeline_checksum");
    }

    /**
     * The {@code pipeline_id} property.
     *
     * @return the value, never null
     */
    public UUID pipelineId() {
        return Utils.required(pipelineId, "pipeline_id");
    }

    /**
     * The {@code status} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<RefStatus> status() {
        return status.asOptional();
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
        CreateRefRequest that = (CreateRefRequest) o;
        return Objects.equals(key, that.key)
                && Objects.equals(pipelineChecksum, that.pipelineChecksum)
                && Objects.equals(pipelineId, that.pipelineId)
                && Objects.equals(status, that.status)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(key, pipelineChecksum, pipelineId, status, additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateRefRequest{"
                + "key="
                + key
                + ", pipelineChecksum="
                + pipelineChecksum
                + ", pipelineId="
                + pipelineId
                + ", status="
                + status
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateRefRequest}. */
    public static final class Builder {
        private String key;
        private String pipelineChecksum;
        private UUID pipelineId;
        private JsonField<RefStatus> status = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code key} property.
         *
         * @param key the value
         * @return this builder
         */
        public Builder key(String key) {
            this.key = key;
            return this;
        }

        /**
         * The {@code pipeline_checksum} property.
         *
         * @param pipelineChecksum the value
         * @return this builder
         */
        public Builder pipelineChecksum(String pipelineChecksum) {
            this.pipelineChecksum = pipelineChecksum;
            return this;
        }

        /**
         * The {@code pipeline_id} property.
         *
         * @param pipelineId the value
         * @return this builder
         */
        public Builder pipelineId(UUID pipelineId) {
            this.pipelineId = pipelineId;
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder status(RefStatus status) {
            this.status = JsonField.ofNullable(status);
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
         * The {@code CreateRefRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateRefRequest build() {
            Utils.checkRequired(key, "key");
            Utils.checkRequired(pipelineChecksum, "pipeline_checksum");
            Utils.checkRequired(pipelineId, "pipeline_id");
            return new CreateRefRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateRefRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateRefRequest fromJson(String json) {
        return Utils.parse(json, CreateRefRequest.class);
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
