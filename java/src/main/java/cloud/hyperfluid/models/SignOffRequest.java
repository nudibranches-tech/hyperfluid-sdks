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
import java.util.Optional;

/**
 * <code>POST releases/{release_id}/sign-off</code>: the failing Examples the sign-off accepts;
 * every one that fails on Staging must be listed (409 <code>failing_not_accepted</code>). Every
 * Example no Staging check ran must be listed in <code>accepted_unchecked</code> (409 <code>
 * unchecked_examples</code>, followed by their ids).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SignOffRequest {
    @JsonProperty("accept_failing")
    private List<String> acceptFailing;

    @JsonProperty("accepted_unchecked")
    private List<String> acceptedUnchecked;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SignOffRequest() {}

    private SignOffRequest(Builder builder) {
        this.acceptFailing = Utils.copyList(builder.acceptFailing);
        this.acceptedUnchecked = Utils.copyList(builder.acceptedUnchecked);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SignOffRequest}.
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
        builder.acceptFailing = Utils.mutableList(acceptFailing);
        builder.acceptedUnchecked = Utils.mutableList(acceptedUnchecked);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code accept_failing} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> acceptFailing() {
        return Optional.ofNullable(acceptFailing);
    }

    /**
     * The {@code accepted_unchecked} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> acceptedUnchecked() {
        return Optional.ofNullable(acceptedUnchecked);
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
        SignOffRequest that = (SignOffRequest) o;
        return Objects.equals(acceptFailing, that.acceptFailing)
                && Objects.equals(acceptedUnchecked, that.acceptedUnchecked)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(acceptFailing, acceptedUnchecked, additionalProperties);
    }

    @Override
    public String toString() {
        return "SignOffRequest{"
                + "acceptFailing="
                + acceptFailing
                + ", acceptedUnchecked="
                + acceptedUnchecked
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SignOffRequest}. */
    public static final class Builder {
        private List<String> acceptFailing;
        private List<String> acceptedUnchecked;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code accept_failing} property.
         *
         * @param acceptFailing the value
         * @return this builder
         */
        public Builder acceptFailing(List<String> acceptFailing) {
            this.acceptFailing = Utils.mutableList(acceptFailing);
            return this;
        }

        /**
         * Adds an item to {@code accept_failing}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAcceptFailingItem(String item) {
            if (this.acceptFailing == null) {
                this.acceptFailing = new ArrayList<>();
            }
            this.acceptFailing.add(item);
            return this;
        }

        /**
         * The {@code accepted_unchecked} property.
         *
         * @param acceptedUnchecked the value
         * @return this builder
         */
        public Builder acceptedUnchecked(List<String> acceptedUnchecked) {
            this.acceptedUnchecked = Utils.mutableList(acceptedUnchecked);
            return this;
        }

        /**
         * Adds an item to {@code accepted_unchecked}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAcceptedUncheckedItem(String item) {
            if (this.acceptedUnchecked == null) {
                this.acceptedUnchecked = new ArrayList<>();
            }
            this.acceptedUnchecked.add(item);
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
         * The {@code SignOffRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SignOffRequest build() {
            return new SignOffRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code SignOffRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SignOffRequest fromJson(String json) {
        return Utils.parse(json, SignOffRequest.class);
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
