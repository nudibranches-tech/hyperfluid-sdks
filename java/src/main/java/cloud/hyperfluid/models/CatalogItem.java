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

/**
 * A pre-baked agent the user can pick from the dropdown. The catalog is the built-in defaults below
 * MERGED with any <code>Agent</code> custom resources an org has applied; the frontend renders one
 * option per entry and keys the workspace layout off <code>layout</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CatalogItem {
    @JsonProperty("default_system_prompt")
    private String defaultSystemPrompt;

    @JsonProperty("description")
    private String description;

    @JsonProperty("id")
    private String id;

    @JsonProperty("layout")
    private String layout;

    @JsonProperty("name")
    private String name;

    @JsonProperty("scan_prompt")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> scanPrompt = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CatalogItem() {}

    private CatalogItem(Builder builder) {
        this.defaultSystemPrompt = builder.defaultSystemPrompt;
        this.description = builder.description;
        this.id = builder.id;
        this.layout = builder.layout;
        this.name = builder.name;
        this.scanPrompt = builder.scanPrompt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CatalogItem}.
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
        builder.defaultSystemPrompt = defaultSystemPrompt;
        builder.description = description;
        builder.id = id;
        builder.layout = layout;
        builder.name = name;
        builder.scanPrompt = scanPrompt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code default_system_prompt} property.
     *
     * @return the value, never null
     */
    public String defaultSystemPrompt() {
        return Utils.required(defaultSystemPrompt, "default_system_prompt");
    }

    /**
     * The {@code description} property.
     *
     * @return the value, never null
     */
    public String description() {
        return Utils.required(description, "description");
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * Workspace layout the console renders for this agent's sessions: <code>code</code> | <code>cve
     * </code> | <code>redteam</code> | <code>review</code> | <code>test</code>. Unknown values fall
     * back to the conversational <code>code</code> layout on the frontend.
     *
     * @return the value, never null
     */
    public String layout() {
        return Utils.required(layout, "layout");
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
     * Optional one-click scan prompt the dashboard layouts send. <code>None</code> for the
     * built-ins (they use their own baked-in prompt).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> scanPrompt() {
        return scanPrompt.asOptional();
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
        CatalogItem that = (CatalogItem) o;
        return Objects.equals(defaultSystemPrompt, that.defaultSystemPrompt)
                && Objects.equals(description, that.description)
                && Objects.equals(id, that.id)
                && Objects.equals(layout, that.layout)
                && Objects.equals(name, that.name)
                && Objects.equals(scanPrompt, that.scanPrompt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                defaultSystemPrompt,
                description,
                id,
                layout,
                name,
                scanPrompt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CatalogItem{"
                + "defaultSystemPrompt="
                + defaultSystemPrompt
                + ", description="
                + description
                + ", id="
                + id
                + ", layout="
                + layout
                + ", name="
                + name
                + ", scanPrompt="
                + scanPrompt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CatalogItem}. */
    public static final class Builder {
        private String defaultSystemPrompt;
        private String description;
        private String id;
        private String layout;
        private String name;
        private JsonField<String> scanPrompt = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code default_system_prompt} property.
         *
         * @param defaultSystemPrompt the value
         * @return this builder
         */
        public Builder defaultSystemPrompt(String defaultSystemPrompt) {
            this.defaultSystemPrompt = defaultSystemPrompt;
            return this;
        }

        /**
         * The {@code description} property.
         *
         * @param description the value
         * @return this builder
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * Workspace layout the console renders for this agent's sessions: <code>code</code> |
         * <code>cve</code> | <code>redteam</code> | <code>review</code> | <code>test</code>.
         * Unknown values fall back to the conversational <code>code</code> layout on the frontend.
         *
         * @param layout the value
         * @return this builder
         */
        public Builder layout(String layout) {
            this.layout = layout;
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
         * Optional one-click scan prompt the dashboard layouts send. <code>None</code> for the
         * built-ins (they use their own baked-in prompt).
         *
         * @param scanPrompt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder scanPrompt(String scanPrompt) {
            this.scanPrompt = JsonField.ofNullable(scanPrompt);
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
         * The {@code CatalogItem}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CatalogItem build() {
            Utils.checkRequired(defaultSystemPrompt, "default_system_prompt");
            Utils.checkRequired(description, "description");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(layout, "layout");
            Utils.checkRequired(name, "name");
            return new CatalogItem(this);
        }
    }

    /**
     * Parse {@code json} as {@code CatalogItem}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CatalogItem fromJson(String json) {
        return Utils.parse(json, CatalogItem.class);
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
