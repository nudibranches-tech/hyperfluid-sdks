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
public final class DataDock {
    @JsonProperty("catalog")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<TrinoMetadata> catalog = JsonField.missing();

    @JsonProperty("description")
    private String description;

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("host")
    private String host;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("internal_host")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> internalHost = JsonField.missing();

    @JsonProperty("internal_port")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> internalPort = JsonField.missing();

    @JsonProperty("kind")
    private DataDockKind kind;

    @JsonProperty("maintenance_identity_subject")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> maintenanceIdentitySubject = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("opa_uri")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> opaUri = JsonField.missing();

    @JsonProperty("operator_identity_subject")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> operatorIdentitySubject = JsonField.missing();

    @JsonProperty("port")
    private Integer port;

    @JsonProperty("refresh_interval")
    private Integer refreshInterval;

    @JsonProperty("refreshed_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> refreshedAt = JsonField.missing();

    @JsonProperty("service_account_id")
    private String serviceAccountId;

    @JsonProperty("service_account_secret")
    private String serviceAccountSecret;

    @JsonProperty("slug")
    private String slug;

    @JsonProperty("status")
    private DataDockStatus status;

    @JsonProperty("token_issuer_endpoint")
    private String tokenIssuerEndpoint;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DataDock() {}

    private DataDock(Builder builder) {
        this.catalog = builder.catalog;
        this.description = builder.description;
        this.harborId = builder.harborId;
        this.host = builder.host;
        this.id = builder.id;
        this.internalHost = builder.internalHost;
        this.internalPort = builder.internalPort;
        this.kind = builder.kind;
        this.maintenanceIdentitySubject = builder.maintenanceIdentitySubject;
        this.name = builder.name;
        this.opaUri = builder.opaUri;
        this.operatorIdentitySubject = builder.operatorIdentitySubject;
        this.port = builder.port;
        this.refreshInterval = builder.refreshInterval;
        this.refreshedAt = builder.refreshedAt;
        this.serviceAccountId = builder.serviceAccountId;
        this.serviceAccountSecret = builder.serviceAccountSecret;
        this.slug = builder.slug;
        this.status = builder.status;
        this.tokenIssuerEndpoint = builder.tokenIssuerEndpoint;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DataDock}.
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
        builder.catalog = catalog;
        builder.description = description;
        builder.harborId = harborId;
        builder.host = host;
        builder.id = id;
        builder.internalHost = internalHost;
        builder.internalPort = internalPort;
        builder.kind = kind;
        builder.maintenanceIdentitySubject = maintenanceIdentitySubject;
        builder.name = name;
        builder.opaUri = opaUri;
        builder.operatorIdentitySubject = operatorIdentitySubject;
        builder.port = port;
        builder.refreshInterval = refreshInterval;
        builder.refreshedAt = refreshedAt;
        builder.serviceAccountId = serviceAccountId;
        builder.serviceAccountSecret = serviceAccountSecret;
        builder.slug = slug;
        builder.status = status;
        builder.tokenIssuerEndpoint = tokenIssuerEndpoint;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code catalog} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<TrinoMetadata> catalog() {
        return catalog.asOptional();
    }

    /**
     * The {@code description} property.
     *
     * @return the value, never null
     */
    public String description() {
        return Utils.required(description, "description");
    }

    /**
     * The {@code harbor_id} property.
     *
     * @return the value, never null
     */
    public UUID harborId() {
        return Utils.required(harborId, "harbor_id");
    }

    /**
     * The {@code host} property.
     *
     * @return the value, never null
     */
    public String host() {
        return Utils.required(host, "host");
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
     * internal_host and internal_port composes the address to reach the data dock from inside the
     * cluster. This is mainly used for introspection
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> internalHost() {
        return internalHost.asOptional();
    }

    /**
     * The {@code internal_port} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> internalPort() {
        return internalPort.asOptional();
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public DataDockKind kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * JWT <code>sub</code> of the dock's maintenance service account — the identity Iceberg table
     * maintenance authenticates as, and nothing else does.
     *
     * <p>The <code>sub</code> rather than the client id because that is what Trino makes the
     * principal, so it is what OPA matches on <code>input.context.identity.user</code> and what a
     * resource-group selector on <code>user</code> can name. <code>None</code> until the operator
     * has reconciled the dock since the identity was introduced.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> maintenanceIdentitySubject() {
        return maintenanceIdentitySubject.asOptional();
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
     * The {@code opa_uri} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> opaUri() {
        return opaUri.asOptional();
    }

    /**
     * JWT <code>sub</code> of the dock's <code>&lt;dock&gt;-trino-oauth-sa</code>, written by the
     * operator.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> operatorIdentitySubject() {
        return operatorIdentitySubject.asOptional();
    }

    /**
     * This is i16 to match the sqlx type for port but this should never be negative (constraints
     * are already in place in the db)
     *
     * @return the value, never null
     */
    public Integer port() {
        return Utils.required(port, "port");
    }

    /**
     * The {@code refresh_interval} property.
     *
     * @return the value, never null
     */
    public Integer refreshInterval() {
        return Utils.required(refreshInterval, "refresh_interval");
    }

    /**
     * The {@code refreshed_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> refreshedAt() {
        return refreshedAt.asOptional();
    }

    /**
     * The {@code service_account_id} property.
     *
     * @return the value, never null
     */
    public String serviceAccountId() {
        return Utils.required(serviceAccountId, "service_account_id");
    }

    /**
     * The {@code service_account_secret} property.
     *
     * @return the value, never null
     */
    public String serviceAccountSecret() {
        return Utils.required(serviceAccountSecret, "service_account_secret");
    }

    /**
     * The {@code slug} property.
     *
     * @return the value, never null
     */
    public String slug() {
        return Utils.required(slug, "slug");
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public DataDockStatus status() {
        return Utils.required(status, "status");
    }

    /**
     * token issuer endpoint is the url to get the token related to the service account
     *
     * @return the value, never null
     */
    public String tokenIssuerEndpoint() {
        return Utils.required(tokenIssuerEndpoint, "token_issuer_endpoint");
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
        DataDock that = (DataDock) o;
        return Objects.equals(catalog, that.catalog)
                && Objects.equals(description, that.description)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(host, that.host)
                && Objects.equals(id, that.id)
                && Objects.equals(internalHost, that.internalHost)
                && Objects.equals(internalPort, that.internalPort)
                && Objects.equals(kind, that.kind)
                && Objects.equals(maintenanceIdentitySubject, that.maintenanceIdentitySubject)
                && Objects.equals(name, that.name)
                && Objects.equals(opaUri, that.opaUri)
                && Objects.equals(operatorIdentitySubject, that.operatorIdentitySubject)
                && Objects.equals(port, that.port)
                && Objects.equals(refreshInterval, that.refreshInterval)
                && Objects.equals(refreshedAt, that.refreshedAt)
                && Objects.equals(serviceAccountId, that.serviceAccountId)
                && Objects.equals(serviceAccountSecret, that.serviceAccountSecret)
                && Objects.equals(slug, that.slug)
                && Objects.equals(status, that.status)
                && Objects.equals(tokenIssuerEndpoint, that.tokenIssuerEndpoint)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                catalog,
                description,
                harborId,
                host,
                id,
                internalHost,
                internalPort,
                kind,
                maintenanceIdentitySubject,
                name,
                opaUri,
                operatorIdentitySubject,
                port,
                refreshInterval,
                refreshedAt,
                serviceAccountId,
                serviceAccountSecret,
                slug,
                status,
                tokenIssuerEndpoint,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "DataDock{"
                + "catalog="
                + catalog
                + ", description="
                + description
                + ", harborId="
                + harborId
                + ", host="
                + host
                + ", id="
                + id
                + ", internalHost="
                + internalHost
                + ", internalPort="
                + internalPort
                + ", kind="
                + kind
                + ", maintenanceIdentitySubject="
                + maintenanceIdentitySubject
                + ", name="
                + name
                + ", opaUri="
                + opaUri
                + ", operatorIdentitySubject="
                + operatorIdentitySubject
                + ", port="
                + port
                + ", refreshInterval="
                + refreshInterval
                + ", refreshedAt="
                + refreshedAt
                + ", serviceAccountId="
                + serviceAccountId
                + ", serviceAccountSecret="
                + serviceAccountSecret
                + ", slug="
                + slug
                + ", status="
                + status
                + ", tokenIssuerEndpoint="
                + tokenIssuerEndpoint
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DataDock}. */
    public static final class Builder {
        private JsonField<TrinoMetadata> catalog = JsonField.missing();
        private String description;
        private UUID harborId;
        private String host;
        private UUID id;
        private JsonField<String> internalHost = JsonField.missing();
        private JsonField<Integer> internalPort = JsonField.missing();
        private DataDockKind kind;
        private JsonField<String> maintenanceIdentitySubject = JsonField.missing();
        private String name;
        private JsonField<String> opaUri = JsonField.missing();
        private JsonField<String> operatorIdentitySubject = JsonField.missing();
        private Integer port;
        private Integer refreshInterval;
        private JsonField<OffsetDateTime> refreshedAt = JsonField.missing();
        private String serviceAccountId;
        private String serviceAccountSecret;
        private String slug;
        private DataDockStatus status;
        private String tokenIssuerEndpoint;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code catalog} property.
         *
         * @param catalog the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder catalog(TrinoMetadata catalog) {
            this.catalog = JsonField.ofNullable(catalog);
            return this;
        }

        /**
         * The {@code description} property.
         *
         * @param description the value
         * @return this builder
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * The {@code harbor_id} property.
         *
         * @param harborId the value
         * @return this builder
         */
        public Builder harborId(UUID harborId) {
            this.harborId = harborId;
            return this;
        }

        /**
         * The {@code host} property.
         *
         * @param host the value
         * @return this builder
         */
        public Builder host(String host) {
            this.host = host;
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
         * internal_host and internal_port composes the address to reach the data dock from inside
         * the cluster. This is mainly used for introspection
         *
         * @param internalHost the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder internalHost(String internalHost) {
            this.internalHost = JsonField.ofNullable(internalHost);
            return this;
        }

        /**
         * The {@code internal_port} property.
         *
         * @param internalPort the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder internalPort(Integer internalPort) {
            this.internalPort = JsonField.ofNullable(internalPort);
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(DataDockKind kind) {
            this.kind = kind;
            return this;
        }

        /**
         * JWT <code>sub</code> of the dock's maintenance service account — the identity Iceberg
         * table maintenance authenticates as, and nothing else does.
         *
         * <p>The <code>sub</code> rather than the client id because that is what Trino makes the
         * principal, so it is what OPA matches on <code>input.context.identity.user</code> and what
         * a resource-group selector on <code>user</code> can name. <code>None</code> until the
         * operator has reconciled the dock since the identity was introduced.
         *
         * @param maintenanceIdentitySubject the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder maintenanceIdentitySubject(String maintenanceIdentitySubject) {
            this.maintenanceIdentitySubject = JsonField.ofNullable(maintenanceIdentitySubject);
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
         * The {@code opa_uri} property.
         *
         * @param opaUri the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder opaUri(String opaUri) {
            this.opaUri = JsonField.ofNullable(opaUri);
            return this;
        }

        /**
         * JWT <code>sub</code> of the dock's <code>&lt;dock&gt;-trino-oauth-sa</code>, written by
         * the operator.
         *
         * @param operatorIdentitySubject the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder operatorIdentitySubject(String operatorIdentitySubject) {
            this.operatorIdentitySubject = JsonField.ofNullable(operatorIdentitySubject);
            return this;
        }

        /**
         * This is i16 to match the sqlx type for port but this should never be negative
         * (constraints are already in place in the db)
         *
         * @param port the value
         * @return this builder
         */
        public Builder port(Integer port) {
            this.port = port;
            return this;
        }

        /**
         * The {@code refresh_interval} property.
         *
         * @param refreshInterval the value
         * @return this builder
         */
        public Builder refreshInterval(Integer refreshInterval) {
            this.refreshInterval = refreshInterval;
            return this;
        }

        /**
         * The {@code refreshed_at} property.
         *
         * @param refreshedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder refreshedAt(OffsetDateTime refreshedAt) {
            this.refreshedAt = JsonField.ofNullable(refreshedAt);
            return this;
        }

        /**
         * The {@code service_account_id} property.
         *
         * @param serviceAccountId the value
         * @return this builder
         */
        public Builder serviceAccountId(String serviceAccountId) {
            this.serviceAccountId = serviceAccountId;
            return this;
        }

        /**
         * The {@code service_account_secret} property.
         *
         * @param serviceAccountSecret the value
         * @return this builder
         */
        public Builder serviceAccountSecret(String serviceAccountSecret) {
            this.serviceAccountSecret = serviceAccountSecret;
            return this;
        }

        /**
         * The {@code slug} property.
         *
         * @param slug the value
         * @return this builder
         */
        public Builder slug(String slug) {
            this.slug = slug;
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(DataDockStatus status) {
            this.status = status;
            return this;
        }

        /**
         * token issuer endpoint is the url to get the token related to the service account
         *
         * @param tokenIssuerEndpoint the value
         * @return this builder
         */
        public Builder tokenIssuerEndpoint(String tokenIssuerEndpoint) {
            this.tokenIssuerEndpoint = tokenIssuerEndpoint;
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
         * The {@code DataDock}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DataDock build() {
            Utils.checkRequired(description, "description");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(host, "host");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(port, "port");
            Utils.checkRequired(refreshInterval, "refresh_interval");
            Utils.checkRequired(serviceAccountId, "service_account_id");
            Utils.checkRequired(serviceAccountSecret, "service_account_secret");
            Utils.checkRequired(slug, "slug");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(tokenIssuerEndpoint, "token_issuer_endpoint");
            return new DataDock(this);
        }
    }

    /**
     * Parse {@code json} as {@code DataDock}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DataDock fromJson(String json) {
        return Utils.parse(json, DataDock.class);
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
