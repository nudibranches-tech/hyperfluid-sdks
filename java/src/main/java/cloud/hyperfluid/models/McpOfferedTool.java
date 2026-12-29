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
 * A tool as its approved definition describes it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class McpOfferedTool {
    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("effect")
    private McpToolEffect effect;

    @JsonProperty("name")
    private String name;

    @JsonProperty("title")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> title = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private McpOfferedTool() {}

    private McpOfferedTool(Builder builder) {
        this.description = builder.description;
        this.effect = builder.effect;
        this.name = builder.name;
        this.title = builder.title;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code McpOfferedTool}.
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
        builder.description = description;
        builder.effect = effect;
        builder.name = name;
        builder.title = title;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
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
     * The {@code effect} property.
     *
     * @return the value, never null
     */
    public McpToolEffect effect() {
        return Utils.required(effect, "effect");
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
     * The {@code title} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> title() {
        return title.asOptional();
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
        McpOfferedTool that = (McpOfferedTool) o;
        return Objects.equals(description, that.description)
                && Objects.equals(effect, that.effect)
                && Objects.equals(name, that.name)
                && Objects.equals(title, that.title)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(description, effect, name, title, additionalProperties);
    }

    @Override
    public String toString() {
        return "McpOfferedTool{"
                + "description="
                + description
                + ", effect="
                + effect
                + ", name="
                + name
                + ", title="
                + title
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link McpOfferedTool}. */
    public static final class Builder {
        private JsonField<String> description = JsonField.missing();
        private McpToolEffect effect;
        private String name;
        private JsonField<String> title = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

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
         * The {@code effect} property.
         *
         * @param effect the value
         * @return this builder
         */
        public Builder effect(McpToolEffect effect) {
            this.effect = effect;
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
         * The {@code title} property.
         *
         * @param title the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder title(String title) {
            this.title = JsonField.ofNullable(title);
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
         * The {@code McpOfferedTool}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public McpOfferedTool build() {
            Utils.checkRequired(effect, "effect");
            Utils.checkRequired(name, "name");
            return new McpOfferedTool(this);
        }
    }

    /**
     * Parse {@code json} as {@code McpOfferedTool}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static McpOfferedTool fromJson(String json) {
        return Utils.parse(json, McpOfferedTool.class);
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
