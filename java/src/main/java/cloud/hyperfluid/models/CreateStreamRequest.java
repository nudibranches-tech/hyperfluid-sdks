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
 * Create a node, step by step.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateStreamRequest {
    @JsonProperty("build")
    private Boolean build_;

    @JsonProperty("draft_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> draftId = JsonField.missing();

    @JsonProperty("node")
    private CreateNodeRequest node;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateStreamRequest() {}

    private CreateStreamRequest(Builder builder) {
        this.build_ = builder.build_;
        this.draftId = builder.draftId;
        this.node = builder.node;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateStreamRequest}.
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
        builder.build_ = build_;
        builder.draftId = draftId;
        builder.node = node;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Then start the Builder on version 1 (a product made from a drafted Spec), as <code>
     * POST .../changes/{change_id}/build</code> would.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> build_() {
        return Optional.ofNullable(build_);
    }

    /**
     * The caller's saved New product the app is made from: once the app exists, the draft is marked
     * as used for it (kept, its pages sending on to the app's).
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> draftId() {
        return draftId.asOptional();
    }

    /**
     * The {@code node} property.
     *
     * @return the value, never null
     */
    public CreateNodeRequest node() {
        return Utils.required(node, "node");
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
        CreateStreamRequest that = (CreateStreamRequest) o;
        return Objects.equals(build_, that.build_)
                && Objects.equals(draftId, that.draftId)
                && Objects.equals(node, that.node)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(build_, draftId, node, additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateStreamRequest{"
                + "build_="
                + build_
                + ", draftId="
                + draftId
                + ", node="
                + node
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateStreamRequest}. */
    public static final class Builder {
        private Boolean build_;
        private JsonField<UUID> draftId = JsonField.missing();
        private CreateNodeRequest node;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Then start the Builder on version 1 (a product made from a drafted Spec), as <code>
         * POST .../changes/{change_id}/build</code> would.
         *
         * @param build_ the value
         * @return this builder
         */
        public Builder build_(Boolean build_) {
            this.build_ = build_;
            return this;
        }

        /**
         * The caller's saved New product the app is made from: once the app exists, the draft is
         * marked as used for it (kept, its pages sending on to the app's).
         *
         * @param draftId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder draftId(UUID draftId) {
            this.draftId = JsonField.ofNullable(draftId);
            return this;
        }

        /**
         * The {@code node} property.
         *
         * @param node the value
         * @return this builder
         */
        public Builder node(CreateNodeRequest node) {
            this.node = node;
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
         * The {@code CreateStreamRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateStreamRequest build() {
            Utils.checkRequired(node, "node");
            return new CreateStreamRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateStreamRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateStreamRequest fromJson(String json) {
        return Utils.parse(json, CreateStreamRequest.class);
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
