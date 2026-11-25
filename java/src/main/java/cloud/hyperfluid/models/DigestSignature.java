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

/**
 * The status of one digest, for the registry and workload views.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DigestSignature {
    @JsonProperty("digest")
    private String digest;

    @JsonProperty("signed")
    private Boolean signed;

    @JsonProperty("signers")
    private List<String> signers;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DigestSignature() {}

    private DigestSignature(Builder builder) {
        this.digest = builder.digest;
        this.signed = builder.signed;
        this.signers = Utils.copyList(builder.signers);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DigestSignature}.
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
        builder.digest = digest;
        builder.signed = signed;
        builder.signers = Utils.mutableList(signers);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code digest} property.
     *
     * @return the value, never null
     */
    public String digest() {
        return Utils.required(digest, "digest");
    }

    /**
     * The {@code signed} property.
     *
     * @return the value, never null
     */
    public Boolean signed() {
        return Utils.required(signed, "signed");
    }

    /**
     * The {@code signers} property.
     *
     * @return the value, never null
     */
    public List<String> signers() {
        return Utils.required(signers, "signers");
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
        DigestSignature that = (DigestSignature) o;
        return Objects.equals(digest, that.digest)
                && Objects.equals(signed, that.signed)
                && Objects.equals(signers, that.signers)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(digest, signed, signers, additionalProperties);
    }

    @Override
    public String toString() {
        return "DigestSignature{"
                + "digest="
                + digest
                + ", signed="
                + signed
                + ", signers="
                + signers
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DigestSignature}. */
    public static final class Builder {
        private String digest;
        private Boolean signed;
        private List<String> signers;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code digest} property.
         *
         * @param digest the value
         * @return this builder
         */
        public Builder digest(String digest) {
            this.digest = digest;
            return this;
        }

        /**
         * The {@code signed} property.
         *
         * @param signed the value
         * @return this builder
         */
        public Builder signed(Boolean signed) {
            this.signed = signed;
            return this;
        }

        /**
         * The {@code signers} property.
         *
         * @param signers the value
         * @return this builder
         */
        public Builder signers(List<String> signers) {
            this.signers = Utils.mutableList(signers);
            return this;
        }

        /**
         * Adds an item to {@code signers}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addSignersItem(String item) {
            if (this.signers == null) {
                this.signers = new ArrayList<>();
            }
            this.signers.add(item);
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
         * The {@code DigestSignature}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DigestSignature build() {
            Utils.checkRequired(digest, "digest");
            Utils.checkRequired(signed, "signed");
            Utils.checkRequired(signers, "signers");
            return new DigestSignature(this);
        }
    }

    /**
     * Parse {@code json} as {@code DigestSignature}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DigestSignature fromJson(String json) {
        return Utils.parse(json, DigestSignature.class);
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
