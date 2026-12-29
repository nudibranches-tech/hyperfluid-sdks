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
 * A bucket of the environment, by its name.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class InboundEmailDestinationConfigHarborBucketVariant {
    @JsonProperty("bucket_name")
    private String bucketName;

    @JsonProperty("destination_prefix")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> destinationPrefix = JsonField.missing();

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("type")
    private String type = "harbor_bucket";

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private InboundEmailDestinationConfigHarborBucketVariant() {}

    private InboundEmailDestinationConfigHarborBucketVariant(Builder builder) {
        this.bucketName = builder.bucketName;
        this.destinationPrefix = builder.destinationPrefix;
        this.harborId = builder.harborId;
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code InboundEmailDestinationConfigHarborBucketVariant}.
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
        builder.harborId = harborId;
        builder.type = type;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Name of the destination bucket (must be Ready)
     *
     * @return the value, never null
     */
    public String bucketName() {
        return Utils.required(bucketName, "bucket_name");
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
     * Harbor UUID that owns the bucket
     *
     * @return the value, never null
     */
    public UUID harborId() {
        return Utils.required(harborId, "harbor_id");
    }

    /**
     * The {@code type} property.
     *
     * @return the value, never null
     */
    public String type() {
        return Utils.required(type, "type");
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
        InboundEmailDestinationConfigHarborBucketVariant that =
                (InboundEmailDestinationConfigHarborBucketVariant) o;
        return Objects.equals(bucketName, that.bucketName)
                && Objects.equals(destinationPrefix, that.destinationPrefix)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bucketName, destinationPrefix, harborId, type, additionalProperties);
    }

    @Override
    public String toString() {
        return "InboundEmailDestinationConfigHarborBucketVariant{"
                + "bucketName="
                + bucketName
                + ", destinationPrefix="
                + destinationPrefix
                + ", harborId="
                + harborId
                + ", type="
                + type
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link InboundEmailDestinationConfigHarborBucketVariant}. */
    public static final class Builder {
        private String bucketName;
        private JsonField<String> destinationPrefix = JsonField.missing();
        private UUID harborId;
        private String type = "harbor_bucket";
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Name of the destination bucket (must be Ready)
         *
         * @param bucketName the value
         * @return this builder
         */
        public Builder bucketName(String bucketName) {
            this.bucketName = bucketName;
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
         * Harbor UUID that owns the bucket
         *
         * @param harborId the value
         * @return this builder
         */
        public Builder harborId(UUID harborId) {
            this.harborId = harborId;
            return this;
        }

        /**
         * The {@code type} property.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(String type) {
            this.type = type;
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
         * The {@code InboundEmailDestinationConfigHarborBucketVariant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public InboundEmailDestinationConfigHarborBucketVariant build() {
            Utils.checkRequired(bucketName, "bucket_name");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(type, "type");
            return new InboundEmailDestinationConfigHarborBucketVariant(this);
        }
    }

    /**
     * Parse {@code json} as {@code InboundEmailDestinationConfigHarborBucketVariant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static InboundEmailDestinationConfigHarborBucketVariant fromJson(String json) {
        return Utils.parse(json, InboundEmailDestinationConfigHarborBucketVariant.class);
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
