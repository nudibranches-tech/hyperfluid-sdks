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
 * <code>POST /repositories</code>: register a repository with its tracked branch.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RegisterRedTeamRepositoryRequest {
    @JsonProperty("attestation")
    private Boolean attestation;

    @JsonProperty("provider")
    private RedTeamScmProvider provider;

    @JsonProperty("scm_secret_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> scmSecretId = JsonField.missing();

    @JsonProperty("tracked_ref")
    private String trackedRef;

    @JsonProperty("url")
    private String url;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RegisterRedTeamRepositoryRequest() {}

    private RegisterRedTeamRepositoryRequest(Builder builder) {
        this.attestation = builder.attestation;
        this.provider = builder.provider;
        this.scmSecretId = builder.scmSecretId;
        this.trackedRef = builder.trackedRef;
        this.url = builder.url;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RegisterRedTeamRepositoryRequest}.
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
        builder.attestation = attestation;
        builder.provider = provider;
        builder.scmSecretId = scmSecretId;
        builder.trackedRef = trackedRef;
        builder.url = url;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The registrant attests the organization is authorised to audit this repository. Must be
     * <code>true</code>; recorded in the audit log.
     *
     * @return the value, never null
     */
    public Boolean attestation() {
        return Utils.required(attestation, "attestation");
    }

    /**
     * The {@code provider} property.
     *
     * @return the value, never null
     */
    public RedTeamScmProvider provider() {
        return Utils.required(provider, "provider");
    }

    /**
     * An organization-scoped <code>scm_credential</code> secret that reads the repository. Required
     * unless the <code>red_team_public_repositories</code> rule allows an anonymous clone; always
     * required on the in-cluster forge.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> scmSecretId() {
        return scmSecretId.asOptional();
    }

    /**
     * The branch whose runs build the environment's findings (D9).
     *
     * @return the value, never null
     */
    public String trackedRef() {
        return Utils.required(trackedRef, "tracked_ref");
    }

    /**
     * The clone URL: <code>https://…</code> with no userinfo, query or fragment (<code>http://
     * </code> only for the in-cluster forge).
     *
     * @return the value, never null
     */
    public String url() {
        return Utils.required(url, "url");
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
        RegisterRedTeamRepositoryRequest that = (RegisterRedTeamRepositoryRequest) o;
        return Objects.equals(attestation, that.attestation)
                && Objects.equals(provider, that.provider)
                && Objects.equals(scmSecretId, that.scmSecretId)
                && Objects.equals(trackedRef, that.trackedRef)
                && Objects.equals(url, that.url)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                attestation, provider, scmSecretId, trackedRef, url, additionalProperties);
    }

    @Override
    public String toString() {
        return "RegisterRedTeamRepositoryRequest{"
                + "attestation="
                + attestation
                + ", provider="
                + provider
                + ", scmSecretId="
                + scmSecretId
                + ", trackedRef="
                + trackedRef
                + ", url="
                + url
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RegisterRedTeamRepositoryRequest}. */
    public static final class Builder {
        private Boolean attestation;
        private RedTeamScmProvider provider;
        private JsonField<UUID> scmSecretId = JsonField.missing();
        private String trackedRef;
        private String url;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The registrant attests the organization is authorised to audit this repository. Must be
         * <code>true</code>; recorded in the audit log.
         *
         * @param attestation the value
         * @return this builder
         */
        public Builder attestation(Boolean attestation) {
            this.attestation = attestation;
            return this;
        }

        /**
         * The {@code provider} property.
         *
         * @param provider the value
         * @return this builder
         */
        public Builder provider(RedTeamScmProvider provider) {
            this.provider = provider;
            return this;
        }

        /**
         * An organization-scoped <code>scm_credential</code> secret that reads the repository.
         * Required unless the <code>red_team_public_repositories</code> rule allows an anonymous
         * clone; always required on the in-cluster forge.
         *
         * @param scmSecretId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder scmSecretId(UUID scmSecretId) {
            this.scmSecretId = JsonField.ofNullable(scmSecretId);
            return this;
        }

        /**
         * The branch whose runs build the environment's findings (D9).
         *
         * @param trackedRef the value
         * @return this builder
         */
        public Builder trackedRef(String trackedRef) {
            this.trackedRef = trackedRef;
            return this;
        }

        /**
         * The clone URL: <code>https://…</code> with no userinfo, query or fragment (<code>http://
         * </code> only for the in-cluster forge).
         *
         * @param url the value
         * @return this builder
         */
        public Builder url(String url) {
            this.url = url;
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
         * The {@code RegisterRedTeamRepositoryRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RegisterRedTeamRepositoryRequest build() {
            Utils.checkRequired(attestation, "attestation");
            Utils.checkRequired(provider, "provider");
            Utils.checkRequired(trackedRef, "tracked_ref");
            Utils.checkRequired(url, "url");
            return new RegisterRedTeamRepositoryRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code RegisterRedTeamRepositoryRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RegisterRedTeamRepositoryRequest fromJson(String json) {
        return Utils.parse(json, RegisterRedTeamRepositoryRequest.class);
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
