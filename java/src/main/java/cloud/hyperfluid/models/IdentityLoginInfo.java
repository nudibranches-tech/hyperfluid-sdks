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

/**
 * Signing in to one database with the organization account, for the caller.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class IdentityLoginInfo {
    @JsonProperty("allowed_by_rule")
    private Boolean allowedByRule;

    @JsonProperty("available")
    private Boolean available;

    @JsonProperty("ca_pem")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> caPem = JsonField.missing();

    @JsonProperty("conninfo")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> conninfo = JsonField.missing();

    @JsonProperty("database")
    private String database;

    @JsonProperty("enabled")
    private Boolean enabled;

    @JsonProperty("endpoints")
    private List<IdentityLoginEndpoint> endpoints;

    @JsonProperty("level")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<IdentityLoginLevel> level = JsonField.missing();

    @JsonProperty("oauth_client_id")
    private String oauthClientId;

    @JsonProperty("oauth_issuer")
    private String oauthIssuer;

    @JsonProperty("oauth_scope")
    private String oauthScope;

    @JsonProperty("preparing")
    private Boolean preparing;

    @JsonProperty("revocation_stale")
    private Boolean revocationStale;

    @JsonProperty("role_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> roleName = JsonField.missing();

    @JsonProperty("role_state")
    private IdentityRoleState roleState;

    @JsonProperty("temporary_password")
    private TemporaryPasswordInfo temporaryPassword;

    @JsonProperty("unavailable_reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<IdentityLoginUnavailableReason> unavailableReason = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private IdentityLoginInfo() {}

    private IdentityLoginInfo(Builder builder) {
        this.allowedByRule = builder.allowedByRule;
        this.available = builder.available;
        this.caPem = builder.caPem;
        this.conninfo = builder.conninfo;
        this.database = builder.database;
        this.enabled = builder.enabled;
        this.endpoints = Utils.copyList(builder.endpoints);
        this.level = builder.level;
        this.oauthClientId = builder.oauthClientId;
        this.oauthIssuer = builder.oauthIssuer;
        this.oauthScope = builder.oauthScope;
        this.preparing = builder.preparing;
        this.revocationStale = builder.revocationStale;
        this.roleName = builder.roleName;
        this.roleState = builder.roleState;
        this.temporaryPassword = builder.temporaryPassword;
        this.unavailableReason = builder.unavailableReason;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code IdentityLoginInfo}.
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
        builder.allowedByRule = allowedByRule;
        builder.available = available;
        builder.caPem = caPem;
        builder.conninfo = conninfo;
        builder.database = database;
        builder.enabled = enabled;
        builder.endpoints = Utils.mutableList(endpoints);
        builder.level = level;
        builder.oauthClientId = oauthClientId;
        builder.oauthIssuer = oauthIssuer;
        builder.oauthScope = oauthScope;
        builder.preparing = preparing;
        builder.revocationStale = revocationStale;
        builder.roleName = roleName;
        builder.roleState = roleState;
        builder.temporaryPassword = temporaryPassword;
        builder.unavailableReason = unavailableReason;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The organization's <code>managed_postgresql_identity_login</code> security rule.
     *
     * @return the value, never null
     */
    public Boolean allowedByRule() {
        return Utils.required(allowedByRule, "allowed_by_rule");
    }

    /**
     * Whether the database can offer it: <code>false</code> comes with a reason.
     *
     * @return the value, never null
     */
    public Boolean available() {
        return Utils.required(available, "available");
    }

    /**
     * The certificate authority of the server, to verify it with.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> caPem() {
        return caPem.asOptional();
    }

    /**
     * A libpq connection string for the caller, once the role is ready. It holds no secret, and
     * expects <code>ca_pem</code> in the file <code>sslrootcert</code> names. Absent while a
     * temporary password is in force.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> conninfo() {
        return conninfo.asOptional();
    }

    /**
     * The {@code database} property.
     *
     * @return the value, never null
     */
    public String database() {
        return Utils.required(database, "database");
    }

    /**
     * Whether the database asks for it (<code>identity_login</code> on the database).
     *
     * @return the value, never null
     */
    public Boolean enabled() {
        return Utils.required(enabled, "enabled");
    }

    /**
     * The {@code endpoints} property.
     *
     * @return the value, never null
     */
    public List<IdentityLoginEndpoint> endpoints() {
        return Utils.required(endpoints, "endpoints");
    }

    /**
     * The {@code level} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<IdentityLoginLevel> level() {
        return level.asOptional();
    }

    /**
     * The {@code oauth_client_id} property.
     *
     * @return the value, never null
     */
    public String oauthClientId() {
        return Utils.required(oauthClientId, "oauth_client_id");
    }

    /**
     * The {@code oauth_issuer} property.
     *
     * @return the value, never null
     */
    public String oauthIssuer() {
        return Utils.required(oauthIssuer, "oauth_issuer");
    }

    /**
     * The {@code oauth_scope} property.
     *
     * @return the value, never null
     */
    public String oauthScope() {
        return Utils.required(oauthScope, "oauth_scope");
    }

    /**
     * The servers do not take the sign-in yet: the platform checks its validator, or they restart
     * with it.
     *
     * @return the value, never null
     */
    public Boolean preparing() {
        return Utils.required(preparing, "preparing");
    }

    /**
     * The database was not brought in line for some minutes: an access taken away meanwhile may
     * still be open in connections already made.
     *
     * @return the value, never null
     */
    public Boolean revocationStale() {
        return Utils.required(revocationStale, "revocation_stale");
    }

    /**
     * The caller's database role, once enrolled.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> roleName() {
        return roleName.asOptional();
    }

    /**
     * The {@code role_state} property.
     *
     * @return the value, never null
     */
    public IdentityRoleState roleState() {
        return Utils.required(roleState, "role_state");
    }

    /**
     * The {@code temporary_password} property.
     *
     * @return the value, never null
     */
    public TemporaryPasswordInfo temporaryPassword() {
        return Utils.required(temporaryPassword, "temporary_password");
    }

    /**
     * The {@code unavailable_reason} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<IdentityLoginUnavailableReason> unavailableReason() {
        return unavailableReason.asOptional();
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
        IdentityLoginInfo that = (IdentityLoginInfo) o;
        return Objects.equals(allowedByRule, that.allowedByRule)
                && Objects.equals(available, that.available)
                && Objects.equals(caPem, that.caPem)
                && Objects.equals(conninfo, that.conninfo)
                && Objects.equals(database, that.database)
                && Objects.equals(enabled, that.enabled)
                && Objects.equals(endpoints, that.endpoints)
                && Objects.equals(level, that.level)
                && Objects.equals(oauthClientId, that.oauthClientId)
                && Objects.equals(oauthIssuer, that.oauthIssuer)
                && Objects.equals(oauthScope, that.oauthScope)
                && Objects.equals(preparing, that.preparing)
                && Objects.equals(revocationStale, that.revocationStale)
                && Objects.equals(roleName, that.roleName)
                && Objects.equals(roleState, that.roleState)
                && Objects.equals(temporaryPassword, that.temporaryPassword)
                && Objects.equals(unavailableReason, that.unavailableReason)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                allowedByRule,
                available,
                caPem,
                conninfo,
                database,
                enabled,
                endpoints,
                level,
                oauthClientId,
                oauthIssuer,
                oauthScope,
                preparing,
                revocationStale,
                roleName,
                roleState,
                temporaryPassword,
                unavailableReason,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "IdentityLoginInfo{"
                + "allowedByRule="
                + allowedByRule
                + ", available="
                + available
                + ", caPem="
                + caPem
                + ", conninfo="
                + conninfo
                + ", database="
                + database
                + ", enabled="
                + enabled
                + ", endpoints="
                + endpoints
                + ", level="
                + level
                + ", oauthClientId="
                + oauthClientId
                + ", oauthIssuer="
                + oauthIssuer
                + ", oauthScope="
                + oauthScope
                + ", preparing="
                + preparing
                + ", revocationStale="
                + revocationStale
                + ", roleName="
                + roleName
                + ", roleState="
                + roleState
                + ", temporaryPassword="
                + temporaryPassword
                + ", unavailableReason="
                + unavailableReason
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link IdentityLoginInfo}. */
    public static final class Builder {
        private Boolean allowedByRule;
        private Boolean available;
        private JsonField<String> caPem = JsonField.missing();
        private JsonField<String> conninfo = JsonField.missing();
        private String database;
        private Boolean enabled;
        private List<IdentityLoginEndpoint> endpoints;
        private JsonField<IdentityLoginLevel> level = JsonField.missing();
        private String oauthClientId;
        private String oauthIssuer;
        private String oauthScope;
        private Boolean preparing;
        private Boolean revocationStale;
        private JsonField<String> roleName = JsonField.missing();
        private IdentityRoleState roleState;
        private TemporaryPasswordInfo temporaryPassword;
        private JsonField<IdentityLoginUnavailableReason> unavailableReason = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The organization's <code>managed_postgresql_identity_login</code> security rule.
         *
         * @param allowedByRule the value
         * @return this builder
         */
        public Builder allowedByRule(Boolean allowedByRule) {
            this.allowedByRule = allowedByRule;
            return this;
        }

        /**
         * Whether the database can offer it: <code>false</code> comes with a reason.
         *
         * @param available the value
         * @return this builder
         */
        public Builder available(Boolean available) {
            this.available = available;
            return this;
        }

        /**
         * The certificate authority of the server, to verify it with.
         *
         * @param caPem the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder caPem(String caPem) {
            this.caPem = JsonField.ofNullable(caPem);
            return this;
        }

        /**
         * A libpq connection string for the caller, once the role is ready. It holds no secret, and
         * expects <code>ca_pem</code> in the file <code>sslrootcert</code> names. Absent while a
         * temporary password is in force.
         *
         * @param conninfo the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder conninfo(String conninfo) {
            this.conninfo = JsonField.ofNullable(conninfo);
            return this;
        }

        /**
         * The {@code database} property.
         *
         * @param database the value
         * @return this builder
         */
        public Builder database(String database) {
            this.database = database;
            return this;
        }

        /**
         * Whether the database asks for it (<code>identity_login</code> on the database).
         *
         * @param enabled the value
         * @return this builder
         */
        public Builder enabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }

        /**
         * The {@code endpoints} property.
         *
         * @param endpoints the value
         * @return this builder
         */
        public Builder endpoints(List<IdentityLoginEndpoint> endpoints) {
            this.endpoints = Utils.mutableList(endpoints);
            return this;
        }

        /**
         * Adds an item to {@code endpoints}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addEndpointsItem(IdentityLoginEndpoint item) {
            if (this.endpoints == null) {
                this.endpoints = new ArrayList<>();
            }
            this.endpoints.add(item);
            return this;
        }

        /**
         * The {@code level} property.
         *
         * @param level the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder level(IdentityLoginLevel level) {
            this.level = JsonField.ofNullable(level);
            return this;
        }

        /**
         * The {@code oauth_client_id} property.
         *
         * @param oauthClientId the value
         * @return this builder
         */
        public Builder oauthClientId(String oauthClientId) {
            this.oauthClientId = oauthClientId;
            return this;
        }

        /**
         * The {@code oauth_issuer} property.
         *
         * @param oauthIssuer the value
         * @return this builder
         */
        public Builder oauthIssuer(String oauthIssuer) {
            this.oauthIssuer = oauthIssuer;
            return this;
        }

        /**
         * The {@code oauth_scope} property.
         *
         * @param oauthScope the value
         * @return this builder
         */
        public Builder oauthScope(String oauthScope) {
            this.oauthScope = oauthScope;
            return this;
        }

        /**
         * The servers do not take the sign-in yet: the platform checks its validator, or they
         * restart with it.
         *
         * @param preparing the value
         * @return this builder
         */
        public Builder preparing(Boolean preparing) {
            this.preparing = preparing;
            return this;
        }

        /**
         * The database was not brought in line for some minutes: an access taken away meanwhile may
         * still be open in connections already made.
         *
         * @param revocationStale the value
         * @return this builder
         */
        public Builder revocationStale(Boolean revocationStale) {
            this.revocationStale = revocationStale;
            return this;
        }

        /**
         * The caller's database role, once enrolled.
         *
         * @param roleName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder roleName(String roleName) {
            this.roleName = JsonField.ofNullable(roleName);
            return this;
        }

        /**
         * The {@code role_state} property.
         *
         * @param roleState the value
         * @return this builder
         */
        public Builder roleState(IdentityRoleState roleState) {
            this.roleState = roleState;
            return this;
        }

        /**
         * The {@code temporary_password} property.
         *
         * @param temporaryPassword the value
         * @return this builder
         */
        public Builder temporaryPassword(TemporaryPasswordInfo temporaryPassword) {
            this.temporaryPassword = temporaryPassword;
            return this;
        }

        /**
         * The {@code unavailable_reason} property.
         *
         * @param unavailableReason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder unavailableReason(IdentityLoginUnavailableReason unavailableReason) {
            this.unavailableReason = JsonField.ofNullable(unavailableReason);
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
         * The {@code IdentityLoginInfo}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public IdentityLoginInfo build() {
            Utils.checkRequired(allowedByRule, "allowed_by_rule");
            Utils.checkRequired(available, "available");
            Utils.checkRequired(database, "database");
            Utils.checkRequired(enabled, "enabled");
            Utils.checkRequired(endpoints, "endpoints");
            Utils.checkRequired(oauthClientId, "oauth_client_id");
            Utils.checkRequired(oauthIssuer, "oauth_issuer");
            Utils.checkRequired(oauthScope, "oauth_scope");
            Utils.checkRequired(preparing, "preparing");
            Utils.checkRequired(revocationStale, "revocation_stale");
            Utils.checkRequired(roleState, "role_state");
            Utils.checkRequired(temporaryPassword, "temporary_password");
            return new IdentityLoginInfo(this);
        }
    }

    /**
     * Parse {@code json} as {@code IdentityLoginInfo}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static IdentityLoginInfo fromJson(String json) {
        return Utils.parse(json, IdentityLoginInfo.class);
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
