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
 * Information about a completed part, used when finalizing multipart upload
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CompletedPartInfo {
    @JsonProperty("e_tag")
    private String eTag;

    @JsonProperty("part_number")
    private Integer partNumber;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CompletedPartInfo() {}

    private CompletedPartInfo(Builder builder) {
        this.eTag = builder.eTag;
        this.partNumber = builder.partNumber;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CompletedPartInfo}.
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
        builder.eTag = eTag;
        builder.partNumber = partNumber;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * ETag returned by S3 after uploading the part
     *
     * @return the value, never null
     */
    public String eTag() {
        return Utils.required(eTag, "e_tag");
    }

    /**
     * Part number (1-indexed as per S3 API)
     *
     * @return the value, never null
     */
    public Integer partNumber() {
        return Utils.required(partNumber, "part_number");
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
        CompletedPartInfo that = (CompletedPartInfo) o;
        return Objects.equals(eTag, that.eTag)
                && Objects.equals(partNumber, that.partNumber)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(eTag, partNumber, additionalProperties);
    }

    @Override
    public String toString() {
        return "CompletedPartInfo{"
                + "eTag="
                + eTag
                + ", partNumber="
                + partNumber
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CompletedPartInfo}. */
    public static final class Builder {
        private String eTag;
        private Integer partNumber;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * ETag returned by S3 after uploading the part
         *
         * @param eTag the value
         * @return this builder
         */
        public Builder eTag(String eTag) {
            this.eTag = eTag;
            return this;
        }

        /**
         * Part number (1-indexed as per S3 API)
         *
         * @param partNumber the value
         * @return this builder
         */
        public Builder partNumber(Integer partNumber) {
            this.partNumber = partNumber;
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
         * The {@code CompletedPartInfo}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CompletedPartInfo build() {
            Utils.checkRequired(eTag, "e_tag");
            Utils.checkRequired(partNumber, "part_number");
            return new CompletedPartInfo(this);
        }
    }

    /**
     * Parse {@code json} as {@code CompletedPartInfo}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CompletedPartInfo fromJson(String json) {
        return Utils.parse(json, CompletedPartInfo.class);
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
