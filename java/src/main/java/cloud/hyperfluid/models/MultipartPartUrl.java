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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class MultipartPartUrl {
    @JsonProperty("part_number")
    private Integer partNumber;

    @JsonProperty("upload_url")
    private String uploadUrl;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private MultipartPartUrl() {}

    private MultipartPartUrl(Builder builder) {
        this.partNumber = builder.partNumber;
        this.uploadUrl = builder.uploadUrl;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code MultipartPartUrl}.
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
        builder.partNumber = partNumber;
        builder.uploadUrl = uploadUrl;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code part_number} property.
     *
     * @return the value, never null
     */
    public Integer partNumber() {
        return Utils.required(partNumber, "part_number");
    }

    /**
     * The {@code upload_url} property.
     *
     * @return the value, never null
     */
    public String uploadUrl() {
        return Utils.required(uploadUrl, "upload_url");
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
        MultipartPartUrl that = (MultipartPartUrl) o;
        return Objects.equals(partNumber, that.partNumber)
                && Objects.equals(uploadUrl, that.uploadUrl)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(partNumber, uploadUrl, additionalProperties);
    }

    @Override
    public String toString() {
        return "MultipartPartUrl{"
                + "partNumber="
                + partNumber
                + ", uploadUrl="
                + uploadUrl
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link MultipartPartUrl}. */
    public static final class Builder {
        private Integer partNumber;
        private String uploadUrl;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code part_number} property.
         *
         * @param partNumber the value
         * @return this builder
         */
        public Builder partNumber(Integer partNumber) {
            this.partNumber = partNumber;
            return this;
        }

        /**
         * The {@code upload_url} property.
         *
         * @param uploadUrl the value
         * @return this builder
         */
        public Builder uploadUrl(String uploadUrl) {
            this.uploadUrl = uploadUrl;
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
         * The {@code MultipartPartUrl}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public MultipartPartUrl build() {
            Utils.checkRequired(partNumber, "part_number");
            Utils.checkRequired(uploadUrl, "upload_url");
            return new MultipartPartUrl(this);
        }
    }

    /**
     * Parse {@code json} as {@code MultipartPartUrl}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static MultipartPartUrl fromJson(String json) {
        return Utils.parse(json, MultipartPartUrl.class);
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
