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
 * List-item projection — widgets omitted so the list page stays light.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DashboardSummary {
    @JsonProperty("container_app_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> containerAppId = JsonField.missing();

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("created_by")
    private UUID createdBy;

    @JsonProperty("deleted_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> deletedAt = JsonField.missing();

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("harbor_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> harborId = JsonField.missing();

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("name")
    private String name;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("status")
    private DashboardStatus status;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    @JsonProperty("widget_count")
    private Long widgetCount;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DashboardSummary() {}

    private DashboardSummary(Builder builder) {
        this.containerAppId = builder.containerAppId;
        this.createdAt = builder.createdAt;
        this.createdBy = builder.createdBy;
        this.deletedAt = builder.deletedAt;
        this.description = builder.description;
        this.harborId = builder.harborId;
        this.id = builder.id;
        this.name = builder.name;
        this.organizationId = builder.organizationId;
        this.status = builder.status;
        this.updatedAt = builder.updatedAt;
        this.widgetCount = builder.widgetCount;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DashboardSummary}.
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
        builder.containerAppId = containerAppId;
        builder.createdAt = createdAt;
        builder.createdBy = createdBy;
        builder.deletedAt = deletedAt;
        builder.description = description;
        builder.harborId = harborId;
        builder.id = id;
        builder.name = name;
        builder.organizationId = organizationId;
        builder.status = status;
        builder.updatedAt = updatedAt;
        builder.widgetCount = widgetCount;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code container_app_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> containerAppId() {
        return containerAppId.asOptional();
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
     * The {@code created_by} property.
     *
     * @return the value, never null
     */
    public UUID createdBy() {
        return Utils.required(createdBy, "created_by");
    }

    /**
     * Set on trash listings only.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> deletedAt() {
        return deletedAt.asOptional();
    }

    /**
     * The {@code description} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
    }

    /**
     * The {@code harbor_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> harborId() {
        return harborId.asOptional();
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
     * The {@code organization_id} property.
     *
     * @return the value, never null
     */
    public UUID organizationId() {
        return Utils.required(organizationId, "organization_id");
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public DashboardStatus status() {
        return Utils.required(status, "status");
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
     * The {@code widget_count} property.
     *
     * @return the value, never null
     */
    public Long widgetCount() {
        return Utils.required(widgetCount, "widget_count");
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
        DashboardSummary that = (DashboardSummary) o;
        return Objects.equals(containerAppId, that.containerAppId)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(createdBy, that.createdBy)
                && Objects.equals(deletedAt, that.deletedAt)
                && Objects.equals(description, that.description)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(id, that.id)
                && Objects.equals(name, that.name)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(status, that.status)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(widgetCount, that.widgetCount)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                containerAppId,
                createdAt,
                createdBy,
                deletedAt,
                description,
                harborId,
                id,
                name,
                organizationId,
                status,
                updatedAt,
                widgetCount,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "DashboardSummary{"
                + "containerAppId="
                + containerAppId
                + ", createdAt="
                + createdAt
                + ", createdBy="
                + createdBy
                + ", deletedAt="
                + deletedAt
                + ", description="
                + description
                + ", harborId="
                + harborId
                + ", id="
                + id
                + ", name="
                + name
                + ", organizationId="
                + organizationId
                + ", status="
                + status
                + ", updatedAt="
                + updatedAt
                + ", widgetCount="
                + widgetCount
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DashboardSummary}. */
    public static final class Builder {
        private JsonField<UUID> containerAppId = JsonField.missing();
        private OffsetDateTime createdAt;
        private UUID createdBy;
        private JsonField<OffsetDateTime> deletedAt = JsonField.missing();
        private JsonField<String> description = JsonField.missing();
        private JsonField<UUID> harborId = JsonField.missing();
        private UUID id;
        private String name;
        private UUID organizationId;
        private DashboardStatus status;
        private OffsetDateTime updatedAt;
        private Long widgetCount;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code container_app_id} property.
         *
         * @param containerAppId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder containerAppId(UUID containerAppId) {
            this.containerAppId = JsonField.ofNullable(containerAppId);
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
         * The {@code created_by} property.
         *
         * @param createdBy the value
         * @return this builder
         */
        public Builder createdBy(UUID createdBy) {
            this.createdBy = createdBy;
            return this;
        }

        /**
         * Set on trash listings only.
         *
         * @param deletedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder deletedAt(OffsetDateTime deletedAt) {
            this.deletedAt = JsonField.ofNullable(deletedAt);
            return this;
        }

        /**
         * The {@code description} property.
         *
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
            return this;
        }

        /**
         * The {@code harbor_id} property.
         *
         * @param harborId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder harborId(UUID harborId) {
            this.harborId = JsonField.ofNullable(harborId);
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
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(DashboardStatus status) {
            this.status = status;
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
         * The {@code widget_count} property.
         *
         * @param widgetCount the value
         * @return this builder
         */
        public Builder widgetCount(Long widgetCount) {
            this.widgetCount = widgetCount;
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
         * The {@code DashboardSummary}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DashboardSummary build() {
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(createdBy, "created_by");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(updatedAt, "updated_at");
            Utils.checkRequired(widgetCount, "widget_count");
            return new DashboardSummary(this);
        }
    }

    /**
     * Parse {@code json} as {@code DashboardSummary}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DashboardSummary fromJson(String json) {
        return Utils.parse(json, DashboardSummary.class);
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
