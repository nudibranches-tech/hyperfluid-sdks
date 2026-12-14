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
 * One row of the pin ledger (append-only): which release an environment took, from which, who put
 * it there and when. A release that was in Production and is not now is Replaced.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PinLedgerRow {
    @JsonProperty("action")
    private PinAction action;

    @JsonProperty("at")
    private OffsetDateTime at;

    @JsonProperty("by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> by = JsonField.missing();

    @JsonProperty("environment")
    private EnvironmentKind environment;

    @JsonProperty("from_number")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> fromNumber = JsonField.missing();

    @JsonProperty("from_release_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> fromReleaseId = JsonField.missing();

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> reason = JsonField.missing();

    @JsonProperty("release_id")
    private UUID releaseId;

    @JsonProperty("release_number")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> releaseNumber = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PinLedgerRow() {}

    private PinLedgerRow(Builder builder) {
        this.action = builder.action;
        this.at = builder.at;
        this.by = builder.by;
        this.environment = builder.environment;
        this.fromNumber = builder.fromNumber;
        this.fromReleaseId = builder.fromReleaseId;
        this.id = builder.id;
        this.reason = builder.reason;
        this.releaseId = builder.releaseId;
        this.releaseNumber = builder.releaseNumber;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PinLedgerRow}.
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
        builder.action = action;
        builder.at = at;
        builder.by = by;
        builder.environment = environment;
        builder.fromNumber = fromNumber;
        builder.fromReleaseId = fromReleaseId;
        builder.id = id;
        builder.reason = reason;
        builder.releaseId = releaseId;
        builder.releaseNumber = releaseNumber;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code action} property.
     *
     * @return the value, never null
     */
    public PinAction action() {
        return Utils.required(action, "action");
    }

    /**
     * The {@code at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime at() {
        return Utils.required(at, "at");
    }

    /**
     * Absent on a row recovered from history that did not name the person.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> by() {
        return by.asOptional();
    }

    /**
     * The {@code environment} property.
     *
     * @return the value, never null
     */
    public EnvironmentKind environment() {
        return Utils.required(environment, "environment");
    }

    /**
     * The {@code from_number} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> fromNumber() {
        return fromNumber.asOptional();
    }

    /**
     * The release the environment ran before; absent on its first pin.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> fromReleaseId() {
        return fromReleaseId.asOptional();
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
     * The {@code reason} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> reason() {
        return reason.asOptional();
    }

    /**
     * The {@code release_id} property.
     *
     * @return the value, never null
     */
    public UUID releaseId() {
        return Utils.required(releaseId, "release_id");
    }

    /**
     * The {@code release_number} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> releaseNumber() {
        return releaseNumber.asOptional();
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
        PinLedgerRow that = (PinLedgerRow) o;
        return Objects.equals(action, that.action)
                && Objects.equals(at, that.at)
                && Objects.equals(by, that.by)
                && Objects.equals(environment, that.environment)
                && Objects.equals(fromNumber, that.fromNumber)
                && Objects.equals(fromReleaseId, that.fromReleaseId)
                && Objects.equals(id, that.id)
                && Objects.equals(reason, that.reason)
                && Objects.equals(releaseId, that.releaseId)
                && Objects.equals(releaseNumber, that.releaseNumber)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                action,
                at,
                by,
                environment,
                fromNumber,
                fromReleaseId,
                id,
                reason,
                releaseId,
                releaseNumber,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "PinLedgerRow{"
                + "action="
                + action
                + ", at="
                + at
                + ", by="
                + by
                + ", environment="
                + environment
                + ", fromNumber="
                + fromNumber
                + ", fromReleaseId="
                + fromReleaseId
                + ", id="
                + id
                + ", reason="
                + reason
                + ", releaseId="
                + releaseId
                + ", releaseNumber="
                + releaseNumber
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PinLedgerRow}. */
    public static final class Builder {
        private PinAction action;
        private OffsetDateTime at;
        private JsonField<UUID> by = JsonField.missing();
        private EnvironmentKind environment;
        private JsonField<Integer> fromNumber = JsonField.missing();
        private JsonField<UUID> fromReleaseId = JsonField.missing();
        private UUID id;
        private JsonField<String> reason = JsonField.missing();
        private UUID releaseId;
        private JsonField<Integer> releaseNumber = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code action} property.
         *
         * @param action the value
         * @return this builder
         */
        public Builder action(PinAction action) {
            this.action = action;
            return this;
        }

        /**
         * The {@code at} property.
         *
         * @param at the value
         * @return this builder
         */
        public Builder at(OffsetDateTime at) {
            this.at = at;
            return this;
        }

        /**
         * Absent on a row recovered from history that did not name the person.
         *
         * @param by the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder by(UUID by) {
            this.by = JsonField.ofNullable(by);
            return this;
        }

        /**
         * The {@code environment} property.
         *
         * @param environment the value
         * @return this builder
         */
        public Builder environment(EnvironmentKind environment) {
            this.environment = environment;
            return this;
        }

        /**
         * The {@code from_number} property.
         *
         * @param fromNumber the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder fromNumber(Integer fromNumber) {
            this.fromNumber = JsonField.ofNullable(fromNumber);
            return this;
        }

        /**
         * The release the environment ran before; absent on its first pin.
         *
         * @param fromReleaseId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder fromReleaseId(UUID fromReleaseId) {
            this.fromReleaseId = JsonField.ofNullable(fromReleaseId);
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
         * The {@code reason} property.
         *
         * @param reason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = JsonField.ofNullable(reason);
            return this;
        }

        /**
         * The {@code release_id} property.
         *
         * @param releaseId the value
         * @return this builder
         */
        public Builder releaseId(UUID releaseId) {
            this.releaseId = releaseId;
            return this;
        }

        /**
         * The {@code release_number} property.
         *
         * @param releaseNumber the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder releaseNumber(Integer releaseNumber) {
            this.releaseNumber = JsonField.ofNullable(releaseNumber);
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
         * The {@code PinLedgerRow}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PinLedgerRow build() {
            Utils.checkRequired(action, "action");
            Utils.checkRequired(at, "at");
            Utils.checkRequired(environment, "environment");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(releaseId, "release_id");
            return new PinLedgerRow(this);
        }
    }

    /**
     * Parse {@code json} as {@code PinLedgerRow}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PinLedgerRow fromJson(String json) {
        return Utils.parse(json, PinLedgerRow.class);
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
