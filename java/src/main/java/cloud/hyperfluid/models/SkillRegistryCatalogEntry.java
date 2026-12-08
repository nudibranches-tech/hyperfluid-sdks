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
 * One catalog row: everything the picker needs, no skill bodies.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SkillRegistryCatalogEntry {
    @JsonProperty("auto_attach")
    private Boolean autoAttach;

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("display_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> displayName = JsonField.missing();

    @JsonProperty("file_count")
    private Long fileCount;

    @JsonProperty("has_root_doc")
    private Boolean hasRootDoc;

    @JsonProperty("id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> id = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("read_only")
    private Boolean readOnly;

    @JsonProperty("revision")
    private Long revision;

    @JsonProperty("scope")
    private SkillRegistryScopeDto scope;

    @JsonProperty("skill_count")
    private Long skillCount;

    @JsonProperty("updated_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> updatedAt = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SkillRegistryCatalogEntry() {}

    private SkillRegistryCatalogEntry(Builder builder) {
        this.autoAttach = builder.autoAttach;
        this.description = builder.description;
        this.displayName = builder.displayName;
        this.fileCount = builder.fileCount;
        this.hasRootDoc = builder.hasRootDoc;
        this.id = builder.id;
        this.name = builder.name;
        this.readOnly = builder.readOnly;
        this.revision = builder.revision;
        this.scope = builder.scope;
        this.skillCount = builder.skillCount;
        this.updatedAt = builder.updatedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SkillRegistryCatalogEntry}.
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
        builder.autoAttach = autoAttach;
        builder.description = description;
        builder.displayName = displayName;
        builder.fileCount = fileCount;
        builder.hasRootDoc = hasRootDoc;
        builder.id = id;
        builder.name = name;
        builder.readOnly = readOnly;
        builder.revision = revision;
        builder.scope = scope;
        builder.skillCount = skillCount;
        builder.updatedAt = updatedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code auto_attach} property.
     *
     * @return the value, never null
     */
    public Boolean autoAttach() {
        return Utils.required(autoAttach, "auto_attach");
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
     * Total number of supporting files across the registry's skills (a count, never content).
     *
     * @return the value, never null
     */
    public Long fileCount() {
        return Utils.required(fileCount, "file_count");
    }

    /**
     * Whether the registry ships a <code>REGISTRY.md</code>.
     *
     * @return the value, never null
     */
    public Boolean hasRootDoc() {
        return Utils.required(hasRootDoc, "has_root_doc");
    }

    /**
     * <code>null</code> for a platform registry.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> id() {
        return id.asOptional();
    }

    /**
     * The value to put in a workstation's <code>skill_registries[].name</code>.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code read_only} property.
     *
     * @return the value, never null
     */
    public Boolean readOnly() {
        return Utils.required(readOnly, "read_only");
    }

    /**
     * The {@code revision} property.
     *
     * @return the value, never null
     */
    public Long revision() {
        return Utils.required(revision, "revision");
    }

    /**
     * The {@code scope} property.
     *
     * @return the value, never null
     */
    public SkillRegistryScopeDto scope() {
        return Utils.required(scope, "scope");
    }

    /**
     * The {@code skill_count} property.
     *
     * @return the value, never null
     */
    public Long skillCount() {
        return Utils.required(skillCount, "skill_count");
    }

    /**
     * The {@code updated_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> updatedAt() {
        return updatedAt.asOptional();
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
        SkillRegistryCatalogEntry that = (SkillRegistryCatalogEntry) o;
        return Objects.equals(autoAttach, that.autoAttach)
                && Objects.equals(description, that.description)
                && Objects.equals(displayName, that.displayName)
                && Objects.equals(fileCount, that.fileCount)
                && Objects.equals(hasRootDoc, that.hasRootDoc)
                && Objects.equals(id, that.id)
                && Objects.equals(name, that.name)
                && Objects.equals(readOnly, that.readOnly)
                && Objects.equals(revision, that.revision)
                && Objects.equals(scope, that.scope)
                && Objects.equals(skillCount, that.skillCount)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                autoAttach,
                description,
                displayName,
                fileCount,
                hasRootDoc,
                id,
                name,
                readOnly,
                revision,
                scope,
                skillCount,
                updatedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "SkillRegistryCatalogEntry{"
                + "autoAttach="
                + autoAttach
                + ", description="
                + description
                + ", displayName="
                + displayName
                + ", fileCount="
                + fileCount
                + ", hasRootDoc="
                + hasRootDoc
                + ", id="
                + id
                + ", name="
                + name
                + ", readOnly="
                + readOnly
                + ", revision="
                + revision
                + ", scope="
                + scope
                + ", skillCount="
                + skillCount
                + ", updatedAt="
                + updatedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SkillRegistryCatalogEntry}. */
    public static final class Builder {
        private Boolean autoAttach;
        private JsonField<String> description = JsonField.missing();
        private JsonField<String> displayName = JsonField.missing();
        private Long fileCount;
        private Boolean hasRootDoc;
        private JsonField<UUID> id = JsonField.missing();
        private String name;
        private Boolean readOnly;
        private Long revision;
        private SkillRegistryScopeDto scope;
        private Long skillCount;
        private JsonField<OffsetDateTime> updatedAt = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code auto_attach} property.
         *
         * @param autoAttach the value
         * @return this builder
         */
        public Builder autoAttach(Boolean autoAttach) {
            this.autoAttach = autoAttach;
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
         * Total number of supporting files across the registry's skills (a count, never content).
         *
         * @param fileCount the value
         * @return this builder
         */
        public Builder fileCount(Long fileCount) {
            this.fileCount = fileCount;
            return this;
        }

        /**
         * Whether the registry ships a <code>REGISTRY.md</code>.
         *
         * @param hasRootDoc the value
         * @return this builder
         */
        public Builder hasRootDoc(Boolean hasRootDoc) {
            this.hasRootDoc = hasRootDoc;
            return this;
        }

        /**
         * <code>null</code> for a platform registry.
         *
         * @param id the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder id(UUID id) {
            this.id = JsonField.ofNullable(id);
            return this;
        }

        /**
         * The value to put in a workstation's <code>skill_registries[].name</code>.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code read_only} property.
         *
         * @param readOnly the value
         * @return this builder
         */
        public Builder readOnly(Boolean readOnly) {
            this.readOnly = readOnly;
            return this;
        }

        /**
         * The {@code revision} property.
         *
         * @param revision the value
         * @return this builder
         */
        public Builder revision(Long revision) {
            this.revision = revision;
            return this;
        }

        /**
         * The {@code scope} property.
         *
         * @param scope the value
         * @return this builder
         */
        public Builder scope(SkillRegistryScopeDto scope) {
            this.scope = scope;
            return this;
        }

        /**
         * The {@code skill_count} property.
         *
         * @param skillCount the value
         * @return this builder
         */
        public Builder skillCount(Long skillCount) {
            this.skillCount = skillCount;
            return this;
        }

        /**
         * The {@code updated_at} property.
         *
         * @param updatedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = JsonField.ofNullable(updatedAt);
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
         * The {@code SkillRegistryCatalogEntry}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SkillRegistryCatalogEntry build() {
            Utils.checkRequired(autoAttach, "auto_attach");
            Utils.checkRequired(fileCount, "file_count");
            Utils.checkRequired(hasRootDoc, "has_root_doc");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(readOnly, "read_only");
            Utils.checkRequired(revision, "revision");
            Utils.checkRequired(scope, "scope");
            Utils.checkRequired(skillCount, "skill_count");
            return new SkillRegistryCatalogEntry(this);
        }
    }

    /**
     * Parse {@code json} as {@code SkillRegistryCatalogEntry}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SkillRegistryCatalogEntry fromJson(String json) {
        return Utils.parse(json, SkillRegistryCatalogEntry.class);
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
