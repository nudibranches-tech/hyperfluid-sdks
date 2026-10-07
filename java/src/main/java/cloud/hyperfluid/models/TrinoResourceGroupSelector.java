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
 * One selector, matching a query against a group.
 *
 * <p>Every criterion is optional and they combine with AND. A selector with no criterion at all
 * matches everything, which is what makes the catch-all work — and why a user-authored one would
 * swallow every selector after it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class TrinoResourceGroupSelector {
    @JsonProperty("clientTags")
    private List<String> clientTags;

    @JsonProperty("group")
    private String group;

    @JsonProperty("queryType")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> queryType = JsonField.missing();

    @JsonProperty("source")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> source = JsonField.missing();

    @JsonProperty("user")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> user = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private TrinoResourceGroupSelector() {}

    private TrinoResourceGroupSelector(Builder builder) {
        this.clientTags = Utils.copyList(builder.clientTags);
        this.group = builder.group;
        this.queryType = builder.queryType;
        this.source = builder.source;
        this.user = builder.user;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code TrinoResourceGroupSelector}.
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
        builder.clientTags = Utils.mutableList(clientTags);
        builder.group = group;
        builder.queryType = queryType;
        builder.source = source;
        builder.user = user;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Tags the query must carry, all of them.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> clientTags() {
        return Optional.ofNullable(clientTags);
    }

    /**
     * Dotted path of the group queries matching this selector are assigned to.
     *
     * @return the value, never null
     */
    public String group() {
        return Utils.required(group, "group");
    }

    /**
     * <code>SELECT</code>, <code>INSERT</code>, <code>DELETE</code>, <code>DESCRIBE</code>, <code>
     * EXPLAIN</code>, <code>DATA_DEFINITION</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> queryType() {
        return queryType.asOptional();
    }

    /**
     * Java regex over the client-declared source string.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> source() {
        return source.asOptional();
    }

    /**
     * Java regex over the submitting principal. The only *authenticated* criterion here, and
     * therefore the only one that is a fact rather than a claim: <code>source</code> and <code>
     * client_tags</code> are set by the caller.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> user() {
        return user.asOptional();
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
        TrinoResourceGroupSelector that = (TrinoResourceGroupSelector) o;
        return Objects.equals(clientTags, that.clientTags)
                && Objects.equals(group, that.group)
                && Objects.equals(queryType, that.queryType)
                && Objects.equals(source, that.source)
                && Objects.equals(user, that.user)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(clientTags, group, queryType, source, user, additionalProperties);
    }

    @Override
    public String toString() {
        return "TrinoResourceGroupSelector{"
                + "clientTags="
                + clientTags
                + ", group="
                + group
                + ", queryType="
                + queryType
                + ", source="
                + source
                + ", user="
                + user
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link TrinoResourceGroupSelector}. */
    public static final class Builder {
        private List<String> clientTags;
        private String group;
        private JsonField<String> queryType = JsonField.missing();
        private JsonField<String> source = JsonField.missing();
        private JsonField<String> user = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Tags the query must carry, all of them.
         *
         * @param clientTags the value
         * @return this builder
         */
        public Builder clientTags(List<String> clientTags) {
            this.clientTags = Utils.mutableList(clientTags);
            return this;
        }

        /**
         * Adds an item to {@code clientTags}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addClientTagsItem(String item) {
            if (this.clientTags == null) {
                this.clientTags = new ArrayList<>();
            }
            this.clientTags.add(item);
            return this;
        }

        /**
         * Dotted path of the group queries matching this selector are assigned to.
         *
         * @param group the value
         * @return this builder
         */
        public Builder group(String group) {
            this.group = group;
            return this;
        }

        /**
         * <code>SELECT</code>, <code>INSERT</code>, <code>DELETE</code>, <code>DESCRIBE</code>,
         * <code>EXPLAIN</code>, <code>DATA_DEFINITION</code>.
         *
         * @param queryType the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder queryType(String queryType) {
            this.queryType = JsonField.ofNullable(queryType);
            return this;
        }

        /**
         * Java regex over the client-declared source string.
         *
         * @param source the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder source(String source) {
            this.source = JsonField.ofNullable(source);
            return this;
        }

        /**
         * Java regex over the submitting principal. The only *authenticated* criterion here, and
         * therefore the only one that is a fact rather than a claim: <code>source</code> and <code>
         * client_tags</code> are set by the caller.
         *
         * @param user the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder user(String user) {
            this.user = JsonField.ofNullable(user);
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
         * The {@code TrinoResourceGroupSelector}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public TrinoResourceGroupSelector build() {
            Utils.checkRequired(group, "group");
            return new TrinoResourceGroupSelector(this);
        }
    }

    /**
     * Parse {@code json} as {@code TrinoResourceGroupSelector}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static TrinoResourceGroupSelector fromJson(String json) {
        return Utils.parse(json, TrinoResourceGroupSelector.class);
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
