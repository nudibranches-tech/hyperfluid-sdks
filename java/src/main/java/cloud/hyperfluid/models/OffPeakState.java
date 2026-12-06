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

/**
 * The off-peak calendar as the organization sees it right now.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class OffPeakState {
    @JsonProperty("active_now")
    private Boolean activeNow;

    @JsonProperty("current_window_end")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> currentWindowEnd = JsonField.missing();

    @JsonProperty("discount_percent")
    private Integer discountPercent;

    @JsonProperty("enabled")
    private Boolean enabled;

    @JsonProperty("next_window_start")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> nextWindowStart = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private OffPeakState() {}

    private OffPeakState(Builder builder) {
        this.activeNow = builder.activeNow;
        this.currentWindowEnd = builder.currentWindowEnd;
        this.discountPercent = builder.discountPercent;
        this.enabled = builder.enabled;
        this.nextWindowStart = builder.nextWindowStart;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code OffPeakState}.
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
        builder.activeNow = activeNow;
        builder.currentWindowEnd = currentWindowEnd;
        builder.discountPercent = discountPercent;
        builder.enabled = enabled;
        builder.nextWindowStart = nextWindowStart;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Calls that start now are off-peak.
     *
     * @return the value, never null
     */
    public Boolean activeNow() {
        return Utils.required(activeNow, "active_now");
    }

    /**
     * When the current off-peak window ends. Absent when not off-peak or when it lasts beyond the
     * look-ahead.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> currentWindowEnd() {
        return currentWindowEnd.asOptional();
    }

    /**
     * The platform-wide discount on counted tokens, percent. A model can override it (see the
     * availability answer).
     *
     * @return the value, never null
     */
    public Integer discountPercent() {
        return Utils.required(discountPercent, "discount_percent");
    }

    /**
     * A schedule exists and is switched on.
     *
     * @return the value, never null
     */
    public Boolean enabled() {
        return Utils.required(enabled, "enabled");
    }

    /**
     * The next window to start after now.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> nextWindowStart() {
        return nextWindowStart.asOptional();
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
        OffPeakState that = (OffPeakState) o;
        return Objects.equals(activeNow, that.activeNow)
                && Objects.equals(currentWindowEnd, that.currentWindowEnd)
                && Objects.equals(discountPercent, that.discountPercent)
                && Objects.equals(enabled, that.enabled)
                && Objects.equals(nextWindowStart, that.nextWindowStart)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                activeNow,
                currentWindowEnd,
                discountPercent,
                enabled,
                nextWindowStart,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "OffPeakState{"
                + "activeNow="
                + activeNow
                + ", currentWindowEnd="
                + currentWindowEnd
                + ", discountPercent="
                + discountPercent
                + ", enabled="
                + enabled
                + ", nextWindowStart="
                + nextWindowStart
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link OffPeakState}. */
    public static final class Builder {
        private Boolean activeNow;
        private JsonField<OffsetDateTime> currentWindowEnd = JsonField.missing();
        private Integer discountPercent;
        private Boolean enabled;
        private JsonField<OffsetDateTime> nextWindowStart = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Calls that start now are off-peak.
         *
         * @param activeNow the value
         * @return this builder
         */
        public Builder activeNow(Boolean activeNow) {
            this.activeNow = activeNow;
            return this;
        }

        /**
         * When the current off-peak window ends. Absent when not off-peak or when it lasts beyond
         * the look-ahead.
         *
         * @param currentWindowEnd the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder currentWindowEnd(OffsetDateTime currentWindowEnd) {
            this.currentWindowEnd = JsonField.ofNullable(currentWindowEnd);
            return this;
        }

        /**
         * The platform-wide discount on counted tokens, percent. A model can override it (see the
         * availability answer).
         *
         * @param discountPercent the value
         * @return this builder
         */
        public Builder discountPercent(Integer discountPercent) {
            this.discountPercent = discountPercent;
            return this;
        }

        /**
         * A schedule exists and is switched on.
         *
         * @param enabled the value
         * @return this builder
         */
        public Builder enabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }

        /**
         * The next window to start after now.
         *
         * @param nextWindowStart the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder nextWindowStart(OffsetDateTime nextWindowStart) {
            this.nextWindowStart = JsonField.ofNullable(nextWindowStart);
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
         * The {@code OffPeakState}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public OffPeakState build() {
            Utils.checkRequired(activeNow, "active_now");
            Utils.checkRequired(discountPercent, "discount_percent");
            Utils.checkRequired(enabled, "enabled");
            return new OffPeakState(this);
        }
    }

    /**
     * Parse {@code json} as {@code OffPeakState}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static OffPeakState fromJson(String json) {
        return Utils.parse(json, OffPeakState.class);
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
