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
 * Bifrost connection endpoints, resolved from the console's configured Bifrost addresses (the
 * external REST URL and pgwire endpoint).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class BifrostInfoResponse {
    @JsonProperty("graphql_url_template")
    private String graphqlUrlTemplate;

    @JsonProperty("pgwire_endpoint")
    private String pgwireEndpoint;

    @JsonProperty("rest_url")
    private String restUrl;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private BifrostInfoResponse() {}

    private BifrostInfoResponse(Builder builder) {
        this.graphqlUrlTemplate = builder.graphqlUrlTemplate;
        this.pgwireEndpoint = builder.pgwireEndpoint;
        this.restUrl = builder.restUrl;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code BifrostInfoResponse}.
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
        builder.graphqlUrlTemplate = graphqlUrlTemplate;
        builder.pgwireEndpoint = pgwireEndpoint;
        builder.restUrl = restUrl;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * GraphQL URL template — substitute a DataDock id for <code>{data_dock_id}</code>.
     *
     * @return the value, never null
     */
    public String graphqlUrlTemplate() {
        return Utils.required(graphqlUrlTemplate, "graphql_url_template");
    }

    /**
     * PostgreSQL wire-protocol endpoint as <code>host:port</code>.
     *
     * @return the value, never null
     */
    public String pgwireEndpoint() {
        return Utils.required(pgwireEndpoint, "pgwire_endpoint");
    }

    /**
     * REST / OpenAPI base URL (e.g. <code>https://bifrost.example.com</code>).
     *
     * @return the value, never null
     */
    public String restUrl() {
        return Utils.required(restUrl, "rest_url");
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
        BifrostInfoResponse that = (BifrostInfoResponse) o;
        return Objects.equals(graphqlUrlTemplate, that.graphqlUrlTemplate)
                && Objects.equals(pgwireEndpoint, that.pgwireEndpoint)
                && Objects.equals(restUrl, that.restUrl)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(graphqlUrlTemplate, pgwireEndpoint, restUrl, additionalProperties);
    }

    @Override
    public String toString() {
        return "BifrostInfoResponse{"
                + "graphqlUrlTemplate="
                + graphqlUrlTemplate
                + ", pgwireEndpoint="
                + pgwireEndpoint
                + ", restUrl="
                + restUrl
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link BifrostInfoResponse}. */
    public static final class Builder {
        private String graphqlUrlTemplate;
        private String pgwireEndpoint;
        private String restUrl;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * GraphQL URL template — substitute a DataDock id for <code>{data_dock_id}</code>.
         *
         * @param graphqlUrlTemplate the value
         * @return this builder
         */
        public Builder graphqlUrlTemplate(String graphqlUrlTemplate) {
            this.graphqlUrlTemplate = graphqlUrlTemplate;
            return this;
        }

        /**
         * PostgreSQL wire-protocol endpoint as <code>host:port</code>.
         *
         * @param pgwireEndpoint the value
         * @return this builder
         */
        public Builder pgwireEndpoint(String pgwireEndpoint) {
            this.pgwireEndpoint = pgwireEndpoint;
            return this;
        }

        /**
         * REST / OpenAPI base URL (e.g. <code>https://bifrost.example.com</code>).
         *
         * @param restUrl the value
         * @return this builder
         */
        public Builder restUrl(String restUrl) {
            this.restUrl = restUrl;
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
         * The {@code BifrostInfoResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public BifrostInfoResponse build() {
            Utils.checkRequired(graphqlUrlTemplate, "graphql_url_template");
            Utils.checkRequired(pgwireEndpoint, "pgwire_endpoint");
            Utils.checkRequired(restUrl, "rest_url");
            return new BifrostInfoResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code BifrostInfoResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static BifrostInfoResponse fromJson(String json) {
        return Utils.parse(json, BifrostInfoResponse.class);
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
