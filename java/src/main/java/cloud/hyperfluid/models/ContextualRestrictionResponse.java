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
 * Response for a contextual restriction.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ContextualRestrictionResponse {
    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("data_dock_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> dataDockId = JsonField.missing();

    @JsonProperty("data_selector")
    private Object dataSelector;

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("enabled")
    private Boolean enabled;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("name")
    private String name;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("priority")
    private Integer priority;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    @JsonProperty("user_requirement")
    private Object userRequirement;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ContextualRestrictionResponse() {}

    private ContextualRestrictionResponse(Builder builder) {
        this.createdAt = builder.createdAt;
        this.dataDockId = builder.dataDockId;
        this.dataSelector = builder.dataSelector;
        this.description = builder.description;
        this.enabled = builder.enabled;
        this.id = builder.id;
        this.name = builder.name;
        this.organizationId = builder.organizationId;
        this.priority = builder.priority;
        this.updatedAt = builder.updatedAt;
        this.userRequirement = builder.userRequirement;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ContextualRestrictionResponse}.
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
        builder.dataDockId = dataDockId;
        builder.dataSelector = dataSelector;
        builder.description = description;
        builder.enabled = enabled;
        builder.id = id;
        builder.name = name;
        builder.organizationId = organizationId;
        builder.priority = priority;
        builder.updatedAt = updatedAt;
        builder.userRequirement = userRequirement;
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
     * The {@code data_dock_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> dataDockId() {
        return dataDockId.asOptional();
    }

    /**
     * The {@code data_selector} property.
     *
     * @return the value, never null
     */
    public Object dataSelector() {
        return Utils.required(dataSelector, "data_selector");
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
     * The {@code priority} property.
     *
     * @return the value, never null
     */
    public Integer priority() {
        return Utils.required(priority, "priority");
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
     * The {@code user_requirement} property.
     *
     * @return the value, never null
     */
    public Object userRequirement() {
        return Utils.required(userRequirement, "user_requirement");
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
        ContextualRestrictionResponse that = (ContextualRestrictionResponse) o;
        return Objects.equals(createdAt, that.createdAt)
                && Objects.equals(dataDockId, that.dataDockId)
                && Objects.equals(dataSelector, that.dataSelector)
                && Objects.equals(description, that.description)
                && Objects.equals(enabled, that.enabled)
                && Objects.equals(id, that.id)
                && Objects.equals(name, that.name)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(priority, that.priority)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(userRequirement, that.userRequirement)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                createdAt,
                dataDockId,
                dataSelector,
                description,
                enabled,
                id,
                name,
                organizationId,
                priority,
                updatedAt,
                userRequirement,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ContextualRestrictionResponse{"
                + "createdAt="
                + createdAt
                + ", dataDockId="
                + dataDockId
                + ", dataSelector="
                + dataSelector
                + ", description="
                + description
                + ", enabled="
                + enabled
                + ", id="
                + id
                + ", name="
                + name
                + ", organizationId="
                + organizationId
                + ", priority="
                + priority
                + ", updatedAt="
                + updatedAt
                + ", userRequirement="
                + userRequirement
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ContextualRestrictionResponse}. */
    public static final class Builder {
        private OffsetDateTime createdAt;
        private JsonField<UUID> dataDockId = JsonField.missing();
        private Object dataSelector;
        private JsonField<String> description = JsonField.missing();
        private Boolean enabled;
        private UUID id;
        private String name;
        private UUID organizationId;
        private Integer priority;
        private OffsetDateTime updatedAt;
        private Object userRequirement;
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
         * The {@code data_dock_id} property.
         *
         * @param dataDockId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder dataDockId(UUID dataDockId) {
            this.dataDockId = JsonField.ofNullable(dataDockId);
            return this;
        }

        /**
         * The {@code data_selector} property.
         *
         * @param dataSelector the value
         * @return this builder
         */
        public Builder dataSelector(Object dataSelector) {
            this.dataSelector = dataSelector;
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
         * The {@code priority} property.
         *
         * @param priority the value
         * @return this builder
         */
        public Builder priority(Integer priority) {
            this.priority = priority;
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
         * The {@code user_requirement} property.
         *
         * @param userRequirement the value
         * @return this builder
         */
        public Builder userRequirement(Object userRequirement) {
            this.userRequirement = userRequirement;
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
         * The {@code ContextualRestrictionResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ContextualRestrictionResponse build() {
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(dataSelector, "data_selector");
            Utils.checkRequired(enabled, "enabled");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(priority, "priority");
            Utils.checkRequired(updatedAt, "updated_at");
            Utils.checkRequired(userRequirement, "user_requirement");
            return new ContextualRestrictionResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code ContextualRestrictionResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ContextualRestrictionResponse fromJson(String json) {
        return Utils.parse(json, ContextualRestrictionResponse.class);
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
