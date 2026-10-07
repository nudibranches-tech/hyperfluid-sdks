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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class IssuedScopedS3Key {
    @JsonProperty("access_key_id")
    private String accessKeyId;

    @JsonProperty("endpoint")
    private String endpoint;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("key_epoch")
    private Integer keyEpoch;

    @JsonProperty("permissions")
    private List<String> permissions;

    @JsonProperty("region")
    private String region;

    @JsonProperty("scopes")
    private List<String> scopes;

    @JsonProperty("secret_access_key")
    private String secretAccessKey;

    @JsonProperty("service_account_client_id")
    private String serviceAccountClientId;

    @JsonProperty("service_account_id")
    private UUID serviceAccountId;

    @JsonProperty("tenant")
    private String tenant;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private IssuedScopedS3Key() {}

    private IssuedScopedS3Key(Builder builder) {
        this.accessKeyId = builder.accessKeyId;
        this.endpoint = builder.endpoint;
        this.id = builder.id;
        this.keyEpoch = builder.keyEpoch;
        this.permissions = Utils.copyList(builder.permissions);
        this.region = builder.region;
        this.scopes = Utils.copyList(builder.scopes);
        this.secretAccessKey = builder.secretAccessKey;
        this.serviceAccountClientId = builder.serviceAccountClientId;
        this.serviceAccountId = builder.serviceAccountId;
        this.tenant = builder.tenant;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code IssuedScopedS3Key}.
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
        builder.permissions = Utils.mutableList(permissions);
        builder.region = region;
        builder.scopes = Utils.mutableList(scopes);
        builder.secretAccessKey = secretAccessKey;
        builder.serviceAccountClientId = serviceAccountClientId;
        builder.serviceAccountId = serviceAccountId;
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
     * A long-lived key is only valid at the gateway; RGW answers <code>InvalidAccessKeyId</code>.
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
     * The {@code permissions} property.
     *
     * @return the value, never null
     */
    public List<String> permissions() {
        return Utils.required(permissions, "permissions");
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
     * The {@code scopes} property.
     *
     * @return the value, never null
     */
    public List<String> scopes() {
        return Utils.required(scopes, "scopes");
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
     * The {@code service_account_client_id} property.
     *
     * @return the value, never null
     */
    public String serviceAccountClientId() {
        return Utils.required(serviceAccountClientId, "service_account_client_id");
    }

    /**
     * The dedicated, customer-owned service account created to carry this key's grants. Revoke the
     * key, or delete this account, to end the credential.
     *
     * @return the value, never null
     */
    public UUID serviceAccountId() {
        return Utils.required(serviceAccountId, "service_account_id");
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
        IssuedScopedS3Key that = (IssuedScopedS3Key) o;
        return Objects.equals(accessKeyId, that.accessKeyId)
                && Objects.equals(endpoint, that.endpoint)
                && Objects.equals(id, that.id)
                && Objects.equals(keyEpoch, that.keyEpoch)
                && Objects.equals(permissions, that.permissions)
                && Objects.equals(region, that.region)
                && Objects.equals(scopes, that.scopes)
                && Objects.equals(secretAccessKey, that.secretAccessKey)
                && Objects.equals(serviceAccountClientId, that.serviceAccountClientId)
                && Objects.equals(serviceAccountId, that.serviceAccountId)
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
                permissions,
                region,
                scopes,
                secretAccessKey,
                serviceAccountClientId,
                serviceAccountId,
                tenant,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "IssuedScopedS3Key{"
                + "accessKeyId="
                + accessKeyId
                + ", endpoint="
                + endpoint
                + ", id="
                + id
                + ", keyEpoch="
                + keyEpoch
                + ", permissions="
                + permissions
                + ", region="
                + region
                + ", scopes="
                + scopes
                + ", secretAccessKey="
                + secretAccessKey
                + ", serviceAccountClientId="
                + serviceAccountClientId
                + ", serviceAccountId="
                + serviceAccountId
                + ", tenant="
                + tenant
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link IssuedScopedS3Key}. */
    public static final class Builder {
        private String accessKeyId;
        private String endpoint;
        private UUID id;
        private Integer keyEpoch;
        private List<String> permissions;
        private String region;
        private List<String> scopes;
        private String secretAccessKey;
        private String serviceAccountClientId;
        private UUID serviceAccountId;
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
         * A long-lived key is only valid at the gateway; RGW answers <code>InvalidAccessKeyId
         * </code>.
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
         * The {@code permissions} property.
         *
         * @param permissions the value
         * @return this builder
         */
        public Builder permissions(List<String> permissions) {
            this.permissions = Utils.mutableList(permissions);
            return this;
        }

        /**
         * Adds an item to {@code permissions}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPermissionsItem(String item) {
            if (this.permissions == null) {
                this.permissions = new ArrayList<>();
            }
            this.permissions.add(item);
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
         * The {@code scopes} property.
         *
         * @param scopes the value
         * @return this builder
         */
        public Builder scopes(List<String> scopes) {
            this.scopes = Utils.mutableList(scopes);
            return this;
        }

        /**
         * Adds an item to {@code scopes}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addScopesItem(String item) {
            if (this.scopes == null) {
                this.scopes = new ArrayList<>();
            }
            this.scopes.add(item);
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
         * The {@code service_account_client_id} property.
         *
         * @param serviceAccountClientId the value
         * @return this builder
         */
        public Builder serviceAccountClientId(String serviceAccountClientId) {
            this.serviceAccountClientId = serviceAccountClientId;
            return this;
        }

        /**
         * The dedicated, customer-owned service account created to carry this key's grants. Revoke
         * the key, or delete this account, to end the credential.
         *
         * @param serviceAccountId the value
         * @return this builder
         */
        public Builder serviceAccountId(UUID serviceAccountId) {
            this.serviceAccountId = serviceAccountId;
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
         * The {@code IssuedScopedS3Key}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public IssuedScopedS3Key build() {
            Utils.checkRequired(accessKeyId, "access_key_id");
            Utils.checkRequired(endpoint, "endpoint");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(keyEpoch, "key_epoch");
            Utils.checkRequired(permissions, "permissions");
            Utils.checkRequired(region, "region");
            Utils.checkRequired(scopes, "scopes");
            Utils.checkRequired(secretAccessKey, "secret_access_key");
            Utils.checkRequired(serviceAccountClientId, "service_account_client_id");
            Utils.checkRequired(serviceAccountId, "service_account_id");
            Utils.checkRequired(tenant, "tenant");
            return new IssuedScopedS3Key(this);
        }
    }

    /**
     * Parse {@code json} as {@code IssuedScopedS3Key}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static IssuedScopedS3Key fromJson(String json) {
        return Utils.parse(json, IssuedScopedS3Key.class);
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
