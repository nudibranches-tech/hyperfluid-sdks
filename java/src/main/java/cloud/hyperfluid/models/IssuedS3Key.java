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
public final class IssuedS3Key {
    @JsonProperty("access_key_id")
    private String accessKeyId;

    @JsonProperty("endpoint")
    private String endpoint;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("key_epoch")
    private Integer keyEpoch;

    @JsonProperty("region")
    private String region;

    @JsonProperty("secret_access_key")
    private String secretAccessKey;

    @JsonProperty("tenant")
    private String tenant;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private IssuedS3Key() {}

    private IssuedS3Key(Builder builder) {
        this.accessKeyId = builder.accessKeyId;
        this.endpoint = builder.endpoint;
        this.id = builder.id;
        this.keyEpoch = builder.keyEpoch;
        this.region = builder.region;
        this.secretAccessKey = builder.secretAccessKey;
        this.tenant = builder.tenant;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code IssuedS3Key}.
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
        builder.accessKeyId = accessKeyId;
        builder.endpoint = endpoint;
        builder.id = id;
        builder.keyEpoch = keyEpoch;
        builder.region = region;
        builder.secretAccessKey = secretAccessKey;
        builder.tenant = tenant;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code access_key_id} property.
     *
     * @return the value, never null
     */
    public String accessKeyId() {
        return Utils.required(accessKeyId, "access_key_id");
    }

    /**
     * A long-lived key is only valid at the gateway; presenting it to RGW answers <code>
     * InvalidAccessKeyId</code>.
     *
     * @return the value, never null
     */
    public String endpoint() {
        return Utils.required(endpoint, "endpoint");
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public UUID id() {
        return Utils.required(id, "id");
    }

    /**
     * The {@code key_epoch} property.
     *
     * @return the value, never null
     */
    public Integer keyEpoch() {
        return Utils.required(keyEpoch, "key_epoch");
    }

    /**
     * The {@code region} property.
     *
     * @return the value, never null
     */
    public String region() {
        return Utils.required(region, "region");
    }

    /**
     * The {@code secret_access_key} property.
     *
     * @return the value, never null
     */
    public String secretAccessKey() {
        return Utils.required(secretAccessKey, "secret_access_key");
    }

    /**
     * The {@code tenant} property.
     *
     * @return the value, never null
     */
    public String tenant() {
        return Utils.required(tenant, "tenant");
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
        IssuedS3Key that = (IssuedS3Key) o;
        return Objects.equals(accessKeyId, that.accessKeyId)
                && Objects.equals(endpoint, that.endpoint)
                && Objects.equals(id, that.id)
                && Objects.equals(keyEpoch, that.keyEpoch)
                && Objects.equals(region, that.region)
                && Objects.equals(secretAccessKey, that.secretAccessKey)
                && Objects.equals(tenant, that.tenant)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                accessKeyId,
                endpoint,
                id,
                keyEpoch,
                region,
                secretAccessKey,
                tenant,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "IssuedS3Key{"
                + "accessKeyId="
                + accessKeyId
                + ", endpoint="
                + endpoint
                + ", id="
                + id
                + ", keyEpoch="
                + keyEpoch
                + ", region="
                + region
                + ", secretAccessKey="
                + secretAccessKey
                + ", tenant="
                + tenant
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link IssuedS3Key}. */
    public static final class Builder {
        private String accessKeyId;
        private String endpoint;
        private UUID id;
        private Integer keyEpoch;
        private String region;
        private String secretAccessKey;
        private String tenant;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code access_key_id} property.
         *
         * @param accessKeyId the value
         * @return this builder
         */
        public Builder accessKeyId(String accessKeyId) {
            this.accessKeyId = accessKeyId;
            return this;
        }

        /**
         * A long-lived key is only valid at the gateway; presenting it to RGW answers <code>
         * InvalidAccessKeyId</code>.
         *
         * @param endpoint the value
         * @return this builder
         */
        public Builder endpoint(String endpoint) {
            this.endpoint = endpoint;
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        /**
         * The {@code key_epoch} property.
         *
         * @param keyEpoch the value
         * @return this builder
         */
        public Builder keyEpoch(Integer keyEpoch) {
            this.keyEpoch = keyEpoch;
            return this;
        }

        /**
         * The {@code region} property.
         *
         * @param region the value
         * @return this builder
         */
        public Builder region(String region) {
            this.region = region;
            return this;
        }

        /**
         * The {@code secret_access_key} property.
         *
         * @param secretAccessKey the value
         * @return this builder
         */
        public Builder secretAccessKey(String secretAccessKey) {
            this.secretAccessKey = secretAccessKey;
            return this;
        }

        /**
         * The {@code tenant} property.
         *
         * @param tenant the value
         * @return this builder
         */
        public Builder tenant(String tenant) {
            this.tenant = tenant;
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
         * The {@code IssuedS3Key}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public IssuedS3Key build() {
            Utils.checkRequired(accessKeyId, "access_key_id");
            Utils.checkRequired(endpoint, "endpoint");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(keyEpoch, "key_epoch");
            Utils.checkRequired(region, "region");
            Utils.checkRequired(secretAccessKey, "secret_access_key");
            Utils.checkRequired(tenant, "tenant");
            return new IssuedS3Key(this);
        }
    }

    /**
     * Parse {@code json} as {@code IssuedS3Key}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static IssuedS3Key fromJson(String json) {
        return Utils.parse(json, IssuedS3Key.class);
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
