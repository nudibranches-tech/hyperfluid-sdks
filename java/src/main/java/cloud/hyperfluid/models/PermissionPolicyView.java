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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * The current standing permission policy of a workstation's opencode agent, read from <code>
 * ~/.config/opencode/opencode.json</code> via opencode's own config API.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PermissionPolicyView {
    @JsonProperty("allow_all")
    private Boolean allowAll;

    @JsonProperty("preset")
    private PolicyPreset preset;

    @JsonProperty("tools")
    private List<ToolPermission> tools;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PermissionPolicyView() {}

    private PermissionPolicyView(Builder builder) {
        this.allowAll = builder.allowAll;
        this.preset = builder.preset;
        this.tools = Utils.copyList(builder.tools);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PermissionPolicyView}.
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
        builder.allowAll = allowAll;
        builder.preset = preset;
        builder.tools = Utils.mutableList(tools);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * True when the global policy is the bare string <code>"allow"</code> — every tool runs without
     * a prompt. When true, <code>tools</code> is empty.
     *
     * @return the value, never null
     */
    public Boolean allowAll() {
        return Utils.required(allowAll, "allow_all");
    }

    /**
     * The {@code preset} property.
     *
     * @return the value, never null
     */
    public PolicyPreset preset() {
        return Utils.required(preset, "preset");
    }

    /**
     * Per-tool actions for the known tool set, sorted by tool name. Empty when <code>allow_all
     * </code> is true.
     *
     * @return the value, never null
     */
    public List<ToolPermission> tools() {
        return Utils.required(tools, "tools");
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
        PermissionPolicyView that = (PermissionPolicyView) o;
        return Objects.equals(allowAll, that.allowAll)
                && Objects.equals(preset, that.preset)
                && Objects.equals(tools, that.tools)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(allowAll, preset, tools, additionalProperties);
    }

    @Override
    public String toString() {
        return "PermissionPolicyView{"
                + "allowAll="
                + allowAll
                + ", preset="
                + preset
                + ", tools="
                + tools
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PermissionPolicyView}. */
    public static final class Builder {
        private Boolean allowAll;
        private PolicyPreset preset;
        private List<ToolPermission> tools;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * True when the global policy is the bare string <code>"allow"</code> — every tool runs
         * without a prompt. When true, <code>tools</code> is empty.
         *
         * @param allowAll the value
         * @return this builder
         */
        public Builder allowAll(Boolean allowAll) {
            this.allowAll = allowAll;
            return this;
        }

        /**
         * The {@code preset} property.
         *
         * @param preset the value
         * @return this builder
         */
        public Builder preset(PolicyPreset preset) {
            this.preset = preset;
            return this;
        }

        /**
         * Per-tool actions for the known tool set, sorted by tool name. Empty when <code>allow_all
         * </code> is true.
         *
         * @param tools the value
         * @return this builder
         */
        public Builder tools(List<ToolPermission> tools) {
            this.tools = Utils.mutableList(tools);
            return this;
        }

        /**
         * Adds an item to {@code tools}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addToolsItem(ToolPermission item) {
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
         * The {@code PermissionPolicyView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PermissionPolicyView build() {
            Utils.checkRequired(allowAll, "allow_all");
            Utils.checkRequired(preset, "preset");
            Utils.checkRequired(tools, "tools");
            return new PermissionPolicyView(this);
        }
    }

    /**
     * Parse {@code json} as {@code PermissionPolicyView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PermissionPolicyView fromJson(String json) {
        return Utils.parse(json, PermissionPolicyView.class);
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
