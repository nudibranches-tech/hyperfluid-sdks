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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RedTeamIdentityDetailResponse {
    @JsonProperty("identity")
    private RedTeamIdentityResponse identity;

    @JsonProperty("occurrences")
    private List<RedTeamFindingResponse> occurrences;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RedTeamIdentityDetailResponse() {}

    private RedTeamIdentityDetailResponse(Builder builder) {
        this.identity = builder.identity;
        this.occurrences = Utils.copyList(builder.occurrences);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RedTeamIdentityDetailResponse}.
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
        builder.identity = identity;
        builder.occurrences = Utils.mutableList(occurrences);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code identity} property.
     *
     * @return the value, never null
     */
    public RedTeamIdentityResponse identity() {
        return Utils.required(identity, "identity");
    }

    /**
     * The identity's record in every tracked run that reported it, newest first.
     *
     * @return the value, never null
     */
    public List<RedTeamFindingResponse> occurrences() {
        return Utils.required(occurrences, "occurrences");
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
        RedTeamIdentityDetailResponse that = (RedTeamIdentityDetailResponse) o;
        return Objects.equals(identity, that.identity)
                && Objects.equals(occurrences, that.occurrences)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(identity, occurrences, additionalProperties);
    }

    @Override
    public String toString() {
        return "RedTeamIdentityDetailResponse{"
                + "identity="
                + identity
                + ", occurrences="
                + occurrences
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RedTeamIdentityDetailResponse}. */
    public static final class Builder {
        private RedTeamIdentityResponse identity;
        private List<RedTeamFindingResponse> occurrences;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code identity} property.
         *
         * @param identity the value
         * @return this builder
         */
        public Builder identity(RedTeamIdentityResponse identity) {
            this.identity = identity;
            return this;
        }

        /**
         * The identity's record in every tracked run that reported it, newest first.
         *
         * @param occurrences the value
         * @return this builder
         */
        public Builder occurrences(List<RedTeamFindingResponse> occurrences) {
            this.occurrences = Utils.mutableList(occurrences);
            return this;
        }

        /**
         * Adds an item to {@code occurrences}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addOccurrencesItem(RedTeamFindingResponse item) {
            if (this.occurrences == null) {
                this.occurrences = new ArrayList<>();
            }
            this.occurrences.add(item);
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
         * The {@code RedTeamIdentityDetailResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RedTeamIdentityDetailResponse build() {
            Utils.checkRequired(identity, "identity");
            Utils.checkRequired(occurrences, "occurrences");
            return new RedTeamIdentityDetailResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code RedTeamIdentityDetailResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RedTeamIdentityDetailResponse fromJson(String json) {
        return Utils.parse(json, RedTeamIdentityDetailResponse.class);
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
