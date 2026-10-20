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
import java.util.UUID;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateIcebergDataContainerRequestBody {
    @JsonProperty("data_dock_id")
    private UUID dataDockId;

    @JsonProperty("name")
    private String name;

    @JsonProperty("s3_bucket")
    private String s3Bucket;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateIcebergDataContainerRequestBody() {}

    private CreateIcebergDataContainerRequestBody(Builder builder) {
        this.dataDockId = builder.dataDockId;
        this.name = builder.name;
        this.s3Bucket = builder.s3Bucket;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateIcebergDataContainerRequestBody}.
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
        builder.dataDockId = dataDockId;
        builder.name = name;
        builder.s3Bucket = s3Bucket;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code data_dock_id} property.
     *
     * @return the value, never null
     */
    public UUID dataDockId() {
        return Utils.required(dataDockId, "data_dock_id");
    }

    /**
     * Becomes the <code>metadata.name</code> of the <code>TrinoCatalog</code> CR and the Trino
     * catalog name: lowercase letters, digits and <code>-</code>, starting and ending with a letter
     * or digit (e.g. <code>open-data-catalog</code>).
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code s3_bucket} property.
     *
     * @return the value, never null
     */
    public String s3Bucket() {
        return Utils.required(s3Bucket, "s3_bucket");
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
        CreateIcebergDataContainerRequestBody that = (CreateIcebergDataContainerRequestBody) o;
        return Objects.equals(dataDockId, that.dataDockId)
                && Objects.equals(name, that.name)
                && Objects.equals(s3Bucket, that.s3Bucket)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(dataDockId, name, s3Bucket, additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateIcebergDataContainerRequestBody{"
                + "dataDockId="
                + dataDockId
                + ", name="
                + name
                + ", s3Bucket="
                + s3Bucket
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateIcebergDataContainerRequestBody}. */
    public static final class Builder {
        private UUID dataDockId;
        private String name;
        private String s3Bucket;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code data_dock_id} property.
         *
         * @param dataDockId the value
         * @return this builder
         */
        public Builder dataDockId(UUID dataDockId) {
            this.dataDockId = dataDockId;
            return this;
        }

        /**
         * Becomes the <code>metadata.name</code> of the <code>TrinoCatalog</code> CR and the Trino
         * catalog name: lowercase letters, digits and <code>-</code>, starting and ending with a
         * letter or digit (e.g. <code>open-data-catalog</code>).
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code s3_bucket} property.
         *
         * @param s3Bucket the value
         * @return this builder
         */
        public Builder s3Bucket(String s3Bucket) {
            this.s3Bucket = s3Bucket;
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
         * The {@code CreateIcebergDataContainerRequestBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateIcebergDataContainerRequestBody build() {
            Utils.checkRequired(dataDockId, "data_dock_id");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(s3Bucket, "s3_bucket");
            return new CreateIcebergDataContainerRequestBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateIcebergDataContainerRequestBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateIcebergDataContainerRequestBody fromJson(String json) {
        return Utils.parse(json, CreateIcebergDataContainerRequestBody.class);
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
