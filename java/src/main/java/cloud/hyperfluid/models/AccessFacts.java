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
 * Who may reach what the environment runs, against what the Spec's Access items ask.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AccessFacts {
    @JsonProperty("sign_in")
    private Boolean signIn;

    @JsonProperty("spec_access")
    private Integer specAccess;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AccessFacts() {}

    private AccessFacts(Builder builder) {
        this.signIn = builder.signIn;
        this.specAccess = builder.specAccess;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AccessFacts}.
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
        builder.signIn = signIn;
        builder.specAccess = specAccess;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * A sign-in stands in front of the app. The only template has none: false until it does.
     *
     * @return the value, never null
     */
    public Boolean signIn() {
        return Utils.required(signIn, "sign_in");
    }

    /**
     * The Access items of the Spec version the pinned release is made of: none is enforced while
     * there is no sign-in.
     *
     * @return the value, never null
     */
    public Integer specAccess() {
        return Utils.required(specAccess, "spec_access");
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
        AccessFacts that = (AccessFacts) o;
        return Objects.equals(signIn, that.signIn)
                && Objects.equals(specAccess, that.specAccess)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(signIn, specAccess, additionalProperties);
    }

    @Override
    public String toString() {
        return "AccessFacts{"
                + "signIn="
                + signIn
                + ", specAccess="
                + specAccess
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AccessFacts}. */
    public static final class Builder {
        private Boolean signIn;
        private Integer specAccess;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * A sign-in stands in front of the app. The only template has none: false until it does.
         *
         * @param signIn the value
         * @return this builder
         */
        public Builder signIn(Boolean signIn) {
            this.signIn = signIn;
            return this;
        }

        /**
         * The Access items of the Spec version the pinned release is made of: none is enforced
         * while there is no sign-in.
         *
         * @param specAccess the value
         * @return this builder
         */
        public Builder specAccess(Integer specAccess) {
            this.specAccess = specAccess;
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
         * The {@code AccessFacts}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AccessFacts build() {
            Utils.checkRequired(signIn, "sign_in");
            Utils.checkRequired(specAccess, "spec_access");
            return new AccessFacts(this);
        }
    }

    /**
     * Parse {@code json} as {@code AccessFacts}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AccessFacts fromJson(String json) {
        return Utils.parse(json, AccessFacts.class);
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
