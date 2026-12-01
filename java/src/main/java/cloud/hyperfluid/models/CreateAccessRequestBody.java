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
public final class CreateAccessRequestBody {
    @JsonProperty("justification")
    private String justification;

    @JsonProperty("payload")
    private RequestPayload payload;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateAccessRequestBody() {}

    private CreateAccessRequestBody(Builder builder) {
        this.justification = builder.justification;
        this.payload = builder.payload;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateAccessRequestBody}.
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
        builder.justification = justification;
        builder.payload = payload;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Why the access is needed, 1 to 2000 characters. Shown to the approvers in the console; never
     * copied into an email or the audit log.
     *
     * @return the value, never null
     */
    public String justification() {
        return Utils.required(justification, "justification");
    }

    /**
     * The {@code payload} property.
     *
     * @return the value, never null
     */
    public RequestPayload payload() {
        return Utils.required(payload, "payload");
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
        CreateAccessRequestBody that = (CreateAccessRequestBody) o;
        return Objects.equals(justification, that.justification)
                && Objects.equals(payload, that.payload)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(justification, payload, additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateAccessRequestBody{"
                + "justification="
                + justification
                + ", payload="
                + payload
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateAccessRequestBody}. */
    public static final class Builder {
        private String justification;
        private RequestPayload payload;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Why the access is needed, 1 to 2000 characters. Shown to the approvers in the console;
         * never copied into an email or the audit log.
         *
         * @param justification the value
         * @return this builder
         */
        public Builder justification(String justification) {
            this.justification = justification;
            return this;
        }

        /**
         * The {@code payload} property.
         *
         * @param payload the value
         * @return this builder
         */
        public Builder payload(RequestPayload payload) {
            this.payload = payload;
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
         * The {@code CreateAccessRequestBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateAccessRequestBody build() {
            Utils.checkRequired(justification, "justification");
            Utils.checkRequired(payload, "payload");
            return new CreateAccessRequestBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateAccessRequestBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateAccessRequestBody fromJson(String json) {
        return Utils.parse(json, CreateAccessRequestBody.class);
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
