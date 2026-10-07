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
import java.util.UUID;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class TransferDashboardRequest {
    @JsonProperty("new_owner_id")
    private UUID newOwnerId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private TransferDashboardRequest() {}

    private TransferDashboardRequest(Builder builder) {
        this.newOwnerId = builder.newOwnerId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code TransferDashboardRequest}.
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
        builder.newOwnerId = newOwnerId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * OIDC user id of the new owner.
     *
     * @return the value, never null
     */
    public UUID newOwnerId() {
        return Utils.required(newOwnerId, "new_owner_id");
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
        TransferDashboardRequest that = (TransferDashboardRequest) o;
        return Objects.equals(newOwnerId, that.newOwnerId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(newOwnerId, additionalProperties);
    }

    @Override
    public String toString() {
        return "TransferDashboardRequest{"
                + "newOwnerId="
                + newOwnerId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link TransferDashboardRequest}. */
    public static final class Builder {
        private UUID newOwnerId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * OIDC user id of the new owner.
         *
         * @param newOwnerId the value
         * @return this builder
         */
        public Builder newOwnerId(UUID newOwnerId) {
            this.newOwnerId = newOwnerId;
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
         * The {@code TransferDashboardRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public TransferDashboardRequest build() {
            Utils.checkRequired(newOwnerId, "new_owner_id");
            return new TransferDashboardRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code TransferDashboardRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static TransferDashboardRequest fromJson(String json) {
        return Utils.parse(json, TransferDashboardRequest.class);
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
