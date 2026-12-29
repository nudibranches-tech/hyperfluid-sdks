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
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/**
 * What a browser needs to open a Bluewarp session (build contract 1.9). No username, no password:
 * the token is bound to the client's key and verified by the host. Sent with <code>
 * Cache-Control: no-store</code>; its <code>Debug</code> never prints the token, the ticket or the
 * relay URL (which carries the ticket).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class OpenVirtualDesktopBluewarpSessionResponse {
    @JsonProperty("channels")
    private ChannelsSummary channels;

    @JsonProperty("expires_at")
    private OffsetDateTime expiresAt;

    @JsonProperty("grants")
    private List<BluewarpGrant> grants;

    @JsonProperty("host_certificate_hashes")
    private List<String> hostCertificateHashes;

    @JsonProperty("host_identity_sha256")
    private String hostIdentitySha256;

    @JsonProperty("lease_seconds")
    private Long leaseSeconds;

    @JsonProperty("output")
    private BluewarpOutput output;

    @JsonProperty("relay_url")
    private String relayUrl;

    @JsonProperty("session_expires_at")
    private OffsetDateTime sessionExpiresAt;

    @JsonProperty("session_id")
    private UUID sessionId;

    @JsonProperty("ticket")
    private String ticket;

    @JsonProperty("token")
    private String token;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private OpenVirtualDesktopBluewarpSessionResponse() {}

    private OpenVirtualDesktopBluewarpSessionResponse(Builder builder) {
        this.channels = builder.channels;
        this.expiresAt = builder.expiresAt;
        this.grants = Utils.copyList(builder.grants);
        this.hostCertificateHashes = Utils.copyList(builder.hostCertificateHashes);
        this.hostIdentitySha256 = builder.hostIdentitySha256;
        this.leaseSeconds = builder.leaseSeconds;
        this.output = builder.output;
        this.relayUrl = builder.relayUrl;
        this.sessionExpiresAt = builder.sessionExpiresAt;
        this.sessionId = builder.sessionId;
        this.ticket = builder.ticket;
        this.token = builder.token;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code OpenVirtualDesktopBluewarpSessionResponse}.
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
        builder.channels = channels;
        builder.expiresAt = expiresAt;
        builder.grants = Utils.mutableList(grants);
        builder.hostCertificateHashes = Utils.mutableList(hostCertificateHashes);
        builder.hostIdentitySha256 = hostIdentitySha256;
        builder.leaseSeconds = leaseSeconds;
        builder.output = output;
        builder.relayUrl = relayUrl;
        builder.sessionExpiresAt = sessionExpiresAt;
        builder.sessionId = sessionId;
        builder.ticket = ticket;
        builder.token = token;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code channels} property.
     *
     * @return the value, never null
     */
    public ChannelsSummary channels() {
        return Utils.required(channels, "channels");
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
     * The {@code grants} property.
     *
     * @return the value, never null
     */
    public List<BluewarpGrant> grants() {
        return Utils.required(grants, "grants");
    }

    /**
     * The certificate hashes the browser pins (lowercase hex).
     *
     * @return the value, never null
     */
    public List<String> hostCertificateHashes() {
        return Utils.required(hostCertificateHashes, "host_certificate_hashes");
    }

    /**
     * Lowercase hex SHA-256 of the host identity certificate (the token's <code>hid</code>).
     *
     * @return the value, never null
     */
    public String hostIdentitySha256() {
        return Utils.required(hostIdentitySha256, "host_identity_sha256");
    }

    /**
     * Renew before this many seconds pass, or the host ends the session.
     *
     * @return the value, never null
     */
    public Long leaseSeconds() {
        return Utils.required(leaseSeconds, "lease_seconds");
    }

    /**
     * The {@code output} property.
     *
     * @return the value, never null
     */
    public BluewarpOutput output() {
        return Utils.required(output, "output");
    }

    /**
     * <code>https://&lt;ticket&gt;.&lt;relay public host&gt;:&lt;port&gt;/bw</code>.
     *
     * @return the value, never null
     */
    public String relayUrl() {
        return Utils.required(relayUrl, "relay_url");
    }

    /**
     * The session's hard end (the token's <code>send</code>).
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
     * The single-use relay ticket (26 characters).
     *
     * @return the value, never null
     */
    public String ticket() {
        return Utils.required(ticket, "ticket");
    }

    /**
     * The <code>use: open</code> session token (compact JWS), valid until <code>expires_at</code>.
     *
     * @return the value, never null
     */
    public String token() {
        return Utils.required(token, "token");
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
        OpenVirtualDesktopBluewarpSessionResponse that =
                (OpenVirtualDesktopBluewarpSessionResponse) o;
        return Objects.equals(channels, that.channels)
                && Objects.equals(expiresAt, that.expiresAt)
                && Objects.equals(grants, that.grants)
                && Objects.equals(hostCertificateHashes, that.hostCertificateHashes)
                && Objects.equals(hostIdentitySha256, that.hostIdentitySha256)
                && Objects.equals(leaseSeconds, that.leaseSeconds)
                && Objects.equals(output, that.output)
                && Objects.equals(relayUrl, that.relayUrl)
                && Objects.equals(sessionExpiresAt, that.sessionExpiresAt)
                && Objects.equals(sessionId, that.sessionId)
                && Objects.equals(ticket, that.ticket)
                && Objects.equals(token, that.token)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                channels,
                expiresAt,
                grants,
                hostCertificateHashes,
                hostIdentitySha256,
                leaseSeconds,
                output,
                relayUrl,
                sessionExpiresAt,
                sessionId,
                ticket,
                token,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "OpenVirtualDesktopBluewarpSessionResponse{"
                + "channels="
                + channels
                + ", expiresAt="
                + expiresAt
                + ", grants="
                + grants
                + ", hostCertificateHashes="
                + hostCertificateHashes
                + ", hostIdentitySha256="
                + hostIdentitySha256
                + ", leaseSeconds="
                + leaseSeconds
                + ", output="
                + output
                + ", relayUrl="
                + relayUrl
                + ", sessionExpiresAt="
                + sessionExpiresAt
                + ", sessionId="
                + sessionId
                + ", ticket="
                + ticket
                + ", token="
                + token
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link OpenVirtualDesktopBluewarpSessionResponse}. */
    public static final class Builder {
        private ChannelsSummary channels;
        private OffsetDateTime expiresAt;
        private List<BluewarpGrant> grants;
        private List<String> hostCertificateHashes;
        private String hostIdentitySha256;
        private Long leaseSeconds;
        private BluewarpOutput output;
        private String relayUrl;
        private OffsetDateTime sessionExpiresAt;
        private UUID sessionId;
        private String ticket;
        private String token;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code channels} property.
         *
         * @param channels the value
         * @return this builder
         */
        public Builder channels(ChannelsSummary channels) {
            this.channels = channels;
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
         * The {@code grants} property.
         *
         * @param grants the value
         * @return this builder
         */
        public Builder grants(List<BluewarpGrant> grants) {
            this.grants = Utils.mutableList(grants);
            return this;
        }

        /**
         * Adds an item to {@code grants}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addGrantsItem(BluewarpGrant item) {
            if (this.grants == null) {
                this.grants = new ArrayList<>();
            }
            this.grants.add(item);
            return this;
        }

        /**
         * The certificate hashes the browser pins (lowercase hex).
         *
         * @param hostCertificateHashes the value
         * @return this builder
         */
        public Builder hostCertificateHashes(List<String> hostCertificateHashes) {
            this.hostCertificateHashes = Utils.mutableList(hostCertificateHashes);
            return this;
        }

        /**
         * Adds an item to {@code host_certificate_hashes}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addHostCertificateHashesItem(String item) {
            if (this.hostCertificateHashes == null) {
                this.hostCertificateHashes = new ArrayList<>();
            }
            this.hostCertificateHashes.add(item);
            return this;
        }

        /**
         * Lowercase hex SHA-256 of the host identity certificate (the token's <code>hid</code>).
         *
         * @param hostIdentitySha256 the value
         * @return this builder
         */
        public Builder hostIdentitySha256(String hostIdentitySha256) {
            this.hostIdentitySha256 = hostIdentitySha256;
            return this;
        }

        /**
         * Renew before this many seconds pass, or the host ends the session.
         *
         * @param leaseSeconds the value
         * @return this builder
         */
        public Builder leaseSeconds(Long leaseSeconds) {
            this.leaseSeconds = leaseSeconds;
            return this;
        }

        /**
         * The {@code output} property.
         *
         * @param output the value
         * @return this builder
         */
        public Builder output(BluewarpOutput output) {
            this.output = output;
            return this;
        }

        /**
         * <code>https://&lt;ticket&gt;.&lt;relay public host&gt;:&lt;port&gt;/bw</code>.
         *
         * @param relayUrl the value
         * @return this builder
         */
        public Builder relayUrl(String relayUrl) {
            this.relayUrl = relayUrl;
            return this;
        }

        /**
         * The session's hard end (the token's <code>send</code>).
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
         * The single-use relay ticket (26 characters).
         *
         * @param ticket the value
         * @return this builder
         */
        public Builder ticket(String ticket) {
            this.ticket = ticket;
            return this;
        }

        /**
         * The <code>use: open</code> session token (compact JWS), valid until <code>expires_at
         * </code>.
         *
         * @param token the value
         * @return this builder
         */
        public Builder token(String token) {
            this.token = token;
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
         * The {@code OpenVirtualDesktopBluewarpSessionResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public OpenVirtualDesktopBluewarpSessionResponse build() {
            Utils.checkRequired(channels, "channels");
            Utils.checkRequired(expiresAt, "expires_at");
            Utils.checkRequired(grants, "grants");
            Utils.checkRequired(hostCertificateHashes, "host_certificate_hashes");
            Utils.checkRequired(hostIdentitySha256, "host_identity_sha256");
            Utils.checkRequired(leaseSeconds, "lease_seconds");
            Utils.checkRequired(output, "output");
            Utils.checkRequired(relayUrl, "relay_url");
            Utils.checkRequired(sessionExpiresAt, "session_expires_at");
            Utils.checkRequired(sessionId, "session_id");
            Utils.checkRequired(ticket, "ticket");
            Utils.checkRequired(token, "token");
            return new OpenVirtualDesktopBluewarpSessionResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code OpenVirtualDesktopBluewarpSessionResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static OpenVirtualDesktopBluewarpSessionResponse fromJson(String json) {
        return Utils.parse(json, OpenVirtualDesktopBluewarpSessionResponse.class);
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
