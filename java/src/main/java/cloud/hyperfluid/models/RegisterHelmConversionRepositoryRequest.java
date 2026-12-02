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
 * <code>POST /repositories</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RegisterHelmConversionRepositoryRequest {
    @JsonProperty("attestation")
    private Boolean attestation;

    @JsonProperty("clone_secret_id")
    private UUID cloneSecretId;

    @JsonProperty("default_ref")
    private String defaultRef;

    @JsonProperty("provider")
    private RedTeamScmProvider provider;

    @JsonProperty("url")
    private String url;

    @JsonProperty("write_secret_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> writeSecretId = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RegisterHelmConversionRepositoryRequest() {}

    private RegisterHelmConversionRepositoryRequest(Builder builder) {
        this.attestation = builder.attestation;
        this.cloneSecretId = builder.cloneSecretId;
        this.defaultRef = builder.defaultRef;
        this.provider = builder.provider;
        this.url = builder.url;
        this.writeSecretId = builder.writeSecretId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RegisterHelmConversionRepositoryRequest}.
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
        builder.cloneSecretId = cloneSecretId;
        builder.defaultRef = defaultRef;
        builder.provider = provider;
        builder.url = url;
        builder.writeSecretId = writeSecretId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The registrant attests the organization may convert this repository. Must be <code>true
     * </code>; recorded in the audit log.
     *
     * @return the value, never null
     */
    public Boolean attestation() {
        return Utils.required(attestation, "attestation");
    }

    /**
     * An organization-scoped <code>scm_credential</code> secret that reads the repository.
     *
     * @return the value, never null
     */
    public UUID cloneSecretId() {
        return Utils.required(cloneSecretId, "clone_secret_id");
    }

    /**
     * The branch a conversion starts from and a pull request targets. A branch name, never a
     * commit.
     *
     * @return the value, never null
     */
    public String defaultRef() {
        return Utils.required(defaultRef, "default_ref");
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
     * The clone URL: <code>https://...</code> with no userinfo, query or fragment (<code>http://
     * </code> only for the in-cluster forge).
     *
     * @return the value, never null
     */
    public String url() {
        return Utils.required(url, "url");
    }

    /**
     * An organization-scoped <code>scm_credential</code> secret that may push one branch and open a
     * pull request. It is bound to this repository's URL, must reach this repository only, and is
     * never used until the repository's pull-request consent is given.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> writeSecretId() {
        return writeSecretId.asOptional();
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
        RegisterHelmConversionRepositoryRequest that = (RegisterHelmConversionRepositoryRequest) o;
        return Objects.equals(attestation, that.attestation)
                && Objects.equals(cloneSecretId, that.cloneSecretId)
                && Objects.equals(defaultRef, that.defaultRef)
                && Objects.equals(provider, that.provider)
                && Objects.equals(url, that.url)
                && Objects.equals(writeSecretId, that.writeSecretId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                attestation,
                cloneSecretId,
                defaultRef,
                provider,
                url,
                writeSecretId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "RegisterHelmConversionRepositoryRequest{"
                + "attestation="
                + attestation
                + ", cloneSecretId="
                + cloneSecretId
                + ", defaultRef="
                + defaultRef
                + ", provider="
                + provider
                + ", url="
                + url
                + ", writeSecretId="
                + writeSecretId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RegisterHelmConversionRepositoryRequest}. */
    public static final class Builder {
        private Boolean attestation;
        private UUID cloneSecretId;
        private String defaultRef;
        private RedTeamScmProvider provider;
        private String url;
        private JsonField<UUID> writeSecretId = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The registrant attests the organization may convert this repository. Must be <code>true
         * </code>; recorded in the audit log.
         *
         * @param attestation the value
         * @return this builder
         */
        public Builder attestation(Boolean attestation) {
            this.attestation = attestation;
            return this;
        }

        /**
         * An organization-scoped <code>scm_credential</code> secret that reads the repository.
         *
         * @param cloneSecretId the value
         * @return this builder
         */
        public Builder cloneSecretId(UUID cloneSecretId) {
            this.cloneSecretId = cloneSecretId;
            return this;
        }

        /**
         * The branch a conversion starts from and a pull request targets. A branch name, never a
         * commit.
         *
         * @param defaultRef the value
         * @return this builder
         */
        public Builder defaultRef(String defaultRef) {
            this.defaultRef = defaultRef;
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
         * The clone URL: <code>https://...</code> with no userinfo, query or fragment (<code>
         * http://</code> only for the in-cluster forge).
         *
         * @param url the value
         * @return this builder
         */
        public Builder url(String url) {
            this.url = url;
            return this;
        }

        /**
         * An organization-scoped <code>scm_credential</code> secret that may push one branch and
         * open a pull request. It is bound to this repository's URL, must reach this repository
         * only, and is never used until the repository's pull-request consent is given.
         *
         * @param writeSecretId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder writeSecretId(UUID writeSecretId) {
            this.writeSecretId = JsonField.ofNullable(writeSecretId);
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
         * The {@code RegisterHelmConversionRepositoryRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RegisterHelmConversionRepositoryRequest build() {
            Utils.checkRequired(attestation, "attestation");
            Utils.checkRequired(cloneSecretId, "clone_secret_id");
            Utils.checkRequired(defaultRef, "default_ref");
            Utils.checkRequired(provider, "provider");
            Utils.checkRequired(url, "url");
            return new RegisterHelmConversionRepositoryRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code RegisterHelmConversionRepositoryRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RegisterHelmConversionRepositoryRequest fromJson(String json) {
        return Utils.parse(json, RegisterHelmConversionRepositoryRequest.class);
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
