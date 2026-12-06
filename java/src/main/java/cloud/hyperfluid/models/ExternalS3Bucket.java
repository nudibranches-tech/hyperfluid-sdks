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

/**
 * A bucket on an S3-compatible server outside this environment.
 *
 * <p>Shared by every bucket enum's <code>ExternalS3</code> variant and flattened into it, so the
 * wire shape is one flat object whose prefix field keeps the name its enum already uses. The access
 * key is never carried here: <code>credentials_secret</code> names a <code>json</code> secret of
 * the pipeline's own organization holding <code>
 * {"access_key_id": "...", "secret_access_key": "..."}</code>, which the operator resolves at
 * reconcile time.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ExternalS3Bucket {
    @JsonProperty("bucket_name")
    private String bucketName;

    @JsonProperty("credentials_secret")
    private SecretRef credentialsSecret;

    @JsonProperty("endpoint")
    private String endpoint;

    @JsonProperty("path_style")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> pathStyle = JsonField.missing();

    @JsonProperty("region")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> region = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ExternalS3Bucket() {}

    private ExternalS3Bucket(Builder builder) {
        this.bucketName = builder.bucketName;
        this.credentialsSecret = builder.credentialsSecret;
        this.endpoint = builder.endpoint;
        this.pathStyle = builder.pathStyle;
        this.region = builder.region;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ExternalS3Bucket}.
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
        builder.credentialsSecret = credentialsSecret;
        builder.endpoint = endpoint;
        builder.pathStyle = pathStyle;
        builder.region = region;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Bucket name on the external server.
     *
     * @return the value, never null
     */
    public String bucketName() {
        return Utils.required(bucketName, "bucket_name");
    }

    /**
     * The {@code credentials_secret} property.
     *
     * @return the value, never null
     */
    public SecretRef credentialsSecret() {
        return Utils.required(credentialsSecret, "credentials_secret");
    }

    /**
     * Base URL of the S3 API, for example <code>https://s3.example.com</code>. <code>https</code>
     * only unless the console allows insecure endpoints; never a host inside the cluster, a
     * loopback or a link-local address.
     *
     * @return the value, never null
     */
    public String endpoint() {
        return Utils.required(endpoint, "endpoint");
    }

    /**
     * Address the bucket as <code>endpoint/bucket</code> instead of <code>bucket.endpoint</code>.
     * Defaults to <code>true</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> pathStyle() {
        return pathStyle.asOptional();
    }

    /**
     * SigV4 signing region. Defaults to <code>us-east-1</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> region() {
        return region.asOptional();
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
        ExternalS3Bucket that = (ExternalS3Bucket) o;
        return Objects.equals(bucketName, that.bucketName)
                && Objects.equals(credentialsSecret, that.credentialsSecret)
                && Objects.equals(endpoint, that.endpoint)
                && Objects.equals(pathStyle, that.pathStyle)
                && Objects.equals(region, that.region)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                bucketName, credentialsSecret, endpoint, pathStyle, region, additionalProperties);
    }

    @Override
    public String toString() {
        return "ExternalS3Bucket{"
                + "bucketName="
                + bucketName
                + ", credentialsSecret="
                + credentialsSecret
                + ", endpoint="
                + endpoint
                + ", pathStyle="
                + pathStyle
                + ", region="
                + region
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ExternalS3Bucket}. */
    public static final class Builder {
        private String bucketName;
        private SecretRef credentialsSecret;
        private String endpoint;
        private JsonField<Boolean> pathStyle = JsonField.missing();
        private JsonField<String> region = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Bucket name on the external server.
         *
         * @param bucketName the value
         * @return this builder
         */
        public Builder bucketName(String bucketName) {
            this.bucketName = bucketName;
            return this;
        }

        /**
         * The {@code credentials_secret} property.
         *
         * @param credentialsSecret the value
         * @return this builder
         */
        public Builder credentialsSecret(SecretRef credentialsSecret) {
            this.credentialsSecret = credentialsSecret;
            return this;
        }

        /**
         * Base URL of the S3 API, for example <code>https://s3.example.com</code>. <code>https
         * </code> only unless the console allows insecure endpoints; never a host inside the
         * cluster, a loopback or a link-local address.
         *
         * @param endpoint the value
         * @return this builder
         */
        public Builder endpoint(String endpoint) {
            this.endpoint = endpoint;
            return this;
        }

        /**
         * Address the bucket as <code>endpoint/bucket</code> instead of <code>bucket.endpoint
         * </code>. Defaults to <code>true</code>.
         *
         * @param pathStyle the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder pathStyle(Boolean pathStyle) {
            this.pathStyle = JsonField.ofNullable(pathStyle);
            return this;
        }

        /**
         * SigV4 signing region. Defaults to <code>us-east-1</code>.
         *
         * @param region the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder region(String region) {
            this.region = JsonField.ofNullable(region);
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
         * The {@code ExternalS3Bucket}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ExternalS3Bucket build() {
            Utils.checkRequired(bucketName, "bucket_name");
            Utils.checkRequired(credentialsSecret, "credentials_secret");
            Utils.checkRequired(endpoint, "endpoint");
            return new ExternalS3Bucket(this);
        }
    }

    /**
     * Parse {@code json} as {@code ExternalS3Bucket}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ExternalS3Bucket fromJson(String json) {
        return Utils.parse(json, ExternalS3Bucket.class);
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
