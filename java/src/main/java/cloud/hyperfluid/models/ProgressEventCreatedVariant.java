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
 * The app exists, with its first version drafted when it has one.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ProgressEventCreatedVariant {
    @JsonProperty("first_draft_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> firstDraftId = JsonField.missing();

    @JsonProperty("node")
    private Node node;

    @JsonProperty("type")
    private String type = "created";

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ProgressEventCreatedVariant() {}

    private ProgressEventCreatedVariant(Builder builder) {
        this.firstDraftId = builder.firstDraftId;
        this.node = builder.node;
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ProgressEventCreatedVariant}.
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
        builder.firstDraftId = firstDraftId;
        builder.node = node;
        builder.type = type;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The draft Change of version 1, when the app was made from a drafted Spec.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> firstDraftId() {
        return firstDraftId.asOptional();
    }

    /**
     * The {@code node} property.
     *
     * @return the value, never null
     */
    public Node node() {
        return Utils.required(node, "node");
    }

    /**
     * The {@code type} property.
     *
     * @return the value, never null
     */
    public String type() {
        return Utils.required(type, "type");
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
        ProgressEventCreatedVariant that = (ProgressEventCreatedVariant) o;
        return Objects.equals(firstDraftId, that.firstDraftId)
                && Objects.equals(node, that.node)
                && Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(firstDraftId, node, type, additionalProperties);
    }

    @Override
    public String toString() {
        return "ProgressEventCreatedVariant{"
                + "firstDraftId="
                + firstDraftId
                + ", node="
                + node
                + ", type="
                + type
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ProgressEventCreatedVariant}. */
    public static final class Builder {
        private JsonField<UUID> firstDraftId = JsonField.missing();
        private Node node;
        private String type = "created";
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The draft Change of version 1, when the app was made from a drafted Spec.
         *
         * @param firstDraftId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder firstDraftId(UUID firstDraftId) {
            this.firstDraftId = JsonField.ofNullable(firstDraftId);
            return this;
        }

        /**
         * The {@code node} property.
         *
         * @param node the value
         * @return this builder
         */
        public Builder node(Node node) {
            this.node = node;
            return this;
        }

        /**
         * The {@code type} property.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(String type) {
            this.type = type;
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
         * The {@code ProgressEventCreatedVariant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ProgressEventCreatedVariant build() {
            Utils.checkRequired(node, "node");
            Utils.checkRequired(type, "type");
            return new ProgressEventCreatedVariant(this);
        }
    }

    /**
     * Parse {@code json} as {@code ProgressEventCreatedVariant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ProgressEventCreatedVariant fromJson(String json) {
        return Utils.parse(json, ProgressEventCreatedVariant.class);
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
