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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ListSecretsResponse {
    @JsonProperty("common_prefixes")
    private List<String> commonPrefixes;

    @JsonProperty("current_path")
    private String currentPath;

    @JsonProperty("secrets")
    private List<SecretMetadataResponse> secrets;

    @JsonProperty("total")
    private Long total;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ListSecretsResponse() {}

    private ListSecretsResponse(Builder builder) {
        this.commonPrefixes = Utils.copyList(builder.commonPrefixes);
        this.currentPath = builder.currentPath;
        this.secrets = Utils.copyList(builder.secrets);
        this.total = builder.total;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ListSecretsResponse}.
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
        builder.commonPrefixes = Utils.mutableList(commonPrefixes);
        builder.currentPath = currentPath;
        builder.secrets = Utils.mutableList(secrets);
        builder.total = total;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Immediate sub-directory names under <code>current_path</code> (single-level listings only).
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> commonPrefixes() {
        return Optional.ofNullable(commonPrefixes);
    }

    /**
     * The prefix the server used to compute this listing (echoed back for the UI).
     *
     * @return the value, never null
     */
    public String currentPath() {
        return Utils.required(currentPath, "current_path");
    }

    /**
     * The {@code secrets} property.
     *
     * @return the value, never null
     */
    public List<SecretMetadataResponse> secrets() {
        return Utils.required(secrets, "secrets");
    }

    /**
     * Total number of secrets matching the filter, ignoring pagination.
     *
     * @return the value, never null
     */
    public Long total() {
        return Utils.required(total, "total");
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
        ListSecretsResponse that = (ListSecretsResponse) o;
        return Objects.equals(commonPrefixes, that.commonPrefixes)
                && Objects.equals(currentPath, that.currentPath)
                && Objects.equals(secrets, that.secrets)
                && Objects.equals(total, that.total)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(commonPrefixes, currentPath, secrets, total, additionalProperties);
    }

    @Override
    public String toString() {
        return "ListSecretsResponse{"
                + "commonPrefixes="
                + commonPrefixes
                + ", currentPath="
                + currentPath
                + ", secrets="
                + secrets
                + ", total="
                + total
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ListSecretsResponse}. */
    public static final class Builder {
        private List<String> commonPrefixes;
        private String currentPath;
        private List<SecretMetadataResponse> secrets;
        private Long total;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Immediate sub-directory names under <code>current_path</code> (single-level listings
         * only).
         *
         * @param commonPrefixes the value
         * @return this builder
         */
        public Builder commonPrefixes(List<String> commonPrefixes) {
            this.commonPrefixes = Utils.mutableList(commonPrefixes);
            return this;
        }

        /**
         * Adds an item to {@code common_prefixes}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addCommonPrefixesItem(String item) {
            if (this.commonPrefixes == null) {
                this.commonPrefixes = new ArrayList<>();
            }
            this.commonPrefixes.add(item);
            return this;
        }

        /**
         * The prefix the server used to compute this listing (echoed back for the UI).
         *
         * @param currentPath the value
         * @return this builder
         */
        public Builder currentPath(String currentPath) {
            this.currentPath = currentPath;
            return this;
        }

        /**
         * The {@code secrets} property.
         *
         * @param secrets the value
         * @return this builder
         */
        public Builder secrets(List<SecretMetadataResponse> secrets) {
            this.secrets = Utils.mutableList(secrets);
            return this;
        }

        /**
         * Adds an item to {@code secrets}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addSecretsItem(SecretMetadataResponse item) {
            if (this.secrets == null) {
                this.secrets = new ArrayList<>();
            }
            this.secrets.add(item);
            return this;
        }

        /**
         * Total number of secrets matching the filter, ignoring pagination.
         *
         * @param total the value
         * @return this builder
         */
        public Builder total(Long total) {
            this.total = total;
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
         * The {@code ListSecretsResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ListSecretsResponse build() {
            Utils.checkRequired(currentPath, "current_path");
            Utils.checkRequired(secrets, "secrets");
            Utils.checkRequired(total, "total");
            return new ListSecretsResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code ListSecretsResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ListSecretsResponse fromJson(String json) {
        return Utils.parse(json, ListSecretsResponse.class);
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
