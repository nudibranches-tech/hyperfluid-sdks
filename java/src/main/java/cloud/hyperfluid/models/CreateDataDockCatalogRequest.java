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
 * Request body for <code>POST /api/v1/data-docks/{data_dock_id}/catalogs</code>.
 *
 * <p>Declaratively applies a <code>TrinoCatalog</code> CRD in the dock namespace. Returns
 * immediately with 201; the operator reconciles asynchronously. <code>wait_for_trino_catalog_ready
 * </code> is **never** called.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateDataDockCatalogRequest {
    @JsonProperty("bucket_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> bucketName = JsonField.missing();

    @JsonProperty("connection_secret_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> connectionSecretName = JsonField.missing();

    @JsonProperty("kind")
    private DataDockCatalogKind kind;

    @JsonProperty("managed_postgresql_user_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> managedPostgresqlUserId = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("scaffold_medallion_schemas")
    private Boolean scaffoldMedallionSchemas;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateDataDockCatalogRequest() {}

    private CreateDataDockCatalogRequest(Builder builder) {
        this.bucketName = builder.bucketName;
        this.connectionSecretName = builder.connectionSecretName;
        this.kind = builder.kind;
        this.managedPostgresqlUserId = builder.managedPostgresqlUserId;
        this.name = builder.name;
        this.scaffoldMedallionSchemas = builder.scaffoldMedallionSchemas;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateDataDockCatalogRequest}.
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
        builder.connectionSecretName = connectionSecretName;
        builder.kind = kind;
        builder.managedPostgresqlUserId = managedPostgresqlUserId;
        builder.name = name;
        builder.scaffoldMedallionSchemas = scaffoldMedallionSchemas;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>HFBucket</code> name that backs the Iceberg warehouse. Required when <code>
     * kind = Iceberg</code>; ignored for all other kinds.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> bucketName() {
        return bucketName.asOptional();
    }

    /**
     * Organization secret holding the JSON credential bundle for a catalog pointing at an
     * **external** system. Required for every connector kind the registry has a descriptor for,
     * unless the kind is <code>Postgresql</code> and <code>managed_postgresql_user_id</code> is
     * given instead.
     *
     * <p>One field for all 29 external connectors of epic #3559, rather than one optional field per
     * connector: the bundle's *shape* is per-connector and lives in the registry (<code>
     * GET /api/v1/organizations/{id}/trino/connectors</code>), not in this DTO.
     *
     * <p>The console reads the secret once, here, only to validate it against that descriptor — so
     * an unusable bundle is a 400 naming the field rather than a <code>Terminal</code> condition
     * the user discovers minutes later. The value is never stored on the CR; the operator
     * re-resolves it, org-scoped, at every reconcile.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> connectionSecretName() {
        return connectionSecretName.asOptional();
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public DataDockCatalogKind kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * Managed PostgreSQL user whose credentials back the catalog. Valid **only** when <code>
     * kind = Postgresql</code>, where it is one of the two accepted credential sources (the other
     * being <code>connection_secret_name</code>); passing it for any other kind is a 400 rather
     * than being ignored, so a mistargeted request fails loudly instead of silently producing an
     * unconfigured catalog.
     *
     * <p>Must be a read-only (<code>viewer</code>) user of a DBaaS cluster in the same
     * organization, already synced on the cluster (<code>observed_permission_level = viewer</code>)
     * — the console derives the connection secret from the user's CRD status, so arbitrary secrets
     * can't be linked. Mirrors <code>
     * CreatePostgresqlDataContainerRequestBody::managed_postgresql_user_id</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> managedPostgresqlUserId() {
        return managedPostgresqlUserId.asOptional();
    }

    /**
     * Catalog name — becomes both <code>metadata.name</code> and <code>spec.name</code> on the
     * <code>TrinoCatalog</code> CR. Must be a K8s RFC1123 DNS label: lowercase alphanumeric +
     * hyphens, no leading/trailing hyphens, ≤ 63 characters.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * Create the <code>bronze</code>, <code>silver</code> and <code>gold</code> medallion schemas
     * once the catalog is Ready (<code>false</code> when absent). Iceberg only: <code>true</code>
     * for any other kind is a 400.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> scaffoldMedallionSchemas() {
        return Optional.ofNullable(scaffoldMedallionSchemas);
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
        CreateDataDockCatalogRequest that = (CreateDataDockCatalogRequest) o;
        return Objects.equals(bucketName, that.bucketName)
                && Objects.equals(connectionSecretName, that.connectionSecretName)
                && Objects.equals(kind, that.kind)
                && Objects.equals(managedPostgresqlUserId, that.managedPostgresqlUserId)
                && Objects.equals(name, that.name)
                && Objects.equals(scaffoldMedallionSchemas, that.scaffoldMedallionSchemas)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                bucketName,
                connectionSecretName,
                kind,
                managedPostgresqlUserId,
                name,
                scaffoldMedallionSchemas,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateDataDockCatalogRequest{"
                + "bucketName="
                + bucketName
                + ", connectionSecretName="
                + connectionSecretName
                + ", kind="
                + kind
                + ", managedPostgresqlUserId="
                + managedPostgresqlUserId
                + ", name="
                + name
                + ", scaffoldMedallionSchemas="
                + scaffoldMedallionSchemas
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateDataDockCatalogRequest}. */
    public static final class Builder {
        private JsonField<String> bucketName = JsonField.missing();
        private JsonField<String> connectionSecretName = JsonField.missing();
        private DataDockCatalogKind kind;
        private JsonField<UUID> managedPostgresqlUserId = JsonField.missing();
        private String name;
        private Boolean scaffoldMedallionSchemas;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>HFBucket</code> name that backs the Iceberg warehouse. Required when <code>
         * kind = Iceberg</code>; ignored for all other kinds.
         *
         * @param bucketName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder bucketName(String bucketName) {
            this.bucketName = JsonField.ofNullable(bucketName);
            return this;
        }

        /**
         * Organization secret holding the JSON credential bundle for a catalog pointing at an
         * **external** system. Required for every connector kind the registry has a descriptor for,
         * unless the kind is <code>Postgresql</code> and <code>managed_postgresql_user_id</code> is
         * given instead.
         *
         * <p>One field for all 29 external connectors of epic #3559, rather than one optional field
         * per connector: the bundle's *shape* is per-connector and lives in the registry (<code>
         * GET /api/v1/organizations/{id}/trino/connectors</code>), not in this DTO.
         *
         * <p>The console reads the secret once, here, only to validate it against that descriptor —
         * so an unusable bundle is a 400 naming the field rather than a <code>Terminal</code>
         * condition the user discovers minutes later. The value is never stored on the CR; the
         * operator re-resolves it, org-scoped, at every reconcile.
         *
         * @param connectionSecretName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder connectionSecretName(String connectionSecretName) {
            this.connectionSecretName = JsonField.ofNullable(connectionSecretName);
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(DataDockCatalogKind kind) {
            this.kind = kind;
            return this;
        }

        /**
         * Managed PostgreSQL user whose credentials back the catalog. Valid **only** when <code>
         * kind = Postgresql</code>, where it is one of the two accepted credential sources (the
         * other being <code>connection_secret_name</code>); passing it for any other kind is a 400
         * rather than being ignored, so a mistargeted request fails loudly instead of silently
         * producing an unconfigured catalog.
         *
         * <p>Must be a read-only (<code>viewer</code>) user of a DBaaS cluster in the same
         * organization, already synced on the cluster (<code>observed_permission_level = viewer
         * </code>) — the console derives the connection secret from the user's CRD status, so
         * arbitrary secrets can't be linked. Mirrors <code>
         * CreatePostgresqlDataContainerRequestBody::managed_postgresql_user_id</code>.
         *
         * @param managedPostgresqlUserId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder managedPostgresqlUserId(UUID managedPostgresqlUserId) {
            this.managedPostgresqlUserId = JsonField.ofNullable(managedPostgresqlUserId);
            return this;
        }

        /**
         * Catalog name — becomes both <code>metadata.name</code> and <code>spec.name</code> on the
         * <code>TrinoCatalog</code> CR. Must be a K8s RFC1123 DNS label: lowercase alphanumeric +
         * hyphens, no leading/trailing hyphens, ≤ 63 characters.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * Create the <code>bronze</code>, <code>silver</code> and <code>gold</code> medallion
         * schemas once the catalog is Ready (<code>false</code> when absent). Iceberg only: <code>
         * true</code> for any other kind is a 400.
         *
         * @param scaffoldMedallionSchemas the value
         * @return this builder
         */
        public Builder scaffoldMedallionSchemas(Boolean scaffoldMedallionSchemas) {
            this.scaffoldMedallionSchemas = scaffoldMedallionSchemas;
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
         * The {@code CreateDataDockCatalogRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateDataDockCatalogRequest build() {
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(name, "name");
            return new CreateDataDockCatalogRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateDataDockCatalogRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateDataDockCatalogRequest fromJson(String json) {
        return Utils.parse(json, CreateDataDockCatalogRequest.class);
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
