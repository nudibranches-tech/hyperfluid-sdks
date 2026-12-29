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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateRegistryProxyRequestBody {
    @JsonProperty("credentials_secret")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> credentialsSecret = JsonField.missing();

    @JsonProperty("egress")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<WorkloadEgress> egress = JsonField.missing();

    @JsonProperty("mirror")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<MirrorBody> mirror = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("outbound_no_proxy")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> outboundNoProxy = JsonField.missing();

    @JsonProperty("outbound_proxy_url")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> outboundProxyUrl = JsonField.missing();

    @JsonProperty("remote_url")
    private String remoteUrl;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateRegistryProxyRequestBody() {}

    private CreateRegistryProxyRequestBody(Builder builder) {
        this.credentialsSecret = builder.credentialsSecret;
        this.egress = builder.egress;
        this.mirror = builder.mirror;
        this.name = builder.name;
        this.outboundNoProxy = builder.outboundNoProxy;
        this.outboundProxyUrl = builder.outboundProxyUrl;
        this.remoteUrl = builder.remoteUrl;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateRegistryProxyRequestBody}.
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
        builder.credentialsSecret = credentialsSecret;
        builder.egress = egress;
        builder.mirror = mirror;
        builder.name = name;
        builder.outboundNoProxy = outboundNoProxy;
        builder.outboundProxyUrl = outboundProxyUrl;
        builder.remoteUrl = remoteUrl;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Name of a secret of the organization's secret manager holding the upstream credentials: a
     * <code>json</code> secret <code>{"username": …, "password": …}</code>. The caller must be
     * allowed to read it, and the upstream must be <code>https://</code>. Absent: anonymous pulls.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> credentialsSecret() {
        return credentialsSecret.asOptional();
    }

    /**
     * The {@code egress} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<WorkloadEgress> egress() {
        return egress.asOptional();
    }

    /**
     * The {@code mirror} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<MirrorBody> mirror() {
        return mirror.asOptional();
    }

    /**
     * Slug of the upstream within this registry (<code>dockerhub</code>, <code>ghcr</code>): the
     * proxy is served under <code>…/proxy-&lt;name&gt;/</code>. Lowercase DNS label, at most 32
     * characters, immutable.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code outbound_no_proxy} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> outboundNoProxy() {
        return outboundNoProxy.asOptional();
    }

    /**
     * The site's outbound HTTP proxy, <code>http(s)://host:port</code>, no credentials.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> outboundProxyUrl() {
        return outboundProxyUrl.asOptional();
    }

    /**
     * <code>https://</code> URL of the upstream registry API (<code>https://registry-1.docker.io
     * </code>).
     *
     * @return the value, never null
     */
    public String remoteUrl() {
        return Utils.required(remoteUrl, "remote_url");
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
        CreateRegistryProxyRequestBody that = (CreateRegistryProxyRequestBody) o;
        return Objects.equals(credentialsSecret, that.credentialsSecret)
                && Objects.equals(egress, that.egress)
                && Objects.equals(mirror, that.mirror)
                && Objects.equals(name, that.name)
                && Objects.equals(outboundNoProxy, that.outboundNoProxy)
                && Objects.equals(outboundProxyUrl, that.outboundProxyUrl)
                && Objects.equals(remoteUrl, that.remoteUrl)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                credentialsSecret,
                egress,
                mirror,
                name,
                outboundNoProxy,
                outboundProxyUrl,
                remoteUrl,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateRegistryProxyRequestBody{"
                + "credentialsSecret="
                + credentialsSecret
                + ", egress="
                + egress
                + ", mirror="
                + mirror
                + ", name="
                + name
                + ", outboundNoProxy="
                + outboundNoProxy
                + ", outboundProxyUrl="
                + outboundProxyUrl
                + ", remoteUrl="
                + remoteUrl
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateRegistryProxyRequestBody}. */
    public static final class Builder {
        private JsonField<String> credentialsSecret = JsonField.missing();
        private JsonField<WorkloadEgress> egress = JsonField.missing();
        private JsonField<MirrorBody> mirror = JsonField.missing();
        private String name;
        private JsonField<String> outboundNoProxy = JsonField.missing();
        private JsonField<String> outboundProxyUrl = JsonField.missing();
        private String remoteUrl;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Name of a secret of the organization's secret manager holding the upstream credentials: a
         * <code>json</code> secret <code>{"username": …, "password": …}</code>. The caller must be
         * allowed to read it, and the upstream must be <code>https://</code>. Absent: anonymous
         * pulls.
         *
         * @param credentialsSecret the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder credentialsSecret(String credentialsSecret) {
            this.credentialsSecret = JsonField.ofNullable(credentialsSecret);
            return this;
        }

        /**
         * The {@code egress} property.
         *
         * @param egress the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder egress(WorkloadEgress egress) {
            this.egress = JsonField.ofNullable(egress);
            return this;
        }

        /**
         * The {@code mirror} property.
         *
         * @param mirror the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder mirror(MirrorBody mirror) {
            this.mirror = JsonField.ofNullable(mirror);
            return this;
        }

        /**
         * Slug of the upstream within this registry (<code>dockerhub</code>, <code>ghcr</code>):
         * the proxy is served under <code>…/proxy-&lt;name&gt;/</code>. Lowercase DNS label, at
         * most 32 characters, immutable.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code outbound_no_proxy} property.
         *
         * @param outboundNoProxy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder outboundNoProxy(String outboundNoProxy) {
            this.outboundNoProxy = JsonField.ofNullable(outboundNoProxy);
            return this;
        }

        /**
         * The site's outbound HTTP proxy, <code>http(s)://host:port</code>, no credentials.
         *
         * @param outboundProxyUrl the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder outboundProxyUrl(String outboundProxyUrl) {
            this.outboundProxyUrl = JsonField.ofNullable(outboundProxyUrl);
            return this;
        }

        /**
         * <code>https://</code> URL of the upstream registry API (<code>
         * https://registry-1.docker.io</code>).
         *
         * @param remoteUrl the value
         * @return this builder
         */
        public Builder remoteUrl(String remoteUrl) {
            this.remoteUrl = remoteUrl;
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
         * The {@code CreateRegistryProxyRequestBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateRegistryProxyRequestBody build() {
            Utils.checkRequired(name, "name");
            Utils.checkRequired(remoteUrl, "remote_url");
            return new CreateRegistryProxyRequestBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateRegistryProxyRequestBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateRegistryProxyRequestBody fromJson(String json) {
        return Utils.parse(json, CreateRegistryProxyRequestBody.class);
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
