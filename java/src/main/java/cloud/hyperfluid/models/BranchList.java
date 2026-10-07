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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class BranchList {
    @JsonProperty("branches")
    private List<String> branches;

    @JsonProperty("current")
    private String current;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private BranchList() {}

    private BranchList(Builder builder) {
        this.branches = Utils.copyList(builder.branches);
        this.current = builder.current;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code BranchList}.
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
        builder.branches = Utils.mutableList(branches);
        builder.current = current;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * All local branches, current included.
     *
     * @return the value, never null
     */
    public List<String> branches() {
        return Utils.required(branches, "branches");
    }

    /**
     * The currently checked-out branch.
     *
     * @return the value, never null
     */
    public String current() {
        return Utils.required(current, "current");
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
        BranchList that = (BranchList) o;
        return Objects.equals(branches, that.branches)
                && Objects.equals(current, that.current)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(branches, current, additionalProperties);
    }

    @Override
    public String toString() {
        return "BranchList{"
                + "branches="
                + branches
                + ", current="
                + current
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link BranchList}. */
    public static final class Builder {
        private List<String> branches;
        private String current;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * All local branches, current included.
         *
         * @param branches the value
         * @return this builder
         */
        public Builder branches(List<String> branches) {
            this.branches = Utils.mutableList(branches);
            return this;
        }

        /**
         * Adds an item to {@code branches}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addBranchesItem(String item) {
            if (this.branches == null) {
                this.branches = new ArrayList<>();
            }
            this.branches.add(item);
            return this;
        }

        /**
         * The currently checked-out branch.
         *
         * @param current the value
         * @return this builder
         */
        public Builder current(String current) {
            this.current = current;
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
         * The {@code BranchList}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public BranchList build() {
            Utils.checkRequired(branches, "branches");
            Utils.checkRequired(current, "current");
            return new BranchList(this);
        }
    }

    /**
     * Parse {@code json} as {@code BranchList}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static BranchList fromJson(String json) {
        return Utils.parse(json, BranchList.class);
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
