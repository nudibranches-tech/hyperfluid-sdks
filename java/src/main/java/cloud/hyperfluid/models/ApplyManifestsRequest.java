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
public final class ApplyManifestsRequest {
    @JsonProperty("documents")
    private String documents;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ApplyManifestsRequest() {}

    private ApplyManifestsRequest(Builder builder) {
        this.documents = builder.documents;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ApplyManifestsRequest}.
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
        builder.documents = documents;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Multi-document YAML, 1 MiB at most.
     *
     * @return the value, never null
     */
    public String documents() {
        return Utils.required(documents, "documents");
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
        ApplyManifestsRequest that = (ApplyManifestsRequest) o;
        return Objects.equals(documents, that.documents)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(documents, additionalProperties);
    }

    @Override
    public String toString() {
        return "ApplyManifestsRequest{"
                + "documents="
                + documents
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ApplyManifestsRequest}. */
    public static final class Builder {
        private String documents;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Multi-document YAML, 1 MiB at most.
         *
         * @param documents the value
         * @return this builder
         */
        public Builder documents(String documents) {
            this.documents = documents;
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
         * The {@code ApplyManifestsRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ApplyManifestsRequest build() {
            Utils.checkRequired(documents, "documents");
            return new ApplyManifestsRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code ApplyManifestsRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ApplyManifestsRequest fromJson(String json) {
        return Utils.parse(json, ApplyManifestsRequest.class);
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
