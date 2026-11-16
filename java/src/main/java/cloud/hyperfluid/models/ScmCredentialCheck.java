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
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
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
public final class ScmCredentialCheck {
    @JsonProperty("expires_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> expiresAt = JsonField.missing();

    @JsonProperty("http_status")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> httpStatus = JsonField.missing();

    @JsonProperty("login")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> login = JsonField.missing();

    @JsonProperty("missing_scopes")
    private List<String> missingScopes;

    @JsonProperty("repositories")
    private List<ScmRepositoryAccess> repositories;

    @JsonProperty("scopes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> scopes = JsonField.missing();

    @JsonProperty("sso_required")
    private Boolean ssoRequired;

    @JsonProperty("state")
    private ScmCredentialState state;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ScmCredentialCheck() {}

    private ScmCredentialCheck(Builder builder) {
        this.expiresAt = builder.expiresAt;
        this.httpStatus = builder.httpStatus;
        this.login = builder.login;
        this.missingScopes = Utils.copyList(builder.missingScopes);
        this.repositories = Utils.copyList(builder.repositories);
        this.scopes = builder.scopes.map(Utils::copyList);
        this.ssoRequired = builder.ssoRequired;
        this.state = builder.state;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ScmCredentialCheck}.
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
        builder.expiresAt = expiresAt;
        builder.httpStatus = httpStatus;
        builder.login = login;
        builder.missingScopes = Utils.mutableList(missingScopes);
        builder.repositories = Utils.mutableList(repositories);
        builder.scopes = scopes.map(Utils::mutableList);
        builder.ssoRequired = ssoRequired;
        builder.state = state;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code expires_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> expiresAt() {
        return expiresAt.asOptional();
    }

    /**
     * The forge's HTTP status, when it answered.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> httpStatus() {
        return httpStatus.asOptional();
    }

    /**
     * The {@code login} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> login() {
        return login.asOptional();
    }

    /**
     * The {@code missing_scopes} property.
     *
     * @return the value, never null
     */
    public List<String> missingScopes() {
        return Utils.required(missingScopes, "missing_scopes");
    }

    /**
     * The {@code repositories} property.
     *
     * @return the value, never null
     */
    public List<ScmRepositoryAccess> repositories() {
        return Utils.required(repositories, "repositories");
    }

    /**
     * The {@code scopes} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> scopes() {
        return scopes.asOptional();
    }

    /**
     * GitHub says the token must be authorised for the organisation's SSO.
     *
     * @return the value, never null
     */
    public Boolean ssoRequired() {
        return Utils.required(ssoRequired, "sso_required");
    }

    /**
     * The {@code state} property.
     *
     * @return the value, never null
     */
    public ScmCredentialState state() {
        return Utils.required(state, "state");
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
        ScmCredentialCheck that = (ScmCredentialCheck) o;
        return Objects.equals(expiresAt, that.expiresAt)
                && Objects.equals(httpStatus, that.httpStatus)
                && Objects.equals(login, that.login)
                && Objects.equals(missingScopes, that.missingScopes)
                && Objects.equals(repositories, that.repositories)
                && Objects.equals(scopes, that.scopes)
                && Objects.equals(ssoRequired, that.ssoRequired)
                && Objects.equals(state, that.state)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                expiresAt,
                httpStatus,
                login,
                missingScopes,
                repositories,
                scopes,
                ssoRequired,
                state,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ScmCredentialCheck{"
                + "expiresAt="
                + expiresAt
                + ", httpStatus="
                + httpStatus
                + ", login="
                + login
                + ", missingScopes="
                + missingScopes
                + ", repositories="
                + repositories
                + ", scopes="
                + scopes
                + ", ssoRequired="
                + ssoRequired
                + ", state="
                + state
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ScmCredentialCheck}. */
    public static final class Builder {
        private JsonField<OffsetDateTime> expiresAt = JsonField.missing();
        private JsonField<Integer> httpStatus = JsonField.missing();
        private JsonField<String> login = JsonField.missing();
        private List<String> missingScopes;
        private List<ScmRepositoryAccess> repositories;
        private JsonField<List<String>> scopes = JsonField.missing();
        private Boolean ssoRequired;
        private ScmCredentialState state;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code expires_at} property.
         *
         * @param expiresAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder expiresAt(OffsetDateTime expiresAt) {
            this.expiresAt = JsonField.ofNullable(expiresAt);
            return this;
        }

        /**
         * The forge's HTTP status, when it answered.
         *
         * @param httpStatus the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder httpStatus(Integer httpStatus) {
            this.httpStatus = JsonField.ofNullable(httpStatus);
            return this;
        }

        /**
         * The {@code login} property.
         *
         * @param login the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder login(String login) {
            this.login = JsonField.ofNullable(login);
            return this;
        }

        /**
         * The {@code missing_scopes} property.
         *
         * @param missingScopes the value
         * @return this builder
         */
        public Builder missingScopes(List<String> missingScopes) {
            this.missingScopes = Utils.mutableList(missingScopes);
            return this;
        }

        /**
         * Adds an item to {@code missing_scopes}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addMissingScopesItem(String item) {
            if (this.missingScopes == null) {
                this.missingScopes = new ArrayList<>();
            }
            this.missingScopes.add(item);
            return this;
        }

        /**
         * The {@code repositories} property.
         *
         * @param repositories the value
         * @return this builder
         */
        public Builder repositories(List<ScmRepositoryAccess> repositories) {
            this.repositories = Utils.mutableList(repositories);
            return this;
        }

        /**
         * Adds an item to {@code repositories}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRepositoriesItem(ScmRepositoryAccess item) {
            if (this.repositories == null) {
                this.repositories = new ArrayList<>();
            }
            this.repositories.add(item);
            return this;
        }

        /**
         * The {@code scopes} property.
         *
         * @param scopes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder scopes(List<String> scopes) {
            this.scopes = JsonField.ofNullable(Utils.mutableList(scopes));
            return this;
        }

        /**
         * Adds an item to {@code scopes}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addScopesItem(String item) {
            List<String> items = this.scopes.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.scopes = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * GitHub says the token must be authorised for the organisation's SSO.
         *
         * @param ssoRequired the value
         * @return this builder
         */
        public Builder ssoRequired(Boolean ssoRequired) {
            this.ssoRequired = ssoRequired;
            return this;
        }

        /**
         * The {@code state} property.
         *
         * @param state the value
         * @return this builder
         */
        public Builder state(ScmCredentialState state) {
            this.state = state;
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
         * The {@code ScmCredentialCheck}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ScmCredentialCheck build() {
            Utils.checkRequired(missingScopes, "missing_scopes");
            Utils.checkRequired(repositories, "repositories");
            Utils.checkRequired(ssoRequired, "sso_required");
            Utils.checkRequired(state, "state");
            return new ScmCredentialCheck(this);
        }
    }

    /**
     * Parse {@code json} as {@code ScmCredentialCheck}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ScmCredentialCheck fromJson(String json) {
        return Utils.parse(json, ScmCredentialCheck.class);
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
