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
 * The body of <code>POST …/bluewarp-sessions</code>. The two names are read as text so a value
 * outside the enums answers its pinned code (<code>DESKTOP_CLIENT_UNSUPPORTED</code>, <code>
 * DESKTOP_KEY_INVALID</code>) at its place in the check order.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class OpenVirtualDesktopBluewarpSessionBody {
    @JsonProperty("client")
    private BluewarpClientKind client;

    @JsonProperty("key_algorithm")
    private BluewarpKeyAlgorithm keyAlgorithm;

    @JsonProperty("key_thumbprint")
    private String keyThumbprint;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private OpenVirtualDesktopBluewarpSessionBody() {}

    private OpenVirtualDesktopBluewarpSessionBody(Builder builder) {
        this.client = builder.client;
        this.keyAlgorithm = builder.keyAlgorithm;
        this.keyThumbprint = builder.keyThumbprint;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code OpenVirtualDesktopBluewarpSessionBody}.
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
        builder.client = client;
        builder.keyAlgorithm = keyAlgorithm;
        builder.keyThumbprint = keyThumbprint;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code client} property.
     *
     * @return the value, never null
     */
    public BluewarpClientKind client() {
        return Utils.required(client, "client");
    }

    /**
     * The {@code key_algorithm} property.
     *
     * @return the value, never null
     */
    public BluewarpKeyAlgorithm keyAlgorithm() {
        return Utils.required(keyAlgorithm, "key_algorithm");
    }

    /**
     * base64url (no padding) of SHA-256 of the raw public key: 43 characters.
     *
     * @return the value, never null
     */
    public String keyThumbprint() {
        return Utils.required(keyThumbprint, "key_thumbprint");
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
        OpenVirtualDesktopBluewarpSessionBody that = (OpenVirtualDesktopBluewarpSessionBody) o;
        return Objects.equals(client, that.client)
                && Objects.equals(keyAlgorithm, that.keyAlgorithm)
                && Objects.equals(keyThumbprint, that.keyThumbprint)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(client, keyAlgorithm, keyThumbprint, additionalProperties);
    }

    @Override
    public String toString() {
        return "OpenVirtualDesktopBluewarpSessionBody{"
                + "client="
                + client
                + ", keyAlgorithm="
                + keyAlgorithm
                + ", keyThumbprint="
                + keyThumbprint
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link OpenVirtualDesktopBluewarpSessionBody}. */
    public static final class Builder {
        private BluewarpClientKind client;
        private BluewarpKeyAlgorithm keyAlgorithm;
        private String keyThumbprint;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code client} property.
         *
         * @param client the value
         * @return this builder
         */
        public Builder client(BluewarpClientKind client) {
            this.client = client;
            return this;
        }

        /**
         * The {@code key_algorithm} property.
         *
         * @param keyAlgorithm the value
         * @return this builder
         */
        public Builder keyAlgorithm(BluewarpKeyAlgorithm keyAlgorithm) {
            this.keyAlgorithm = keyAlgorithm;
            return this;
        }

        /**
         * base64url (no padding) of SHA-256 of the raw public key: 43 characters.
         *
         * @param keyThumbprint the value
         * @return this builder
         */
        public Builder keyThumbprint(String keyThumbprint) {
            this.keyThumbprint = keyThumbprint;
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
         * The {@code OpenVirtualDesktopBluewarpSessionBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public OpenVirtualDesktopBluewarpSessionBody build() {
            Utils.checkRequired(client, "client");
            Utils.checkRequired(keyAlgorithm, "key_algorithm");
            Utils.checkRequired(keyThumbprint, "key_thumbprint");
            return new OpenVirtualDesktopBluewarpSessionBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code OpenVirtualDesktopBluewarpSessionBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static OpenVirtualDesktopBluewarpSessionBody fromJson(String json) {
        return Utils.parse(json, OpenVirtualDesktopBluewarpSessionBody.class);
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
