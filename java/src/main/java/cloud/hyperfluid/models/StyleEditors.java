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
import java.util.UUID;

/**
 * The team that edits the Style besides the catalog admins.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class StyleEditors {
    @JsonProperty("group_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> groupId = JsonField.missing();

    @JsonProperty("group_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> groupName = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private StyleEditors() {}

    private StyleEditors(Builder builder) {
        this.groupId = builder.groupId;
        this.groupName = builder.groupName;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code StyleEditors}.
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
        builder.groupId = groupId;
        builder.groupName = groupName;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code group_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> groupId() {
        return groupId.asOptional();
    }

    /**
     * The {@code group_name} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> groupName() {
        return groupName.asOptional();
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
        StyleEditors that = (StyleEditors) o;
        return Objects.equals(groupId, that.groupId)
                && Objects.equals(groupName, that.groupName)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(groupId, groupName, additionalProperties);
    }

    @Override
    public String toString() {
        return "StyleEditors{"
                + "groupId="
                + groupId
                + ", groupName="
                + groupName
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link StyleEditors}. */
    public static final class Builder {
        private JsonField<UUID> groupId = JsonField.missing();
        private JsonField<String> groupName = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code group_id} property.
         *
         * @param groupId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder groupId(UUID groupId) {
            this.groupId = JsonField.ofNullable(groupId);
            return this;
        }

        /**
         * The {@code group_name} property.
         *
         * @param groupName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder groupName(String groupName) {
            this.groupName = JsonField.ofNullable(groupName);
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
         * The {@code StyleEditors}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public StyleEditors build() {
            return new StyleEditors(this);
        }
    }

    /**
     * Parse {@code json} as {@code StyleEditors}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static StyleEditors fromJson(String json) {
        return Utils.parse(json, StyleEditors.class);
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
