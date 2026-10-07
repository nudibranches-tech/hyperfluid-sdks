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
public final class SignComputeDockSshKeyResponse {
    @JsonProperty("certificate")
    private String certificate;

    @JsonProperty("principal")
    private String principal;

    @JsonProperty("ttl_seconds")
    private Integer ttlSeconds;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SignComputeDockSshKeyResponse() {}

    private SignComputeDockSshKeyResponse(Builder builder) {
        this.certificate = builder.certificate;
        this.principal = builder.principal;
        this.ttlSeconds = builder.ttlSeconds;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SignComputeDockSshKeyResponse}.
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
        builder.certificate = certificate;
        builder.principal = principal;
        builder.ttlSeconds = ttlSeconds;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The signed OpenSSH user certificate (<code>ssh-...-cert-v01&#64;openssh.com ...</code>), to
     * be written next to the caller's private key as <code>*-cert.pub</code>.
     *
     * @return the value, never null
     */
    public String certificate() {
        return Utils.required(certificate, "certificate");
    }

    /**
     * The single principal the certificate is valid for — derived from the authenticated caller,
     * never from the request.
     *
     * @return the value, never null
     */
    public String principal() {
        return Utils.required(principal, "principal");
    }

    /**
     * Certificate lifetime in seconds (3h). The certificate cannot be renewed.
     *
     * @return the value, never null
     */
    public Integer ttlSeconds() {
        return Utils.required(ttlSeconds, "ttl_seconds");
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
        SignComputeDockSshKeyResponse that = (SignComputeDockSshKeyResponse) o;
        return Objects.equals(certificate, that.certificate)
                && Objects.equals(principal, that.principal)
                && Objects.equals(ttlSeconds, that.ttlSeconds)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(certificate, principal, ttlSeconds, additionalProperties);
    }

    @Override
    public String toString() {
        return "SignComputeDockSshKeyResponse{"
                + "certificate="
                + certificate
                + ", principal="
                + principal
                + ", ttlSeconds="
                + ttlSeconds
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SignComputeDockSshKeyResponse}. */
    public static final class Builder {
        private String certificate;
        private String principal;
        private Integer ttlSeconds;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The signed OpenSSH user certificate (<code>ssh-...-cert-v01&#64;openssh.com ...</code>),
         * to be written next to the caller's private key as <code>*-cert.pub</code>.
         *
         * @param certificate the value
         * @return this builder
         */
        public Builder certificate(String certificate) {
            this.certificate = certificate;
            return this;
        }

        /**
         * The single principal the certificate is valid for — derived from the authenticated
         * caller, never from the request.
         *
         * @param principal the value
         * @return this builder
         */
        public Builder principal(String principal) {
            this.principal = principal;
            return this;
        }

        /**
         * Certificate lifetime in seconds (3h). The certificate cannot be renewed.
         *
         * @param ttlSeconds the value
         * @return this builder
         */
        public Builder ttlSeconds(Integer ttlSeconds) {
            this.ttlSeconds = ttlSeconds;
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
         * The {@code SignComputeDockSshKeyResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SignComputeDockSshKeyResponse build() {
            Utils.checkRequired(certificate, "certificate");
            Utils.checkRequired(principal, "principal");
            Utils.checkRequired(ttlSeconds, "ttl_seconds");
            return new SignComputeDockSshKeyResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code SignComputeDockSshKeyResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SignComputeDockSshKeyResponse fromJson(String json) {
        return Utils.parse(json, SignComputeDockSshKeyResponse.class);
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
