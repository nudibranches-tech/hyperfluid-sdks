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
import java.util.Optional;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RefreshWorkstationScmCredentialRequest {
    @JsonProperty("remint")
    private Boolean remint;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RefreshWorkstationScmCredentialRequest() {}

    private RefreshWorkstationScmCredentialRequest(Builder builder) {
        this.remint = builder.remint;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RefreshWorkstationScmCredentialRequest}.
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
        builder.remint = remint;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Mint a new Forgejo token instead of re-applying the stored one. Minted credentials only; the
     * previous token stays valid (#3603).
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> remint() {
        return Optional.ofNullable(remint);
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
        RefreshWorkstationScmCredentialRequest that = (RefreshWorkstationScmCredentialRequest) o;
        return Objects.equals(remint, that.remint)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(remint, additionalProperties);
    }

    @Override
    public String toString() {
        return "RefreshWorkstationScmCredentialRequest{"
                + "remint="
                + remint
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RefreshWorkstationScmCredentialRequest}. */
    public static final class Builder {
        private Boolean remint;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Mint a new Forgejo token instead of re-applying the stored one. Minted credentials only;
         * the previous token stays valid (#3603).
         *
         * @param remint the value
         * @return this builder
         */
        public Builder remint(Boolean remint) {
            this.remint = remint;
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
         * The {@code RefreshWorkstationScmCredentialRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RefreshWorkstationScmCredentialRequest build() {
            return new RefreshWorkstationScmCredentialRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code RefreshWorkstationScmCredentialRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RefreshWorkstationScmCredentialRequest fromJson(String json) {
        return Utils.parse(json, RefreshWorkstationScmCredentialRequest.class);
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
