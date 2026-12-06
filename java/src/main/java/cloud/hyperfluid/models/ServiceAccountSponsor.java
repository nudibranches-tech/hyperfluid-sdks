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

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * The sponsor of a service account.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ServiceAccountSponsor {
    @JsonProperty("display")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> display = JsonField.missing();

    @JsonProperty("lost_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> lostAt = JsonField.missing();

    @JsonProperty("removed_grants")
    private Integer removedGrants;

    @JsonProperty("since")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> since = JsonField.missing();

    @JsonProperty("user_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> userId = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ServiceAccountSponsor() {}

    private ServiceAccountSponsor(Builder builder) {
        this.display = builder.display;
        this.lostAt = builder.lostAt;
        this.removedGrants = builder.removedGrants;
        this.since = builder.since;
        this.userId = builder.userId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ServiceAccountSponsor}.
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
        builder.display = display;
        builder.lostAt = lostAt;
        builder.removedGrants = removedGrants;
        builder.since = since;
        builder.userId = userId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The sponsor's name, their address when the profile carries no name.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> display() {
        return display.asOptional();
    }

    /**
     * When the sponsor was found gone or no longer able to manage the account.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> lostAt() {
        return lostAt.asOptional();
    }

    /**
     * Request-born grants of the account the change removed because the new sponsor does not hold
     * them; zero on a read.
     *
     * @return the value, never null
     */
    public Integer removedGrants() {
        return Utils.required(removedGrants, "removed_grants");
    }

    /**
     * Since when this member is the sponsor.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> since() {
        return since.asOptional();
    }

    /**
     * The sponsor's <code>users.id</code>; absent when the account has none (never recorded, or the
     * sponsor's user is gone).
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> userId() {
        return userId.asOptional();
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
        ServiceAccountSponsor that = (ServiceAccountSponsor) o;
        return Objects.equals(display, that.display)
                && Objects.equals(lostAt, that.lostAt)
                && Objects.equals(removedGrants, that.removedGrants)
                && Objects.equals(since, that.since)
                && Objects.equals(userId, that.userId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(display, lostAt, removedGrants, since, userId, additionalProperties);
    }

    @Override
    public String toString() {
        return "ServiceAccountSponsor{"
                + "display="
                + display
                + ", lostAt="
                + lostAt
                + ", removedGrants="
                + removedGrants
                + ", since="
                + since
                + ", userId="
                + userId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ServiceAccountSponsor}. */
    public static final class Builder {
        private JsonField<String> display = JsonField.missing();
        private JsonField<OffsetDateTime> lostAt = JsonField.missing();
        private Integer removedGrants;
        private JsonField<OffsetDateTime> since = JsonField.missing();
        private JsonField<UUID> userId = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The sponsor's name, their address when the profile carries no name.
         *
         * @param display the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder display(String display) {
            this.display = JsonField.ofNullable(display);
            return this;
        }

        /**
         * When the sponsor was found gone or no longer able to manage the account.
         *
         * @param lostAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lostAt(OffsetDateTime lostAt) {
            this.lostAt = JsonField.ofNullable(lostAt);
            return this;
        }

        /**
         * Request-born grants of the account the change removed because the new sponsor does not
         * hold them; zero on a read.
         *
         * @param removedGrants the value
         * @return this builder
         */
        public Builder removedGrants(Integer removedGrants) {
            this.removedGrants = removedGrants;
            return this;
        }

        /**
         * Since when this member is the sponsor.
         *
         * @param since the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder since(OffsetDateTime since) {
            this.since = JsonField.ofNullable(since);
            return this;
        }

        /**
         * The sponsor's <code>users.id</code>; absent when the account has none (never recorded, or
         * the sponsor's user is gone).
         *
         * @param userId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder userId(UUID userId) {
            this.userId = JsonField.ofNullable(userId);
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
         * The {@code ServiceAccountSponsor}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ServiceAccountSponsor build() {
            Utils.checkRequired(removedGrants, "removed_grants");
            return new ServiceAccountSponsor(this);
        }
    }

    /**
     * Parse {@code json} as {@code ServiceAccountSponsor}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ServiceAccountSponsor fromJson(String json) {
        return Utils.parse(json, ServiceAccountSponsor.class);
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
