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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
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
public final class AirflowConnectionResponse {
    @JsonProperty("airflow_name")
    private String airflowName;

    @JsonProperty("bucket_ref")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> bucketRef = JsonField.missing();

    @JsonProperty("catalog")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> catalog = JsonField.missing();

    @JsonProperty("collision")
    private Boolean collision;

    @JsonProperty("collision_existing_connection_type")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> collisionExistingConnectionType = JsonField.missing();

    @JsonProperty("conditions")
    private List<AirflowConnectionConditionResponse> conditions;

    @JsonProperty("conn_id")
    private String connId;

    @JsonProperty("connection_type")
    private String connectionType;

    @JsonProperty("connectivity_testable")
    private Boolean connectivityTestable;

    @JsonProperty("created_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> createdAt = JsonField.missing();

    @JsonProperty("id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> id = JsonField.missing();

    @JsonProperty("last_connection_test")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> lastConnectionTest = JsonField.missing();

    @JsonProperty("last_connection_test_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> lastConnectionTestAt = JsonField.missing();

    @JsonProperty("last_drift_check_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> lastDriftCheckAt = JsonField.missing();

    @JsonProperty("managed_postgresql_ref")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> managedPostgresqlRef = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("permission_level")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> permissionLevel = JsonField.missing();

    @JsonProperty("permission_level_applies")
    private Boolean permissionLevelApplies;

    @JsonProperty("phase")
    private String phase;

    @JsonProperty("resolved_permission_level")
    private String resolvedPermissionLevel;

    @JsonProperty("source_applied")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> sourceApplied = JsonField.missing();

    @JsonProperty("spec_observed")
    private Boolean specObserved;

    @JsonProperty("takeover_challenge")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> takeoverChallenge = JsonField.missing();

    @JsonProperty("trino_ref")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> trinoRef = JsonField.missing();

    @JsonProperty("updated_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> updatedAt = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AirflowConnectionResponse() {}

    private AirflowConnectionResponse(Builder builder) {
        this.airflowName = builder.airflowName;
        this.bucketRef = builder.bucketRef;
        this.catalog = builder.catalog;
        this.collision = builder.collision;
        this.collisionExistingConnectionType = builder.collisionExistingConnectionType;
        this.conditions = Utils.copyList(builder.conditions);
        this.connId = builder.connId;
        this.connectionType = builder.connectionType;
        this.connectivityTestable = builder.connectivityTestable;
        this.createdAt = builder.createdAt;
        this.id = builder.id;
        this.lastConnectionTest = builder.lastConnectionTest;
        this.lastConnectionTestAt = builder.lastConnectionTestAt;
        this.lastDriftCheckAt = builder.lastDriftCheckAt;
        this.managedPostgresqlRef = builder.managedPostgresqlRef;
        this.name = builder.name;
        this.permissionLevel = builder.permissionLevel;
        this.permissionLevelApplies = builder.permissionLevelApplies;
        this.phase = builder.phase;
        this.resolvedPermissionLevel = builder.resolvedPermissionLevel;
        this.sourceApplied = builder.sourceApplied;
        this.specObserved = builder.specObserved;
        this.takeoverChallenge = builder.takeoverChallenge;
        this.trinoRef = builder.trinoRef;
        this.updatedAt = builder.updatedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AirflowConnectionResponse}.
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
        builder.airflowName = airflowName;
        builder.bucketRef = bucketRef;
        builder.catalog = catalog;
        builder.collision = collision;
        builder.collisionExistingConnectionType = collisionExistingConnectionType;
        builder.conditions = Utils.mutableList(conditions);
        builder.connId = connId;
        builder.connectionType = connectionType;
        builder.connectivityTestable = connectivityTestable;
        builder.createdAt = createdAt;
        builder.id = id;
        builder.lastConnectionTest = lastConnectionTest;
        builder.lastConnectionTestAt = lastConnectionTestAt;
        builder.lastDriftCheckAt = lastDriftCheckAt;
        builder.managedPostgresqlRef = managedPostgresqlRef;
        builder.name = name;
        builder.permissionLevel = permissionLevel;
        builder.permissionLevelApplies = permissionLevelApplies;
        builder.phase = phase;
        builder.resolvedPermissionLevel = resolvedPermissionLevel;
        builder.sourceApplied = sourceApplied;
        builder.specObserved = specObserved;
        builder.takeoverChallenge = takeoverChallenge;
        builder.trinoRef = trinoRef;
        builder.updatedAt = updatedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code airflow_name} property.
     *
     * @return the value, never null
     */
    public String airflowName() {
        return Utils.required(airflowName, "airflow_name");
    }

    /**
     * Name of the <code>HFBucket</code> a <code>Bucket</code> connection targets, and nothing else
     * about it.
     *
     * <p>The endpoint, the access key id and the region of the scoped identity behind it are
     * deliberately absent: they are <code>PlatformS3Identity</code> internals, and the frozen
     * contract §7 keeps host- and login-shaped fields out of the projection precisely so that a
     * read of the console API can never assemble half a credential.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> bucketRef() {
        return bucketRef.asOptional();
    }

    /**
     * The Trino catalog this connection opens against. Present only for a <code>Trino</code>
     * connection, where it is always set (it is required for the type).
     *
     * <p>Projected after reading §7's actual list — "environment UID, ownership nonce, collision
     * observation digest, secret references, secret IDs/names, host, port, schema, login, password,
     * URI, raw <code>extra</code>" — and it is none of them. It is not the row's <code>schema
     * </code> column either: that is Airflow's default-schema field, which the reconciler writes as
     * <code>None</code> for this type. What it is is the second half of the target the USER named,
     * sitting beside <code>trino_ref</code> for the same reason §7 admits the "target display
     * name": a console that could not read it back could not render the edit form for a connection
     * it just created, and would have to ask the user to retype the catalog to change the dock.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> catalog() {
        return catalog.asOptional();
    }

    /**
     * The {@code collision} property.
     *
     * @return the value, never null
     */
    public Boolean collision() {
        return Utils.required(collision, "collision");
    }

    /**
     * The {@code collision_existing_connection_type} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> collisionExistingConnectionType() {
        return collisionExistingConnectionType.asOptional();
    }

    /**
     * The {@code conditions} property.
     *
     * @return the value, never null
     */
    public List<AirflowConnectionConditionResponse> conditions() {
        return Utils.required(conditions, "conditions");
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
     * The {@code connection_type} property.
     *
     * @return the value, never null
     */
    public String connectionType() {
        return Utils.required(connectionType, "connection_type");
    }

    /**
     * Whether Airflow's own <code>POST /connections/test</code> can say anything true about this
     * connection's type (D8). <code>false</code> for a bucket connection, permanently and on every
     * environment: the AWS provider tests <code>sts:GetCallerIdentity</code> and discards the
     * endpoint override while doing it, so it would report <code>Failed</code> for a bucket a DAG
     * reads and writes perfectly well. The reconciler does not ask, which is why <code>
     * last_connection_test</code> above stays empty — and a console that read that emptiness as
     * "never tried" would offer an action that can only disappoint. Sourced from <code>
     * AirflowConnectionType</code>'s own predicate so the rule has one home.
     *
     * @return the value, never null
     */
    public Boolean connectivityTestable() {
        return Utils.required(connectivityTestable, "connectivity_testable");
    }

    /**
     * The {@code created_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> createdAt() {
        return createdAt.asOptional();
    }

    /**
     * Kubernetes UID of this CR only. It is not the environment UID.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> id() {
        return id.asOptional();
    }

    /**
     * The {@code last_connection_test} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> lastConnectionTest() {
        return lastConnectionTest.asOptional();
    }

    /**
     * The {@code last_connection_test_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> lastConnectionTestAt() {
        return lastConnectionTestAt.asOptional();
    }

    /**
     * The {@code last_drift_check_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> lastDriftCheckAt() {
        return lastDriftCheckAt.asOptional();
    }

    /**
     * The {@code managed_postgresql_ref} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> managedPostgresqlRef() {
        return managedPostgresqlRef.asOptional();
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
     * The level the user PINNED, absent when they said nothing.
     *
     * <p>Absent is not "viewer": the two are distinguishable on purpose (the platform default is
     * resolved on every reconcile and never written into the spec), so the console can say "the
     * platform's default" rather than claiming a choice the user never made. What that default
     * currently resolves to is <code>resolved_permission_level</code> below.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> permissionLevel() {
        return permissionLevel.asOptional();
    }

    /**
     * Whether <code>permission_level</code> means anything for this connection's type (D2). <code>
     * false</code> for a Trino connection, permanently: it carries the environment's own service
     * account, whose grants are the customer's to assign, so the platform grants the connection no
     * authority for a level to scale — the API refuses a level on this type with a <code>400</code>
     * and the reconciler refuses the spec with <code>PermissionLevelNotApplicable</code>. When this
     * is <code>false</code>, <code>resolved_permission_level</code> below describes nothing the
     * platform granted and must not be rendered. Sourced from a total match on the type, so a
     * fourth type has to answer the question.
     *
     * @return the value, never null
     */
    public Boolean permissionLevelApplies() {
        return Utils.required(permissionLevelApplies, "permission_level_applies");
    }

    /**
     * The {@code phase} property.
     *
     * @return the value, never null
     */
    public String phase() {
        return Utils.required(phase, "phase");
    }

    /**
     * The level actually in force: the pin above, or the platform's default when there is none.
     *
     * <p>Resolved through <code>PermissionLevel</code>'s own <code>Default</code>, which is the
     * same <code>unwrap_or_default()</code> both sources apply at reconcile time — a second literal
     * here would let the console display one level while the platform granted another.
     *
     * <p>Only meaningful where the knob applies: read <code>permission_level_applies</code> above
     * first. For a type the platform grants no authority to, this field describes nothing — it is
     * kept non-optional because it predates that type and every existing client requires it.
     *
     * @return the value, never null
     */
    public String resolvedPermissionLevel() {
        return Utils.required(resolvedPermissionLevel, "resolved_permission_level");
    }

    /**
     * The {@code source_applied} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> sourceApplied() {
        return sourceApplied.asOptional();
    }

    /**
     * <code>status.observedGeneration == metadata.generation</code>. Without it a spec the operator
     * has not looked at yet and one it has looked at and cannot satisfy render identically, and the
     * console cannot tell the user which of the two it is looking at.
     *
     * @return the value, never null
     */
    public Boolean specObserved() {
        return Utils.required(specObserved, "spec_observed");
    }

    /**
     * Present only while this exact collision can be explicitly authorized.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> takeoverChallenge() {
        return takeoverChallenge.asOptional();
    }

    /**
     * Name of the Trino <code>DataDock</code> a <code>Trino</code> connection targets, and nothing
     * else about it.
     *
     * <p>The dock's address is what is missing here, deliberately: it is resolved at reconcile time
     * from the dock's own resource, and the frozen contract §7 keeps <code>host</code>, <code>port
     * </code> and <code>URI</code> out of this response. The name is the whole of what the
     * declaration says, and it is the same value a <code>PATCH</code> sends back to retarget.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> trinoRef() {
        return trinoRef.asOptional();
    }

    /**
     * The {@code updated_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> updatedAt() {
        return updatedAt.asOptional();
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
        AirflowConnectionResponse that = (AirflowConnectionResponse) o;
        return Objects.equals(airflowName, that.airflowName)
                && Objects.equals(bucketRef, that.bucketRef)
                && Objects.equals(catalog, that.catalog)
                && Objects.equals(collision, that.collision)
                && Objects.equals(
                        collisionExistingConnectionType, that.collisionExistingConnectionType)
                && Objects.equals(conditions, that.conditions)
                && Objects.equals(connId, that.connId)
                && Objects.equals(connectionType, that.connectionType)
                && Objects.equals(connectivityTestable, that.connectivityTestable)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(id, that.id)
                && Objects.equals(lastConnectionTest, that.lastConnectionTest)
                && Objects.equals(lastConnectionTestAt, that.lastConnectionTestAt)
                && Objects.equals(lastDriftCheckAt, that.lastDriftCheckAt)
                && Objects.equals(managedPostgresqlRef, that.managedPostgresqlRef)
                && Objects.equals(name, that.name)
                && Objects.equals(permissionLevel, that.permissionLevel)
                && Objects.equals(permissionLevelApplies, that.permissionLevelApplies)
                && Objects.equals(phase, that.phase)
                && Objects.equals(resolvedPermissionLevel, that.resolvedPermissionLevel)
                && Objects.equals(sourceApplied, that.sourceApplied)
                && Objects.equals(specObserved, that.specObserved)
                && Objects.equals(takeoverChallenge, that.takeoverChallenge)
                && Objects.equals(trinoRef, that.trinoRef)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                airflowName,
                bucketRef,
                catalog,
                collision,
                collisionExistingConnectionType,
                conditions,
                connId,
                connectionType,
                connectivityTestable,
                createdAt,
                id,
                lastConnectionTest,
                lastConnectionTestAt,
                lastDriftCheckAt,
                managedPostgresqlRef,
                name,
                permissionLevel,
                permissionLevelApplies,
                phase,
                resolvedPermissionLevel,
                sourceApplied,
                specObserved,
                takeoverChallenge,
                trinoRef,
                updatedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AirflowConnectionResponse{"
                + "airflowName="
                + airflowName
                + ", bucketRef="
                + bucketRef
                + ", catalog="
                + catalog
                + ", collision="
                + collision
                + ", collisionExistingConnectionType="
                + collisionExistingConnectionType
                + ", conditions="
                + conditions
                + ", connId="
                + connId
                + ", connectionType="
                + connectionType
                + ", connectivityTestable="
                + connectivityTestable
                + ", createdAt="
                + createdAt
                + ", id="
                + id
                + ", lastConnectionTest="
                + lastConnectionTest
                + ", lastConnectionTestAt="
                + lastConnectionTestAt
                + ", lastDriftCheckAt="
                + lastDriftCheckAt
                + ", managedPostgresqlRef="
                + managedPostgresqlRef
                + ", name="
                + name
                + ", permissionLevel="
                + permissionLevel
                + ", permissionLevelApplies="
                + permissionLevelApplies
                + ", phase="
                + phase
                + ", resolvedPermissionLevel="
                + resolvedPermissionLevel
                + ", sourceApplied="
                + sourceApplied
                + ", specObserved="
                + specObserved
                + ", takeoverChallenge="
                + takeoverChallenge
                + ", trinoRef="
                + trinoRef
                + ", updatedAt="
                + updatedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AirflowConnectionResponse}. */
    public static final class Builder {
        private String airflowName;
        private JsonField<String> bucketRef = JsonField.missing();
        private JsonField<String> catalog = JsonField.missing();
        private Boolean collision;
        private JsonField<String> collisionExistingConnectionType = JsonField.missing();
        private List<AirflowConnectionConditionResponse> conditions;
        private String connId;
        private String connectionType;
        private Boolean connectivityTestable;
        private JsonField<String> createdAt = JsonField.missing();
        private JsonField<String> id = JsonField.missing();
        private JsonField<String> lastConnectionTest = JsonField.missing();
        private JsonField<String> lastConnectionTestAt = JsonField.missing();
        private JsonField<String> lastDriftCheckAt = JsonField.missing();
        private JsonField<String> managedPostgresqlRef = JsonField.missing();
        private String name;
        private JsonField<String> permissionLevel = JsonField.missing();
        private Boolean permissionLevelApplies;
        private String phase;
        private String resolvedPermissionLevel;
        private JsonField<Boolean> sourceApplied = JsonField.missing();
        private Boolean specObserved;
        private JsonField<UUID> takeoverChallenge = JsonField.missing();
        private JsonField<String> trinoRef = JsonField.missing();
        private JsonField<String> updatedAt = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code airflow_name} property.
         *
         * @param airflowName the value
         * @return this builder
         */
        public Builder airflowName(String airflowName) {
            this.airflowName = airflowName;
            return this;
        }

        /**
         * Name of the <code>HFBucket</code> a <code>Bucket</code> connection targets, and nothing
         * else about it.
         *
         * <p>The endpoint, the access key id and the region of the scoped identity behind it are
         * deliberately absent: they are <code>PlatformS3Identity</code> internals, and the frozen
         * contract §7 keeps host- and login-shaped fields out of the projection precisely so that a
         * read of the console API can never assemble half a credential.
         *
         * @param bucketRef the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder bucketRef(String bucketRef) {
            this.bucketRef = JsonField.ofNullable(bucketRef);
            return this;
        }

        /**
         * The Trino catalog this connection opens against. Present only for a <code>Trino</code>
         * connection, where it is always set (it is required for the type).
         *
         * <p>Projected after reading §7's actual list — "environment UID, ownership nonce,
         * collision observation digest, secret references, secret IDs/names, host, port, schema,
         * login, password, URI, raw <code>extra</code>" — and it is none of them. It is not the
         * row's <code>schema</code> column either: that is Airflow's default-schema field, which
         * the reconciler writes as <code>None</code> for this type. What it is is the second half
         * of the target the USER named, sitting beside <code>trino_ref</code> for the same reason
         * §7 admits the "target display name": a console that could not read it back could not
         * render the edit form for a connection it just created, and would have to ask the user to
         * retype the catalog to change the dock.
         *
         * @param catalog the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder catalog(String catalog) {
            this.catalog = JsonField.ofNullable(catalog);
            return this;
        }

        /**
         * The {@code collision} property.
         *
         * @param collision the value
         * @return this builder
         */
        public Builder collision(Boolean collision) {
            this.collision = collision;
            return this;
        }

        /**
         * The {@code collision_existing_connection_type} property.
         *
         * @param collisionExistingConnectionType the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder collisionExistingConnectionType(String collisionExistingConnectionType) {
            this.collisionExistingConnectionType =
                    JsonField.ofNullable(collisionExistingConnectionType);
            return this;
        }

        /**
         * The {@code conditions} property.
         *
         * @param conditions the value
         * @return this builder
         */
        public Builder conditions(List<AirflowConnectionConditionResponse> conditions) {
            this.conditions = Utils.mutableList(conditions);
            return this;
        }

        /**
         * Adds an item to {@code conditions}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addConditionsItem(AirflowConnectionConditionResponse item) {
            if (this.conditions == null) {
                this.conditions = new ArrayList<>();
            }
            this.conditions.add(item);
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
         * The {@code connection_type} property.
         *
         * @param connectionType the value
         * @return this builder
         */
        public Builder connectionType(String connectionType) {
            this.connectionType = connectionType;
            return this;
        }

        /**
         * Whether Airflow's own <code>POST /connections/test</code> can say anything true about
         * this connection's type (D8). <code>false</code> for a bucket connection, permanently and
         * on every environment: the AWS provider tests <code>sts:GetCallerIdentity</code> and
         * discards the endpoint override while doing it, so it would report <code>Failed</code> for
         * a bucket a DAG reads and writes perfectly well. The reconciler does not ask, which is why
         * <code>last_connection_test</code> above stays empty — and a console that read that
         * emptiness as "never tried" would offer an action that can only disappoint. Sourced from
         * <code>AirflowConnectionType</code>'s own predicate so the rule has one home.
         *
         * @param connectivityTestable the value
         * @return this builder
         */
        public Builder connectivityTestable(Boolean connectivityTestable) {
            this.connectivityTestable = connectivityTestable;
            return this;
        }

        /**
         * The {@code created_at} property.
         *
         * @param createdAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder createdAt(String createdAt) {
            this.createdAt = JsonField.ofNullable(createdAt);
            return this;
        }

        /**
         * Kubernetes UID of this CR only. It is not the environment UID.
         *
         * @param id the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder id(String id) {
            this.id = JsonField.ofNullable(id);
            return this;
        }

        /**
         * The {@code last_connection_test} property.
         *
         * @param lastConnectionTest the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastConnectionTest(String lastConnectionTest) {
            this.lastConnectionTest = JsonField.ofNullable(lastConnectionTest);
            return this;
        }

        /**
         * The {@code last_connection_test_at} property.
         *
         * @param lastConnectionTestAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastConnectionTestAt(String lastConnectionTestAt) {
            this.lastConnectionTestAt = JsonField.ofNullable(lastConnectionTestAt);
            return this;
        }

        /**
         * The {@code last_drift_check_at} property.
         *
         * @param lastDriftCheckAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastDriftCheckAt(String lastDriftCheckAt) {
            this.lastDriftCheckAt = JsonField.ofNullable(lastDriftCheckAt);
            return this;
        }

        /**
         * The {@code managed_postgresql_ref} property.
         *
         * @param managedPostgresqlRef the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder managedPostgresqlRef(String managedPostgresqlRef) {
            this.managedPostgresqlRef = JsonField.ofNullable(managedPostgresqlRef);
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
         * The level the user PINNED, absent when they said nothing.
         *
         * <p>Absent is not "viewer": the two are distinguishable on purpose (the platform default
         * is resolved on every reconcile and never written into the spec), so the console can say
         * "the platform's default" rather than claiming a choice the user never made. What that
         * default currently resolves to is <code>resolved_permission_level</code> below.
         *
         * @param permissionLevel the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder permissionLevel(String permissionLevel) {
            this.permissionLevel = JsonField.ofNullable(permissionLevel);
            return this;
        }

        /**
         * Whether <code>permission_level</code> means anything for this connection's type (D2).
         * <code>false</code> for a Trino connection, permanently: it carries the environment's own
         * service account, whose grants are the customer's to assign, so the platform grants the
         * connection no authority for a level to scale — the API refuses a level on this type with
         * a <code>400</code> and the reconciler refuses the spec with <code>
         * PermissionLevelNotApplicable</code>. When this is <code>false</code>, <code>
         * resolved_permission_level</code> below describes nothing the platform granted and must
         * not be rendered. Sourced from a total match on the type, so a fourth type has to answer
         * the question.
         *
         * @param permissionLevelApplies the value
         * @return this builder
         */
        public Builder permissionLevelApplies(Boolean permissionLevelApplies) {
            this.permissionLevelApplies = permissionLevelApplies;
            return this;
        }

        /**
         * The {@code phase} property.
         *
         * @param phase the value
         * @return this builder
         */
        public Builder phase(String phase) {
            this.phase = phase;
            return this;
        }

        /**
         * The level actually in force: the pin above, or the platform's default when there is none.
         *
         * <p>Resolved through <code>PermissionLevel</code>'s own <code>Default</code>, which is the
         * same <code>unwrap_or_default()</code> both sources apply at reconcile time — a second
         * literal here would let the console display one level while the platform granted another.
         *
         * <p>Only meaningful where the knob applies: read <code>permission_level_applies</code>
         * above first. For a type the platform grants no authority to, this field describes nothing
         * — it is kept non-optional because it predates that type and every existing client
         * requires it.
         *
         * @param resolvedPermissionLevel the value
         * @return this builder
         */
        public Builder resolvedPermissionLevel(String resolvedPermissionLevel) {
            this.resolvedPermissionLevel = resolvedPermissionLevel;
            return this;
        }

        /**
         * The {@code source_applied} property.
         *
         * @param sourceApplied the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sourceApplied(Boolean sourceApplied) {
            this.sourceApplied = JsonField.ofNullable(sourceApplied);
            return this;
        }

        /**
         * <code>status.observedGeneration == metadata.generation</code>. Without it a spec the
         * operator has not looked at yet and one it has looked at and cannot satisfy render
         * identically, and the console cannot tell the user which of the two it is looking at.
         *
         * @param specObserved the value
         * @return this builder
         */
        public Builder specObserved(Boolean specObserved) {
            this.specObserved = specObserved;
            return this;
        }

        /**
         * Present only while this exact collision can be explicitly authorized.
         *
         * @param takeoverChallenge the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder takeoverChallenge(UUID takeoverChallenge) {
            this.takeoverChallenge = JsonField.ofNullable(takeoverChallenge);
            return this;
        }

        /**
         * Name of the Trino <code>DataDock</code> a <code>Trino</code> connection targets, and
         * nothing else about it.
         *
         * <p>The dock's address is what is missing here, deliberately: it is resolved at reconcile
         * time from the dock's own resource, and the frozen contract §7 keeps <code>host</code>,
         * <code>port</code> and <code>URI</code> out of this response. The name is the whole of
         * what the declaration says, and it is the same value a <code>PATCH</code> sends back to
         * retarget.
         *
         * @param trinoRef the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder trinoRef(String trinoRef) {
            this.trinoRef = JsonField.ofNullable(trinoRef);
            return this;
        }

        /**
         * The {@code updated_at} property.
         *
         * @param updatedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder updatedAt(String updatedAt) {
            this.updatedAt = JsonField.ofNullable(updatedAt);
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
         * The {@code AirflowConnectionResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AirflowConnectionResponse build() {
            Utils.checkRequired(airflowName, "airflow_name");
            Utils.checkRequired(collision, "collision");
            Utils.checkRequired(conditions, "conditions");
            Utils.checkRequired(connId, "conn_id");
            Utils.checkRequired(connectionType, "connection_type");
            Utils.checkRequired(connectivityTestable, "connectivity_testable");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(permissionLevelApplies, "permission_level_applies");
            Utils.checkRequired(phase, "phase");
            Utils.checkRequired(resolvedPermissionLevel, "resolved_permission_level");
            Utils.checkRequired(specObserved, "spec_observed");
            return new AirflowConnectionResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code AirflowConnectionResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AirflowConnectionResponse fromJson(String json) {
        return Utils.parse(json, AirflowConnectionResponse.class);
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
