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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/**
 * Parts of the caller's open multipart transit upload to sign again.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SignArchivePartUrlsRequest {
    @JsonProperty("part_numbers")
    private List<Integer> partNumbers;

    @JsonProperty("upload_id")
    private String uploadId;

    @JsonProperty("upload_operation_id")
    private UUID uploadOperationId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SignArchivePartUrlsRequest() {}

    private SignArchivePartUrlsRequest(Builder builder) {
        this.partNumbers = Utils.copyList(builder.partNumbers);
        this.uploadId = builder.uploadId;
        this.uploadOperationId = builder.uploadOperationId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SignArchivePartUrlsRequest}.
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
        builder.partNumbers = Utils.mutableList(partNumbers);
        builder.uploadId = uploadId;
        builder.uploadOperationId = uploadOperationId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * At most 100, each one a part prepare named.
     *
     * @return the value, never null
     */
    public List<Integer> partNumbers() {
        return Utils.required(partNumbers, "part_numbers");
    }

    /**
     * The multipart upload prepare started.
     *
     * @return the value, never null
     */
    public String uploadId() {
        return Utils.required(uploadId, "upload_id");
    }

    /**
     * The reservation prepare returned.
     *
     * @return the value, never null
     */
    public UUID uploadOperationId() {
        return Utils.required(uploadOperationId, "upload_operation_id");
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
        SignArchivePartUrlsRequest that = (SignArchivePartUrlsRequest) o;
        return Objects.equals(partNumbers, that.partNumbers)
                && Objects.equals(uploadId, that.uploadId)
                && Objects.equals(uploadOperationId, that.uploadOperationId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(partNumbers, uploadId, uploadOperationId, additionalProperties);
    }

    @Override
    public String toString() {
        return "SignArchivePartUrlsRequest{"
                + "partNumbers="
                + partNumbers
                + ", uploadId="
                + uploadId
                + ", uploadOperationId="
                + uploadOperationId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SignArchivePartUrlsRequest}. */
    public static final class Builder {
        private List<Integer> partNumbers;
        private String uploadId;
        private UUID uploadOperationId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * At most 100, each one a part prepare named.
         *
         * @param partNumbers the value
         * @return this builder
         */
        public Builder partNumbers(List<Integer> partNumbers) {
            this.partNumbers = Utils.mutableList(partNumbers);
            return this;
        }

        /**
         * Adds an item to {@code part_numbers}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPartNumbersItem(Integer item) {
            if (this.partNumbers == null) {
                this.partNumbers = new ArrayList<>();
            }
            this.partNumbers.add(item);
            return this;
        }

        /**
         * The multipart upload prepare started.
         *
         * @param uploadId the value
         * @return this builder
         */
        public Builder uploadId(String uploadId) {
            this.uploadId = uploadId;
            return this;
        }

        /**
         * The reservation prepare returned.
         *
         * @param uploadOperationId the value
         * @return this builder
         */
        public Builder uploadOperationId(UUID uploadOperationId) {
            this.uploadOperationId = uploadOperationId;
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
         * The {@code SignArchivePartUrlsRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SignArchivePartUrlsRequest build() {
            Utils.checkRequired(partNumbers, "part_numbers");
            Utils.checkRequired(uploadId, "upload_id");
            Utils.checkRequired(uploadOperationId, "upload_operation_id");
            return new SignArchivePartUrlsRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code SignArchivePartUrlsRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SignArchivePartUrlsRequest fromJson(String json) {
        return Utils.parse(json, SignArchivePartUrlsRequest.class);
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
