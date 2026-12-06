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
public final class RequestPayloadServiceAccountAccessVariant {
    @JsonProperty("kind")
    private String kind = "service_account_access";

    @JsonProperty("payload")
    private ServiceAccountAccessRequest payload;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RequestPayloadServiceAccountAccessVariant() {}

    private RequestPayloadServiceAccountAccessVariant(Builder builder) {
        this.kind = builder.kind;
        this.payload = builder.payload;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RequestPayloadServiceAccountAccessVariant}.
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
        builder.kind = kind;
        builder.payload = payload;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public String kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The {@code payload} property.
     *
     * @return the value, never null
     */
    public ServiceAccountAccessRequest payload() {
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
        RequestPayloadServiceAccountAccessVariant that =
                (RequestPayloadServiceAccountAccessVariant) o;
        return Objects.equals(kind, that.kind)
                && Objects.equals(payload, that.payload)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(kind, payload, additionalProperties);
    }

    @Override
    public String toString() {
        return "RequestPayloadServiceAccountAccessVariant{"
                + "kind="
                + kind
                + ", payload="
                + payload
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RequestPayloadServiceAccountAccessVariant}. */
    public static final class Builder {
        private String kind = "service_account_access";
        private ServiceAccountAccessRequest payload;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(String kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The {@code payload} property.
         *
         * @param payload the value
         * @return this builder
         */
        public Builder payload(ServiceAccountAccessRequest payload) {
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
         * The {@code RequestPayloadServiceAccountAccessVariant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RequestPayloadServiceAccountAccessVariant build() {
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(payload, "payload");
            return new RequestPayloadServiceAccountAccessVariant(this);
        }
    }

    /**
     * Parse {@code json} as {@code RequestPayloadServiceAccountAccessVariant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RequestPayloadServiceAccountAccessVariant fromJson(String json) {
        return Utils.parse(json, RequestPayloadServiceAccountAccessVariant.class);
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
