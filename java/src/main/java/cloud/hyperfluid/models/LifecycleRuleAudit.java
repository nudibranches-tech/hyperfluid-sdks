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
 * One lifecycle rule as the audit records it: its id and what it does.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class LifecycleRuleAudit {
    @JsonProperty("actions")
    private List<String> actions;

    @JsonProperty("enabled")
    private Boolean enabled;

    @JsonProperty("id")
    private String id;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private LifecycleRuleAudit() {}

    private LifecycleRuleAudit(Builder builder) {
        this.actions = Utils.copyList(builder.actions);
        this.enabled = builder.enabled;
        this.id = builder.id;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code LifecycleRuleAudit}.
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
        builder.actions = Utils.mutableList(actions);
        builder.enabled = enabled;
        builder.id = id;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>expiration</code>, <code>expired_object_delete_marker</code>, <code>transition</code>,
     * <code>noncurrent_version_expiration</code>, <code>noncurrent_version_transition</code>,
     * <code>abort_incomplete_multipart_upload</code>.
     *
     * @return the value, never null
     */
    public List<String> actions() {
        return Utils.required(actions, "actions");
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
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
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
        LifecycleRuleAudit that = (LifecycleRuleAudit) o;
        return Objects.equals(actions, that.actions)
                && Objects.equals(enabled, that.enabled)
                && Objects.equals(id, that.id)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(actions, enabled, id, additionalProperties);
    }

    @Override
    public String toString() {
        return "LifecycleRuleAudit{"
                + "actions="
                + actions
                + ", enabled="
                + enabled
                + ", id="
                + id
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link LifecycleRuleAudit}. */
    public static final class Builder {
        private List<String> actions;
        private Boolean enabled;
        private String id;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>expiration</code>, <code>expired_object_delete_marker</code>, <code>transition
         * </code>, <code>noncurrent_version_expiration</code>, <code>noncurrent_version_transition
         * </code>, <code>abort_incomplete_multipart_upload</code>.
         *
         * @param actions the value
         * @return this builder
         */
        public Builder actions(List<String> actions) {
            this.actions = Utils.mutableList(actions);
            return this;
        }

        /**
         * Adds an item to {@code actions}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addActionsItem(String item) {
            if (this.actions == null) {
                this.actions = new ArrayList<>();
            }
            this.actions.add(item);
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
         * The {@code LifecycleRuleAudit}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public LifecycleRuleAudit build() {
            Utils.checkRequired(actions, "actions");
            Utils.checkRequired(enabled, "enabled");
            Utils.checkRequired(id, "id");
            return new LifecycleRuleAudit(this);
        }
    }

    /**
     * Parse {@code json} as {@code LifecycleRuleAudit}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static LifecycleRuleAudit fromJson(String json) {
        return Utils.parse(json, LifecycleRuleAudit.class);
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
