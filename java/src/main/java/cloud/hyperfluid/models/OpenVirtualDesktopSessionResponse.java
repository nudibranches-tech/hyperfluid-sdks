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

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/**
 * What a browser needs to open a desktop: the one-session credential and a 60-second token. Sent
 * with <code>Cache-Control: no-store</code>; its <code>Debug</code> never prints the token or the
 * password.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class OpenVirtualDesktopSessionResponse {
    @JsonProperty("clipboard")
    private Boolean clipboard;

    @JsonProperty("destination")
    private String destination;

    @JsonProperty("expires_at")
    private OffsetDateTime expiresAt;

    @JsonProperty("file_transfer")
    private Boolean fileTransfer;

    @JsonProperty("gateway_url")
    private String gatewayUrl;

    @JsonProperty("password")
    private String password;

    @JsonProperty("session_expires_at")
    private OffsetDateTime sessionExpiresAt;

    @JsonProperty("session_id")
    private UUID sessionId;

    @JsonProperty("token")
    private String token;

    @JsonProperty("username")
    private String username;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private OpenVirtualDesktopSessionResponse() {}

    private OpenVirtualDesktopSessionResponse(Builder builder) {
        this.clipboard = builder.clipboard;
        this.destination = builder.destination;
        this.expiresAt = builder.expiresAt;
        this.fileTransfer = builder.fileTransfer;
        this.gatewayUrl = builder.gatewayUrl;
        this.password = builder.password;
        this.sessionExpiresAt = builder.sessionExpiresAt;
        this.sessionId = builder.sessionId;
        this.token = builder.token;
        this.username = builder.username;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code OpenVirtualDesktopSessionResponse}.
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
        builder.clipboard = clipboard;
        builder.destination = destination;
        builder.expiresAt = expiresAt;
        builder.fileTransfer = fileTransfer;
        builder.gatewayUrl = gatewayUrl;
        builder.password = password;
        builder.sessionExpiresAt = sessionExpiresAt;
        builder.sessionId = sessionId;
        builder.token = token;
        builder.username = username;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code clipboard} property.
     *
     * @return the value, never null
     */
    public Boolean clipboard() {
        return Utils.required(clipboard, "clipboard");
    }

    /**
     * <code>&lt;ClusterIP&gt;:3389</code>: informational, the gateway takes the destination from
     * the token.
     *
     * @return the value, never null
     */
    public String destination() {
        return Utils.required(destination, "destination");
    }

    /**
     * The {@code expires_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime expiresAt() {
        return Utils.required(expiresAt, "expires_at");
    }

    /**
     * The {@code file_transfer} property.
     *
     * @return the value, never null
     */
    public Boolean fileTransfer() {
        return Utils.required(fileTransfer, "file_transfer");
    }

    /**
     * <code>wss://&lt;host&gt;/jet/rdp</code>, where the browser connects.
     *
     * @return the value, never null
     */
    public String gatewayUrl() {
        return Utils.required(gatewayUrl, "gateway_url");
    }

    /**
     * The one-session guest password (ADR-0078 D5).
     *
     * @return the value, never null
     */
    public String password() {
        return Utils.required(password, "password");
    }

    /**
     * The latest instant the gateway keeps the session (<code>jet_ttl</code>).
     *
     * @return the value, never null
     */
    public OffsetDateTime sessionExpiresAt() {
        return Utils.required(sessionExpiresAt, "session_expires_at");
    }

    /**
     * The {@code session_id} property.
     *
     * @return the value, never null
     */
    public UUID sessionId() {
        return Utils.required(sessionId, "session_id");
    }

    /**
     * The association token. Valid for <code>token_ttl_secs</code> (60 s) plus the gateway's clock
     * leeway.
     *
     * @return the value, never null
     */
    public String token() {
        return Utils.required(token, "token");
    }

    /**
     * The guest account to log in as.
     *
     * @return the value, never null
     */
    public String username() {
        return Utils.required(username, "username");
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
        OpenVirtualDesktopSessionResponse that = (OpenVirtualDesktopSessionResponse) o;
        return Objects.equals(clipboard, that.clipboard)
                && Objects.equals(destination, that.destination)
                && Objects.equals(expiresAt, that.expiresAt)
                && Objects.equals(fileTransfer, that.fileTransfer)
                && Objects.equals(gatewayUrl, that.gatewayUrl)
                && Objects.equals(password, that.password)
                && Objects.equals(sessionExpiresAt, that.sessionExpiresAt)
                && Objects.equals(sessionId, that.sessionId)
                && Objects.equals(token, that.token)
                && Objects.equals(username, that.username)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                clipboard,
                destination,
                expiresAt,
                fileTransfer,
                gatewayUrl,
                password,
                sessionExpiresAt,
                sessionId,
                token,
                username,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "OpenVirtualDesktopSessionResponse{"
                + "clipboard="
                + clipboard
                + ", destination="
                + destination
                + ", expiresAt="
                + expiresAt
                + ", fileTransfer="
                + fileTransfer
                + ", gatewayUrl="
                + gatewayUrl
                + ", password="
                + password
                + ", sessionExpiresAt="
                + sessionExpiresAt
                + ", sessionId="
                + sessionId
                + ", token="
                + token
                + ", username="
                + username
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link OpenVirtualDesktopSessionResponse}. */
    public static final class Builder {
        private Boolean clipboard;
        private String destination;
        private OffsetDateTime expiresAt;
        private Boolean fileTransfer;
        private String gatewayUrl;
        private String password;
        private OffsetDateTime sessionExpiresAt;
        private UUID sessionId;
        private String token;
        private String username;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code clipboard} property.
         *
         * @param clipboard the value
         * @return this builder
         */
        public Builder clipboard(Boolean clipboard) {
            this.clipboard = clipboard;
            return this;
        }

        /**
         * <code>&lt;ClusterIP&gt;:3389</code>: informational, the gateway takes the destination
         * from the token.
         *
         * @param destination the value
         * @return this builder
         */
        public Builder destination(String destination) {
            this.destination = destination;
            return this;
        }

        /**
         * The {@code expires_at} property.
         *
         * @param expiresAt the value
         * @return this builder
         */
        public Builder expiresAt(OffsetDateTime expiresAt) {
            this.expiresAt = expiresAt;
            return this;
        }

        /**
         * The {@code file_transfer} property.
         *
         * @param fileTransfer the value
         * @return this builder
         */
        public Builder fileTransfer(Boolean fileTransfer) {
            this.fileTransfer = fileTransfer;
            return this;
        }

        /**
         * <code>wss://&lt;host&gt;/jet/rdp</code>, where the browser connects.
         *
         * @param gatewayUrl the value
         * @return this builder
         */
        public Builder gatewayUrl(String gatewayUrl) {
            this.gatewayUrl = gatewayUrl;
            return this;
        }

        /**
         * The one-session guest password (ADR-0078 D5).
         *
         * @param password the value
         * @return this builder
         */
        public Builder password(String password) {
            this.password = password;
            return this;
        }

        /**
         * The latest instant the gateway keeps the session (<code>jet_ttl</code>).
         *
         * @param sessionExpiresAt the value
         * @return this builder
         */
        public Builder sessionExpiresAt(OffsetDateTime sessionExpiresAt) {
            this.sessionExpiresAt = sessionExpiresAt;
            return this;
        }

        /**
         * The {@code session_id} property.
         *
         * @param sessionId the value
         * @return this builder
         */
        public Builder sessionId(UUID sessionId) {
            this.sessionId = sessionId;
            return this;
        }

        /**
         * The association token. Valid for <code>token_ttl_secs</code> (60 s) plus the gateway's
         * clock leeway.
         *
         * @param token the value
         * @return this builder
         */
        public Builder token(String token) {
            this.token = token;
            return this;
        }

        /**
         * The guest account to log in as.
         *
         * @param username the value
         * @return this builder
         */
        public Builder username(String username) {
            this.username = username;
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
         * The {@code OpenVirtualDesktopSessionResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public OpenVirtualDesktopSessionResponse build() {
            Utils.checkRequired(clipboard, "clipboard");
            Utils.checkRequired(destination, "destination");
            Utils.checkRequired(expiresAt, "expires_at");
            Utils.checkRequired(fileTransfer, "file_transfer");
            Utils.checkRequired(gatewayUrl, "gateway_url");
            Utils.checkRequired(password, "password");
            Utils.checkRequired(sessionExpiresAt, "session_expires_at");
            Utils.checkRequired(sessionId, "session_id");
            Utils.checkRequired(token, "token");
            Utils.checkRequired(username, "username");
            return new OpenVirtualDesktopSessionResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code OpenVirtualDesktopSessionResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static OpenVirtualDesktopSessionResponse fromJson(String json) {
        return Utils.parse(json, OpenVirtualDesktopSessionResponse.class);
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
