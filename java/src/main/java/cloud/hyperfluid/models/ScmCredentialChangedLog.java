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
 * Audit payload for a change to a dev workstation's git credential. The actor is the enclosing
 * request's <code>oauth_id</code>.
 *
 * <p>Never carries a token, a username or a base URL: only the ids of the secrets involved and,
 * when known, the forge logins, which are what a reviewer needs to see that a credential moved to
 * another identity.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ScmCredentialChangedLog {
    @JsonProperty("action")
    private ScmCredentialChangeAction action;

    @JsonProperty("bound_workstations")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> boundWorkstations = JsonField.missing();

    @JsonProperty("login_after")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> loginAfter = JsonField.missing();

    @JsonProperty("login_before")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> loginBefore = JsonField.missing();

    @JsonProperty("old_secret_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> oldSecretId = JsonField.missing();

    @JsonProperty("secret_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> secretId = JsonField.missing();

    @JsonProperty("workstation_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> workstationId = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ScmCredentialChangedLog() {}

    private ScmCredentialChangedLog(Builder builder) {
        this.action = builder.action;
        this.boundWorkstations = builder.boundWorkstations;
        this.loginAfter = builder.loginAfter;
        this.loginBefore = builder.loginBefore;
        this.oldSecretId = builder.oldSecretId;
        this.secretId = builder.secretId;
        this.workstationId = builder.workstationId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ScmCredentialChangedLog}.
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
        builder.action = action;
        builder.boundWorkstations = boundWorkstations;
        builder.loginAfter = loginAfter;
        builder.loginBefore = loginBefore;
        builder.oldSecretId = oldSecretId;
        builder.secretId = secretId;
        builder.workstationId = workstationId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code action} property.
     *
     * @return the value, never null
     */
    public ScmCredentialChangeAction action() {
        return Utils.required(action, "action");
    }

    /**
     * <code>rotate</code> only: how many live workstations of the organization use the secret. A
     * count, never names.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> boundWorkstations() {
        return boundWorkstations.asOptional();
    }

    /**
     * The {@code login_after} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> loginAfter() {
        return loginAfter.asOptional();
    }

    /**
     * <code>rotate</code> only: the login the console last verified for the secret.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> loginBefore() {
        return loginBefore.asOptional();
    }

    /**
     * <code>replace</code> only: the secret the workstation was bound to before.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> oldSecretId() {
        return oldSecretId.asOptional();
    }

    /**
     * The secret the workstation is bound to after the change (the rotated secret for <code>rotate
     * </code>). Absent for a minted token, which has none.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> secretId() {
        return secretId.asOptional();
    }

    /**
     * The workstation concerned. Absent on <code>rotate</code>, which acts on the secret and so on
     * every workstation bound to it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> workstationId() {
        return workstationId.asOptional();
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
        ScmCredentialChangedLog that = (ScmCredentialChangedLog) o;
        return Objects.equals(action, that.action)
                && Objects.equals(boundWorkstations, that.boundWorkstations)
                && Objects.equals(loginAfter, that.loginAfter)
                && Objects.equals(loginBefore, that.loginBefore)
                && Objects.equals(oldSecretId, that.oldSecretId)
                && Objects.equals(secretId, that.secretId)
                && Objects.equals(workstationId, that.workstationId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                action,
                boundWorkstations,
                loginAfter,
                loginBefore,
                oldSecretId,
                secretId,
                workstationId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ScmCredentialChangedLog{"
                + "action="
                + action
                + ", boundWorkstations="
                + boundWorkstations
                + ", loginAfter="
                + loginAfter
                + ", loginBefore="
                + loginBefore
                + ", oldSecretId="
                + oldSecretId
                + ", secretId="
                + secretId
                + ", workstationId="
                + workstationId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ScmCredentialChangedLog}. */
    public static final class Builder {
        private ScmCredentialChangeAction action;
        private JsonField<Integer> boundWorkstations = JsonField.missing();
        private JsonField<String> loginAfter = JsonField.missing();
        private JsonField<String> loginBefore = JsonField.missing();
        private JsonField<UUID> oldSecretId = JsonField.missing();
        private JsonField<UUID> secretId = JsonField.missing();
        private JsonField<UUID> workstationId = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code action} property.
         *
         * @param action the value
         * @return this builder
         */
        public Builder action(ScmCredentialChangeAction action) {
            this.action = action;
            return this;
        }

        /**
         * <code>rotate</code> only: how many live workstations of the organization use the secret.
         * A count, never names.
         *
         * @param boundWorkstations the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder boundWorkstations(Integer boundWorkstations) {
            this.boundWorkstations = JsonField.ofNullable(boundWorkstations);
            return this;
        }

        /**
         * The {@code login_after} property.
         *
         * @param loginAfter the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder loginAfter(String loginAfter) {
            this.loginAfter = JsonField.ofNullable(loginAfter);
            return this;
        }

        /**
         * <code>rotate</code> only: the login the console last verified for the secret.
         *
         * @param loginBefore the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder loginBefore(String loginBefore) {
            this.loginBefore = JsonField.ofNullable(loginBefore);
            return this;
        }

        /**
         * <code>replace</code> only: the secret the workstation was bound to before.
         *
         * @param oldSecretId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder oldSecretId(UUID oldSecretId) {
            this.oldSecretId = JsonField.ofNullable(oldSecretId);
            return this;
        }

        /**
         * The secret the workstation is bound to after the change (the rotated secret for <code>
         * rotate</code>). Absent for a minted token, which has none.
         *
         * @param secretId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder secretId(UUID secretId) {
            this.secretId = JsonField.ofNullable(secretId);
            return this;
        }

        /**
         * The workstation concerned. Absent on <code>rotate</code>, which acts on the secret and so
         * on every workstation bound to it.
         *
         * @param workstationId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder workstationId(UUID workstationId) {
            this.workstationId = JsonField.ofNullable(workstationId);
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
         * The {@code ScmCredentialChangedLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ScmCredentialChangedLog build() {
            Utils.checkRequired(action, "action");
            return new ScmCredentialChangedLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code ScmCredentialChangedLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ScmCredentialChangedLog fromJson(String json) {
        return Utils.parse(json, ScmCredentialChangedLog.class);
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
