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
 * GDrive source configuration
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class GDriveSourceConfig {
    @JsonProperty("prefix")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> prefix = JsonField.missing();

    @JsonProperty("private_key")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> privateKey = JsonField.missing();

    @JsonProperty("private_key_secret")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<SecretRef> privateKeySecret = JsonField.missing();

    @JsonProperty("service_account_email")
    private String serviceAccountEmail;

    @JsonProperty("shared_drive_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> sharedDriveId = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private GDriveSourceConfig() {}

    private GDriveSourceConfig(Builder builder) {
        this.prefix = builder.prefix;
        this.privateKey = builder.privateKey;
        this.privateKeySecret = builder.privateKeySecret;
        this.serviceAccountEmail = builder.serviceAccountEmail;
        this.sharedDriveId = builder.sharedDriveId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code GDriveSourceConfig}.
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
        builder.prefix = prefix;
        builder.privateKey = privateKey;
        builder.privateKeySecret = privateKeySecret;
        builder.serviceAccountEmail = serviceAccountEmail;
        builder.sharedDriveId = sharedDriveId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Optional folder prefix within the bucket
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> prefix() {
        return prefix.asOptional();
    }

    /**
     * The service account's PEM-encoded private key, as a literal.
     *
     * <p>Optional since #4002: a caller may send <code>private_key_secret</code> instead, and
     * exactly one of the two is required. It stays a plain string so every client written before
     * the secret form keeps working unchanged — and it remains the only form an already-created
     * pipeline has.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> privateKey() {
        return privateKey.asOptional();
    }

    /**
     * The {@code private_key_secret} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<SecretRef> privateKeySecret() {
        return privateKeySecret.asOptional();
    }

    /**
     * Service account email for GDrive connector authentication
     *
     * @return the value, never null
     */
    public String serviceAccountEmail() {
        return Utils.required(serviceAccountEmail, "service_account_email");
    }

    /**
     * The {@code shared_drive_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> sharedDriveId() {
        return sharedDriveId.asOptional();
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
        GDriveSourceConfig that = (GDriveSourceConfig) o;
        return Objects.equals(prefix, that.prefix)
                && Objects.equals(privateKey, that.privateKey)
                && Objects.equals(privateKeySecret, that.privateKeySecret)
                && Objects.equals(serviceAccountEmail, that.serviceAccountEmail)
                && Objects.equals(sharedDriveId, that.sharedDriveId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                prefix,
                privateKey,
                privateKeySecret,
                serviceAccountEmail,
                sharedDriveId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "GDriveSourceConfig{"
                + "prefix="
                + prefix
                + ", privateKey="
                + privateKey
                + ", privateKeySecret="
                + privateKeySecret
                + ", serviceAccountEmail="
                + serviceAccountEmail
                + ", sharedDriveId="
                + sharedDriveId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link GDriveSourceConfig}. */
    public static final class Builder {
        private JsonField<String> prefix = JsonField.missing();
        private JsonField<String> privateKey = JsonField.missing();
        private JsonField<SecretRef> privateKeySecret = JsonField.missing();
        private String serviceAccountEmail;
        private JsonField<String> sharedDriveId = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Optional folder prefix within the bucket
         *
         * @param prefix the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder prefix(String prefix) {
            this.prefix = JsonField.ofNullable(prefix);
            return this;
        }

        /**
         * The service account's PEM-encoded private key, as a literal.
         *
         * <p>Optional since #4002: a caller may send <code>private_key_secret</code> instead, and
         * exactly one of the two is required. It stays a plain string so every client written
         * before the secret form keeps working unchanged — and it remains the only form an
         * already-created pipeline has.
         *
         * @param privateKey the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder privateKey(String privateKey) {
            this.privateKey = JsonField.ofNullable(privateKey);
            return this;
        }

        /**
         * The {@code private_key_secret} property.
         *
         * @param privateKeySecret the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder privateKeySecret(SecretRef privateKeySecret) {
            this.privateKeySecret = JsonField.ofNullable(privateKeySecret);
            return this;
        }

        /**
         * Service account email for GDrive connector authentication
         *
         * @param serviceAccountEmail the value
         * @return this builder
         */
        public Builder serviceAccountEmail(String serviceAccountEmail) {
            this.serviceAccountEmail = serviceAccountEmail;
            return this;
        }

        /**
         * The {@code shared_drive_id} property.
         *
         * @param sharedDriveId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sharedDriveId(String sharedDriveId) {
            this.sharedDriveId = JsonField.ofNullable(sharedDriveId);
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
         * The {@code GDriveSourceConfig}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public GDriveSourceConfig build() {
            Utils.checkRequired(serviceAccountEmail, "service_account_email");
            return new GDriveSourceConfig(this);
        }
    }

    /**
     * Parse {@code json} as {@code GDriveSourceConfig}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static GDriveSourceConfig fromJson(String json) {
        return Utils.parse(json, GDriveSourceConfig.class);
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
