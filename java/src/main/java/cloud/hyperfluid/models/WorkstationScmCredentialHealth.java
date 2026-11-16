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
public final class WorkstationScmCredentialHealth {
    @JsonProperty("can_rotate_in_place")
    private Boolean canRotateInPlace;

    @JsonProperty("checked_at")
    private OffsetDateTime checkedAt;

    @JsonProperty("credential")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ScmCredentialCheck> credential = JsonField.missing();

    @JsonProperty("pod")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ScmPodCheck> pod = JsonField.missing();

    @JsonProperty("provider")
    private String provider;

    @JsonProperty("refresh_observed")
    private Boolean refreshObserved;

    @JsonProperty("refresh_requested_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> refreshRequestedAt = JsonField.missing();

    @JsonProperty("remint_error")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> remintError = JsonField.missing();

    @JsonProperty("remint_observed")
    private Boolean remintObserved;

    @JsonProperty("remint_requested_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> remintRequestedAt = JsonField.missing();

    @JsonProperty("restart_observed")
    private Boolean restartObserved;

    @JsonProperty("restart_requested_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> restartRequestedAt = JsonField.missing();

    @JsonProperty("scm_secret_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> scmSecretId = JsonField.missing();

    @JsonProperty("secret_bound_workstations")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> secretBoundWorkstations = JsonField.missing();

    @JsonProperty("secret_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> secretName = JsonField.missing();

    @JsonProperty("secret_scope")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ScmSecretScope> secretScope = JsonField.missing();

    @JsonProperty("source")
    private ScmCredentialSource source;

    @JsonProperty("state")
    private ScmCredentialState state;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private WorkstationScmCredentialHealth() {}

    private WorkstationScmCredentialHealth(Builder builder) {
        this.canRotateInPlace = builder.canRotateInPlace;
        this.checkedAt = builder.checkedAt;
        this.credential = builder.credential;
        this.pod = builder.pod;
        this.provider = builder.provider;
        this.refreshObserved = builder.refreshObserved;
        this.refreshRequestedAt = builder.refreshRequestedAt;
        this.remintError = builder.remintError;
        this.remintObserved = builder.remintObserved;
        this.remintRequestedAt = builder.remintRequestedAt;
        this.restartObserved = builder.restartObserved;
        this.restartRequestedAt = builder.restartRequestedAt;
        this.scmSecretId = builder.scmSecretId;
        this.secretBoundWorkstations = builder.secretBoundWorkstations;
        this.secretName = builder.secretName;
        this.secretScope = builder.secretScope;
        this.source = builder.source;
        this.state = builder.state;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code WorkstationScmCredentialHealth}.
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
        builder.canRotateInPlace = canRotateInPlace;
        builder.checkedAt = checkedAt;
        builder.credential = credential;
        builder.pod = pod;
        builder.provider = provider;
        builder.refreshObserved = refreshObserved;
        builder.refreshRequestedAt = refreshRequestedAt;
        builder.remintError = remintError;
        builder.remintObserved = remintObserved;
        builder.remintRequestedAt = remintRequestedAt;
        builder.restartObserved = restartObserved;
        builder.restartRequestedAt = restartRequestedAt;
        builder.scmSecretId = scmSecretId;
        builder.secretBoundWorkstations = secretBoundWorkstations;
        builder.secretName = secretName;
        builder.secretScope = secretScope;
        builder.source = source;
        builder.state = state;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The caller may rotate the token of this secret in place.
     *
     * @return the value, never null
     */
    public Boolean canRotateInPlace() {
        return Utils.required(canRotateInPlace, "can_rotate_in_place");
    }

    /**
     * When the oldest part of this answer was computed.
     *
     * @return the value, never null
     */
    public OffsetDateTime checkedAt() {
        return Utils.required(checkedAt, "checked_at");
    }

    /**
     * The {@code credential} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ScmCredentialCheck> credential() {
        return credential.asOptional();
    }

    /**
     * The {@code pod} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ScmPodCheck> pod() {
        return pod.asOptional();
    }

    /**
     * <code>github</code> | <code>gitlab</code> | <code>forgejo</code>.
     *
     * @return the value, never null
     */
    public String provider() {
        return Utils.required(provider, "provider");
    }

    /**
     * The operator applied the last refresh request.
     *
     * @return the value, never null
     */
    public Boolean refreshObserved() {
        return Utils.required(refreshObserved, "refresh_observed");
    }

    /**
     * The {@code refresh_requested_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> refreshRequestedAt() {
        return refreshRequestedAt.asOptional();
    }

    /**
     * A category, never a message from the forge, when the last re-mint failed. The workstation
     * keeps the token it had.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> remintError() {
        return remintError.asOptional();
    }

    /**
     * The operator handled the last re-mint request (it may have failed: see <code>remint_error
     * </code>).
     *
     * @return the value, never null
     */
    public Boolean remintObserved() {
        return Utils.required(remintObserved, "remint_observed");
    }

    /**
     * When the last re-mint of a minted token was requested.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> remintRequestedAt() {
        return remintRequestedAt.asOptional();
    }

    /**
     * The operator recreated the pod for the last restart request.
     *
     * @return the value, never null
     */
    public Boolean restartObserved() {
        return Utils.required(restartObserved, "restart_observed");
    }

    /**
     * When the last pod restart ("Restart to apply") was requested.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> restartRequestedAt() {
        return restartRequestedAt.asOptional();
    }

    /**
     * The {@code scm_secret_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> scmSecretId() {
        return scmSecretId.asOptional();
    }

    /**
     * Workstations of the organization bound to the secret. A count only, never names.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> secretBoundWorkstations() {
        return secretBoundWorkstations.asOptional();
    }

    /**
     * The {@code secret_name} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> secretName() {
        return secretName.asOptional();
    }

    /**
     * The {@code secret_scope} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ScmSecretScope> secretScope() {
        return secretScope.asOptional();
    }

    /**
     * The {@code source} property.
     *
     * @return the value, never null
     */
    public ScmCredentialSource source() {
        return Utils.required(source, "source");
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
        WorkstationScmCredentialHealth that = (WorkstationScmCredentialHealth) o;
        return Objects.equals(canRotateInPlace, that.canRotateInPlace)
                && Objects.equals(checkedAt, that.checkedAt)
                && Objects.equals(credential, that.credential)
                && Objects.equals(pod, that.pod)
                && Objects.equals(provider, that.provider)
                && Objects.equals(refreshObserved, that.refreshObserved)
                && Objects.equals(refreshRequestedAt, that.refreshRequestedAt)
                && Objects.equals(remintError, that.remintError)
                && Objects.equals(remintObserved, that.remintObserved)
                && Objects.equals(remintRequestedAt, that.remintRequestedAt)
                && Objects.equals(restartObserved, that.restartObserved)
                && Objects.equals(restartRequestedAt, that.restartRequestedAt)
                && Objects.equals(scmSecretId, that.scmSecretId)
                && Objects.equals(secretBoundWorkstations, that.secretBoundWorkstations)
                && Objects.equals(secretName, that.secretName)
                && Objects.equals(secretScope, that.secretScope)
                && Objects.equals(source, that.source)
                && Objects.equals(state, that.state)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                canRotateInPlace,
                checkedAt,
                credential,
                pod,
                provider,
                refreshObserved,
                refreshRequestedAt,
                remintError,
                remintObserved,
                remintRequestedAt,
                restartObserved,
                restartRequestedAt,
                scmSecretId,
                secretBoundWorkstations,
                secretName,
                secretScope,
                source,
                state,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "WorkstationScmCredentialHealth{"
                + "canRotateInPlace="
                + canRotateInPlace
                + ", checkedAt="
                + checkedAt
                + ", credential="
                + credential
                + ", pod="
                + pod
                + ", provider="
                + provider
                + ", refreshObserved="
                + refreshObserved
                + ", refreshRequestedAt="
                + refreshRequestedAt
                + ", remintError="
                + remintError
                + ", remintObserved="
                + remintObserved
                + ", remintRequestedAt="
                + remintRequestedAt
                + ", restartObserved="
                + restartObserved
                + ", restartRequestedAt="
                + restartRequestedAt
                + ", scmSecretId="
                + scmSecretId
                + ", secretBoundWorkstations="
                + secretBoundWorkstations
                + ", secretName="
                + secretName
                + ", secretScope="
                + secretScope
                + ", source="
                + source
                + ", state="
                + state
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link WorkstationScmCredentialHealth}. */
    public static final class Builder {
        private Boolean canRotateInPlace;
        private OffsetDateTime checkedAt;
        private JsonField<ScmCredentialCheck> credential = JsonField.missing();
        private JsonField<ScmPodCheck> pod = JsonField.missing();
        private String provider;
        private Boolean refreshObserved;
        private JsonField<OffsetDateTime> refreshRequestedAt = JsonField.missing();
        private JsonField<String> remintError = JsonField.missing();
        private Boolean remintObserved;
        private JsonField<OffsetDateTime> remintRequestedAt = JsonField.missing();
        private Boolean restartObserved;
        private JsonField<OffsetDateTime> restartRequestedAt = JsonField.missing();
        private JsonField<UUID> scmSecretId = JsonField.missing();
        private JsonField<Integer> secretBoundWorkstations = JsonField.missing();
        private JsonField<String> secretName = JsonField.missing();
        private JsonField<ScmSecretScope> secretScope = JsonField.missing();
        private ScmCredentialSource source;
        private ScmCredentialState state;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The caller may rotate the token of this secret in place.
         *
         * @param canRotateInPlace the value
         * @return this builder
         */
        public Builder canRotateInPlace(Boolean canRotateInPlace) {
            this.canRotateInPlace = canRotateInPlace;
            return this;
        }

        /**
         * When the oldest part of this answer was computed.
         *
         * @param checkedAt the value
         * @return this builder
         */
        public Builder checkedAt(OffsetDateTime checkedAt) {
            this.checkedAt = checkedAt;
            return this;
        }

        /**
         * The {@code credential} property.
         *
         * @param credential the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder credential(ScmCredentialCheck credential) {
            this.credential = JsonField.ofNullable(credential);
            return this;
        }

        /**
         * The {@code pod} property.
         *
         * @param pod the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder pod(ScmPodCheck pod) {
            this.pod = JsonField.ofNullable(pod);
            return this;
        }

        /**
         * <code>github</code> | <code>gitlab</code> | <code>forgejo</code>.
         *
         * @param provider the value
         * @return this builder
         */
        public Builder provider(String provider) {
            this.provider = provider;
            return this;
        }

        /**
         * The operator applied the last refresh request.
         *
         * @param refreshObserved the value
         * @return this builder
         */
        public Builder refreshObserved(Boolean refreshObserved) {
            this.refreshObserved = refreshObserved;
            return this;
        }

        /**
         * The {@code refresh_requested_at} property.
         *
         * @param refreshRequestedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder refreshRequestedAt(OffsetDateTime refreshRequestedAt) {
            this.refreshRequestedAt = JsonField.ofNullable(refreshRequestedAt);
            return this;
        }

        /**
         * A category, never a message from the forge, when the last re-mint failed. The workstation
         * keeps the token it had.
         *
         * @param remintError the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder remintError(String remintError) {
            this.remintError = JsonField.ofNullable(remintError);
            return this;
        }

        /**
         * The operator handled the last re-mint request (it may have failed: see <code>remint_error
         * </code>).
         *
         * @param remintObserved the value
         * @return this builder
         */
        public Builder remintObserved(Boolean remintObserved) {
            this.remintObserved = remintObserved;
            return this;
        }

        /**
         * When the last re-mint of a minted token was requested.
         *
         * @param remintRequestedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder remintRequestedAt(OffsetDateTime remintRequestedAt) {
            this.remintRequestedAt = JsonField.ofNullable(remintRequestedAt);
            return this;
        }

        /**
         * The operator recreated the pod for the last restart request.
         *
         * @param restartObserved the value
         * @return this builder
         */
        public Builder restartObserved(Boolean restartObserved) {
            this.restartObserved = restartObserved;
            return this;
        }

        /**
         * When the last pod restart ("Restart to apply") was requested.
         *
         * @param restartRequestedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder restartRequestedAt(OffsetDateTime restartRequestedAt) {
            this.restartRequestedAt = JsonField.ofNullable(restartRequestedAt);
            return this;
        }

        /**
         * The {@code scm_secret_id} property.
         *
         * @param scmSecretId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder scmSecretId(UUID scmSecretId) {
            this.scmSecretId = JsonField.ofNullable(scmSecretId);
            return this;
        }

        /**
         * Workstations of the organization bound to the secret. A count only, never names.
         *
         * @param secretBoundWorkstations the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder secretBoundWorkstations(Integer secretBoundWorkstations) {
            this.secretBoundWorkstations = JsonField.ofNullable(secretBoundWorkstations);
            return this;
        }

        /**
         * The {@code secret_name} property.
         *
         * @param secretName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder secretName(String secretName) {
            this.secretName = JsonField.ofNullable(secretName);
            return this;
        }

        /**
         * The {@code secret_scope} property.
         *
         * @param secretScope the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder secretScope(ScmSecretScope secretScope) {
            this.secretScope = JsonField.ofNullable(secretScope);
            return this;
        }

        /**
         * The {@code source} property.
         *
         * @param source the value
         * @return this builder
         */
        public Builder source(ScmCredentialSource source) {
            this.source = source;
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
         * The {@code WorkstationScmCredentialHealth}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public WorkstationScmCredentialHealth build() {
            Utils.checkRequired(canRotateInPlace, "can_rotate_in_place");
            Utils.checkRequired(checkedAt, "checked_at");
            Utils.checkRequired(provider, "provider");
            Utils.checkRequired(refreshObserved, "refresh_observed");
            Utils.checkRequired(remintObserved, "remint_observed");
            Utils.checkRequired(restartObserved, "restart_observed");
            Utils.checkRequired(source, "source");
            Utils.checkRequired(state, "state");
            return new WorkstationScmCredentialHealth(this);
        }
    }

    /**
     * Parse {@code json} as {@code WorkstationScmCredentialHealth}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static WorkstationScmCredentialHealth fromJson(String json) {
        return Utils.parse(json, WorkstationScmCredentialHealth.class);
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
