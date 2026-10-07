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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AgentWorktree {
    @JsonProperty("branch")
    private String branch;

    @JsonProperty("is_main")
    private Boolean isMain;

    @JsonProperty("path")
    private String path;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AgentWorktree() {}

    private AgentWorktree(Builder builder) {
        this.branch = builder.branch;
        this.isMain = builder.isMain;
        this.path = builder.path;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AgentWorktree}.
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
        builder.branch = branch;
        builder.isMain = isMain;
        builder.path = path;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code branch} property.
     *
     * @return the value, never null
     */
    public String branch() {
        return Utils.required(branch, "branch");
    }

    /**
     * The {@code is_main} property.
     *
     * @return the value, never null
     */
    public Boolean isMain() {
        return Utils.required(isMain, "is_main");
    }

    /**
     * The {@code path} property.
     *
     * @return the value, never null
     */
    public String path() {
        return Utils.required(path, "path");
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
        AgentWorktree that = (AgentWorktree) o;
        return Objects.equals(branch, that.branch)
                && Objects.equals(isMain, that.isMain)
                && Objects.equals(path, that.path)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(branch, isMain, path, additionalProperties);
    }

    @Override
    public String toString() {
        return "AgentWorktree{"
                + "branch="
                + branch
                + ", isMain="
                + isMain
                + ", path="
                + path
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AgentWorktree}. */
    public static final class Builder {
        private String branch;
        private Boolean isMain;
        private String path;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code branch} property.
         *
         * @param branch the value
         * @return this builder
         */
        public Builder branch(String branch) {
            this.branch = branch;
            return this;
        }

        /**
         * The {@code is_main} property.
         *
         * @param isMain the value
         * @return this builder
         */
        public Builder isMain(Boolean isMain) {
            this.isMain = isMain;
            return this;
        }

        /**
         * The {@code path} property.
         *
         * @param path the value
         * @return this builder
         */
        public Builder path(String path) {
            this.path = path;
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
         * The {@code AgentWorktree}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AgentWorktree build() {
            Utils.checkRequired(branch, "branch");
            Utils.checkRequired(isMain, "is_main");
            Utils.checkRequired(path, "path");
            return new AgentWorktree(this);
        }
    }

    /**
     * Parse {@code json} as {@code AgentWorktree}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AgentWorktree fromJson(String json) {
        return Utils.parse(json, AgentWorktree.class);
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
