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
 * Response for a context provider.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ContextProviderResponse {
    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("enabled")
    private Boolean enabled;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("last_sync_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> lastSyncAt = JsonField.missing();

    @JsonProperty("last_sync_error")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> lastSyncError = JsonField.missing();

    @JsonProperty("last_sync_status")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> lastSyncStatus = JsonField.missing();

    @JsonProperty("last_sync_user_count")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> lastSyncUserCount = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("provider_type")
    private String providerType;

    @JsonProperty("sync_interval_seconds")
    private Integer syncIntervalSeconds;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ContextProviderResponse() {}

    private ContextProviderResponse(Builder builder) {
        this.createdAt = builder.createdAt;
        this.enabled = builder.enabled;
        this.id = builder.id;
        this.lastSyncAt = builder.lastSyncAt;
        this.lastSyncError = builder.lastSyncError;
        this.lastSyncStatus = builder.lastSyncStatus;
        this.lastSyncUserCount = builder.lastSyncUserCount;
        this.name = builder.name;
        this.organizationId = builder.organizationId;
        this.providerType = builder.providerType;
        this.syncIntervalSeconds = builder.syncIntervalSeconds;
        this.updatedAt = builder.updatedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ContextProviderResponse}.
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
        builder.createdAt = createdAt;
        builder.enabled = enabled;
        builder.id = id;
        builder.lastSyncAt = lastSyncAt;
        builder.lastSyncError = lastSyncError;
        builder.lastSyncStatus = lastSyncStatus;
        builder.lastSyncUserCount = lastSyncUserCount;
        builder.name = name;
        builder.organizationId = organizationId;
        builder.providerType = providerType;
        builder.syncIntervalSeconds = syncIntervalSeconds;
        builder.updatedAt = updatedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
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
     * The {@code enabled} property.
     *
     * @return the value, never null
     */
    public Boolean enabled() {
        return Utils.required(enabled, "enabled");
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
     * The {@code last_sync_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> lastSyncAt() {
        return lastSyncAt.asOptional();
    }

    /**
     * The {@code last_sync_error} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> lastSyncError() {
        return lastSyncError.asOptional();
    }

    /**
     * The {@code last_sync_status} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> lastSyncStatus() {
        return lastSyncStatus.asOptional();
    }

    /**
     * The {@code last_sync_user_count} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> lastSyncUserCount() {
        return lastSyncUserCount.asOptional();
    }

    /**
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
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
     * The {@code provider_type} property.
     *
     * @return the value, never null
     */
    public String providerType() {
        return Utils.required(providerType, "provider_type");
    }

    /**
     * The {@code sync_interval_seconds} property.
     *
     * @return the value, never null
     */
    public Integer syncIntervalSeconds() {
        return Utils.required(syncIntervalSeconds, "sync_interval_seconds");
    }

    /**
     * The {@code updated_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime updatedAt() {
        return Utils.required(updatedAt, "updated_at");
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
        ContextProviderResponse that = (ContextProviderResponse) o;
        return Objects.equals(createdAt, that.createdAt)
                && Objects.equals(enabled, that.enabled)
                && Objects.equals(id, that.id)
                && Objects.equals(lastSyncAt, that.lastSyncAt)
                && Objects.equals(lastSyncError, that.lastSyncError)
                && Objects.equals(lastSyncStatus, that.lastSyncStatus)
                && Objects.equals(lastSyncUserCount, that.lastSyncUserCount)
                && Objects.equals(name, that.name)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(providerType, that.providerType)
                && Objects.equals(syncIntervalSeconds, that.syncIntervalSeconds)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                createdAt,
                enabled,
                id,
                lastSyncAt,
                lastSyncError,
                lastSyncStatus,
                lastSyncUserCount,
                name,
                organizationId,
                providerType,
                syncIntervalSeconds,
                updatedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ContextProviderResponse{"
                + "createdAt="
                + createdAt
                + ", enabled="
                + enabled
                + ", id="
                + id
                + ", lastSyncAt="
                + lastSyncAt
                + ", lastSyncError="
                + lastSyncError
                + ", lastSyncStatus="
                + lastSyncStatus
                + ", lastSyncUserCount="
                + lastSyncUserCount
                + ", name="
                + name
                + ", organizationId="
                + organizationId
                + ", providerType="
                + providerType
                + ", syncIntervalSeconds="
                + syncIntervalSeconds
                + ", updatedAt="
                + updatedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ContextProviderResponse}. */
    public static final class Builder {
        private OffsetDateTime createdAt;
        private Boolean enabled;
        private UUID id;
        private JsonField<OffsetDateTime> lastSyncAt = JsonField.missing();
        private JsonField<String> lastSyncError = JsonField.missing();
        private JsonField<String> lastSyncStatus = JsonField.missing();
        private JsonField<Integer> lastSyncUserCount = JsonField.missing();
        private String name;
        private UUID organizationId;
        private String providerType;
        private Integer syncIntervalSeconds;
        private OffsetDateTime updatedAt;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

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
         * The {@code enabled} property.
         *
         * @param enabled the value
         * @return this builder
         */
        public Builder enabled(Boolean enabled) {
            this.enabled = enabled;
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
         * The {@code last_sync_at} property.
         *
         * @param lastSyncAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastSyncAt(OffsetDateTime lastSyncAt) {
            this.lastSyncAt = JsonField.ofNullable(lastSyncAt);
            return this;
        }

        /**
         * The {@code last_sync_error} property.
         *
         * @param lastSyncError the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastSyncError(String lastSyncError) {
            this.lastSyncError = JsonField.ofNullable(lastSyncError);
            return this;
        }

        /**
         * The {@code last_sync_status} property.
         *
         * @param lastSyncStatus the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastSyncStatus(String lastSyncStatus) {
            this.lastSyncStatus = JsonField.ofNullable(lastSyncStatus);
            return this;
        }

        /**
         * The {@code last_sync_user_count} property.
         *
         * @param lastSyncUserCount the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastSyncUserCount(Integer lastSyncUserCount) {
            this.lastSyncUserCount = JsonField.ofNullable(lastSyncUserCount);
            return this;
        }

        /**
         * The {@code name} property.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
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
         * The {@code provider_type} property.
         *
         * @param providerType the value
         * @return this builder
         */
        public Builder providerType(String providerType) {
            this.providerType = providerType;
            return this;
        }

        /**
         * The {@code sync_interval_seconds} property.
         *
         * @param syncIntervalSeconds the value
         * @return this builder
         */
        public Builder syncIntervalSeconds(Integer syncIntervalSeconds) {
            this.syncIntervalSeconds = syncIntervalSeconds;
            return this;
        }

        /**
         * The {@code updated_at} property.
         *
         * @param updatedAt the value
         * @return this builder
         */
        public Builder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = updatedAt;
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
         * The {@code ContextProviderResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ContextProviderResponse build() {
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(enabled, "enabled");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(providerType, "provider_type");
            Utils.checkRequired(syncIntervalSeconds, "sync_interval_seconds");
            Utils.checkRequired(updatedAt, "updated_at");
            return new ContextProviderResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code ContextProviderResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ContextProviderResponse fromJson(String json) {
        return Utils.parse(json, ContextProviderResponse.class);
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
