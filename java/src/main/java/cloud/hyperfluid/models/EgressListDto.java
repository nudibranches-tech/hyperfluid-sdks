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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class EgressListDto {
    @JsonProperty("attached_by")
    private List<EgressAttacherDto> attachedBy;

    @JsonProperty("created_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> createdAt = JsonField.missing();

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("display_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> displayName = JsonField.missing();

    @JsonProperty("inherit")
    private Boolean inherit;

    @JsonProperty("items")
    private List<EgressItemDto> items;

    @JsonProperty("name")
    private String name;

    @JsonProperty("resource_version")
    private String resourceVersion;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private EgressListDto() {}

    private EgressListDto(Builder builder) {
        this.attachedBy = Utils.copyList(builder.attachedBy);
        this.createdAt = builder.createdAt;
        this.description = builder.description;
        this.displayName = builder.displayName;
        this.inherit = builder.inherit;
        this.items = Utils.copyList(builder.items);
        this.name = builder.name;
        this.resourceVersion = builder.resourceVersion;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code EgressListDto}.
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
        builder.attachedBy = Utils.mutableList(attachedBy);
        builder.createdAt = createdAt;
        builder.description = description;
        builder.displayName = displayName;
        builder.inherit = inherit;
        builder.items = Utils.mutableList(items);
        builder.name = name;
        builder.resourceVersion = resourceVersion;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code attached_by} property.
     *
     * @return the value, never null
     */
    public List<EgressAttacherDto> attachedBy() {
        return Utils.required(attachedBy, "attached_by");
    }

    /**
     * The {@code created_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> createdAt() {
        return createdAt.asOptional();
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
     * The {@code display_name} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> displayName() {
        return displayName.asOptional();
    }

    /**
     * The {@code inherit} property.
     *
     * @return the value, never null
     */
    public Boolean inherit() {
        return Utils.required(inherit, "inherit");
    }

    /**
     * The {@code items} property.
     *
     * @return the value, never null
     */
    public List<EgressItemDto> items() {
        return Utils.required(items, "items");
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
     * The version the list was read at (opaque; moves only when its items or texts change). Give it
     * back as <code>resource_version</code> on a whole-list update to refuse overwriting a newer
     * list.
     *
     * @return the value, never null
     */
    public String resourceVersion() {
        return Utils.required(resourceVersion, "resource_version");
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
        EgressListDto that = (EgressListDto) o;
        return Objects.equals(attachedBy, that.attachedBy)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(description, that.description)
                && Objects.equals(displayName, that.displayName)
                && Objects.equals(inherit, that.inherit)
                && Objects.equals(items, that.items)
                && Objects.equals(name, that.name)
                && Objects.equals(resourceVersion, that.resourceVersion)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                attachedBy,
                createdAt,
                description,
                displayName,
                inherit,
                items,
                name,
                resourceVersion,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "EgressListDto{"
                + "attachedBy="
                + attachedBy
                + ", createdAt="
                + createdAt
                + ", description="
                + description
                + ", displayName="
                + displayName
                + ", inherit="
                + inherit
                + ", items="
                + items
                + ", name="
                + name
                + ", resourceVersion="
                + resourceVersion
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link EgressListDto}. */
    public static final class Builder {
        private List<EgressAttacherDto> attachedBy;
        private JsonField<String> createdAt = JsonField.missing();
        private JsonField<String> description = JsonField.missing();
        private JsonField<String> displayName = JsonField.missing();
        private Boolean inherit;
        private List<EgressItemDto> items;
        private String name;
        private String resourceVersion;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code attached_by} property.
         *
         * @param attachedBy the value
         * @return this builder
         */
        public Builder attachedBy(List<EgressAttacherDto> attachedBy) {
            this.attachedBy = Utils.mutableList(attachedBy);
            return this;
        }

        /**
         * Adds an item to {@code attached_by}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAttachedByItem(EgressAttacherDto item) {
            if (this.attachedBy == null) {
                this.attachedBy = new ArrayList<>();
            }
            this.attachedBy.add(item);
            return this;
        }

        /**
         * The {@code created_at} property.
         *
         * @param createdAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder createdAt(String createdAt) {
            this.createdAt = JsonField.ofNullable(createdAt);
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
         * The {@code display_name} property.
         *
         * @param displayName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder displayName(String displayName) {
            this.displayName = JsonField.ofNullable(displayName);
            return this;
        }

        /**
         * The {@code inherit} property.
         *
         * @param inherit the value
         * @return this builder
         */
        public Builder inherit(Boolean inherit) {
            this.inherit = inherit;
            return this;
        }

        /**
         * The {@code items} property.
         *
         * @param items the value
         * @return this builder
         */
        public Builder items(List<EgressItemDto> items) {
            this.items = Utils.mutableList(items);
            return this;
        }

        /**
         * Adds an item to {@code items}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addItemsItem(EgressItemDto item) {
            if (this.items == null) {
                this.items = new ArrayList<>();
            }
            this.items.add(item);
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
         * The version the list was read at (opaque; moves only when its items or texts change).
         * Give it back as <code>resource_version</code> on a whole-list update to refuse
         * overwriting a newer list.
         *
         * @param resourceVersion the value
         * @return this builder
         */
        public Builder resourceVersion(String resourceVersion) {
            this.resourceVersion = resourceVersion;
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
         * The {@code EgressListDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public EgressListDto build() {
            Utils.checkRequired(attachedBy, "attached_by");
            Utils.checkRequired(inherit, "inherit");
            Utils.checkRequired(items, "items");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(resourceVersion, "resource_version");
            return new EgressListDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code EgressListDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static EgressListDto fromJson(String json) {
        return Utils.parse(json, EgressListDto.class);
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
