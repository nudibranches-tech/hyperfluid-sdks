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
public final class BifrostFeatureStatusResponse {
    @JsonProperty("full_text_search_enabled")
    private Boolean fullTextSearchEnabled;

    @JsonProperty("graphql_enabled")
    private Boolean graphqlEnabled;

    @JsonProperty("mcp_enabled")
    private Boolean mcpEnabled;

    @JsonProperty("openapi_enabled")
    private Boolean openapiEnabled;

    @JsonProperty("postgresql_enabled")
    private Boolean postgresqlEnabled;

    @JsonProperty("vector_search_enabled")
    private Boolean vectorSearchEnabled;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private BifrostFeatureStatusResponse() {}

    private BifrostFeatureStatusResponse(Builder builder) {
        this.fullTextSearchEnabled = builder.fullTextSearchEnabled;
        this.graphqlEnabled = builder.graphqlEnabled;
        this.mcpEnabled = builder.mcpEnabled;
        this.openapiEnabled = builder.openapiEnabled;
        this.postgresqlEnabled = builder.postgresqlEnabled;
        this.vectorSearchEnabled = builder.vectorSearchEnabled;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code BifrostFeatureStatusResponse}.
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
        builder.fullTextSearchEnabled = fullTextSearchEnabled;
        builder.graphqlEnabled = graphqlEnabled;
        builder.mcpEnabled = mcpEnabled;
        builder.openapiEnabled = openapiEnabled;
        builder.postgresqlEnabled = postgresqlEnabled;
        builder.vectorSearchEnabled = vectorSearchEnabled;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code full_text_search_enabled} property.
     *
     * @return the value, never null
     */
    public Boolean fullTextSearchEnabled() {
        return Utils.required(fullTextSearchEnabled, "full_text_search_enabled");
    }

    /**
     * The {@code graphql_enabled} property.
     *
     * @return the value, never null
     */
    public Boolean graphqlEnabled() {
        return Utils.required(graphqlEnabled, "graphql_enabled");
    }

    /**
     * The {@code mcp_enabled} property.
     *
     * @return the value, never null
     */
    public Boolean mcpEnabled() {
        return Utils.required(mcpEnabled, "mcp_enabled");
    }

    /**
     * The {@code openapi_enabled} property.
     *
     * @return the value, never null
     */
    public Boolean openapiEnabled() {
        return Utils.required(openapiEnabled, "openapi_enabled");
    }

    /**
     * The {@code postgresql_enabled} property.
     *
     * @return the value, never null
     */
    public Boolean postgresqlEnabled() {
        return Utils.required(postgresqlEnabled, "postgresql_enabled");
    }

    /**
     * The {@code vector_search_enabled} property.
     *
     * @return the value, never null
     */
    public Boolean vectorSearchEnabled() {
        return Utils.required(vectorSearchEnabled, "vector_search_enabled");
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
        BifrostFeatureStatusResponse that = (BifrostFeatureStatusResponse) o;
        return Objects.equals(fullTextSearchEnabled, that.fullTextSearchEnabled)
                && Objects.equals(graphqlEnabled, that.graphqlEnabled)
                && Objects.equals(mcpEnabled, that.mcpEnabled)
                && Objects.equals(openapiEnabled, that.openapiEnabled)
                && Objects.equals(postgresqlEnabled, that.postgresqlEnabled)
                && Objects.equals(vectorSearchEnabled, that.vectorSearchEnabled)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                fullTextSearchEnabled,
                graphqlEnabled,
                mcpEnabled,
                openapiEnabled,
                postgresqlEnabled,
                vectorSearchEnabled,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "BifrostFeatureStatusResponse{"
                + "fullTextSearchEnabled="
                + fullTextSearchEnabled
                + ", graphqlEnabled="
                + graphqlEnabled
                + ", mcpEnabled="
                + mcpEnabled
                + ", openapiEnabled="
                + openapiEnabled
                + ", postgresqlEnabled="
                + postgresqlEnabled
                + ", vectorSearchEnabled="
                + vectorSearchEnabled
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link BifrostFeatureStatusResponse}. */
    public static final class Builder {
        private Boolean fullTextSearchEnabled;
        private Boolean graphqlEnabled;
        private Boolean mcpEnabled;
        private Boolean openapiEnabled;
        private Boolean postgresqlEnabled;
        private Boolean vectorSearchEnabled;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code full_text_search_enabled} property.
         *
         * @param fullTextSearchEnabled the value
         * @return this builder
         */
        public Builder fullTextSearchEnabled(Boolean fullTextSearchEnabled) {
            this.fullTextSearchEnabled = fullTextSearchEnabled;
            return this;
        }

        /**
         * The {@code graphql_enabled} property.
         *
         * @param graphqlEnabled the value
         * @return this builder
         */
        public Builder graphqlEnabled(Boolean graphqlEnabled) {
            this.graphqlEnabled = graphqlEnabled;
            return this;
        }

        /**
         * The {@code mcp_enabled} property.
         *
         * @param mcpEnabled the value
         * @return this builder
         */
        public Builder mcpEnabled(Boolean mcpEnabled) {
            this.mcpEnabled = mcpEnabled;
            return this;
        }

        /**
         * The {@code openapi_enabled} property.
         *
         * @param openapiEnabled the value
         * @return this builder
         */
        public Builder openapiEnabled(Boolean openapiEnabled) {
            this.openapiEnabled = openapiEnabled;
            return this;
        }

        /**
         * The {@code postgresql_enabled} property.
         *
         * @param postgresqlEnabled the value
         * @return this builder
         */
        public Builder postgresqlEnabled(Boolean postgresqlEnabled) {
            this.postgresqlEnabled = postgresqlEnabled;
            return this;
        }

        /**
         * The {@code vector_search_enabled} property.
         *
         * @param vectorSearchEnabled the value
         * @return this builder
         */
        public Builder vectorSearchEnabled(Boolean vectorSearchEnabled) {
            this.vectorSearchEnabled = vectorSearchEnabled;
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
         * The {@code BifrostFeatureStatusResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public BifrostFeatureStatusResponse build() {
            Utils.checkRequired(fullTextSearchEnabled, "full_text_search_enabled");
            Utils.checkRequired(graphqlEnabled, "graphql_enabled");
            Utils.checkRequired(mcpEnabled, "mcp_enabled");
            Utils.checkRequired(openapiEnabled, "openapi_enabled");
            Utils.checkRequired(postgresqlEnabled, "postgresql_enabled");
            Utils.checkRequired(vectorSearchEnabled, "vector_search_enabled");
            return new BifrostFeatureStatusResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code BifrostFeatureStatusResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static BifrostFeatureStatusResponse fromJson(String json) {
        return Utils.parse(json, BifrostFeatureStatusResponse.class);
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
