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

/**
 * Configuration for a FileRouter destination Allows routing to different Data Docks with specific
 * prefixes
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DestinationConfig {
    @JsonProperty("bucket_id")
    private UUID bucketId;

    @JsonProperty("data_dock_id")
    private UUID dataDockId;

    @JsonProperty("prefix")
    private String prefix;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DestinationConfig() {}

    private DestinationConfig(Builder builder) {
        this.bucketId = builder.bucketId;
        this.dataDockId = builder.dataDockId;
        this.prefix = builder.prefix;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DestinationConfig}.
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
        builder.bucketId = bucketId;
        builder.dataDockId = dataDockId;
        builder.prefix = prefix;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * UUID of the bucket Data Container within the destination data dock
     *
     * @return the value, never null
     */
    public UUID bucketId() {
        return Utils.required(bucketId, "bucket_id");
    }

    /**
     * UUID of the destination Data Dock (S3)
     *
     * @return the value, never null
     */
    public UUID dataDockId() {
        return Utils.required(dataDockId, "data_dock_id");
    }

    /**
     * Prefix path within the destination bucket (e.g., "invoices/processed/")
     *
     * @return the value, never null
     */
    public String prefix() {
        return Utils.required(prefix, "prefix");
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
        DestinationConfig that = (DestinationConfig) o;
        return Objects.equals(bucketId, that.bucketId)
                && Objects.equals(dataDockId, that.dataDockId)
                && Objects.equals(prefix, that.prefix)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bucketId, dataDockId, prefix, additionalProperties);
    }

    @Override
    public String toString() {
        return "DestinationConfig{"
                + "bucketId="
                + bucketId
                + ", dataDockId="
                + dataDockId
                + ", prefix="
                + prefix
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DestinationConfig}. */
    public static final class Builder {
        private UUID bucketId;
        private UUID dataDockId;
        private String prefix;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * UUID of the bucket Data Container within the destination data dock
         *
         * @param bucketId the value
         * @return this builder
         */
        public Builder bucketId(UUID bucketId) {
            this.bucketId = bucketId;
            return this;
        }

        /**
         * UUID of the destination Data Dock (S3)
         *
         * @param dataDockId the value
         * @return this builder
         */
        public Builder dataDockId(UUID dataDockId) {
            this.dataDockId = dataDockId;
            return this;
        }

        /**
         * Prefix path within the destination bucket (e.g., "invoices/processed/")
         *
         * @param prefix the value
         * @return this builder
         */
        public Builder prefix(String prefix) {
            this.prefix = prefix;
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
         * The {@code DestinationConfig}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DestinationConfig build() {
            Utils.checkRequired(bucketId, "bucket_id");
            Utils.checkRequired(dataDockId, "data_dock_id");
            Utils.checkRequired(prefix, "prefix");
            return new DestinationConfig(this);
        }
    }

    /**
     * Parse {@code json} as {@code DestinationConfig}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DestinationConfig fromJson(String json) {
        return Utils.parse(json, DestinationConfig.class);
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
