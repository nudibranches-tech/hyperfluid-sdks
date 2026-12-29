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

/**
 * The answer of a renewal: a <code>use: renew</code> token with the same <code>sid</code>, <code>
 * cnf</code>, <code>send</code> and <code>hid</code>. <code>Debug</code> never prints the token.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RenewVirtualDesktopBluewarpSessionResponse {
    @JsonProperty("channels")
    private ChannelsSummary channels;

    @JsonProperty("expires_at")
    private OffsetDateTime expiresAt;

    @JsonProperty("grants")
    private List<BluewarpGrant> grants;

    @JsonProperty("token")
    private String token;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RenewVirtualDesktopBluewarpSessionResponse() {}

    private RenewVirtualDesktopBluewarpSessionResponse(Builder builder) {
        this.channels = builder.channels;
        this.expiresAt = builder.expiresAt;
        this.grants = Utils.copyList(builder.grants);
        this.token = builder.token;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RenewVirtualDesktopBluewarpSessionResponse}.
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
     * The {@code token} property.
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
        RenewVirtualDesktopBluewarpSessionResponse that =
                (RenewVirtualDesktopBluewarpSessionResponse) o;
        return Objects.equals(channels, that.channels)
                && Objects.equals(expiresAt, that.expiresAt)
                && Objects.equals(grants, that.grants)
                && Objects.equals(token, that.token)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(channels, expiresAt, grants, token, additionalProperties);
    }

    @Override
    public String toString() {
        return "RenewVirtualDesktopBluewarpSessionResponse{"
                + "channels="
                + channels
                + ", expiresAt="
                + expiresAt
                + ", grants="
                + grants
                + ", token="
                + token
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RenewVirtualDesktopBluewarpSessionResponse}. */
    public static final class Builder {
        private ChannelsSummary channels;
        private OffsetDateTime expiresAt;
        private List<BluewarpGrant> grants;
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
         * The {@code token} property.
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
         * The {@code RenewVirtualDesktopBluewarpSessionResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RenewVirtualDesktopBluewarpSessionResponse build() {
            Utils.checkRequired(channels, "channels");
            Utils.checkRequired(expiresAt, "expires_at");
            Utils.checkRequired(grants, "grants");
            Utils.checkRequired(token, "token");
            return new RenewVirtualDesktopBluewarpSessionResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code RenewVirtualDesktopBluewarpSessionResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RenewVirtualDesktopBluewarpSessionResponse fromJson(String json) {
        return Utils.parse(json, RenewVirtualDesktopBluewarpSessionResponse.class);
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
