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
public final class HelmConversionRepositoryResponse {
    @JsonProperty("active_run_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> activeRunId = JsonField.missing();

    @JsonProperty("allow_pull_requests")
    private Boolean allowPullRequests;

    @JsonProperty("attested_at")
    private OffsetDateTime attestedAt;

    @JsonProperty("attested_by")
    private UUID attestedBy;

    @JsonProperty("clone_secret_id")
    private UUID cloneSecretId;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("default_ref")
    private String defaultRef;

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("provider")
    private RedTeamScmProvider provider;

    @JsonProperty("pull_requests_consented_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> pullRequestsConsentedAt = JsonField.missing();

    @JsonProperty("pull_requests_consented_by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> pullRequestsConsentedBy = JsonField.missing();

    @JsonProperty("token_scope")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> tokenScope = JsonField.missing();

    @JsonProperty("url")
    private String url;

    @JsonProperty("write_secret_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> writeSecretId = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private HelmConversionRepositoryResponse() {}

    private HelmConversionRepositoryResponse(Builder builder) {
        this.activeRunId = builder.activeRunId;
        this.allowPullRequests = builder.allowPullRequests;
        this.attestedAt = builder.attestedAt;
        this.attestedBy = builder.attestedBy;
        this.cloneSecretId = builder.cloneSecretId;
        this.createdAt = builder.createdAt;
        this.defaultRef = builder.defaultRef;
        this.harborId = builder.harborId;
        this.id = builder.id;
        this.organizationId = builder.organizationId;
        this.provider = builder.provider;
        this.pullRequestsConsentedAt = builder.pullRequestsConsentedAt;
        this.pullRequestsConsentedBy = builder.pullRequestsConsentedBy;
        this.tokenScope = builder.tokenScope;
        this.url = builder.url;
        this.writeSecretId = builder.writeSecretId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code HelmConversionRepositoryResponse}.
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
        builder.activeRunId = activeRunId;
        builder.allowPullRequests = allowPullRequests;
        builder.attestedAt = attestedAt;
        builder.attestedBy = attestedBy;
        builder.cloneSecretId = cloneSecretId;
        builder.createdAt = createdAt;
        builder.defaultRef = defaultRef;
        builder.harborId = harborId;
        builder.id = id;
        builder.organizationId = organizationId;
        builder.provider = provider;
        builder.pullRequestsConsentedAt = pullRequestsConsentedAt;
        builder.pullRequestsConsentedBy = pullRequestsConsentedBy;
        builder.tokenScope = tokenScope;
        builder.url = url;
        builder.writeSecretId = writeSecretId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * A run in flight on this repository, if any.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> activeRunId() {
        return activeRunId.asOptional();
    }

    /**
     * The customer's consent to pull requests, on top of the organization's <code>
     * helm_conversion_pull_requests</code> rule.
     *
     * @return the value, never null
     */
    public Boolean allowPullRequests() {
        return Utils.required(allowPullRequests, "allow_pull_requests");
    }

    /**
     * The {@code attested_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime attestedAt() {
        return Utils.required(attestedAt, "attested_at");
    }

    /**
     * The {@code attested_by} property.
     *
     * @return the value, never null
     */
    public UUID attestedBy() {
        return Utils.required(attestedBy, "attested_by");
    }

    /**
     * The {@code clone_secret_id} property.
     *
     * @return the value, never null
     */
    public UUID cloneSecretId() {
        return Utils.required(cloneSecretId, "clone_secret_id");
    }

    /**
     * The {@code created_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
    }

    /**
     * The {@code default_ref} property.
     *
     * @return the value, never null
     */
    public String defaultRef() {
        return Utils.required(defaultRef, "default_ref");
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
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public UUID id() {
        return Utils.required(id, "id");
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
     * The {@code provider} property.
     *
     * @return the value, never null
     */
    public RedTeamScmProvider provider() {
        return Utils.required(provider, "provider");
    }

    /**
     * The {@code pull_requests_consented_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> pullRequestsConsentedAt() {
        return pullRequestsConsentedAt.asOptional();
    }

    /**
     * The {@code pull_requests_consented_by} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> pullRequestsConsentedBy() {
        return pullRequestsConsentedBy.asOptional();
    }

    /**
     * <code>verified</code>: the forge said the write token reaches this repository only. <code>
     * unverified</code>: the forge could not say.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> tokenScope() {
        return tokenScope.asOptional();
    }

    /**
     * The {@code url} property.
     *
     * @return the value, never null
     */
    public String url() {
        return Utils.required(url, "url");
    }

    /**
     * The {@code write_secret_id} property.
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
        HelmConversionRepositoryResponse that = (HelmConversionRepositoryResponse) o;
        return Objects.equals(activeRunId, that.activeRunId)
                && Objects.equals(allowPullRequests, that.allowPullRequests)
                && Objects.equals(attestedAt, that.attestedAt)
                && Objects.equals(attestedBy, that.attestedBy)
                && Objects.equals(cloneSecretId, that.cloneSecretId)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(defaultRef, that.defaultRef)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(id, that.id)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(provider, that.provider)
                && Objects.equals(pullRequestsConsentedAt, that.pullRequestsConsentedAt)
                && Objects.equals(pullRequestsConsentedBy, that.pullRequestsConsentedBy)
                && Objects.equals(tokenScope, that.tokenScope)
                && Objects.equals(url, that.url)
                && Objects.equals(writeSecretId, that.writeSecretId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                activeRunId,
                allowPullRequests,
                attestedAt,
                attestedBy,
                cloneSecretId,
                createdAt,
                defaultRef,
                harborId,
                id,
                organizationId,
                provider,
                pullRequestsConsentedAt,
                pullRequestsConsentedBy,
                tokenScope,
                url,
                writeSecretId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "HelmConversionRepositoryResponse{"
                + "activeRunId="
                + activeRunId
                + ", allowPullRequests="
                + allowPullRequests
                + ", attestedAt="
                + attestedAt
                + ", attestedBy="
                + attestedBy
                + ", cloneSecretId="
                + cloneSecretId
                + ", createdAt="
                + createdAt
                + ", defaultRef="
                + defaultRef
                + ", harborId="
                + harborId
                + ", id="
                + id
                + ", organizationId="
                + organizationId
                + ", provider="
                + provider
                + ", pullRequestsConsentedAt="
                + pullRequestsConsentedAt
                + ", pullRequestsConsentedBy="
                + pullRequestsConsentedBy
                + ", tokenScope="
                + tokenScope
                + ", url="
                + url
                + ", writeSecretId="
                + writeSecretId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link HelmConversionRepositoryResponse}. */
    public static final class Builder {
        private JsonField<UUID> activeRunId = JsonField.missing();
        private Boolean allowPullRequests;
        private OffsetDateTime attestedAt;
        private UUID attestedBy;
        private UUID cloneSecretId;
        private OffsetDateTime createdAt;
        private String defaultRef;
        private UUID harborId;
        private UUID id;
        private UUID organizationId;
        private RedTeamScmProvider provider;
        private JsonField<OffsetDateTime> pullRequestsConsentedAt = JsonField.missing();
        private JsonField<UUID> pullRequestsConsentedBy = JsonField.missing();
        private JsonField<String> tokenScope = JsonField.missing();
        private String url;
        private JsonField<UUID> writeSecretId = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * A run in flight on this repository, if any.
         *
         * @param activeRunId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder activeRunId(UUID activeRunId) {
            this.activeRunId = JsonField.ofNullable(activeRunId);
            return this;
        }

        /**
         * The customer's consent to pull requests, on top of the organization's <code>
         * helm_conversion_pull_requests</code> rule.
         *
         * @param allowPullRequests the value
         * @return this builder
         */
        public Builder allowPullRequests(Boolean allowPullRequests) {
            this.allowPullRequests = allowPullRequests;
            return this;
        }

        /**
         * The {@code attested_at} property.
         *
         * @param attestedAt the value
         * @return this builder
         */
        public Builder attestedAt(OffsetDateTime attestedAt) {
            this.attestedAt = attestedAt;
            return this;
        }

        /**
         * The {@code attested_by} property.
         *
         * @param attestedBy the value
         * @return this builder
         */
        public Builder attestedBy(UUID attestedBy) {
            this.attestedBy = attestedBy;
            return this;
        }

        /**
         * The {@code clone_secret_id} property.
         *
         * @param cloneSecretId the value
         * @return this builder
         */
        public Builder cloneSecretId(UUID cloneSecretId) {
            this.cloneSecretId = cloneSecretId;
            return this;
        }

        /**
         * The {@code created_at} property.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * The {@code default_ref} property.
         *
         * @param defaultRef the value
         * @return this builder
         */
        public Builder defaultRef(String defaultRef) {
            this.defaultRef = defaultRef;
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
         * The {@code pull_requests_consented_at} property.
         *
         * @param pullRequestsConsentedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder pullRequestsConsentedAt(OffsetDateTime pullRequestsConsentedAt) {
            this.pullRequestsConsentedAt = JsonField.ofNullable(pullRequestsConsentedAt);
            return this;
        }

        /**
         * The {@code pull_requests_consented_by} property.
         *
         * @param pullRequestsConsentedBy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder pullRequestsConsentedBy(UUID pullRequestsConsentedBy) {
            this.pullRequestsConsentedBy = JsonField.ofNullable(pullRequestsConsentedBy);
            return this;
        }

        /**
         * <code>verified</code>: the forge said the write token reaches this repository only.
         * <code>unverified</code>: the forge could not say.
         *
         * @param tokenScope the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder tokenScope(String tokenScope) {
            this.tokenScope = JsonField.ofNullable(tokenScope);
            return this;
        }

        /**
         * The {@code url} property.
         *
         * @param url the value
         * @return this builder
         */
        public Builder url(String url) {
            this.url = url;
            return this;
        }

        /**
         * The {@code write_secret_id} property.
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
         * The {@code HelmConversionRepositoryResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public HelmConversionRepositoryResponse build() {
            Utils.checkRequired(allowPullRequests, "allow_pull_requests");
            Utils.checkRequired(attestedAt, "attested_at");
            Utils.checkRequired(attestedBy, "attested_by");
            Utils.checkRequired(cloneSecretId, "clone_secret_id");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(defaultRef, "default_ref");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(provider, "provider");
            Utils.checkRequired(url, "url");
            return new HelmConversionRepositoryResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code HelmConversionRepositoryResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static HelmConversionRepositoryResponse fromJson(String json) {
        return Utils.parse(json, HelmConversionRepositoryResponse.class);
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
