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
 * An apply as the Change shows it ("Applying", "Sent back").
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ApplyView {
    @JsonProperty("bounce")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ApplyBounce> bounce = JsonField.missing();

    @JsonProperty("finished_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> finishedAt = JsonField.missing();

    @JsonProperty("requested_at")
    private OffsetDateTime requestedAt;

    @JsonProperty("requested_by")
    private UUID requestedBy;

    @JsonProperty("ship")
    private Boolean ship;

    @JsonProperty("state")
    private ApplyState state;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ApplyView() {}

    private ApplyView(Builder builder) {
        this.bounce = builder.bounce;
        this.finishedAt = builder.finishedAt;
        this.requestedAt = builder.requestedAt;
        this.requestedBy = builder.requestedBy;
        this.ship = builder.ship;
        this.state = builder.state;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ApplyView}.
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
        builder.bounce = bounce;
        builder.finishedAt = finishedAt;
        builder.requestedAt = requestedAt;
        builder.requestedBy = requestedBy;
        builder.ship = ship;
        builder.state = state;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code bounce} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ApplyBounce> bounce() {
        return bounce.asOptional();
    }

    /**
     * The {@code finished_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> finishedAt() {
        return finishedAt.asOptional();
    }

    /**
     * The {@code requested_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime requestedAt() {
        return Utils.required(requestedAt, "requested_at");
    }

    /**
     * The {@code requested_by} property.
     *
     * @return the value, never null
     */
    public UUID requestedBy() {
        return Utils.required(requestedBy, "requested_by");
    }

    /**
     * Ship (any preset): the apply goes on to Staging, the sign-off and Production.
     *
     * @return the value, never null
     */
    public Boolean ship() {
        return Utils.required(ship, "ship");
    }

    /**
     * The {@code state} property.
     *
     * @return the value, never null
     */
    public ApplyState state() {
        return Utils.required(state, "state");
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
        ApplyView that = (ApplyView) o;
        return Objects.equals(bounce, that.bounce)
                && Objects.equals(finishedAt, that.finishedAt)
                && Objects.equals(requestedAt, that.requestedAt)
                && Objects.equals(requestedBy, that.requestedBy)
                && Objects.equals(ship, that.ship)
                && Objects.equals(state, that.state)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                bounce, finishedAt, requestedAt, requestedBy, ship, state, additionalProperties);
    }

    @Override
    public String toString() {
        return "ApplyView{"
                + "bounce="
                + bounce
                + ", finishedAt="
                + finishedAt
                + ", requestedAt="
                + requestedAt
                + ", requestedBy="
                + requestedBy
                + ", ship="
                + ship
                + ", state="
                + state
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ApplyView}. */
    public static final class Builder {
        private JsonField<ApplyBounce> bounce = JsonField.missing();
        private JsonField<OffsetDateTime> finishedAt = JsonField.missing();
        private OffsetDateTime requestedAt;
        private UUID requestedBy;
        private Boolean ship;
        private ApplyState state;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code bounce} property.
         *
         * @param bounce the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder bounce(ApplyBounce bounce) {
            this.bounce = JsonField.ofNullable(bounce);
            return this;
        }

        /**
         * The {@code finished_at} property.
         *
         * @param finishedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder finishedAt(OffsetDateTime finishedAt) {
            this.finishedAt = JsonField.ofNullable(finishedAt);
            return this;
        }

        /**
         * The {@code requested_at} property.
         *
         * @param requestedAt the value
         * @return this builder
         */
        public Builder requestedAt(OffsetDateTime requestedAt) {
            this.requestedAt = requestedAt;
            return this;
        }

        /**
         * The {@code requested_by} property.
         *
         * @param requestedBy the value
         * @return this builder
         */
        public Builder requestedBy(UUID requestedBy) {
            this.requestedBy = requestedBy;
            return this;
        }

        /**
         * Ship (any preset): the apply goes on to Staging, the sign-off and Production.
         *
         * @param ship the value
         * @return this builder
         */
        public Builder ship(Boolean ship) {
            this.ship = ship;
            return this;
        }

        /**
         * The {@code state} property.
         *
         * @param state the value
         * @return this builder
         */
        public Builder state(ApplyState state) {
            this.state = state;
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
         * The {@code ApplyView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ApplyView build() {
            Utils.checkRequired(requestedAt, "requested_at");
            Utils.checkRequired(requestedBy, "requested_by");
            Utils.checkRequired(ship, "ship");
            Utils.checkRequired(state, "state");
            return new ApplyView(this);
        }
    }

    /**
     * Parse {@code json} as {@code ApplyView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ApplyView fromJson(String json) {
        return Utils.parse(json, ApplyView.class);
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
