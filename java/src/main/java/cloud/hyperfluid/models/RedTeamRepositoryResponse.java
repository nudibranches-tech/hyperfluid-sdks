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
public final class RedTeamRepositoryResponse {
    @JsonProperty("active_run_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> activeRunId = JsonField.missing();

    @JsonProperty("attested_at")
    private OffsetDateTime attestedAt;

    @JsonProperty("attested_by")
    private UUID attestedBy;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("organization_id")
    private UUID organizationId;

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

    private RedTeamRepositoryResponse() {}

    private RedTeamRepositoryResponse(Builder builder) {
        this.activeRunId = builder.activeRunId;
        this.attestedAt = builder.attestedAt;
        this.attestedBy = builder.attestedBy;
        this.createdAt = builder.createdAt;
        this.harborId = builder.harborId;
        this.id = builder.id;
        this.organizationId = builder.organizationId;
        this.provider = builder.provider;
        this.scmSecretId = builder.scmSecretId;
        this.trackedRef = builder.trackedRef;
        this.url = builder.url;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RedTeamRepositoryResponse}.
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
        builder.attestedAt = attestedAt;
        builder.attestedBy = attestedBy;
        builder.createdAt = createdAt;
        builder.harborId = harborId;
        builder.id = id;
        builder.organizationId = organizationId;
        builder.provider = provider;
        builder.scmSecretId = scmSecretId;
        builder.trackedRef = trackedRef;
        builder.url = url;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The run in flight on this repository, if any (one at a time, D7).
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> activeRunId() {
        return activeRunId.asOptional();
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
     * The {@code created_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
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
     * The {@code scm_secret_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> scmSecretId() {
        return scmSecretId.asOptional();
    }

    /**
     * The {@code tracked_ref} property.
     *
     * @return the value, never null
     */
    public String trackedRef() {
        return Utils.required(trackedRef, "tracked_ref");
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
        RedTeamRepositoryResponse that = (RedTeamRepositoryResponse) o;
        return Objects.equals(activeRunId, that.activeRunId)
                && Objects.equals(attestedAt, that.attestedAt)
                && Objects.equals(attestedBy, that.attestedBy)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(id, that.id)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(provider, that.provider)
                && Objects.equals(scmSecretId, that.scmSecretId)
                && Objects.equals(trackedRef, that.trackedRef)
                && Objects.equals(url, that.url)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                activeRunId,
                attestedAt,
                attestedBy,
                createdAt,
                harborId,
                id,
                organizationId,
                provider,
                scmSecretId,
                trackedRef,
                url,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "RedTeamRepositoryResponse{"
                + "activeRunId="
                + activeRunId
                + ", attestedAt="
                + attestedAt
                + ", attestedBy="
                + attestedBy
                + ", createdAt="
                + createdAt
                + ", harborId="
                + harborId
                + ", id="
                + id
                + ", organizationId="
                + organizationId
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

    /** Builds {@link RedTeamRepositoryResponse}. */
    public static final class Builder {
        private JsonField<UUID> activeRunId = JsonField.missing();
        private OffsetDateTime attestedAt;
        private UUID attestedBy;
        private OffsetDateTime createdAt;
        private UUID harborId;
        private UUID id;
        private UUID organizationId;
        private RedTeamScmProvider provider;
        private JsonField<UUID> scmSecretId = JsonField.missing();
        private String trackedRef;
        private String url;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The run in flight on this repository, if any (one at a time, D7).
         *
         * @param activeRunId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder activeRunId(UUID activeRunId) {
            this.activeRunId = JsonField.ofNullable(activeRunId);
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
         * The {@code tracked_ref} property.
         *
         * @param trackedRef the value
         * @return this builder
         */
        public Builder trackedRef(String trackedRef) {
            this.trackedRef = trackedRef;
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
         * The {@code RedTeamRepositoryResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RedTeamRepositoryResponse build() {
            Utils.checkRequired(attestedAt, "attested_at");
            Utils.checkRequired(attestedBy, "attested_by");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(provider, "provider");
            Utils.checkRequired(trackedRef, "tracked_ref");
            Utils.checkRequired(url, "url");
            return new RedTeamRepositoryResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code RedTeamRepositoryResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RedTeamRepositoryResponse fromJson(String json) {
        return Utils.parse(json, RedTeamRepositoryResponse.class);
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
