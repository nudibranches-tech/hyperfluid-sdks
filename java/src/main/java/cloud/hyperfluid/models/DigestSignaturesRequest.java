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
public final class DigestSignaturesRequest {
    @JsonProperty("digests")
    private List<String> digests;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DigestSignaturesRequest() {}

    private DigestSignaturesRequest(Builder builder) {
        this.digests = Utils.copyList(builder.digests);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DigestSignaturesRequest}.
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
        builder.digests = Utils.mutableList(digests);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Image manifest digests (<code>sha256:…</code>), at most 200.
     *
     * @return the value, never null
     */
    public List<String> digests() {
        return Utils.required(digests, "digests");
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
        DigestSignaturesRequest that = (DigestSignaturesRequest) o;
        return Objects.equals(digests, that.digests)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(digests, additionalProperties);
    }

    @Override
    public String toString() {
        return "DigestSignaturesRequest{"
                + "digests="
                + digests
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DigestSignaturesRequest}. */
    public static final class Builder {
        private List<String> digests;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Image manifest digests (<code>sha256:…</code>), at most 200.
         *
         * @param digests the value
         * @return this builder
         */
        public Builder digests(List<String> digests) {
            this.digests = Utils.mutableList(digests);
            return this;
        }

        /**
         * Adds an item to {@code digests}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addDigestsItem(String item) {
            if (this.digests == null) {
                this.digests = new ArrayList<>();
            }
            this.digests.add(item);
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
         * The {@code DigestSignaturesRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DigestSignaturesRequest build() {
            Utils.checkRequired(digests, "digests");
            return new DigestSignaturesRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code DigestSignaturesRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DigestSignaturesRequest fromJson(String json) {
        return Utils.parse(json, DigestSignaturesRequest.class);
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
