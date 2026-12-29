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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class McpServerTool {
    @JsonProperty("approved")
    private Boolean approved;

    @JsonProperty("blocked_by_write_rule")
    private Boolean blockedByWriteRule;

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("effect")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<McpToolEffect> effect = JsonField.missing();

    @JsonProperty("enabled")
    private Boolean enabled;

    @JsonProperty("name")
    private String name;

    @JsonProperty("title")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> title = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private McpServerTool() {}

    private McpServerTool(Builder builder) {
        this.approved = builder.approved;
        this.blockedByWriteRule = builder.blockedByWriteRule;
        this.description = builder.description;
        this.effect = builder.effect;
        this.enabled = builder.enabled;
        this.name = builder.name;
        this.title = builder.title;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code McpServerTool}.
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
        builder.approved = approved;
        builder.blockedByWriteRule = blockedByWriteRule;
        builder.description = description;
        builder.effect = effect;
        builder.enabled = enabled;
        builder.name = name;
        builder.title = title;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code approved} property.
     *
     * @return the value, never null
     */
    public Boolean approved() {
        return Utils.required(approved, "approved");
    }

    /**
     * Enabled, and refused because the organization's <code>mcp_gateway_write_tools</code> rule is
     * off.
     *
     * @return the value, never null
     */
    public Boolean blockedByWriteRule() {
        return Utils.required(blockedByWriteRule, "blocked_by_write_rule");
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
     * @return the value, empty when unset or null
     */
    public Optional<McpToolEffect> effect() {
        return effect.asOptional();
    }

    /**
     * The {@code enabled} property.
     *
     * @return the value, never null
     */
    public Boolean enabled() {
        return Utils.required(enabled, "enabled");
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
        McpServerTool that = (McpServerTool) o;
        return Objects.equals(approved, that.approved)
                && Objects.equals(blockedByWriteRule, that.blockedByWriteRule)
                && Objects.equals(description, that.description)
                && Objects.equals(effect, that.effect)
                && Objects.equals(enabled, that.enabled)
                && Objects.equals(name, that.name)
                && Objects.equals(title, that.title)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                approved,
                blockedByWriteRule,
                description,
                effect,
                enabled,
                name,
                title,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "McpServerTool{"
                + "approved="
                + approved
                + ", blockedByWriteRule="
                + blockedByWriteRule
                + ", description="
                + description
                + ", effect="
                + effect
                + ", enabled="
                + enabled
                + ", name="
                + name
                + ", title="
                + title
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link McpServerTool}. */
    public static final class Builder {
        private Boolean approved;
        private Boolean blockedByWriteRule;
        private JsonField<String> description = JsonField.missing();
        private JsonField<McpToolEffect> effect = JsonField.missing();
        private Boolean enabled;
        private String name;
        private JsonField<String> title = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code approved} property.
         *
         * @param approved the value
         * @return this builder
         */
        public Builder approved(Boolean approved) {
            this.approved = approved;
            return this;
        }

        /**
         * Enabled, and refused because the organization's <code>mcp_gateway_write_tools</code> rule
         * is off.
         *
         * @param blockedByWriteRule the value
         * @return this builder
         */
        public Builder blockedByWriteRule(Boolean blockedByWriteRule) {
            this.blockedByWriteRule = blockedByWriteRule;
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
         * The {@code effect} property.
         *
         * @param effect the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder effect(McpToolEffect effect) {
            this.effect = JsonField.ofNullable(effect);
            return this;
        }

        /**
         * The {@code enabled} property.
         *
         * @param enabled the value
         * @return this builder
         */
        public Builder enabled(Boolean enabled) {
            this.enabled = enabled;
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
         * The {@code McpServerTool}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public McpServerTool build() {
            Utils.checkRequired(approved, "approved");
            Utils.checkRequired(blockedByWriteRule, "blocked_by_write_rule");
            Utils.checkRequired(enabled, "enabled");
            Utils.checkRequired(name, "name");
            return new McpServerTool(this);
        }
    }

    /**
     * Parse {@code json} as {@code McpServerTool}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static McpServerTool fromJson(String json) {
        return Utils.parse(json, McpServerTool.class);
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
