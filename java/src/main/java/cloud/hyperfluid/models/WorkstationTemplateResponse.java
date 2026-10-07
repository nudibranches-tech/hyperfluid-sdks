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
 * A workstation template as returned by the API.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class WorkstationTemplateResponse {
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
    private String name;

    @JsonProperty("organizationId")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> organizationId = JsonField.missing();

    @JsonProperty("ownerUserId")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> ownerUserId = JsonField.missing();

    @JsonProperty("scope")
    private WorkstationTemplateScopeDto scope;

    @JsonProperty("setupScript")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> setupScript = JsonField.missing();

    @JsonProperty("tooling")
    private List<WorkstationToolDto> tooling;

    @JsonProperty("version")
    private String version;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private WorkstationTemplateResponse() {}

    private WorkstationTemplateResponse(Builder builder) {
        this.baseImage = builder.baseImage;
        this.description = builder.description;
        this.displayName = builder.displayName;
        this.icon = builder.icon;
        this.language = builder.language;
        this.name = builder.name;
        this.organizationId = builder.organizationId;
        this.ownerUserId = builder.ownerUserId;
        this.scope = builder.scope;
        this.setupScript = builder.setupScript;
        this.tooling = Utils.copyList(builder.tooling);
        this.version = builder.version;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code WorkstationTemplateResponse}.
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
        builder.ownerUserId = ownerUserId;
        builder.scope = scope;
        builder.setupScript = setupScript;
        builder.tooling = Utils.mutableList(tooling);
        builder.version = version;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Base image the workstation pod will run on.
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
     * The {@code displayName} property.
     *
     * @return the value, never null
     */
    public String displayName() {
        return Utils.required(displayName, "displayName");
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
     * Language facet badge.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> language() {
        return language.asOptional();
    }

    /**
     * Kubernetes CRD name — the stable identifier for subsequent API calls.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code organizationId} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> organizationId() {
        return organizationId.asOptional();
    }

    /**
     * The {@code ownerUserId} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> ownerUserId() {
        return ownerUserId.asOptional();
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
     * The resolved setup script that the operator runs at provisioning. <code>null</code> when
     * neither tooling nor an explicit script is declared.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> setupScript() {
        return setupScript.asOptional();
    }

    /**
     * Declared tooling list.
     *
     * @return the value, never null
     */
    public List<WorkstationToolDto> tooling() {
        return Utils.required(tooling, "tooling");
    }

    /**
     * Semver string.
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
        WorkstationTemplateResponse that = (WorkstationTemplateResponse) o;
        return Objects.equals(baseImage, that.baseImage)
                && Objects.equals(description, that.description)
                && Objects.equals(displayName, that.displayName)
                && Objects.equals(icon, that.icon)
                && Objects.equals(language, that.language)
                && Objects.equals(name, that.name)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(ownerUserId, that.ownerUserId)
                && Objects.equals(scope, that.scope)
                && Objects.equals(setupScript, that.setupScript)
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
                ownerUserId,
                scope,
                setupScript,
                tooling,
                version,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "WorkstationTemplateResponse{"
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
                + ", ownerUserId="
                + ownerUserId
                + ", scope="
                + scope
                + ", setupScript="
                + setupScript
                + ", tooling="
                + tooling
                + ", version="
                + version
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link WorkstationTemplateResponse}. */
    public static final class Builder {
        private String baseImage;
        private JsonField<String> description = JsonField.missing();
        private String displayName;
        private JsonField<String> icon = JsonField.missing();
        private JsonField<String> language = JsonField.missing();
        private String name;
        private JsonField<UUID> organizationId = JsonField.missing();
        private JsonField<String> ownerUserId = JsonField.missing();
        private WorkstationTemplateScopeDto scope;
        private JsonField<String> setupScript = JsonField.missing();
        private List<WorkstationToolDto> tooling;
        private String version;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Base image the workstation pod will run on.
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
         * The {@code displayName} property.
         *
         * @param displayName the value
         * @return this builder
         */
        public Builder displayName(String displayName) {
            this.displayName = displayName;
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
         * Language facet badge.
         *
         * @param language the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder language(String language) {
            this.language = JsonField.ofNullable(language);
            return this;
        }

        /**
         * Kubernetes CRD name — the stable identifier for subsequent API calls.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code organizationId} property.
         *
         * @param organizationId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder organizationId(UUID organizationId) {
            this.organizationId = JsonField.ofNullable(organizationId);
            return this;
        }

        /**
         * The {@code ownerUserId} property.
         *
         * @param ownerUserId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder ownerUserId(String ownerUserId) {
            this.ownerUserId = JsonField.ofNullable(ownerUserId);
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
         * The resolved setup script that the operator runs at provisioning. <code>null</code> when
         * neither tooling nor an explicit script is declared.
         *
         * @param setupScript the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder setupScript(String setupScript) {
            this.setupScript = JsonField.ofNullable(setupScript);
            return this;
        }

        /**
         * Declared tooling list.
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
         * Semver string.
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
         * The {@code WorkstationTemplateResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public WorkstationTemplateResponse build() {
            Utils.checkRequired(baseImage, "baseImage");
            Utils.checkRequired(displayName, "displayName");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(scope, "scope");
            Utils.checkRequired(tooling, "tooling");
            Utils.checkRequired(version, "version");
            return new WorkstationTemplateResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code WorkstationTemplateResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static WorkstationTemplateResponse fromJson(String json) {
        return Utils.parse(json, WorkstationTemplateResponse.class);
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
