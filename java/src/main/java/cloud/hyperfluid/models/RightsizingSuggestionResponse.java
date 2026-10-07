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
 * The CPU rightsizing suggestion for one app (#3635 measures it, #3636 surfaces it). <code>None
 * </code> on <code>ContainerAppCrdSpecResponse</code> when this app has never been measured, has
 * fewer than 48h of history, or <code>resource_mode != Advisory</code> — see [<code>
 * classify_rightsizing</code>].
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RightsizingSuggestionResponse {
    @JsonProperty("direction")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<RightsizingDirection> direction = JsonField.missing();

    @JsonProperty("entitlement_cpu_millis_at_measurement")
    private Integer entitlementCpuMillisAtMeasurement;

    @JsonProperty("measured_at")
    private OffsetDateTime measuredAt;

    @JsonProperty("p95_cpu_millis")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Double> p95CpuMillis = JsonField.missing();

    @JsonProperty("recommended_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> recommendedAt = JsonField.missing();

    @JsonProperty("recommended_reserved_cpu_millis")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> recommendedReservedCpuMillis = JsonField.missing();

    @JsonProperty("reservation_cpu_millis_at_measurement")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> reservationCpuMillisAtMeasurement = JsonField.missing();

    @JsonProperty("suggested_tier")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ResourceTier> suggestedTier = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RightsizingSuggestionResponse() {}

    private RightsizingSuggestionResponse(Builder builder) {
        this.direction = builder.direction;
        this.entitlementCpuMillisAtMeasurement = builder.entitlementCpuMillisAtMeasurement;
        this.measuredAt = builder.measuredAt;
        this.p95CpuMillis = builder.p95CpuMillis;
        this.recommendedAt = builder.recommendedAt;
        this.recommendedReservedCpuMillis = builder.recommendedReservedCpuMillis;
        this.reservationCpuMillisAtMeasurement = builder.reservationCpuMillisAtMeasurement;
        this.suggestedTier = builder.suggestedTier;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RightsizingSuggestionResponse}.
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
        builder.direction = direction;
        builder.entitlementCpuMillisAtMeasurement = entitlementCpuMillisAtMeasurement;
        builder.measuredAt = measuredAt;
        builder.p95CpuMillis = p95CpuMillis;
        builder.recommendedAt = recommendedAt;
        builder.recommendedReservedCpuMillis = recommendedReservedCpuMillis;
        builder.reservationCpuMillisAtMeasurement = reservationCpuMillisAtMeasurement;
        builder.suggestedTier = suggestedTier;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code direction} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<RightsizingDirection> direction() {
        return direction.asOptional();
    }

    /**
     * The entitlement this app sold at measurement time — what "sized at" in the over-sized banner
     * refers to. Deliberately the snapshot the measurement was actually taken against, not the
     * (possibly since changed) live <code>entitlement_cpu_millis</code> above.
     *
     * @return the value, never null
     */
    public Integer entitlementCpuMillisAtMeasurement() {
        return Utils.required(
                entitlementCpuMillisAtMeasurement, "entitlement_cpu_millis_at_measurement");
    }

    /**
     * When the #3635 job last measured this app.
     *
     * @return the value, never null
     */
    public OffsetDateTime measuredAt() {
        return Utils.required(measuredAt, "measured_at");
    }

    /**
     * p95 CPU usage over the trailing 7 days, millicores. <code>None</code> when the job ran but
     * the query returned no series.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Double> p95CpuMillis() {
        return p95CpuMillis.asOptional();
    }

    /**
     * The {@code recommended_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> recommendedAt() {
        return recommendedAt.asOptional();
    }

    /**
     * The #3635 policy's last recommended <code>reserved_vcpu_millis</code>. <code>None</code>
     * until 48h of history has cleared the guard for this app.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> recommendedReservedCpuMillis() {
        return recommendedReservedCpuMillis.asOptional();
    }

    /**
     * The guaranteed reservation the measurement was classified against — <code>
     * ResourceTier::cpu_request_millis</code> for the tier matching <code>
     * entitlement_cpu_millis_at_measurement</code>, under this deployment's <code>CaasTierConfig
     * </code>. What the under-sized banner's "guaranteed only …" figure is. <code>None</code> when
     * <code>direction</code> is <code>None</code> (nothing was classified, so there is nothing this
     * number would explain).
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> reservationCpuMillisAtMeasurement() {
        return reservationCpuMillisAtMeasurement.asOptional();
    }

    /**
     * The {@code suggested_tier} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ResourceTier> suggestedTier() {
        return suggestedTier.asOptional();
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
        RightsizingSuggestionResponse that = (RightsizingSuggestionResponse) o;
        return Objects.equals(direction, that.direction)
                && Objects.equals(
                        entitlementCpuMillisAtMeasurement, that.entitlementCpuMillisAtMeasurement)
                && Objects.equals(measuredAt, that.measuredAt)
                && Objects.equals(p95CpuMillis, that.p95CpuMillis)
                && Objects.equals(recommendedAt, that.recommendedAt)
                && Objects.equals(recommendedReservedCpuMillis, that.recommendedReservedCpuMillis)
                && Objects.equals(
                        reservationCpuMillisAtMeasurement, that.reservationCpuMillisAtMeasurement)
                && Objects.equals(suggestedTier, that.suggestedTier)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                direction,
                entitlementCpuMillisAtMeasurement,
                measuredAt,
                p95CpuMillis,
                recommendedAt,
                recommendedReservedCpuMillis,
                reservationCpuMillisAtMeasurement,
                suggestedTier,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "RightsizingSuggestionResponse{"
                + "direction="
                + direction
                + ", entitlementCpuMillisAtMeasurement="
                + entitlementCpuMillisAtMeasurement
                + ", measuredAt="
                + measuredAt
                + ", p95CpuMillis="
                + p95CpuMillis
                + ", recommendedAt="
                + recommendedAt
                + ", recommendedReservedCpuMillis="
                + recommendedReservedCpuMillis
                + ", reservationCpuMillisAtMeasurement="
                + reservationCpuMillisAtMeasurement
                + ", suggestedTier="
                + suggestedTier
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RightsizingSuggestionResponse}. */
    public static final class Builder {
        private JsonField<RightsizingDirection> direction = JsonField.missing();
        private Integer entitlementCpuMillisAtMeasurement;
        private OffsetDateTime measuredAt;
        private JsonField<Double> p95CpuMillis = JsonField.missing();
        private JsonField<OffsetDateTime> recommendedAt = JsonField.missing();
        private JsonField<Integer> recommendedReservedCpuMillis = JsonField.missing();
        private JsonField<Integer> reservationCpuMillisAtMeasurement = JsonField.missing();
        private JsonField<ResourceTier> suggestedTier = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code direction} property.
         *
         * @param direction the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder direction(RightsizingDirection direction) {
            this.direction = JsonField.ofNullable(direction);
            return this;
        }

        /**
         * The entitlement this app sold at measurement time — what "sized at" in the over-sized
         * banner refers to. Deliberately the snapshot the measurement was actually taken against,
         * not the (possibly since changed) live <code>entitlement_cpu_millis</code> above.
         *
         * @param entitlementCpuMillisAtMeasurement the value
         * @return this builder
         */
        public Builder entitlementCpuMillisAtMeasurement(
                Integer entitlementCpuMillisAtMeasurement) {
            this.entitlementCpuMillisAtMeasurement = entitlementCpuMillisAtMeasurement;
            return this;
        }

        /**
         * When the #3635 job last measured this app.
         *
         * @param measuredAt the value
         * @return this builder
         */
        public Builder measuredAt(OffsetDateTime measuredAt) {
            this.measuredAt = measuredAt;
            return this;
        }

        /**
         * p95 CPU usage over the trailing 7 days, millicores. <code>None</code> when the job ran
         * but the query returned no series.
         *
         * @param p95CpuMillis the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder p95CpuMillis(Double p95CpuMillis) {
            this.p95CpuMillis = JsonField.ofNullable(p95CpuMillis);
            return this;
        }

        /**
         * The {@code recommended_at} property.
         *
         * @param recommendedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder recommendedAt(OffsetDateTime recommendedAt) {
            this.recommendedAt = JsonField.ofNullable(recommendedAt);
            return this;
        }

        /**
         * The #3635 policy's last recommended <code>reserved_vcpu_millis</code>. <code>None</code>
         * until 48h of history has cleared the guard for this app.
         *
         * @param recommendedReservedCpuMillis the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder recommendedReservedCpuMillis(Integer recommendedReservedCpuMillis) {
            this.recommendedReservedCpuMillis = JsonField.ofNullable(recommendedReservedCpuMillis);
            return this;
        }

        /**
         * The guaranteed reservation the measurement was classified against — <code>
         * ResourceTier::cpu_request_millis</code> for the tier matching <code>
         * entitlement_cpu_millis_at_measurement</code>, under this deployment's <code>
         * CaasTierConfig</code>. What the under-sized banner's "guaranteed only …" figure is.
         * <code>None</code> when <code>direction</code> is <code>None</code> (nothing was
         * classified, so there is nothing this number would explain).
         *
         * @param reservationCpuMillisAtMeasurement the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder reservationCpuMillisAtMeasurement(
                Integer reservationCpuMillisAtMeasurement) {
            this.reservationCpuMillisAtMeasurement =
                    JsonField.ofNullable(reservationCpuMillisAtMeasurement);
            return this;
        }

        /**
         * The {@code suggested_tier} property.
         *
         * @param suggestedTier the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder suggestedTier(ResourceTier suggestedTier) {
            this.suggestedTier = JsonField.ofNullable(suggestedTier);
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
         * The {@code RightsizingSuggestionResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RightsizingSuggestionResponse build() {
            Utils.checkRequired(
                    entitlementCpuMillisAtMeasurement, "entitlement_cpu_millis_at_measurement");
            Utils.checkRequired(measuredAt, "measured_at");
            return new RightsizingSuggestionResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code RightsizingSuggestionResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RightsizingSuggestionResponse fromJson(String json) {
        return Utils.parse(json, RightsizingSuggestionResponse.class);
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
