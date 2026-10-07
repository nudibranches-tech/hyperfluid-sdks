// This file is @generated
package cloud.hyperfluid.models;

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

/**
 * One tool's standing permission. <code>tool</code> is an opencode tool key (e.g. <code>bash</code>
 * , <code>edit</code>, <code>read</code>).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ToolPermission {
    @JsonProperty("action")
    private PermissionAction action;

    @JsonProperty("tool")
    private String tool;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ToolPermission() {}

    private ToolPermission(Builder builder) {
        this.action = builder.action;
        this.tool = builder.tool;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ToolPermission}.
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
        builder.action = action;
        builder.tool = tool;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code action} property.
     *
     * @return the value, never null
     */
    public PermissionAction action() {
        return Utils.required(action, "action");
    }

    /**
     * The {@code tool} property.
     *
     * @return the value, never null
     */
    public String tool() {
        return Utils.required(tool, "tool");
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
        ToolPermission that = (ToolPermission) o;
        return Objects.equals(action, that.action)
                && Objects.equals(tool, that.tool)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(action, tool, additionalProperties);
    }

    @Override
    public String toString() {
        return "ToolPermission{"
                + "action="
                + action
                + ", tool="
                + tool
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ToolPermission}. */
    public static final class Builder {
        private PermissionAction action;
        private String tool;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code action} property.
         *
         * @param action the value
         * @return this builder
         */
        public Builder action(PermissionAction action) {
            this.action = action;
            return this;
        }

        /**
         * The {@code tool} property.
         *
         * @param tool the value
         * @return this builder
         */
        public Builder tool(String tool) {
            this.tool = tool;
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
         * The {@code ToolPermission}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ToolPermission build() {
            Utils.checkRequired(action, "action");
            Utils.checkRequired(tool, "tool");
            return new ToolPermission(this);
        }
    }

    /**
     * Parse {@code json} as {@code ToolPermission}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ToolPermission fromJson(String json) {
        return Utils.parse(json, ToolPermission.class);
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
