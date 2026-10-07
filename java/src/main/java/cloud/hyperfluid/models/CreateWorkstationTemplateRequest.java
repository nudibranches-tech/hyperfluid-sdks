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
import java.util.UUID;

/**
 * Request body for creating a workstation template.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateWorkstationTemplateRequest {
    @JsonProperty("baseImage")
    private String baseImage;

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("displayName")
    private String displayName;

    @JsonProperty("icon")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> icon = JsonField.missing();

    @JsonProperty("language")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> language = JsonField.missing();

    @JsonProperty("name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> name = JsonField.missing();

    @JsonProperty("organizationId")
    private UUID organizationId;

    @JsonProperty("scope")
    private WorkstationTemplateScopeDto scope;

    @JsonProperty("script")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> script = JsonField.missing();

    @JsonProperty("tooling")
    private List<WorkstationToolDto> tooling;

    @JsonProperty("version")
    private String version;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateWorkstationTemplateRequest() {}

    private CreateWorkstationTemplateRequest(Builder builder) {
        this.baseImage = builder.baseImage;
        this.description = builder.description;
        this.displayName = builder.displayName;
        this.icon = builder.icon;
        this.language = builder.language;
        this.name = builder.name;
        this.organizationId = builder.organizationId;
        this.scope = builder.scope;
        this.script = builder.script;
        this.tooling = Utils.copyList(builder.tooling);
        this.version = builder.version;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateWorkstationTemplateRequest}.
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
        builder.baseImage = baseImage;
        builder.description = description;
        builder.displayName = displayName;
        builder.icon = icon;
        builder.language = language;
        builder.name = name;
        builder.organizationId = organizationId;
        builder.scope = scope;
        builder.script = script;
        builder.tooling = Utils.mutableList(tooling);
        builder.version = version;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Fully-qualified base image reference. Must be on the vetted-base allow-list (<code>
     * DEV_WORKSTATION_VETTED_BASE_IMAGES</code> env, plus the platform default the Helm chart
     * derives from <code>global.registry</code>).
     *
     * @return the value, never null
     */
    public String baseImage() {
        return Utils.required(baseImage, "baseImage");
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
     * Human-facing catalog name.
     *
     * @return the value, never null
     */
    public String displayName() {
        return Utils.required(displayName, "displayName");
    }

    /**
     * URL of the icon shown on the catalog card.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> icon() {
        return icon.asOptional();
    }

    /**
     * Facet badge for catalog filtering (e.g. <code>"python"</code>, <code>"rust"</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> language() {
        return language.asOptional();
    }

    /**
     * Desired CRD name (ASCII, slugified by the server). When absent, the server generates a name
     * from <code>displayName</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> name() {
        return name.asOptional();
    }

    /**
     * Organization the template is created in. Required for <code>org</code> and <code>user</code>
     * scopes.
     *
     * @return the value, never null
     */
    public UUID organizationId() {
        return Utils.required(organizationId, "organizationId");
    }

    /**
     * The {@code scope} property.
     *
     * @return the value, never null
     */
    public WorkstationTemplateScopeDto scope() {
        return Utils.required(scope, "scope");
    }

    /**
     * Raw, idempotent bash setup script. When non-empty, takes precedence over the <code>tooling
     * </code>-generated script.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> script() {
        return script.asOptional();
    }

    /**
     * High-level tool declarations. Resolved into a setup script by the server when <code>script
     * </code> is absent or empty.
     *
     * @return the value, empty when unset
     */
    public Optional<List<WorkstationToolDto>> tooling() {
        return Optional.ofNullable(tooling);
    }

    /**
     * Semver string (e.g. <code>"1.0.0"</code>).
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
        CreateWorkstationTemplateRequest that = (CreateWorkstationTemplateRequest) o;
        return Objects.equals(baseImage, that.baseImage)
                && Objects.equals(description, that.description)
                && Objects.equals(displayName, that.displayName)
                && Objects.equals(icon, that.icon)
                && Objects.equals(language, that.language)
                && Objects.equals(name, that.name)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(scope, that.scope)
                && Objects.equals(script, that.script)
                && Objects.equals(tooling, that.tooling)
                && Objects.equals(version, that.version)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                baseImage,
                description,
                displayName,
                icon,
                language,
                name,
                organizationId,
                scope,
                script,
                tooling,
                version,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateWorkstationTemplateRequest{"
                + "baseImage="
                + baseImage
                + ", description="
                + description
                + ", displayName="
                + displayName
                + ", icon="
                + icon
                + ", language="
                + language
                + ", name="
                + name
                + ", organizationId="
                + organizationId
                + ", scope="
                + scope
                + ", script="
                + script
                + ", tooling="
                + tooling
                + ", version="
                + version
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateWorkstationTemplateRequest}. */
    public static final class Builder {
        private String baseImage;
        private JsonField<String> description = JsonField.missing();
        private String displayName;
        private JsonField<String> icon = JsonField.missing();
        private JsonField<String> language = JsonField.missing();
        private JsonField<String> name = JsonField.missing();
        private UUID organizationId;
        private WorkstationTemplateScopeDto scope;
        private JsonField<String> script = JsonField.missing();
        private List<WorkstationToolDto> tooling;
        private String version;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Fully-qualified base image reference. Must be on the vetted-base allow-list (<code>
         * DEV_WORKSTATION_VETTED_BASE_IMAGES</code> env, plus the platform default the Helm chart
         * derives from <code>global.registry</code>).
         *
         * @param baseImage the value
         * @return this builder
         */
        public Builder baseImage(String baseImage) {
            this.baseImage = baseImage;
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
         * Human-facing catalog name.
         *
         * @param displayName the value
         * @return this builder
         */
        public Builder displayName(String displayName) {
            this.displayName = displayName;
            return this;
        }

        /**
         * URL of the icon shown on the catalog card.
         *
         * @param icon the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder icon(String icon) {
            this.icon = JsonField.ofNullable(icon);
            return this;
        }

        /**
         * Facet badge for catalog filtering (e.g. <code>"python"</code>, <code>"rust"</code>).
         *
         * @param language the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder language(String language) {
            this.language = JsonField.ofNullable(language);
            return this;
        }

        /**
         * Desired CRD name (ASCII, slugified by the server). When absent, the server generates a
         * name from <code>displayName</code>.
         *
         * @param name the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder name(String name) {
            this.name = JsonField.ofNullable(name);
            return this;
        }

        /**
         * Organization the template is created in. Required for <code>org</code> and <code>user
         * </code> scopes.
         *
         * @param organizationId the value
         * @return this builder
         */
        public Builder organizationId(UUID organizationId) {
            this.organizationId = organizationId;
            return this;
        }

        /**
         * The {@code scope} property.
         *
         * @param scope the value
         * @return this builder
         */
        public Builder scope(WorkstationTemplateScopeDto scope) {
            this.scope = scope;
            return this;
        }

        /**
         * Raw, idempotent bash setup script. When non-empty, takes precedence over the <code>
         * tooling</code>-generated script.
         *
         * @param script the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder script(String script) {
            this.script = JsonField.ofNullable(script);
            return this;
        }

        /**
         * High-level tool declarations. Resolved into a setup script by the server when <code>
         * script</code> is absent or empty.
         *
         * @param tooling the value
         * @return this builder
         */
        public Builder tooling(List<WorkstationToolDto> tooling) {
            this.tooling = Utils.mutableList(tooling);
            return this;
        }

        /**
         * Adds an item to {@code tooling}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addToolingItem(WorkstationToolDto item) {
            if (this.tooling == null) {
                this.tooling = new ArrayList<>();
            }
            this.tooling.add(item);
            return this;
        }

        /**
         * Semver string (e.g. <code>"1.0.0"</code>).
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
         * The {@code CreateWorkstationTemplateRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateWorkstationTemplateRequest build() {
            Utils.checkRequired(baseImage, "baseImage");
            Utils.checkRequired(displayName, "displayName");
            Utils.checkRequired(organizationId, "organizationId");
            Utils.checkRequired(scope, "scope");
            Utils.checkRequired(version, "version");
            return new CreateWorkstationTemplateRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateWorkstationTemplateRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateWorkstationTemplateRequest fromJson(String json) {
        return Utils.parse(json, CreateWorkstationTemplateRequest.class);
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
