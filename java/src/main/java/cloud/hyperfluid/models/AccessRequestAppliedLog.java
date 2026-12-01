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
 * An approved request was applied.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AccessRequestAppliedLog {
    @JsonProperty("already_held")
    private Boolean alreadyHeld;

    @JsonProperty("grant_expires_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> grantExpiresAt = JsonField.missing();

    @JsonProperty("grant_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> grantId = JsonField.missing();

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("request_id")
    private UUID requestId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AccessRequestAppliedLog() {}

    private AccessRequestAppliedLog(Builder builder) {
        this.alreadyHeld = builder.alreadyHeld;
        this.grantExpiresAt = builder.grantExpiresAt;
        this.grantId = builder.grantId;
        this.organizationId = builder.organizationId;
        this.requestId = builder.requestId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AccessRequestAppliedLog}.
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
        builder.alreadyHeld = alreadyHeld;
        builder.grantExpiresAt = grantExpiresAt;
        builder.grantId = grantId;
        builder.organizationId = organizationId;
        builder.requestId = requestId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * An equal permanent allow was already in place, so nothing was written.
     *
     * @return the value, never null
     */
    public Boolean alreadyHeld() {
        return Utils.required(alreadyHeld, "already_held");
    }

    /**
     * When a temporary grant ends; absent for a permanent one.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> grantExpiresAt() {
        return grantExpiresAt.asOptional();
    }

    /**
     * The <code>grants</code> row written; absent when <code>already_held</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> grantId() {
        return grantId.asOptional();
    }

    /**
     * The {@code organization_id} property.
     *
     * @return the value, never null
     */
    public UUID organizationId() {
        return Utils.required(organizationId, "organization_id");
    }

    /**
     * The {@code request_id} property.
     *
     * @return the value, never null
     */
    public UUID requestId() {
        return Utils.required(requestId, "request_id");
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
        AccessRequestAppliedLog that = (AccessRequestAppliedLog) o;
        return Objects.equals(alreadyHeld, that.alreadyHeld)
                && Objects.equals(grantExpiresAt, that.grantExpiresAt)
                && Objects.equals(grantId, that.grantId)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(requestId, that.requestId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                alreadyHeld,
                grantExpiresAt,
                grantId,
                organizationId,
                requestId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AccessRequestAppliedLog{"
                + "alreadyHeld="
                + alreadyHeld
                + ", grantExpiresAt="
                + grantExpiresAt
                + ", grantId="
                + grantId
                + ", organizationId="
                + organizationId
                + ", requestId="
                + requestId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AccessRequestAppliedLog}. */
    public static final class Builder {
        private Boolean alreadyHeld;
        private JsonField<OffsetDateTime> grantExpiresAt = JsonField.missing();
        private JsonField<UUID> grantId = JsonField.missing();
        private UUID organizationId;
        private UUID requestId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * An equal permanent allow was already in place, so nothing was written.
         *
         * @param alreadyHeld the value
         * @return this builder
         */
        public Builder alreadyHeld(Boolean alreadyHeld) {
            this.alreadyHeld = alreadyHeld;
            return this;
        }

        /**
         * When a temporary grant ends; absent for a permanent one.
         *
         * @param grantExpiresAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder grantExpiresAt(OffsetDateTime grantExpiresAt) {
            this.grantExpiresAt = JsonField.ofNullable(grantExpiresAt);
            return this;
        }

        /**
         * The <code>grants</code> row written; absent when <code>already_held</code>.
         *
         * @param grantId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder grantId(UUID grantId) {
            this.grantId = JsonField.ofNullable(grantId);
            return this;
        }

        /**
         * The {@code organization_id} property.
         *
         * @param organizationId the value
         * @return this builder
         */
        public Builder organizationId(UUID organizationId) {
            this.organizationId = organizationId;
            return this;
        }

        /**
         * The {@code request_id} property.
         *
         * @param requestId the value
         * @return this builder
         */
        public Builder requestId(UUID requestId) {
            this.requestId = requestId;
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
         * The {@code AccessRequestAppliedLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AccessRequestAppliedLog build() {
            Utils.checkRequired(alreadyHeld, "already_held");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(requestId, "request_id");
            return new AccessRequestAppliedLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code AccessRequestAppliedLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AccessRequestAppliedLog fromJson(String json) {
        return Utils.parse(json, AccessRequestAppliedLog.class);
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
