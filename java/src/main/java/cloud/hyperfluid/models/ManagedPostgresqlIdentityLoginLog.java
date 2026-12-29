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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ManagedPostgresqlIdentityLoginLog {
    @JsonProperty("actor")
    private UUID actor;

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("level")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> level = JsonField.missing();

    @JsonProperty("managed_postgresql_id")
    private UUID managedPostgresqlId;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("role_name")
    private String roleName;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ManagedPostgresqlIdentityLoginLog() {}

    private ManagedPostgresqlIdentityLoginLog(Builder builder) {
        this.actor = builder.actor;
        this.harborId = builder.harborId;
        this.level = builder.level;
        this.managedPostgresqlId = builder.managedPostgresqlId;
        this.organizationId = builder.organizationId;
        this.roleName = builder.roleName;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ManagedPostgresqlIdentityLoginLog}.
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
        builder.harborId = harborId;
        builder.level = level;
        builder.managedPostgresqlId = managedPostgresqlId;
        builder.organizationId = organizationId;
        builder.roleName = roleName;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The member's validated identity subject, the same value as the entry's <code>oauth_id</code>.
     *
     * @return the value, never null
     */
    public UUID actor() {
        return Utils.required(actor, "actor");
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
     * <code>viewer</code> or <code>editor</code> when they enrolled; <code>null</code> when they
     * left.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> level() {
        return level.asOptional();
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
     * The database role, which the database's log names.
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
        ManagedPostgresqlIdentityLoginLog that = (ManagedPostgresqlIdentityLoginLog) o;
        return Objects.equals(actor, that.actor)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(level, that.level)
                && Objects.equals(managedPostgresqlId, that.managedPostgresqlId)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(roleName, that.roleName)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                actor,
                harborId,
                level,
                managedPostgresqlId,
                organizationId,
                roleName,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ManagedPostgresqlIdentityLoginLog{"
                + "actor="
                + actor
                + ", harborId="
                + harborId
                + ", level="
                + level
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

    /** Builds {@link ManagedPostgresqlIdentityLoginLog}. */
    public static final class Builder {
        private UUID actor;
        private UUID harborId;
        private JsonField<String> level = JsonField.missing();
        private UUID managedPostgresqlId;
        private UUID organizationId;
        private String roleName;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The member's validated identity subject, the same value as the entry's <code>oauth_id
         * </code>.
         *
         * @param actor the value
         * @return this builder
         */
        public Builder actor(UUID actor) {
            this.actor = actor;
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
         * <code>viewer</code> or <code>editor</code> when they enrolled; <code>null</code> when
         * they left.
         *
         * @param level the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder level(String level) {
            this.level = JsonField.ofNullable(level);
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
         * The database role, which the database's log names.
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
         * The {@code ManagedPostgresqlIdentityLoginLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ManagedPostgresqlIdentityLoginLog build() {
            Utils.checkRequired(actor, "actor");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(managedPostgresqlId, "managed_postgresql_id");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(roleName, "role_name");
            return new ManagedPostgresqlIdentityLoginLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code ManagedPostgresqlIdentityLoginLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ManagedPostgresqlIdentityLoginLog fromJson(String json) {
        return Utils.parse(json, ManagedPostgresqlIdentityLoginLog.class);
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
