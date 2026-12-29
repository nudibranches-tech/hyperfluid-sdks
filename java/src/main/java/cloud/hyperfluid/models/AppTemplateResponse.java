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
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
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
public final class AppTemplateResponse {
    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("deprecated")
    private Boolean deprecated;

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("display_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> displayName = JsonField.missing();

    @JsonProperty("icon")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> icon = JsonField.missing();

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("license")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> license = JsonField.missing();

    @JsonProperty("maintainer")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> maintainer = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("singleton")
    private Boolean singleton;

    @JsonProperty("source_url")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> sourceUrl = JsonField.missing();

    @JsonProperty("spec")
    private Object spec;

    @JsonProperty("tags")
    private List<String> tags;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    @JsonProperty("version")
    private String version;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AppTemplateResponse() {}

    private AppTemplateResponse(Builder builder) {
        this.createdAt = builder.createdAt;
        this.deprecated = builder.deprecated;
        this.description = builder.description;
        this.displayName = builder.displayName;
        this.icon = builder.icon;
        this.id = builder.id;
        this.license = builder.license;
        this.maintainer = builder.maintainer;
        this.name = builder.name;
        this.singleton = builder.singleton;
        this.sourceUrl = builder.sourceUrl;
        this.spec = builder.spec;
        this.tags = Utils.copyList(builder.tags);
        this.updatedAt = builder.updatedAt;
        this.version = builder.version;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AppTemplateResponse}.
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
        builder.deprecated = deprecated;
        builder.description = description;
        builder.displayName = displayName;
        builder.icon = icon;
        builder.id = id;
        builder.license = license;
        builder.maintainer = maintainer;
        builder.name = name;
        builder.singleton = singleton;
        builder.sourceUrl = sourceUrl;
        builder.spec = spec;
        builder.tags = Utils.mutableList(tags);
        builder.updatedAt = updatedAt;
        builder.version = version;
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
     * Retired version: existing instances keep it, new ones are refused.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> deprecated() {
        return Optional.ofNullable(deprecated);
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
     * The {@code icon} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> icon() {
        return icon.asOptional();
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
     * The {@code license} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> license() {
        return license.asOptional();
    }

    /**
     * The {@code maintainer} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> maintainer() {
        return maintainer.asOptional();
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
     * Run-once: at most one instance of this template may exist per environment.
     *
     * @return the value, never null
     */
    public Boolean singleton() {
        return Utils.required(singleton, "singleton");
    }

    /**
     * The {@code source_url} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> sourceUrl() {
        return sourceUrl.asOptional();
    }

    /**
     * The {@code spec} property.
     *
     * @return the value, never null
     */
    public Object spec() {
        return Utils.required(spec, "spec");
    }

    /**
     * The {@code tags} property.
     *
     * @return the value, never null
     */
    public List<String> tags() {
        return Utils.required(tags, "tags");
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
     * The {@code version} property.
     *
     * @return the value, never null
     */
    public String version() {
        return Utils.required(version, "version");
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
        AppTemplateResponse that = (AppTemplateResponse) o;
        return Objects.equals(createdAt, that.createdAt)
                && Objects.equals(deprecated, that.deprecated)
                && Objects.equals(description, that.description)
                && Objects.equals(displayName, that.displayName)
                && Objects.equals(icon, that.icon)
                && Objects.equals(id, that.id)
                && Objects.equals(license, that.license)
                && Objects.equals(maintainer, that.maintainer)
                && Objects.equals(name, that.name)
                && Objects.equals(singleton, that.singleton)
                && Objects.equals(sourceUrl, that.sourceUrl)
                && Objects.equals(spec, that.spec)
                && Objects.equals(tags, that.tags)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(version, that.version)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                createdAt,
                deprecated,
                description,
                displayName,
                icon,
                id,
                license,
                maintainer,
                name,
                singleton,
                sourceUrl,
                spec,
                tags,
                updatedAt,
                version,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AppTemplateResponse{"
                + "createdAt="
                + createdAt
                + ", deprecated="
                + deprecated
                + ", description="
                + description
                + ", displayName="
                + displayName
                + ", icon="
                + icon
                + ", id="
                + id
                + ", license="
                + license
                + ", maintainer="
                + maintainer
                + ", name="
                + name
                + ", singleton="
                + singleton
                + ", sourceUrl="
                + sourceUrl
                + ", spec="
                + spec
                + ", tags="
                + tags
                + ", updatedAt="
                + updatedAt
                + ", version="
                + version
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AppTemplateResponse}. */
    public static final class Builder {
        private OffsetDateTime createdAt;
        private Boolean deprecated;
        private JsonField<String> description = JsonField.missing();
        private JsonField<String> displayName = JsonField.missing();
        private JsonField<String> icon = JsonField.missing();
        private UUID id;
        private JsonField<String> license = JsonField.missing();
        private JsonField<String> maintainer = JsonField.missing();
        private String name;
        private Boolean singleton;
        private JsonField<String> sourceUrl = JsonField.missing();
        private Object spec;
        private List<String> tags;
        private OffsetDateTime updatedAt;
        private String version;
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
         * Retired version: existing instances keep it, new ones are refused.
         *
         * @param deprecated the value
         * @return this builder
         */
        public Builder deprecated(Boolean deprecated) {
            this.deprecated = deprecated;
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
         * The {@code icon} property.
         *
         * @param icon the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder icon(String icon) {
            this.icon = JsonField.ofNullable(icon);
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
         * The {@code license} property.
         *
         * @param license the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder license(String license) {
            this.license = JsonField.ofNullable(license);
            return this;
        }

        /**
         * The {@code maintainer} property.
         *
         * @param maintainer the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder maintainer(String maintainer) {
            this.maintainer = JsonField.ofNullable(maintainer);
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
         * Run-once: at most one instance of this template may exist per environment.
         *
         * @param singleton the value
         * @return this builder
         */
        public Builder singleton(Boolean singleton) {
            this.singleton = singleton;
            return this;
        }

        /**
         * The {@code source_url} property.
         *
         * @param sourceUrl the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sourceUrl(String sourceUrl) {
            this.sourceUrl = JsonField.ofNullable(sourceUrl);
            return this;
        }

        /**
         * The {@code spec} property.
         *
         * @param spec the value
         * @return this builder
         */
        public Builder spec(Object spec) {
            this.spec = spec;
            return this;
        }

        /**
         * The {@code tags} property.
         *
         * @param tags the value
         * @return this builder
         */
        public Builder tags(List<String> tags) {
            this.tags = Utils.mutableList(tags);
            return this;
        }

        /**
         * Adds an item to {@code tags}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTagsItem(String item) {
            if (this.tags == null) {
                this.tags = new ArrayList<>();
            }
            this.tags.add(item);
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
         * The {@code version} property.
         *
         * @param version the value
         * @return this builder
         */
        public Builder version(String version) {
            this.version = version;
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
         * The {@code AppTemplateResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AppTemplateResponse build() {
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(singleton, "singleton");
            Utils.checkRequired(spec, "spec");
            Utils.checkRequired(tags, "tags");
            Utils.checkRequired(updatedAt, "updated_at");
            Utils.checkRequired(version, "version");
            return new AppTemplateResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code AppTemplateResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AppTemplateResponse fromJson(String json) {
        return Utils.parse(json, AppTemplateResponse.class);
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
