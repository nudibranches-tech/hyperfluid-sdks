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
public final class RegistryProxyResponse {
    @JsonProperty("credentials_secret")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> credentialsSecret = JsonField.missing();

    @JsonProperty("egress")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<WorkloadEgress> egress = JsonField.missing();

    @JsonProperty("egress_status")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<WorkloadEgressStatus> egressStatus = JsonField.missing();

    @JsonProperty("message")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> message = JsonField.missing();

    @JsonProperty("mirror")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<MirrorStateResponse> mirror = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("outbound_proxy_url")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> outboundProxyUrl = JsonField.missing();

    @JsonProperty("pull_prefix")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> pullPrefix = JsonField.missing();

    @JsonProperty("ready")
    private Boolean ready;

    @JsonProperty("reference_host")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> referenceHost = JsonField.missing();

    @JsonProperty("remote_url")
    private String remoteUrl;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RegistryProxyResponse() {}

    private RegistryProxyResponse(Builder builder) {
        this.credentialsSecret = builder.credentialsSecret;
        this.egress = builder.egress;
        this.egressStatus = builder.egressStatus;
        this.message = builder.message;
        this.mirror = builder.mirror;
        this.name = builder.name;
        this.outboundProxyUrl = builder.outboundProxyUrl;
        this.pullPrefix = builder.pullPrefix;
        this.ready = builder.ready;
        this.referenceHost = builder.referenceHost;
        this.remoteUrl = builder.remoteUrl;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RegistryProxyResponse}.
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
        builder.egressStatus = egressStatus;
        builder.message = message;
        builder.mirror = mirror;
        builder.name = name;
        builder.outboundProxyUrl = outboundProxyUrl;
        builder.pullPrefix = pullPrefix;
        builder.ready = ready;
        builder.referenceHost = referenceHost;
        builder.remoteUrl = remoteUrl;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code credentials_secret} property.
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
     * The {@code egress_status} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<WorkloadEgressStatus> egressStatus() {
        return egressStatus.asOptional();
    }

    /**
     * Why the proxy is not ready, or its last status message.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> message() {
        return message.asOptional();
    }

    /**
     * The {@code mirror} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<MirrorStateResponse> mirror() {
        return mirror.asOptional();
    }

    /**
     * The upstream slug, the key of every proxy route.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code outbound_proxy_url} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> outboundProxyUrl() {
        return outboundProxyUrl.asOptional();
    }

    /**
     * The reference prefix clients pull through, once the proxy is ready: <code>
     * &lt;org&gt;.rg.&lt;base&gt;/&lt;harbor&gt;/proxy-&lt;name&gt;/</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> pullPrefix() {
        return pullPrefix.asOptional();
    }

    /**
     * The {@code ready} property.
     *
     * @return the value, never null
     */
    public Boolean ready() {
        return Utils.required(ready, "ready");
    }

    /**
     * Host the upstream's images are named with (<code>docker.io</code>), once the proxy is ready.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> referenceHost() {
        return referenceHost.asOptional();
    }

    /**
     * The {@code remote_url} property.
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
        RegistryProxyResponse that = (RegistryProxyResponse) o;
        return Objects.equals(credentialsSecret, that.credentialsSecret)
                && Objects.equals(egress, that.egress)
                && Objects.equals(egressStatus, that.egressStatus)
                && Objects.equals(message, that.message)
                && Objects.equals(mirror, that.mirror)
                && Objects.equals(name, that.name)
                && Objects.equals(outboundProxyUrl, that.outboundProxyUrl)
                && Objects.equals(pullPrefix, that.pullPrefix)
                && Objects.equals(ready, that.ready)
                && Objects.equals(referenceHost, that.referenceHost)
                && Objects.equals(remoteUrl, that.remoteUrl)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                credentialsSecret,
                egress,
                egressStatus,
                message,
                mirror,
                name,
                outboundProxyUrl,
                pullPrefix,
                ready,
                referenceHost,
                remoteUrl,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "RegistryProxyResponse{"
                + "credentialsSecret="
                + credentialsSecret
                + ", egress="
                + egress
                + ", egressStatus="
                + egressStatus
                + ", message="
                + message
                + ", mirror="
                + mirror
                + ", name="
                + name
                + ", outboundProxyUrl="
                + outboundProxyUrl
                + ", pullPrefix="
                + pullPrefix
                + ", ready="
                + ready
                + ", referenceHost="
                + referenceHost
                + ", remoteUrl="
                + remoteUrl
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RegistryProxyResponse}. */
    public static final class Builder {
        private JsonField<String> credentialsSecret = JsonField.missing();
        private JsonField<WorkloadEgress> egress = JsonField.missing();
        private JsonField<WorkloadEgressStatus> egressStatus = JsonField.missing();
        private JsonField<String> message = JsonField.missing();
        private JsonField<MirrorStateResponse> mirror = JsonField.missing();
        private String name;
        private JsonField<String> outboundProxyUrl = JsonField.missing();
        private JsonField<String> pullPrefix = JsonField.missing();
        private Boolean ready;
        private JsonField<String> referenceHost = JsonField.missing();
        private String remoteUrl;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code credentials_secret} property.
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
         * The {@code egress_status} property.
         *
         * @param egressStatus the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder egressStatus(WorkloadEgressStatus egressStatus) {
            this.egressStatus = JsonField.ofNullable(egressStatus);
            return this;
        }

        /**
         * Why the proxy is not ready, or its last status message.
         *
         * @param message the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder message(String message) {
            this.message = JsonField.ofNullable(message);
            return this;
        }

        /**
         * The {@code mirror} property.
         *
         * @param mirror the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder mirror(MirrorStateResponse mirror) {
            this.mirror = JsonField.ofNullable(mirror);
            return this;
        }

        /**
         * The upstream slug, the key of every proxy route.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code outbound_proxy_url} property.
         *
         * @param outboundProxyUrl the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder outboundProxyUrl(String outboundProxyUrl) {
            this.outboundProxyUrl = JsonField.ofNullable(outboundProxyUrl);
            return this;
        }

        /**
         * The reference prefix clients pull through, once the proxy is ready: <code>
         * &lt;org&gt;.rg.&lt;base&gt;/&lt;harbor&gt;/proxy-&lt;name&gt;/</code>.
         *
         * @param pullPrefix the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder pullPrefix(String pullPrefix) {
            this.pullPrefix = JsonField.ofNullable(pullPrefix);
            return this;
        }

        /**
         * The {@code ready} property.
         *
         * @param ready the value
         * @return this builder
         */
        public Builder ready(Boolean ready) {
            this.ready = ready;
            return this;
        }

        /**
         * Host the upstream's images are named with (<code>docker.io</code>), once the proxy is
         * ready.
         *
         * @param referenceHost the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder referenceHost(String referenceHost) {
            this.referenceHost = JsonField.ofNullable(referenceHost);
            return this;
        }

        /**
         * The {@code remote_url} property.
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
         * The {@code RegistryProxyResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RegistryProxyResponse build() {
            Utils.checkRequired(name, "name");
            Utils.checkRequired(ready, "ready");
            Utils.checkRequired(remoteUrl, "remote_url");
            return new RegistryProxyResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code RegistryProxyResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RegistryProxyResponse fromJson(String json) {
        return Utils.parse(json, RegistryProxyResponse.class);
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
