// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.JsonField;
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

/**
 * A connection to test. Empty: the stored connection. Otherwise the fields given replace the stored
 * ones; the stored token is used only when the address, root path and CA are those it was saved
 * for.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class TestArgocdConnectionRequest {
    @JsonProperty("ca_pem")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> caPem = JsonField.missing();

    @JsonProperty("destination_server")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> destinationServer = JsonField.missing();

    @JsonProperty("project")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> project = JsonField.missing();

    @JsonProperty("token")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> token = JsonField.missing();

    @JsonProperty("url")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> url = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private TestArgocdConnectionRequest() {}

    private TestArgocdConnectionRequest(Builder builder) {
        this.caPem = builder.caPem;
        this.destinationServer = builder.destinationServer;
        this.project = builder.project;
        this.token = builder.token;
        this.url = builder.url;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code TestArgocdConnectionRequest}.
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
        builder.caPem = caPem;
        builder.destinationServer = destinationServer;
        builder.project = project;
        builder.token = token;
        builder.url = url;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code ca_pem} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> caPem() {
        return caPem.asOptional();
    }

    /**
     * The {@code destination_server} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> destinationServer() {
        return destinationServer.asOptional();
    }

    /**
     * The {@code project} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> project() {
        return project.asOptional();
    }

    /**
     * The {@code token} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> token() {
        return token.asOptional();
    }

    /**
     * The {@code url} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> url() {
        return url.asOptional();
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
        TestArgocdConnectionRequest that = (TestArgocdConnectionRequest) o;
        return Objects.equals(caPem, that.caPem)
                && Objects.equals(destinationServer, that.destinationServer)
                && Objects.equals(project, that.project)
                && Objects.equals(token, that.token)
                && Objects.equals(url, that.url)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(caPem, destinationServer, project, token, url, additionalProperties);
    }

    @Override
    public String toString() {
        return "TestArgocdConnectionRequest{"
                + "caPem="
                + caPem
                + ", destinationServer="
                + destinationServer
                + ", project="
                + project
                + ", token="
                + token
                + ", url="
                + url
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link TestArgocdConnectionRequest}. */
    public static final class Builder {
        private JsonField<String> caPem = JsonField.missing();
        private JsonField<String> destinationServer = JsonField.missing();
        private JsonField<String> project = JsonField.missing();
        private JsonField<String> token = JsonField.missing();
        private JsonField<String> url = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code ca_pem} property.
         *
         * @param caPem the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder caPem(String caPem) {
            this.caPem = JsonField.ofNullable(caPem);
            return this;
        }

        /**
         * The {@code destination_server} property.
         *
         * @param destinationServer the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder destinationServer(String destinationServer) {
            this.destinationServer = JsonField.ofNullable(destinationServer);
            return this;
        }

        /**
         * The {@code project} property.
         *
         * @param project the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder project(String project) {
            this.project = JsonField.ofNullable(project);
            return this;
        }

        /**
         * The {@code token} property.
         *
         * @param token the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder token(String token) {
            this.token = JsonField.ofNullable(token);
            return this;
        }

        /**
         * The {@code url} property.
         *
         * @param url the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder url(String url) {
            this.url = JsonField.ofNullable(url);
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
         * The {@code TestArgocdConnectionRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public TestArgocdConnectionRequest build() {
            return new TestArgocdConnectionRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code TestArgocdConnectionRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static TestArgocdConnectionRequest fromJson(String json) {
        return Utils.parse(json, TestArgocdConnectionRequest.class);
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
