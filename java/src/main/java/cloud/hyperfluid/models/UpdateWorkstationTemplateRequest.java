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
 * Request body for updating an existing workstation template. All fields are optional: absent
 * fields leave the existing value unchanged.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpdateWorkstationTemplateRequest {
    @JsonProperty("baseImage")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> baseImage = JsonField.missing();

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("displayName")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> displayName = JsonField.missing();

    @JsonProperty("icon")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> icon = JsonField.missing();

    @JsonProperty("language")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> language = JsonField.missing();

    @JsonProperty("script")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> script = JsonField.missing();

    @JsonProperty("tooling")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<WorkstationToolDto>> tooling = JsonField.missing();

    @JsonProperty("version")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> version = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateWorkstationTemplateRequest() {}

    private UpdateWorkstationTemplateRequest(Builder builder) {
        this.baseImage = builder.baseImage;
        this.description = builder.description;
        this.displayName = builder.displayName;
        this.icon = builder.icon;
        this.language = builder.language;
        this.script = builder.script;
        this.tooling = builder.tooling.map(Utils::copyList);
        this.version = builder.version;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateWorkstationTemplateRequest}.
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
        builder.script = script;
        builder.tooling = tooling.map(Utils::mutableList);
        builder.version = version;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code baseImage} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> baseImage() {
        return baseImage.asOptional();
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
     * The {@code language} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> language() {
        return language.asOptional();
    }

    /**
     * Send an empty string <code>""</code> to clear the explicit script and fall back to the
     * tooling-generated one. Absent = do not change the script.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> script() {
        return script.asOptional();
    }

    /**
     * Replaces the tooling list. When provided (with no <code>script</code>), triggers script
     * regeneration from the new tooling.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<WorkstationToolDto>> tooling() {
        return tooling.asOptional();
    }

    /**
     * The {@code version} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> version() {
        return version.asOptional();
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
        UpdateWorkstationTemplateRequest that = (UpdateWorkstationTemplateRequest) o;
        return Objects.equals(baseImage, that.baseImage)
                && Objects.equals(description, that.description)
                && Objects.equals(displayName, that.displayName)
                && Objects.equals(icon, that.icon)
                && Objects.equals(language, that.language)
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
                script,
                tooling,
                version,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateWorkstationTemplateRequest{"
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

    /** Builds {@link UpdateWorkstationTemplateRequest}. */
    public static final class Builder {
        private JsonField<String> baseImage = JsonField.missing();
        private JsonField<String> description = JsonField.missing();
        private JsonField<String> displayName = JsonField.missing();
        private JsonField<String> icon = JsonField.missing();
        private JsonField<String> language = JsonField.missing();
        private JsonField<String> script = JsonField.missing();
        private JsonField<List<WorkstationToolDto>> tooling = JsonField.missing();
        private JsonField<String> version = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code baseImage} property.
         *
         * @param baseImage the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder baseImage(String baseImage) {
            this.baseImage = JsonField.ofNullable(baseImage);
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
         * The {@code language} property.
         *
         * @param language the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder language(String language) {
            this.language = JsonField.ofNullable(language);
            return this;
        }

        /**
         * Send an empty string <code>""</code> to clear the explicit script and fall back to the
         * tooling-generated one. Absent = do not change the script.
         *
         * @param script the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder script(String script) {
            this.script = JsonField.ofNullable(script);
            return this;
        }

        /**
         * Replaces the tooling list. When provided (with no <code>script</code>), triggers script
         * regeneration from the new tooling.
         *
         * @param tooling the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder tooling(List<WorkstationToolDto> tooling) {
            this.tooling = JsonField.ofNullable(Utils.mutableList(tooling));
            return this;
        }

        /**
         * Adds an item to {@code tooling}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addToolingItem(WorkstationToolDto item) {
            List<WorkstationToolDto> items = this.tooling.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.tooling = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The {@code version} property.
         *
         * @param version the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder version(String version) {
            this.version = JsonField.ofNullable(version);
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
         * The {@code UpdateWorkstationTemplateRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateWorkstationTemplateRequest build() {
            return new UpdateWorkstationTemplateRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateWorkstationTemplateRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UpdateWorkstationTemplateRequest fromJson(String json) {
        return Utils.parse(json, UpdateWorkstationTemplateRequest.class);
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
