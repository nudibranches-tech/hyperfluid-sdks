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
import java.util.Optional;

/**
 * Resource groups and the ordered selectors that assign queries to them.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class TrinoResourceGroups {
    @JsonProperty("groups")
    private List<TrinoResourceGroup> groups;

    @JsonProperty("selectors")
    private List<TrinoResourceGroupSelector> selectors;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private TrinoResourceGroups() {}

    private TrinoResourceGroups(Builder builder) {
        this.groups = Utils.copyList(builder.groups);
        this.selectors = Utils.copyList(builder.selectors);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code TrinoResourceGroups}.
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
        builder.groups = Utils.mutableList(groups);
        builder.selectors = Utils.mutableList(selectors);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Groups, addressed by dotted path. A group whose name contains a dot declares its parent:
     * <code>global.batch</code> is a sub-group of <code>global</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<List<TrinoResourceGroup>> groups() {
        return Optional.ofNullable(groups);
    }

    /**
     * Selectors, in evaluation order. Trino takes the first that matches, so this order is the
     * configuration and must be preserved verbatim.
     *
     * @return the value, empty when unset
     */
    public Optional<List<TrinoResourceGroupSelector>> selectors() {
        return Optional.ofNullable(selectors);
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
        TrinoResourceGroups that = (TrinoResourceGroups) o;
        return Objects.equals(groups, that.groups)
                && Objects.equals(selectors, that.selectors)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(groups, selectors, additionalProperties);
    }

    @Override
    public String toString() {
        return "TrinoResourceGroups{"
                + "groups="
                + groups
                + ", selectors="
                + selectors
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link TrinoResourceGroups}. */
    public static final class Builder {
        private List<TrinoResourceGroup> groups;
        private List<TrinoResourceGroupSelector> selectors;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Groups, addressed by dotted path. A group whose name contains a dot declares its parent:
         * <code>global.batch</code> is a sub-group of <code>global</code>.
         *
         * @param groups the value
         * @return this builder
         */
        public Builder groups(List<TrinoResourceGroup> groups) {
            this.groups = Utils.mutableList(groups);
            return this;
        }

        /**
         * Adds an item to {@code groups}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addGroupsItem(TrinoResourceGroup item) {
            if (this.groups == null) {
                this.groups = new ArrayList<>();
            }
            this.groups.add(item);
            return this;
        }

        /**
         * Selectors, in evaluation order. Trino takes the first that matches, so this order is the
         * configuration and must be preserved verbatim.
         *
         * @param selectors the value
         * @return this builder
         */
        public Builder selectors(List<TrinoResourceGroupSelector> selectors) {
            this.selectors = Utils.mutableList(selectors);
            return this;
        }

        /**
         * Adds an item to {@code selectors}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addSelectorsItem(TrinoResourceGroupSelector item) {
            if (this.selectors == null) {
                this.selectors = new ArrayList<>();
            }
            this.selectors.add(item);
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
         * The {@code TrinoResourceGroups}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public TrinoResourceGroups build() {
            return new TrinoResourceGroups(this);
        }
    }

    /**
     * Parse {@code json} as {@code TrinoResourceGroups}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static TrinoResourceGroups fromJson(String json) {
        return Utils.parse(json, TrinoResourceGroups.class);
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
