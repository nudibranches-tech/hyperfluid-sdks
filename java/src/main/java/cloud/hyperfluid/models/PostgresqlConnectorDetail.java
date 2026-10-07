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
 * Detail view of a PostgreSQL connector with the linked DBaaS context resolved (cluster + user), as
 * served to the catalog detail page.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PostgresqlConnectorDetail {
    @JsonProperty("cluster_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> clusterId = JsonField.missing();

    @JsonProperty("cluster_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> clusterName = JsonField.missing();

    @JsonProperty("data_dock_id")
    private UUID dataDockId;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("managed_postgresql_user_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> managedPostgresqlUserId = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("permission_level")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> permissionLevel = JsonField.missing();

    @JsonProperty("secret_name")
    private String secretName;

    @JsonProperty("username")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> username = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PostgresqlConnectorDetail() {}

    private PostgresqlConnectorDetail(Builder builder) {
        this.clusterId = builder.clusterId;
        this.clusterName = builder.clusterName;
        this.dataDockId = builder.dataDockId;
        this.id = builder.id;
        this.managedPostgresqlUserId = builder.managedPostgresqlUserId;
        this.name = builder.name;
        this.permissionLevel = builder.permissionLevel;
        this.secretName = builder.secretName;
        this.username = builder.username;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PostgresqlConnectorDetail}.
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
        builder.clusterId = clusterId;
        builder.clusterName = clusterName;
        builder.dataDockId = dataDockId;
        builder.id = id;
        builder.managedPostgresqlUserId = managedPostgresqlUserId;
        builder.name = name;
        builder.permissionLevel = permissionLevel;
        builder.secretName = secretName;
        builder.username = username;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code cluster_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> clusterId() {
        return clusterId.asOptional();
    }

    /**
     * The {@code cluster_name} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> clusterName() {
        return clusterName.asOptional();
    }

    /**
     * The {@code data_dock_id} property.
     *
     * @return the value, never null
     */
    public UUID dataDockId() {
        return Utils.required(dataDockId, "data_dock_id");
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
     * The {@code managed_postgresql_user_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> managedPostgresqlUserId() {
        return managedPostgresqlUserId.asOptional();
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
     * Permission level of the linked user (always <code>viewer</code> for non-legacy rows).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> permissionLevel() {
        return permissionLevel.asOptional();
    }

    /**
     * The {@code secret_name} property.
     *
     * @return the value, never null
     */
    public String secretName() {
        return Utils.required(secretName, "secret_name");
    }

    /**
     * Username of the linked managed PostgreSQL user.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> username() {
        return username.asOptional();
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
        PostgresqlConnectorDetail that = (PostgresqlConnectorDetail) o;
        return Objects.equals(clusterId, that.clusterId)
                && Objects.equals(clusterName, that.clusterName)
                && Objects.equals(dataDockId, that.dataDockId)
                && Objects.equals(id, that.id)
                && Objects.equals(managedPostgresqlUserId, that.managedPostgresqlUserId)
                && Objects.equals(name, that.name)
                && Objects.equals(permissionLevel, that.permissionLevel)
                && Objects.equals(secretName, that.secretName)
                && Objects.equals(username, that.username)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                clusterId,
                clusterName,
                dataDockId,
                id,
                managedPostgresqlUserId,
                name,
                permissionLevel,
                secretName,
                username,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "PostgresqlConnectorDetail{"
                + "clusterId="
                + clusterId
                + ", clusterName="
                + clusterName
                + ", dataDockId="
                + dataDockId
                + ", id="
                + id
                + ", managedPostgresqlUserId="
                + managedPostgresqlUserId
                + ", name="
                + name
                + ", permissionLevel="
                + permissionLevel
                + ", secretName="
                + secretName
                + ", username="
                + username
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PostgresqlConnectorDetail}. */
    public static final class Builder {
        private JsonField<UUID> clusterId = JsonField.missing();
        private JsonField<String> clusterName = JsonField.missing();
        private UUID dataDockId;
        private UUID id;
        private JsonField<UUID> managedPostgresqlUserId = JsonField.missing();
        private String name;
        private JsonField<String> permissionLevel = JsonField.missing();
        private String secretName;
        private JsonField<String> username = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code cluster_id} property.
         *
         * @param clusterId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder clusterId(UUID clusterId) {
            this.clusterId = JsonField.ofNullable(clusterId);
            return this;
        }

        /**
         * The {@code cluster_name} property.
         *
         * @param clusterName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder clusterName(String clusterName) {
            this.clusterName = JsonField.ofNullable(clusterName);
            return this;
        }

        /**
         * The {@code data_dock_id} property.
         *
         * @param dataDockId the value
         * @return this builder
         */
        public Builder dataDockId(UUID dataDockId) {
            this.dataDockId = dataDockId;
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
         * The {@code managed_postgresql_user_id} property.
         *
         * @param managedPostgresqlUserId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder managedPostgresqlUserId(UUID managedPostgresqlUserId) {
            this.managedPostgresqlUserId = JsonField.ofNullable(managedPostgresqlUserId);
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
         * Permission level of the linked user (always <code>viewer</code> for non-legacy rows).
         *
         * @param permissionLevel the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder permissionLevel(String permissionLevel) {
            this.permissionLevel = JsonField.ofNullable(permissionLevel);
            return this;
        }

        /**
         * The {@code secret_name} property.
         *
         * @param secretName the value
         * @return this builder
         */
        public Builder secretName(String secretName) {
            this.secretName = secretName;
            return this;
        }

        /**
         * Username of the linked managed PostgreSQL user.
         *
         * @param username the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder username(String username) {
            this.username = JsonField.ofNullable(username);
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
         * The {@code PostgresqlConnectorDetail}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PostgresqlConnectorDetail build() {
            Utils.checkRequired(dataDockId, "data_dock_id");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(secretName, "secret_name");
            return new PostgresqlConnectorDetail(this);
        }
    }

    /**
     * Parse {@code json} as {@code PostgresqlConnectorDetail}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PostgresqlConnectorDetail fromJson(String json) {
        return Utils.parse(json, PostgresqlConnectorDetail.class);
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
