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
 * Where the platform serves an app of a given name in a given harbor.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ContainerAppPlatformUrlResponse {
    @JsonProperty("fqdn")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> fqdn = JsonField.missing();

    @JsonProperty("host")
    private String host;

    @JsonProperty("url")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> url = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ContainerAppPlatformUrlResponse() {}

    private ContainerAppPlatformUrlResponse(Builder builder) {
        this.fqdn = builder.fqdn;
        this.host = builder.host;
        this.url = builder.url;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ContainerAppPlatformUrlResponse}.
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
        builder.fqdn = fqdn;
        builder.host = host;
        builder.url = url;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The hostname under the platform apps base domain. <code>None</code> when the platform has not
     * published its apps base domain to the console: the app still gets a platform route, but its
     * name is only known once the operator reports it in <code>status.endpoint</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> fqdn() {
        return fqdn.asOptional();
    }

    /**
     * The <code>spec.network.host</code> label the app would be created with.
     *
     * @return the value, never null
     */
    public String host() {
        return Utils.required(host, "host");
    }

    /**
     * <code>https://&lt;fqdn&gt;</code> — the URL the app answers on with no custom domain. <code>
     * None</code> iff <code>fqdn</code> is.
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
        ContainerAppPlatformUrlResponse that = (ContainerAppPlatformUrlResponse) o;
        return Objects.equals(fqdn, that.fqdn)
                && Objects.equals(host, that.host)
                && Objects.equals(url, that.url)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fqdn, host, url, additionalProperties);
    }

    @Override
    public String toString() {
        return "ContainerAppPlatformUrlResponse{"
                + "fqdn="
                + fqdn
                + ", host="
                + host
                + ", url="
                + url
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ContainerAppPlatformUrlResponse}. */
    public static final class Builder {
        private JsonField<String> fqdn = JsonField.missing();
        private String host;
        private JsonField<String> url = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The hostname under the platform apps base domain. <code>None</code> when the platform has
         * not published its apps base domain to the console: the app still gets a platform route,
         * but its name is only known once the operator reports it in <code>status.endpoint</code>.
         *
         * @param fqdn the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder fqdn(String fqdn) {
            this.fqdn = JsonField.ofNullable(fqdn);
            return this;
        }

        /**
         * The <code>spec.network.host</code> label the app would be created with.
         *
         * @param host the value
         * @return this builder
         */
        public Builder host(String host) {
            this.host = host;
            return this;
        }

        /**
         * <code>https://&lt;fqdn&gt;</code> — the URL the app answers on with no custom domain.
         * <code>None</code> iff <code>fqdn</code> is.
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
         * The {@code ContainerAppPlatformUrlResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ContainerAppPlatformUrlResponse build() {
            Utils.checkRequired(host, "host");
            return new ContainerAppPlatformUrlResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code ContainerAppPlatformUrlResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ContainerAppPlatformUrlResponse fromJson(String json) {
        return Utils.parse(json, ContainerAppPlatformUrlResponse.class);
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
