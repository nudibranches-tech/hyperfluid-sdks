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
 * Update the standing permission policy. Either pass a <code>preset</code> (applied as a whole,
 * <code>tools</code> ignored) or an explicit per-tool <code>tools</code> list. <code>Custom</code>
 * is not a valid input preset — send <code>tools</code> instead.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpdatePermissionPolicyRequest {
    @JsonProperty("preset")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<PolicyPreset> preset = JsonField.missing();

    @JsonProperty("tools")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<ToolPermission>> tools = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdatePermissionPolicyRequest() {}

    private UpdatePermissionPolicyRequest(Builder builder) {
        this.preset = builder.preset;
        this.tools = builder.tools.map(Utils::copyList);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdatePermissionPolicyRequest}.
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
        builder.preset = preset;
        builder.tools = tools.map(Utils::mutableList);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code preset} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<PolicyPreset> preset() {
        return preset.asOptional();
    }

    /**
     * Explicit per-tool policy. Used when <code>preset</code> is absent.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<ToolPermission>> tools() {
        return tools.asOptional();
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
        UpdatePermissionPolicyRequest that = (UpdatePermissionPolicyRequest) o;
        return Objects.equals(preset, that.preset)
                && Objects.equals(tools, that.tools)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(preset, tools, additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdatePermissionPolicyRequest{"
                + "preset="
                + preset
                + ", tools="
                + tools
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdatePermissionPolicyRequest}. */
    public static final class Builder {
        private JsonField<PolicyPreset> preset = JsonField.missing();
        private JsonField<List<ToolPermission>> tools = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code preset} property.
         *
         * @param preset the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder preset(PolicyPreset preset) {
            this.preset = JsonField.ofNullable(preset);
            return this;
        }

        /**
         * Explicit per-tool policy. Used when <code>preset</code> is absent.
         *
         * @param tools the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder tools(List<ToolPermission> tools) {
            this.tools = JsonField.ofNullable(Utils.mutableList(tools));
            return this;
        }

        /**
         * Adds an item to {@code tools}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addToolsItem(ToolPermission item) {
            List<ToolPermission> items = this.tools.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.tools = JsonField.ofNullable(items);
            }
            items.add(item);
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
         * The {@code UpdatePermissionPolicyRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdatePermissionPolicyRequest build() {
            return new UpdatePermissionPolicyRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdatePermissionPolicyRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UpdatePermissionPolicyRequest fromJson(String json) {
        return Utils.parse(json, UpdatePermissionPolicyRequest.class);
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
