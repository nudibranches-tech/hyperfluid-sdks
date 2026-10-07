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

/**
 * A tenant reply. Deliberately just a body: there is no field a tenant could set that would make
 * this message invisible to themselves.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateSupportMessageRequest {
    @JsonProperty("body_markdown")
    private String bodyMarkdown;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateSupportMessageRequest() {}

    private CreateSupportMessageRequest(Builder builder) {
        this.bodyMarkdown = builder.bodyMarkdown;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateSupportMessageRequest}.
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
        builder.bodyMarkdown = bodyMarkdown;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code body_markdown} property.
     *
     * @return the value, never null
     */
    public String bodyMarkdown() {
        return Utils.required(bodyMarkdown, "body_markdown");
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
        CreateSupportMessageRequest that = (CreateSupportMessageRequest) o;
        return Objects.equals(bodyMarkdown, that.bodyMarkdown)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bodyMarkdown, additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateSupportMessageRequest{"
                + "bodyMarkdown="
                + bodyMarkdown
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateSupportMessageRequest}. */
    public static final class Builder {
        private String bodyMarkdown;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code body_markdown} property.
         *
         * @param bodyMarkdown the value
         * @return this builder
         */
        public Builder bodyMarkdown(String bodyMarkdown) {
            this.bodyMarkdown = bodyMarkdown;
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
         * The {@code CreateSupportMessageRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateSupportMessageRequest build() {
            Utils.checkRequired(bodyMarkdown, "body_markdown");
            return new CreateSupportMessageRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateSupportMessageRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateSupportMessageRequest fromJson(String json) {
        return Utils.parse(json, CreateSupportMessageRequest.class);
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
