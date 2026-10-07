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

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class S3SessionCredentials {
    @JsonProperty("access_key_id")
    private String accessKeyId;

    @JsonProperty("endpoint")
    private String endpoint;

    @JsonProperty("expires_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> expiresAt = JsonField.missing();

    @JsonProperty("internal_endpoint")
    private String internalEndpoint;

    @JsonProperty("region")
    private String region;

    @JsonProperty("secret_access_key")
    private String secretAccessKey;

    @JsonProperty("session_token")
    private String sessionToken;

    @JsonProperty("tenant")
    private String tenant;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private S3SessionCredentials() {}

    private S3SessionCredentials(Builder builder) {
        this.accessKeyId = builder.accessKeyId;
        this.endpoint = builder.endpoint;
        this.expiresAt = builder.expiresAt;
        this.internalEndpoint = builder.internalEndpoint;
        this.region = builder.region;
        this.secretAccessKey = builder.secretAccessKey;
        this.sessionToken = builder.sessionToken;
        this.tenant = builder.tenant;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code S3SessionCredentials}.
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
        builder.expiresAt = expiresAt;
        builder.internalEndpoint = internalEndpoint;
        builder.region = region;
        builder.secretAccessKey = secretAccessKey;
        builder.sessionToken = sessionToken;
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
     * The {@code endpoint} property.
     *
     * @return the value, never null
     */
    public String endpoint() {
        return Utils.required(endpoint, "endpoint");
    }

    /**
     * The {@code expires_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> expiresAt() {
        return expiresAt.asOptional();
    }

    /**
     * The {@code internal_endpoint} property.
     *
     * @return the value, never null
     */
    public String internalEndpoint() {
        return Utils.required(internalEndpoint, "internal_endpoint");
    }

    /**
     * SigV4 signs over the region: ours is the RGW zonegroup <code>api_name</code> (<code>default
     * </code>), not <code>us-east-1</code>. Wrong value fails every signature check.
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
     * The {@code session_token} property.
     *
     * @return the value, never null
     */
    public String sessionToken() {
        return Utils.required(sessionToken, "session_token");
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
        S3SessionCredentials that = (S3SessionCredentials) o;
        return Objects.equals(accessKeyId, that.accessKeyId)
                && Objects.equals(endpoint, that.endpoint)
                && Objects.equals(expiresAt, that.expiresAt)
                && Objects.equals(internalEndpoint, that.internalEndpoint)
                && Objects.equals(region, that.region)
                && Objects.equals(secretAccessKey, that.secretAccessKey)
                && Objects.equals(sessionToken, that.sessionToken)
                && Objects.equals(tenant, that.tenant)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                accessKeyId,
                endpoint,
                expiresAt,
                internalEndpoint,
                region,
                secretAccessKey,
                sessionToken,
                tenant,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "S3SessionCredentials{"
                + "accessKeyId="
                + accessKeyId
                + ", endpoint="
                + endpoint
                + ", expiresAt="
                + expiresAt
                + ", internalEndpoint="
                + internalEndpoint
                + ", region="
                + region
                + ", secretAccessKey="
                + secretAccessKey
                + ", sessionToken="
                + sessionToken
                + ", tenant="
                + tenant
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link S3SessionCredentials}. */
    public static final class Builder {
        private String accessKeyId;
        private String endpoint;
        private JsonField<OffsetDateTime> expiresAt = JsonField.missing();
        private String internalEndpoint;
        private String region;
        private String secretAccessKey;
        private String sessionToken;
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
         * The {@code endpoint} property.
         *
         * @param endpoint the value
         * @return this builder
         */
        public Builder endpoint(String endpoint) {
            this.endpoint = endpoint;
            return this;
        }

        /**
         * The {@code expires_at} property.
         *
         * @param expiresAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder expiresAt(OffsetDateTime expiresAt) {
            this.expiresAt = JsonField.ofNullable(expiresAt);
            return this;
        }

        /**
         * The {@code internal_endpoint} property.
         *
         * @param internalEndpoint the value
         * @return this builder
         */
        public Builder internalEndpoint(String internalEndpoint) {
            this.internalEndpoint = internalEndpoint;
            return this;
        }

        /**
         * SigV4 signs over the region: ours is the RGW zonegroup <code>api_name</code> (<code>
         * default</code>), not <code>us-east-1</code>. Wrong value fails every signature check.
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
         * The {@code session_token} property.
         *
         * @param sessionToken the value
         * @return this builder
         */
        public Builder sessionToken(String sessionToken) {
            this.sessionToken = sessionToken;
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
         * The {@code S3SessionCredentials}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public S3SessionCredentials build() {
            Utils.checkRequired(accessKeyId, "access_key_id");
            Utils.checkRequired(endpoint, "endpoint");
            Utils.checkRequired(internalEndpoint, "internal_endpoint");
            Utils.checkRequired(region, "region");
            Utils.checkRequired(secretAccessKey, "secret_access_key");
            Utils.checkRequired(sessionToken, "session_token");
            Utils.checkRequired(tenant, "tenant");
            return new S3SessionCredentials(this);
        }
    }

    /**
     * Parse {@code json} as {@code S3SessionCredentials}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static S3SessionCredentials fromJson(String json) {
        return Utils.parse(json, S3SessionCredentials.class);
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
