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
 * A row of the permission catalog, as exposed to the management UI.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PermissionCatalogEntry {
    @JsonProperty("action")
    private String action;

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("key")
    private String key;

    @JsonProperty("resource_type")
    private String resourceType;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PermissionCatalogEntry() {}

    private PermissionCatalogEntry(Builder builder) {
        this.action = builder.action;
        this.description = builder.description;
        this.id = builder.id;
        this.key = builder.key;
        this.resourceType = builder.resourceType;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PermissionCatalogEntry}.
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
        builder.description = description;
        builder.id = id;
        builder.key = key;
        builder.resourceType = resourceType;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code action} property.
     *
     * @return the value, never null
     */
    public String action() {
        return Utils.required(action, "action");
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
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public UUID id() {
        return Utils.required(id, "id");
    }

    /**
     * <code>&lt;resource_type&gt;:&lt;action&gt;</code>, e.g. <code>secret:create</code>.
     *
     * @return the value, never null
     */
    public String key() {
        return Utils.required(key, "key");
    }

    /**
     * The {@code resource_type} property.
     *
     * @return the value, never null
     */
    public String resourceType() {
        return Utils.required(resourceType, "resource_type");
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
        PermissionCatalogEntry that = (PermissionCatalogEntry) o;
        return Objects.equals(action, that.action)
                && Objects.equals(description, that.description)
                && Objects.equals(id, that.id)
                && Objects.equals(key, that.key)
                && Objects.equals(resourceType, that.resourceType)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(action, description, id, key, resourceType, additionalProperties);
    }

    @Override
    public String toString() {
        return "PermissionCatalogEntry{"
                + "action="
                + action
                + ", description="
                + description
                + ", id="
                + id
                + ", key="
                + key
                + ", resourceType="
                + resourceType
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PermissionCatalogEntry}. */
    public static final class Builder {
        private String action;
        private JsonField<String> description = JsonField.missing();
        private UUID id;
        private String key;
        private String resourceType;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code action} property.
         *
         * @param action the value
         * @return this builder
         */
        public Builder action(String action) {
            this.action = action;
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
         * <code>&lt;resource_type&gt;:&lt;action&gt;</code>, e.g. <code>secret:create</code>.
         *
         * @param key the value
         * @return this builder
         */
        public Builder key(String key) {
            this.key = key;
            return this;
        }

        /**
         * The {@code resource_type} property.
         *
         * @param resourceType the value
         * @return this builder
         */
        public Builder resourceType(String resourceType) {
            this.resourceType = resourceType;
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
         * The {@code PermissionCatalogEntry}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PermissionCatalogEntry build() {
            Utils.checkRequired(action, "action");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(key, "key");
            Utils.checkRequired(resourceType, "resource_type");
            return new PermissionCatalogEntry(this);
        }
    }

    /**
     * Parse {@code json} as {@code PermissionCatalogEntry}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PermissionCatalogEntry fromJson(String json) {
        return Utils.parse(json, PermissionCatalogEntry.class);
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
