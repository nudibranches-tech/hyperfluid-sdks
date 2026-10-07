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

/**
 * A registry with all of its skills — the editor's payload.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SkillRegistryResponse {
    @JsonProperty("auto_attach")
    private Boolean autoAttach;

    @JsonProperty("created_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> createdAt = JsonField.missing();

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("display_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> displayName = JsonField.missing();

    @JsonProperty("id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> id = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("read_only")
    private Boolean readOnly;

    @JsonProperty("revision")
    private Long revision;

    @JsonProperty("root_doc")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> rootDoc = JsonField.missing();

    @JsonProperty("scope")
    private SkillRegistryScopeDto scope;

    @JsonProperty("skills")
    private List<SkillResponse> skills;

    @JsonProperty("updated_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> updatedAt = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SkillRegistryResponse() {}

    private SkillRegistryResponse(Builder builder) {
        this.autoAttach = builder.autoAttach;
        this.createdAt = builder.createdAt;
        this.description = builder.description;
        this.displayName = builder.displayName;
        this.id = builder.id;
        this.name = builder.name;
        this.readOnly = builder.readOnly;
        this.revision = builder.revision;
        this.rootDoc = builder.rootDoc;
        this.scope = builder.scope;
        this.skills = Utils.copyList(builder.skills);
        this.updatedAt = builder.updatedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SkillRegistryResponse}.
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
        builder.createdAt = createdAt;
        builder.description = description;
        builder.displayName = displayName;
        builder.id = id;
        builder.name = name;
        builder.readOnly = readOnly;
        builder.revision = revision;
        builder.rootDoc = rootDoc;
        builder.scope = scope;
        builder.skills = Utils.mutableList(skills);
        builder.updatedAt = updatedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Console policy: the create wizard pre-checks this registry. Always <code>false</code> for a
     * platform registry other than the stock essentials one, which the wizard pre-checks by name.
     *
     * @return the value, never null
     */
    public Boolean autoAttach() {
        return Utils.required(autoAttach, "auto_attach");
    }

    /**
     * The {@code created_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> createdAt() {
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
     * <code>null</code> for a platform registry (no DB row; address it by <code>name</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> id() {
        return id.asOptional();
    }

    /**
     * Slug. Immutable once created: it is the CR name and the in-pod mount directory, so renaming
     * would move every attached workstation's path.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * <code>true</code> for platform registries: they are installed by the chart and no console
     * call can change them.
     *
     * @return the value, never null
     */
    public Boolean readOnly() {
        return Utils.required(readOnly, "read_only");
    }

    /**
     * Bumped on every mutation; stamped onto the projected CR so the operator can tell a real
     * change from a re-apply.
     *
     * @return the value, never null
     */
    public Long revision() {
        return Utils.required(revision, "revision");
    }

    /**
     * <code>REGISTRY.md</code> — registry-level instructions merged into the agent's system
     * context.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> rootDoc() {
        return rootDoc.asOptional();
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
     * The {@code skills} property.
     *
     * @return the value, never null
     */
    public List<SkillResponse> skills() {
        return Utils.required(skills, "skills");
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
        SkillRegistryResponse that = (SkillRegistryResponse) o;
        return Objects.equals(autoAttach, that.autoAttach)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(description, that.description)
                && Objects.equals(displayName, that.displayName)
                && Objects.equals(id, that.id)
                && Objects.equals(name, that.name)
                && Objects.equals(readOnly, that.readOnly)
                && Objects.equals(revision, that.revision)
                && Objects.equals(rootDoc, that.rootDoc)
                && Objects.equals(scope, that.scope)
                && Objects.equals(skills, that.skills)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                autoAttach,
                createdAt,
                description,
                displayName,
                id,
                name,
                readOnly,
                revision,
                rootDoc,
                scope,
                skills,
                updatedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "SkillRegistryResponse{"
                + "autoAttach="
                + autoAttach
                + ", createdAt="
                + createdAt
                + ", description="
                + description
                + ", displayName="
                + displayName
                + ", id="
                + id
                + ", name="
                + name
                + ", readOnly="
                + readOnly
                + ", revision="
                + revision
                + ", rootDoc="
                + rootDoc
                + ", scope="
                + scope
                + ", skills="
                + skills
                + ", updatedAt="
                + updatedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SkillRegistryResponse}. */
    public static final class Builder {
        private Boolean autoAttach;
        private JsonField<OffsetDateTime> createdAt = JsonField.missing();
        private JsonField<String> description = JsonField.missing();
        private JsonField<String> displayName = JsonField.missing();
        private JsonField<UUID> id = JsonField.missing();
        private String name;
        private Boolean readOnly;
        private Long revision;
        private JsonField<String> rootDoc = JsonField.missing();
        private SkillRegistryScopeDto scope;
        private List<SkillResponse> skills;
        private JsonField<OffsetDateTime> updatedAt = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Console policy: the create wizard pre-checks this registry. Always <code>false</code> for
         * a platform registry other than the stock essentials one, which the wizard pre-checks by
         * name.
         *
         * @param autoAttach the value
         * @return this builder
         */
        public Builder autoAttach(Boolean autoAttach) {
            this.autoAttach = autoAttach;
            return this;
        }

        /**
         * The {@code created_at} property.
         *
         * @param createdAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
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
         * <code>null</code> for a platform registry (no DB row; address it by <code>name</code>).
         *
         * @param id the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder id(UUID id) {
            this.id = JsonField.ofNullable(id);
            return this;
        }

        /**
         * Slug. Immutable once created: it is the CR name and the in-pod mount directory, so
         * renaming would move every attached workstation's path.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <code>true</code> for platform registries: they are installed by the chart and no console
         * call can change them.
         *
         * @param readOnly the value
         * @return this builder
         */
        public Builder readOnly(Boolean readOnly) {
            this.readOnly = readOnly;
            return this;
        }

        /**
         * Bumped on every mutation; stamped onto the projected CR so the operator can tell a real
         * change from a re-apply.
         *
         * @param revision the value
         * @return this builder
         */
        public Builder revision(Long revision) {
            this.revision = revision;
            return this;
        }

        /**
         * <code>REGISTRY.md</code> — registry-level instructions merged into the agent's system
         * context.
         *
         * @param rootDoc the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder rootDoc(String rootDoc) {
            this.rootDoc = JsonField.ofNullable(rootDoc);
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
         * The {@code skills} property.
         *
         * @param skills the value
         * @return this builder
         */
        public Builder skills(List<SkillResponse> skills) {
            this.skills = Utils.mutableList(skills);
            return this;
        }

        /**
         * Adds an item to {@code skills}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addSkillsItem(SkillResponse item) {
            if (this.skills == null) {
                this.skills = new ArrayList<>();
            }
            this.skills.add(item);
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
         * The {@code SkillRegistryResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SkillRegistryResponse build() {
            Utils.checkRequired(autoAttach, "auto_attach");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(readOnly, "read_only");
            Utils.checkRequired(revision, "revision");
            Utils.checkRequired(scope, "scope");
            Utils.checkRequired(skills, "skills");
            return new SkillRegistryResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code SkillRegistryResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SkillRegistryResponse fromJson(String json) {
        return Utils.parse(json, SkillRegistryResponse.class);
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
