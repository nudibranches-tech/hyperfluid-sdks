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

/**
 * A member asked for a temporary password for a managed PostgreSQL database, or gave it up. Neither
 * the password nor its verifier is here: the console never has the first.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ManagedPostgresqlTemporaryPasswordLog {
    @JsonProperty("actor")
    private UUID actor;

    @JsonProperty("expires_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> expiresAt = JsonField.missing();

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("managed_postgresql_id")
    private UUID managedPostgresqlId;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("role_name")
    private String roleName;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ManagedPostgresqlTemporaryPasswordLog() {}

    private ManagedPostgresqlTemporaryPasswordLog(Builder builder) {
        this.actor = builder.actor;
        this.expiresAt = builder.expiresAt;
        this.harborId = builder.harborId;
        this.managedPostgresqlId = builder.managedPostgresqlId;
        this.organizationId = builder.organizationId;
        this.roleName = builder.roleName;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ManagedPostgresqlTemporaryPasswordLog}.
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
        builder.actor = actor;
        builder.expiresAt = expiresAt;
        builder.harborId = harborId;
        builder.managedPostgresqlId = managedPostgresqlId;
        builder.organizationId = organizationId;
        builder.roleName = roleName;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Id of the member who acted, the same value as the entry's <code>oauth_id</code>.
     *
     * @return the value, never null
     */
    public UUID actor() {
        return Utils.required(actor, "actor");
    }

    /**
     * When the password ends by itself; <code>null</code> when it was given up.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> expiresAt() {
        return expiresAt.asOptional();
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
     * The {@code managed_postgresql_id} property.
     *
     * @return the value, never null
     */
    public UUID managedPostgresqlId() {
        return Utils.required(managedPostgresqlId, "managed_postgresql_id");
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
     * The {@code role_name} property.
     *
     * @return the value, never null
     */
    public String roleName() {
        return Utils.required(roleName, "role_name");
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
        ManagedPostgresqlTemporaryPasswordLog that = (ManagedPostgresqlTemporaryPasswordLog) o;
        return Objects.equals(actor, that.actor)
                && Objects.equals(expiresAt, that.expiresAt)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(managedPostgresqlId, that.managedPostgresqlId)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(roleName, that.roleName)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                actor,
                expiresAt,
                harborId,
                managedPostgresqlId,
                organizationId,
                roleName,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ManagedPostgresqlTemporaryPasswordLog{"
                + "actor="
                + actor
                + ", expiresAt="
                + expiresAt
                + ", harborId="
                + harborId
                + ", managedPostgresqlId="
                + managedPostgresqlId
                + ", organizationId="
                + organizationId
                + ", roleName="
                + roleName
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ManagedPostgresqlTemporaryPasswordLog}. */
    public static final class Builder {
        private UUID actor;
        private JsonField<OffsetDateTime> expiresAt = JsonField.missing();
        private UUID harborId;
        private UUID managedPostgresqlId;
        private UUID organizationId;
        private String roleName;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Id of the member who acted, the same value as the entry's <code>oauth_id</code>.
         *
         * @param actor the value
         * @return this builder
         */
        public Builder actor(UUID actor) {
            this.actor = actor;
            return this;
        }

        /**
         * When the password ends by itself; <code>null</code> when it was given up.
         *
         * @param expiresAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder expiresAt(OffsetDateTime expiresAt) {
            this.expiresAt = JsonField.ofNullable(expiresAt);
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
         * The {@code managed_postgresql_id} property.
         *
         * @param managedPostgresqlId the value
         * @return this builder
         */
        public Builder managedPostgresqlId(UUID managedPostgresqlId) {
            this.managedPostgresqlId = managedPostgresqlId;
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
         * The {@code role_name} property.
         *
         * @param roleName the value
         * @return this builder
         */
        public Builder roleName(String roleName) {
            this.roleName = roleName;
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
         * The {@code ManagedPostgresqlTemporaryPasswordLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ManagedPostgresqlTemporaryPasswordLog build() {
            Utils.checkRequired(actor, "actor");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(managedPostgresqlId, "managed_postgresql_id");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(roleName, "role_name");
            return new ManagedPostgresqlTemporaryPasswordLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code ManagedPostgresqlTemporaryPasswordLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ManagedPostgresqlTemporaryPasswordLog fromJson(String json) {
        return Utils.parse(json, ManagedPostgresqlTemporaryPasswordLog.class);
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
