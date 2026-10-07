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

/**
 * Create a harbor registry, optionally with its first skills in the same call.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateSkillRegistryRequest {
    @JsonProperty("auto_attach")
    private Boolean autoAttach;

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("display_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> displayName = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("root_doc")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> rootDoc = JsonField.missing();

    @JsonProperty("skills")
    private List<CreateSkillRequest> skills;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateSkillRegistryRequest() {}

    private CreateSkillRegistryRequest(Builder builder) {
        this.autoAttach = builder.autoAttach;
        this.description = builder.description;
        this.displayName = builder.displayName;
        this.name = builder.name;
        this.rootDoc = builder.rootDoc;
        this.skills = Utils.copyList(builder.skills);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateSkillRegistryRequest}.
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
        builder.name = name;
        builder.rootDoc = rootDoc;
        builder.skills = Utils.mutableList(skills);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Pre-check this registry in the workstation create wizard.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> autoAttach() {
        return Optional.ofNullable(autoAttach);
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
     * Slug: <code>[a-z0-9][a-z0-9-]*</code>, at most 63 characters, and never containing <code>--
     * </code> (that pair separates registry from skill in the in-pod directory name, so it must not
     * appear inside either half).
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * <code>REGISTRY.md</code> content.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> rootDoc() {
        return rootDoc.asOptional();
    }

    /**
     * Skills created together with the registry. A registry with only a root doc is valid, so this
     * may be empty.
     *
     * @return the value, empty when unset
     */
    public Optional<List<CreateSkillRequest>> skills() {
        return Optional.ofNullable(skills);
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
        CreateSkillRegistryRequest that = (CreateSkillRegistryRequest) o;
        return Objects.equals(autoAttach, that.autoAttach)
                && Objects.equals(description, that.description)
                && Objects.equals(displayName, that.displayName)
                && Objects.equals(name, that.name)
                && Objects.equals(rootDoc, that.rootDoc)
                && Objects.equals(skills, that.skills)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                autoAttach, description, displayName, name, rootDoc, skills, additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateSkillRegistryRequest{"
                + "autoAttach="
                + autoAttach
                + ", description="
                + description
                + ", displayName="
                + displayName
                + ", name="
                + name
                + ", rootDoc="
                + rootDoc
                + ", skills="
                + skills
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateSkillRegistryRequest}. */
    public static final class Builder {
        private Boolean autoAttach;
        private JsonField<String> description = JsonField.missing();
        private JsonField<String> displayName = JsonField.missing();
        private String name;
        private JsonField<String> rootDoc = JsonField.missing();
        private List<CreateSkillRequest> skills;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Pre-check this registry in the workstation create wizard.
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
         * Slug: <code>[a-z0-9][a-z0-9-]*</code>, at most 63 characters, and never containing <code>
         * --</code> (that pair separates registry from skill in the in-pod directory name, so it
         * must not appear inside either half).
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <code>REGISTRY.md</code> content.
         *
         * @param rootDoc the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder rootDoc(String rootDoc) {
            this.rootDoc = JsonField.ofNullable(rootDoc);
            return this;
        }

        /**
         * Skills created together with the registry. A registry with only a root doc is valid, so
         * this may be empty.
         *
         * @param skills the value
         * @return this builder
         */
        public Builder skills(List<CreateSkillRequest> skills) {
            this.skills = Utils.mutableList(skills);
            return this;
        }

        /**
         * Adds an item to {@code skills}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addSkillsItem(CreateSkillRequest item) {
            if (this.skills == null) {
                this.skills = new ArrayList<>();
            }
            this.skills.add(item);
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
         * The {@code CreateSkillRegistryRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateSkillRegistryRequest build() {
            Utils.checkRequired(name, "name");
            return new CreateSkillRegistryRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateSkillRegistryRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateSkillRegistryRequest fromJson(String json) {
        return Utils.parse(json, CreateSkillRegistryRequest.class);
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
