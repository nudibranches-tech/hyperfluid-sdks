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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateAirflowConnectionRequest {
    @JsonProperty("bucket_ref")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> bucketRef = JsonField.missing();

    @JsonProperty("catalog")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> catalog = JsonField.missing();

    @JsonProperty("conn_id")
    private String connId;

    @JsonProperty("managed_postgresql_ref")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> managedPostgresqlRef = JsonField.missing();

    @JsonProperty("permission_level")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<PermissionLevel> permissionLevel = JsonField.missing();

    @JsonProperty("trino_ref")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> trinoRef = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateAirflowConnectionRequest() {}

    private CreateAirflowConnectionRequest(Builder builder) {
        this.bucketRef = builder.bucketRef;
        this.catalog = builder.catalog;
        this.connId = builder.connId;
        this.managedPostgresqlRef = builder.managedPostgresqlRef;
        this.permissionLevel = builder.permissionLevel;
        this.trinoRef = builder.trinoRef;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateAirflowConnectionRequest}.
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
        builder.bucketRef = bucketRef;
        builder.catalog = catalog;
        builder.connId = connId;
        builder.managedPostgresqlRef = managedPostgresqlRef;
        builder.permissionLevel = permissionLevel;
        builder.trinoRef = trinoRef;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Name of the <code>HFBucket</code> to connect to, for a bucket connection.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> bucketRef() {
        return bucketRef.asOptional();
    }

    /**
     * The Trino catalog every session on the connection opens against. REQUIRED with <code>
     * trino_ref</code>, and refused with either other target.
     *
     * <p>The session **default** for unqualified table names, and not a scope: OPA decides every
     * statement against the catalog of the table being touched, so a DAG that writes <code>
     * other_catalog.schema.table</code> in full reaches it, bounded by the grants the environment's
     * service account already holds. Two connections on one dock naming different catalogs
     * therefore carry identical authority — this field is ergonomics, not isolation.
     *
     * <p>Required rather than defaulted because <code>TrinoHook</code> falls back to <code>
     * catalog="hive"</code>, which exists on no Hyperfluid dock: a row without one aims every query
     * at something that is not there. The platform cannot pick for the user either — a dock carries
     * as many catalogs as the harbor has data containers.
     *
     * <p>The charset is the CRD's own (<code>^[A-Za-z0-9_-]{1,63}$</code>) because the value leaves
     * as the <code>X-Trino-Catalog</code> header, and it is answered here with a <code>400</code>
     * rather than deferred to the Kubernetes API server: a <code>catalog</code> the CEL rule
     * refuses — <code>hive.default</code>, say, which is what a caller reaching for <code>
     * catalog.schema</code> writes first — comes back as a field error naming the rule instead of
     * an opaque failure.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> catalog() {
        return catalog.asOptional();
    }

    /**
     * The {@code conn_id} property.
     *
     * @return the value, never null
     */
    public String connId() {
        return Utils.required(connId, "conn_id");
    }

    /**
     * Name of the <code>ManagedPostgreSQL</code> to connect to, for a Postgres connection. Exactly
     * one of this, <code>bucket_ref</code> and <code>trino_ref</code> is given, and which one it is
     * decides the connection's type.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> managedPostgresqlRef() {
        return managedPostgresqlRef.asOptional();
    }

    /**
     * The {@code permission_level} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<PermissionLevel> permissionLevel() {
        return permissionLevel.asOptional();
    }

    /**
     * Name of the Trino <code>DataDock</code> to connect to, for a Trino connection. Requires
     * <code>catalog</code> beside it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> trinoRef() {
        return trinoRef.asOptional();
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
        CreateAirflowConnectionRequest that = (CreateAirflowConnectionRequest) o;
        return Objects.equals(bucketRef, that.bucketRef)
                && Objects.equals(catalog, that.catalog)
                && Objects.equals(connId, that.connId)
                && Objects.equals(managedPostgresqlRef, that.managedPostgresqlRef)
                && Objects.equals(permissionLevel, that.permissionLevel)
                && Objects.equals(trinoRef, that.trinoRef)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                bucketRef,
                catalog,
                connId,
                managedPostgresqlRef,
                permissionLevel,
                trinoRef,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateAirflowConnectionRequest{"
                + "bucketRef="
                + bucketRef
                + ", catalog="
                + catalog
                + ", connId="
                + connId
                + ", managedPostgresqlRef="
                + managedPostgresqlRef
                + ", permissionLevel="
                + permissionLevel
                + ", trinoRef="
                + trinoRef
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateAirflowConnectionRequest}. */
    public static final class Builder {
        private JsonField<String> bucketRef = JsonField.missing();
        private JsonField<String> catalog = JsonField.missing();
        private String connId;
        private JsonField<String> managedPostgresqlRef = JsonField.missing();
        private JsonField<PermissionLevel> permissionLevel = JsonField.missing();
        private JsonField<String> trinoRef = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Name of the <code>HFBucket</code> to connect to, for a bucket connection.
         *
         * @param bucketRef the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder bucketRef(String bucketRef) {
            this.bucketRef = JsonField.ofNullable(bucketRef);
            return this;
        }

        /**
         * The Trino catalog every session on the connection opens against. REQUIRED with <code>
         * trino_ref</code>, and refused with either other target.
         *
         * <p>The session **default** for unqualified table names, and not a scope: OPA decides
         * every statement against the catalog of the table being touched, so a DAG that writes
         * <code>other_catalog.schema.table</code> in full reaches it, bounded by the grants the
         * environment's service account already holds. Two connections on one dock naming different
         * catalogs therefore carry identical authority — this field is ergonomics, not isolation.
         *
         * <p>Required rather than defaulted because <code>TrinoHook</code> falls back to <code>
         * catalog="hive"</code>, which exists on no Hyperfluid dock: a row without one aims every
         * query at something that is not there. The platform cannot pick for the user either — a
         * dock carries as many catalogs as the harbor has data containers.
         *
         * <p>The charset is the CRD's own (<code>^[A-Za-z0-9_-]{1,63}$</code>) because the value
         * leaves as the <code>X-Trino-Catalog</code> header, and it is answered here with a <code>
         * 400</code> rather than deferred to the Kubernetes API server: a <code>catalog</code> the
         * CEL rule refuses — <code>hive.default</code>, say, which is what a caller reaching for
         * <code>catalog.schema</code> writes first — comes back as a field error naming the rule
         * instead of an opaque failure.
         *
         * @param catalog the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder catalog(String catalog) {
            this.catalog = JsonField.ofNullable(catalog);
            return this;
        }

        /**
         * The {@code conn_id} property.
         *
         * @param connId the value
         * @return this builder
         */
        public Builder connId(String connId) {
            this.connId = connId;
            return this;
        }

        /**
         * Name of the <code>ManagedPostgreSQL</code> to connect to, for a Postgres connection.
         * Exactly one of this, <code>bucket_ref</code> and <code>trino_ref</code> is given, and
         * which one it is decides the connection's type.
         *
         * @param managedPostgresqlRef the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder managedPostgresqlRef(String managedPostgresqlRef) {
            this.managedPostgresqlRef = JsonField.ofNullable(managedPostgresqlRef);
            return this;
        }

        /**
         * The {@code permission_level} property.
         *
         * @param permissionLevel the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder permissionLevel(PermissionLevel permissionLevel) {
            this.permissionLevel = JsonField.ofNullable(permissionLevel);
            return this;
        }

        /**
         * Name of the Trino <code>DataDock</code> to connect to, for a Trino connection. Requires
         * <code>catalog</code> beside it.
         *
         * @param trinoRef the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder trinoRef(String trinoRef) {
            this.trinoRef = JsonField.ofNullable(trinoRef);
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
         * The {@code CreateAirflowConnectionRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateAirflowConnectionRequest build() {
            Utils.checkRequired(connId, "conn_id");
            return new CreateAirflowConnectionRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateAirflowConnectionRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateAirflowConnectionRequest fromJson(String json) {
        return Utils.parse(json, CreateAirflowConnectionRequest.class);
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
