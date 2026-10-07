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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RevokedS3Key {
    @JsonProperty("also_revoked")
    private List<String> alsoRevoked;

    @JsonProperty("effective_within_seconds")
    private Integer effectiveWithinSeconds;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("revoked_at")
    private OffsetDateTime revokedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RevokedS3Key() {}

    private RevokedS3Key(Builder builder) {
        this.alsoRevoked = Utils.copyList(builder.alsoRevoked);
        this.effectiveWithinSeconds = builder.effectiveWithinSeconds;
        this.id = builder.id;
        this.revokedAt = builder.revokedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RevokedS3Key}.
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
        builder.alsoRevoked = Utils.mutableList(alsoRevoked);
        builder.effectiveWithinSeconds = effectiveWithinSeconds;
        builder.id = id;
        builder.revokedAt = revokedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Keys the published floor cuts along with this one -- every key for the same principal at a
     * lower epoch. The floor is a minimum, so it cannot spare them, and reporting them is the only
     * way the caller learns.
     *
     * @return the value, never null
     */
    public List<String> alsoRevoked() {
        return Utils.required(alsoRevoked, "also_revoked");
    }

    /**
     * The {@code effective_within_seconds} property.
     *
     * @return the value, never null
     */
    public Integer effectiveWithinSeconds() {
        return Utils.required(effectiveWithinSeconds, "effective_within_seconds");
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public UUID id() {
        return Utils.required(id, "id");
    }

    /**
     * The {@code revoked_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime revokedAt() {
        return Utils.required(revokedAt, "revoked_at");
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
        RevokedS3Key that = (RevokedS3Key) o;
        return Objects.equals(alsoRevoked, that.alsoRevoked)
                && Objects.equals(effectiveWithinSeconds, that.effectiveWithinSeconds)
                && Objects.equals(id, that.id)
                && Objects.equals(revokedAt, that.revokedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                alsoRevoked, effectiveWithinSeconds, id, revokedAt, additionalProperties);
    }

    @Override
    public String toString() {
        return "RevokedS3Key{"
                + "alsoRevoked="
                + alsoRevoked
                + ", effectiveWithinSeconds="
                + effectiveWithinSeconds
                + ", id="
                + id
                + ", revokedAt="
                + revokedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RevokedS3Key}. */
    public static final class Builder {
        private List<String> alsoRevoked;
        private Integer effectiveWithinSeconds;
        private UUID id;
        private OffsetDateTime revokedAt;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Keys the published floor cuts along with this one -- every key for the same principal at
         * a lower epoch. The floor is a minimum, so it cannot spare them, and reporting them is the
         * only way the caller learns.
         *
         * @param alsoRevoked the value
         * @return this builder
         */
        public Builder alsoRevoked(List<String> alsoRevoked) {
            this.alsoRevoked = Utils.mutableList(alsoRevoked);
            return this;
        }

        /**
         * Adds an item to {@code also_revoked}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAlsoRevokedItem(String item) {
            if (this.alsoRevoked == null) {
                this.alsoRevoked = new ArrayList<>();
            }
            this.alsoRevoked.add(item);
            return this;
        }

        /**
         * The {@code effective_within_seconds} property.
         *
         * @param effectiveWithinSeconds the value
         * @return this builder
         */
        public Builder effectiveWithinSeconds(Integer effectiveWithinSeconds) {
            this.effectiveWithinSeconds = effectiveWithinSeconds;
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        /**
         * The {@code revoked_at} property.
         *
         * @param revokedAt the value
         * @return this builder
         */
        public Builder revokedAt(OffsetDateTime revokedAt) {
            this.revokedAt = revokedAt;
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
         * The {@code RevokedS3Key}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RevokedS3Key build() {
            Utils.checkRequired(alsoRevoked, "also_revoked");
            Utils.checkRequired(effectiveWithinSeconds, "effective_within_seconds");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(revokedAt, "revoked_at");
            return new RevokedS3Key(this);
        }
    }

    /**
     * Parse {@code json} as {@code RevokedS3Key}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RevokedS3Key fromJson(String json) {
        return Utils.parse(json, RevokedS3Key.class);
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
