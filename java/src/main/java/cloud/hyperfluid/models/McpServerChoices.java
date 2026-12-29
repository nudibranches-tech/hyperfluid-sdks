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
 * What a server offers to the organization's agents. Neither field set means no tool.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class McpServerChoices {
    @JsonProperty("all_approved_tools")
    private Boolean allApprovedTools;

    @JsonProperty("limits")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<McpLimits> limits = JsonField.missing();

    @JsonProperty("tools")
    private List<String> tools;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private McpServerChoices() {}

    private McpServerChoices(Builder builder) {
        this.allApprovedTools = builder.allApprovedTools;
        this.limits = builder.limits;
        this.tools = Utils.copyList(builder.tools);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code McpServerChoices}.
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
        builder.allApprovedTools = allApprovedTools;
        builder.limits = limits;
        builder.tools = Utils.mutableList(tools);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Every approved tool, those approved later too. Not together with <code>tools</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> allApprovedTools() {
        return Optional.ofNullable(allApprovedTools);
    }

    /**
     * The {@code limits} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<McpLimits> limits() {
        return limits.asOptional();
    }

    /**
     * Names of approved tools.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> tools() {
        return Optional.ofNullable(tools);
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
        McpServerChoices that = (McpServerChoices) o;
        return Objects.equals(allApprovedTools, that.allApprovedTools)
                && Objects.equals(limits, that.limits)
                && Objects.equals(tools, that.tools)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(allApprovedTools, limits, tools, additionalProperties);
    }

    @Override
    public String toString() {
        return "McpServerChoices{"
                + "allApprovedTools="
                + allApprovedTools
                + ", limits="
                + limits
                + ", tools="
                + tools
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link McpServerChoices}. */
    public static final class Builder {
        private Boolean allApprovedTools;
        private JsonField<McpLimits> limits = JsonField.missing();
        private List<String> tools;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Every approved tool, those approved later too. Not together with <code>tools</code>.
         *
         * @param allApprovedTools the value
         * @return this builder
         */
        public Builder allApprovedTools(Boolean allApprovedTools) {
            this.allApprovedTools = allApprovedTools;
            return this;
        }

        /**
         * The {@code limits} property.
         *
         * @param limits the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder limits(McpLimits limits) {
            this.limits = JsonField.ofNullable(limits);
            return this;
        }

        /**
         * Names of approved tools.
         *
         * @param tools the value
         * @return this builder
         */
        public Builder tools(List<String> tools) {
            this.tools = Utils.mutableList(tools);
            return this;
        }

        /**
         * Adds an item to {@code tools}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addToolsItem(String item) {
            if (this.tools == null) {
                this.tools = new ArrayList<>();
            }
            this.tools.add(item);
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
         * The {@code McpServerChoices}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public McpServerChoices build() {
            return new McpServerChoices(this);
        }
    }

    /**
     * Parse {@code json} as {@code McpServerChoices}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static McpServerChoices fromJson(String json) {
        return Utils.parse(json, McpServerChoices.class);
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
