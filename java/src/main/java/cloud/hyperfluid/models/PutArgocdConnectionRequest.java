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
 * The connection to save. <code>token</code> and <code>ca_pem</code> are write-only: the API never
 * returns them. A token is required when the address, root path or CA changes: the stored one only
 * goes to the Argo CD it was saved for.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PutArgocdConnectionRequest {
    @JsonProperty("ca_pem")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> caPem = JsonField.missing();

    @JsonProperty("destination_server")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> destinationServer = JsonField.missing();

    @JsonProperty("project")
    private String project;

    @JsonProperty("token")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> token = JsonField.missing();

    @JsonProperty("url")
    private String url;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PutArgocdConnectionRequest() {}

    private PutArgocdConnectionRequest(Builder builder) {
        this.caPem = builder.caPem;
        this.destinationServer = builder.destinationServer;
        this.project = builder.project;
        this.token = builder.token;
        this.url = builder.url;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PutArgocdConnectionRequest}.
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
     * PEM certificates added to the roots the console trusts for this Argo CD (at most 16 KiB).
     * Omitted: the stored CA is kept while the address is unchanged; an empty string removes it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> caPem() {
        return caPem.asOptional();
    }

    /**
     * The cluster the applications deploy to, as Argo CD names it (a server URL or a cluster name).
     * Unset: Argo CD's own cluster, <code>in-cluster</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> destinationServer() {
        return destinationServer.asOptional();
    }

    /**
     * The AppProject the token is scoped to.
     *
     * @return the value, never null
     */
    public String project() {
        return Utils.required(project, "project");
    }

    /**
     * The project role token. Omitted: the stored token is kept.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> token() {
        return token.asOptional();
    }

    /**
     * <code>https://host[:port][/rootpath]</code>, a DNS name.
     *
     * @return the value, never null
     */
    public String url() {
        return Utils.required(url, "url");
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
        PutArgocdConnectionRequest that = (PutArgocdConnectionRequest) o;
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
        return "PutArgocdConnectionRequest{"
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

    /** Builds {@link PutArgocdConnectionRequest}. */
    public static final class Builder {
        private JsonField<String> caPem = JsonField.missing();
        private JsonField<String> destinationServer = JsonField.missing();
        private String project;
        private JsonField<String> token = JsonField.missing();
        private String url;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * PEM certificates added to the roots the console trusts for this Argo CD (at most 16 KiB).
         * Omitted: the stored CA is kept while the address is unchanged; an empty string removes
         * it.
         *
         * @param caPem the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder caPem(String caPem) {
            this.caPem = JsonField.ofNullable(caPem);
            return this;
        }

        /**
         * The cluster the applications deploy to, as Argo CD names it (a server URL or a cluster
         * name). Unset: Argo CD's own cluster, <code>in-cluster</code>.
         *
         * @param destinationServer the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder destinationServer(String destinationServer) {
            this.destinationServer = JsonField.ofNullable(destinationServer);
            return this;
        }

        /**
         * The AppProject the token is scoped to.
         *
         * @param project the value
         * @return this builder
         */
        public Builder project(String project) {
            this.project = project;
            return this;
        }

        /**
         * The project role token. Omitted: the stored token is kept.
         *
         * @param token the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder token(String token) {
            this.token = JsonField.ofNullable(token);
            return this;
        }

        /**
         * <code>https://host[:port][/rootpath]</code>, a DNS name.
         *
         * @param url the value
         * @return this builder
         */
        public Builder url(String url) {
            this.url = url;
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
         * The {@code PutArgocdConnectionRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PutArgocdConnectionRequest build() {
            Utils.checkRequired(project, "project");
            Utils.checkRequired(url, "url");
            return new PutArgocdConnectionRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code PutArgocdConnectionRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PutArgocdConnectionRequest fromJson(String json) {
        return Utils.parse(json, PutArgocdConnectionRequest.class);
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
