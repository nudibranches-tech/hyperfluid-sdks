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
import java.util.UUID;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ServiceAccount {
    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("enabled")
    private Boolean enabled;

    @JsonProperty("iam_sa_client_id")
    private String iamSaClientId;

    @JsonProperty("iam_sa_credentials_path")
    private String iamSaCredentialsPath;

    @JsonProperty("iam_sa_id")
    private UUID iamSaId;

    @JsonProperty("iam_sa_subject")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> iamSaSubject = JsonField.missing();

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("managed_by_resource_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> managedByResourceId = JsonField.missing();

    @JsonProperty("managed_by_resource_type")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> managedByResourceType = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("public_client")
    private Boolean publicClient;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ServiceAccount() {}

    private ServiceAccount(Builder builder) {
        this.createdAt = builder.createdAt;
        this.description = builder.description;
        this.enabled = builder.enabled;
        this.iamSaClientId = builder.iamSaClientId;
        this.iamSaCredentialsPath = builder.iamSaCredentialsPath;
        this.iamSaId = builder.iamSaId;
        this.iamSaSubject = builder.iamSaSubject;
        this.id = builder.id;
        this.managedByResourceId = builder.managedByResourceId;
        this.managedByResourceType = builder.managedByResourceType;
        this.name = builder.name;
        this.organizationId = builder.organizationId;
        this.publicClient = builder.publicClient;
        this.updatedAt = builder.updatedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ServiceAccount}.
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
        builder.createdAt = createdAt;
        builder.description = description;
        builder.enabled = enabled;
        builder.iamSaClientId = iamSaClientId;
        builder.iamSaCredentialsPath = iamSaCredentialsPath;
        builder.iamSaId = iamSaId;
        builder.iamSaSubject = iamSaSubject;
        builder.id = id;
        builder.managedByResourceId = managedByResourceId;
        builder.managedByResourceType = managedByResourceType;
        builder.name = name;
        builder.organizationId = organizationId;
        builder.publicClient = publicClient;
        builder.updatedAt = updatedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code created_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
    }

    /**
     * The {@code description} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
    }

    /**
     * Mirrored from the CRD. <code>false</code> means the account cannot obtain new tokens.
     *
     * @return the value, never null
     */
    public Boolean enabled() {
        return Utils.required(enabled, "enabled");
    }

    /**
     * The client_id of the Keycloak client.
     *
     * @return the value, never null
     */
    public String iamSaClientId() {
        return Utils.required(iamSaClientId, "iam_sa_client_id");
    }

    /**
     * The secret path in the secret store for the service account credentials.
     *
     * @return the value, never null
     */
    public String iamSaCredentialsPath() {
        return Utils.required(iamSaCredentialsPath, "iam_sa_credentials_path");
    }

    /**
     * This is the storage ID of the Keycloak client NOT the client_id.
     *
     * @return the value, never null
     */
    public UUID iamSaId() {
        return Utils.required(iamSaId, "iam_sa_id");
    }

    /**
     * Keycloak's id for the client's service-account user — equal to the <code>sub</code> claim on
     * tokens the client mints via <code>client_credentials</code>. <code>None</code> for a public
     * client (which has no service-account user) or a row not yet reconciled by the operator or
     * authenticated since this column was added. Read-time actor enrichment resolves an audited
     * <code>oauth_id</code> against this column so a service account's name shows up in the audit
     * trail without querying Keycloak.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> iamSaSubject() {
        return iamSaSubject.asOptional();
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
     * The {@code managed_by_resource_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> managedByResourceId() {
        return managedByResourceId.asOptional();
    }

    /**
     * [<code>ResourceType</code>] key of the owning resource (<code>backup_target</code> | <code>
     * registry</code> | <code>airflow</code> | <code>data_dock</code>), <code>null</code> when
     * customer-owned.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> managedByResourceType() {
        return managedByResourceType.asOptional();
    }

    /**
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code organization_id} property.
     *
     * @return the value, never null
     */
    public UUID organizationId() {
        return Utils.required(organizationId, "organization_id");
    }

    /**
     * Mirrored from the <code>ServiceAccount</code> CRD by the operator. Kept on the row so the
     * list screen can show and filter the client type without reading custom resources.
     *
     * @return the value, never null
     */
    public Boolean publicClient() {
        return Utils.required(publicClient, "public_client");
    }

    /**
     * The {@code updated_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime updatedAt() {
        return Utils.required(updatedAt, "updated_at");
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
        ServiceAccount that = (ServiceAccount) o;
        return Objects.equals(createdAt, that.createdAt)
                && Objects.equals(description, that.description)
                && Objects.equals(enabled, that.enabled)
                && Objects.equals(iamSaClientId, that.iamSaClientId)
                && Objects.equals(iamSaCredentialsPath, that.iamSaCredentialsPath)
                && Objects.equals(iamSaId, that.iamSaId)
                && Objects.equals(iamSaSubject, that.iamSaSubject)
                && Objects.equals(id, that.id)
                && Objects.equals(managedByResourceId, that.managedByResourceId)
                && Objects.equals(managedByResourceType, that.managedByResourceType)
                && Objects.equals(name, that.name)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(publicClient, that.publicClient)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                createdAt,
                description,
                enabled,
                iamSaClientId,
                iamSaCredentialsPath,
                iamSaId,
                iamSaSubject,
                id,
                managedByResourceId,
                managedByResourceType,
                name,
                organizationId,
                publicClient,
                updatedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ServiceAccount{"
                + "createdAt="
                + createdAt
                + ", description="
                + description
                + ", enabled="
                + enabled
                + ", iamSaClientId="
                + iamSaClientId
                + ", iamSaCredentialsPath="
                + iamSaCredentialsPath
                + ", iamSaId="
                + iamSaId
                + ", iamSaSubject="
                + iamSaSubject
                + ", id="
                + id
                + ", managedByResourceId="
                + managedByResourceId
                + ", managedByResourceType="
                + managedByResourceType
                + ", name="
                + name
                + ", organizationId="
                + organizationId
                + ", publicClient="
                + publicClient
                + ", updatedAt="
                + updatedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ServiceAccount}. */
    public static final class Builder {
        private OffsetDateTime createdAt;
        private JsonField<String> description = JsonField.missing();
        private Boolean enabled;
        private String iamSaClientId;
        private String iamSaCredentialsPath;
        private UUID iamSaId;
        private JsonField<UUID> iamSaSubject = JsonField.missing();
        private UUID id;
        private JsonField<UUID> managedByResourceId = JsonField.missing();
        private JsonField<String> managedByResourceType = JsonField.missing();
        private String name;
        private UUID organizationId;
        private Boolean publicClient;
        private OffsetDateTime updatedAt;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code created_at} property.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * The {@code description} property.
         *
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
            return this;
        }

        /**
         * Mirrored from the CRD. <code>false</code> means the account cannot obtain new tokens.
         *
         * @param enabled the value
         * @return this builder
         */
        public Builder enabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }

        /**
         * The client_id of the Keycloak client.
         *
         * @param iamSaClientId the value
         * @return this builder
         */
        public Builder iamSaClientId(String iamSaClientId) {
            this.iamSaClientId = iamSaClientId;
            return this;
        }

        /**
         * The secret path in the secret store for the service account credentials.
         *
         * @param iamSaCredentialsPath the value
         * @return this builder
         */
        public Builder iamSaCredentialsPath(String iamSaCredentialsPath) {
            this.iamSaCredentialsPath = iamSaCredentialsPath;
            return this;
        }

        /**
         * This is the storage ID of the Keycloak client NOT the client_id.
         *
         * @param iamSaId the value
         * @return this builder
         */
        public Builder iamSaId(UUID iamSaId) {
            this.iamSaId = iamSaId;
            return this;
        }

        /**
         * Keycloak's id for the client's service-account user — equal to the <code>sub</code> claim
         * on tokens the client mints via <code>client_credentials</code>. <code>None</code> for a
         * public client (which has no service-account user) or a row not yet reconciled by the
         * operator or authenticated since this column was added. Read-time actor enrichment
         * resolves an audited <code>oauth_id</code> against this column so a service account's name
         * shows up in the audit trail without querying Keycloak.
         *
         * @param iamSaSubject the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder iamSaSubject(UUID iamSaSubject) {
            this.iamSaSubject = JsonField.ofNullable(iamSaSubject);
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
         * The {@code managed_by_resource_id} property.
         *
         * @param managedByResourceId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder managedByResourceId(UUID managedByResourceId) {
            this.managedByResourceId = JsonField.ofNullable(managedByResourceId);
            return this;
        }

        /**
         * [<code>ResourceType</code>] key of the owning resource (<code>backup_target</code> |
         * <code>registry</code> | <code>airflow</code> | <code>data_dock</code>), <code>null</code>
         * when customer-owned.
         *
         * @param managedByResourceType the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder managedByResourceType(String managedByResourceType) {
            this.managedByResourceType = JsonField.ofNullable(managedByResourceType);
            return this;
        }

        /**
         * The {@code name} property.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code organization_id} property.
         *
         * @param organizationId the value
         * @return this builder
         */
        public Builder organizationId(UUID organizationId) {
            this.organizationId = organizationId;
            return this;
        }

        /**
         * Mirrored from the <code>ServiceAccount</code> CRD by the operator. Kept on the row so the
         * list screen can show and filter the client type without reading custom resources.
         *
         * @param publicClient the value
         * @return this builder
         */
        public Builder publicClient(Boolean publicClient) {
            this.publicClient = publicClient;
            return this;
        }

        /**
         * The {@code updated_at} property.
         *
         * @param updatedAt the value
         * @return this builder
         */
        public Builder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = updatedAt;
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
         * The {@code ServiceAccount}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ServiceAccount build() {
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(enabled, "enabled");
            Utils.checkRequired(iamSaClientId, "iam_sa_client_id");
            Utils.checkRequired(iamSaCredentialsPath, "iam_sa_credentials_path");
            Utils.checkRequired(iamSaId, "iam_sa_id");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(publicClient, "public_client");
            Utils.checkRequired(updatedAt, "updated_at");
            return new ServiceAccount(this);
        }
    }

    /**
     * Parse {@code json} as {@code ServiceAccount}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ServiceAccount fromJson(String json) {
        return Utils.parse(json, ServiceAccount.class);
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
