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
 * External API response — strips infra details (namespaces) from user-facing endpoints.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DataDockExternalResponseData {
    @JsonProperty("connection_kind")
    private DataDockKindExternalResponse connectionKind;

    @JsonProperty("description")
    private String description;

    @JsonProperty("effective_volume_backend")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<EffectiveVolumeBackend> effectiveVolumeBackend = JsonField.missing();

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("host")
    private String host;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("name")
    private String name;

    @JsonProperty("port")
    private Integer port;

    @JsonProperty("refresh_interval")
    private Integer refreshInterval;

    @JsonProperty("refreshed_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> refreshedAt = JsonField.missing();

    @JsonProperty("slug")
    private String slug;

    @JsonProperty("status")
    private DataDockStatus status;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DataDockExternalResponseData() {}

    private DataDockExternalResponseData(Builder builder) {
        this.connectionKind = builder.connectionKind;
        this.description = builder.description;
        this.effectiveVolumeBackend = builder.effectiveVolumeBackend;
        this.harborId = builder.harborId;
        this.host = builder.host;
        this.id = builder.id;
        this.name = builder.name;
        this.port = builder.port;
        this.refreshInterval = builder.refreshInterval;
        this.refreshedAt = builder.refreshedAt;
        this.slug = builder.slug;
        this.status = builder.status;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DataDockExternalResponseData}.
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
        builder.connectionKind = connectionKind;
        builder.description = description;
        builder.effectiveVolumeBackend = effectiveVolumeBackend;
        builder.harborId = harborId;
        builder.host = host;
        builder.id = id;
        builder.name = name;
        builder.port = port;
        builder.refreshInterval = refreshInterval;
        builder.refreshedAt = refreshedAt;
        builder.slug = slug;
        builder.status = status;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code connection_kind} property.
     *
     * @return the value, never null
     */
    public DataDockKindExternalResponse connectionKind() {
        return Utils.required(connectionKind, "connection_kind");
    }

    /**
     * The {@code description} property.
     *
     * @return the value, never null
     */
    public String description() {
        return Utils.required(description, "description");
    }

    /**
     * The {@code effective_volume_backend} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<EffectiveVolumeBackend> effectiveVolumeBackend() {
        return effectiveVolumeBackend.asOptional();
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
     * The {@code host} property.
     *
     * @return the value, never null
     */
    public String host() {
        return Utils.required(host, "host");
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
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code port} property.
     *
     * @return the value, never null
     */
    public Integer port() {
        return Utils.required(port, "port");
    }

    /**
     * The {@code refresh_interval} property.
     *
     * @return the value, never null
     */
    public Integer refreshInterval() {
        return Utils.required(refreshInterval, "refresh_interval");
    }

    /**
     * The {@code refreshed_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> refreshedAt() {
        return refreshedAt.asOptional();
    }

    /**
     * The {@code slug} property.
     *
     * @return the value, never null
     */
    public String slug() {
        return Utils.required(slug, "slug");
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public DataDockStatus status() {
        return Utils.required(status, "status");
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
        DataDockExternalResponseData that = (DataDockExternalResponseData) o;
        return Objects.equals(connectionKind, that.connectionKind)
                && Objects.equals(description, that.description)
                && Objects.equals(effectiveVolumeBackend, that.effectiveVolumeBackend)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(host, that.host)
                && Objects.equals(id, that.id)
                && Objects.equals(name, that.name)
                && Objects.equals(port, that.port)
                && Objects.equals(refreshInterval, that.refreshInterval)
                && Objects.equals(refreshedAt, that.refreshedAt)
                && Objects.equals(slug, that.slug)
                && Objects.equals(status, that.status)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                connectionKind,
                description,
                effectiveVolumeBackend,
                harborId,
                host,
                id,
                name,
                port,
                refreshInterval,
                refreshedAt,
                slug,
                status,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "DataDockExternalResponseData{"
                + "connectionKind="
                + connectionKind
                + ", description="
                + description
                + ", effectiveVolumeBackend="
                + effectiveVolumeBackend
                + ", harborId="
                + harborId
                + ", host="
                + host
                + ", id="
                + id
                + ", name="
                + name
                + ", port="
                + port
                + ", refreshInterval="
                + refreshInterval
                + ", refreshedAt="
                + refreshedAt
                + ", slug="
                + slug
                + ", status="
                + status
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DataDockExternalResponseData}. */
    public static final class Builder {
        private DataDockKindExternalResponse connectionKind;
        private String description;
        private JsonField<EffectiveVolumeBackend> effectiveVolumeBackend = JsonField.missing();
        private UUID harborId;
        private String host;
        private UUID id;
        private String name;
        private Integer port;
        private Integer refreshInterval;
        private JsonField<OffsetDateTime> refreshedAt = JsonField.missing();
        private String slug;
        private DataDockStatus status;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code connection_kind} property.
         *
         * @param connectionKind the value
         * @return this builder
         */
        public Builder connectionKind(DataDockKindExternalResponse connectionKind) {
            this.connectionKind = connectionKind;
            return this;
        }

        /**
         * The {@code description} property.
         *
         * @param description the value
         * @return this builder
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * The {@code effective_volume_backend} property.
         *
         * @param effectiveVolumeBackend the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder effectiveVolumeBackend(EffectiveVolumeBackend effectiveVolumeBackend) {
            this.effectiveVolumeBackend = JsonField.ofNullable(effectiveVolumeBackend);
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
         * The {@code host} property.
         *
         * @param host the value
         * @return this builder
         */
        public Builder host(String host) {
            this.host = host;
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
         * The {@code port} property.
         *
         * @param port the value
         * @return this builder
         */
        public Builder port(Integer port) {
            this.port = port;
            return this;
        }

        /**
         * The {@code refresh_interval} property.
         *
         * @param refreshInterval the value
         * @return this builder
         */
        public Builder refreshInterval(Integer refreshInterval) {
            this.refreshInterval = refreshInterval;
            return this;
        }

        /**
         * The {@code refreshed_at} property.
         *
         * @param refreshedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder refreshedAt(OffsetDateTime refreshedAt) {
            this.refreshedAt = JsonField.ofNullable(refreshedAt);
            return this;
        }

        /**
         * The {@code slug} property.
         *
         * @param slug the value
         * @return this builder
         */
        public Builder slug(String slug) {
            this.slug = slug;
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(DataDockStatus status) {
            this.status = status;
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
         * The {@code DataDockExternalResponseData}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DataDockExternalResponseData build() {
            Utils.checkRequired(connectionKind, "connection_kind");
            Utils.checkRequired(description, "description");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(host, "host");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(port, "port");
            Utils.checkRequired(refreshInterval, "refresh_interval");
            Utils.checkRequired(slug, "slug");
            Utils.checkRequired(status, "status");
            return new DataDockExternalResponseData(this);
        }
    }

    /**
     * Parse {@code json} as {@code DataDockExternalResponseData}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DataDockExternalResponseData fromJson(String json) {
        return Utils.parse(json, DataDockExternalResponseData.class);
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
