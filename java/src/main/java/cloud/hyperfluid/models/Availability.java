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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * <code>GET .../sapience/availability</code> answer.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Availability {
    @JsonProperty("load")
    private List<LoadCell> load;

    @JsonProperty("model")
    private String model;

    @JsonProperty("off_peak_discount_percent")
    private Integer offPeakDiscountPercent;

    @JsonProperty("off_peak_windows")
    private List<OffPeakWindow> offPeakWindows;

    @JsonProperty("own_usage")
    private List<OwnUsageCell> ownUsage;

    @JsonProperty("state")
    private AvailabilityState state;

    @JsonProperty("time_zone")
    private String timeZone;

    @JsonProperty("window_days")
    private Long windowDays;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Availability() {}

    private Availability(Builder builder) {
        this.load = Utils.copyList(builder.load);
        this.model = builder.model;
        this.offPeakDiscountPercent = builder.offPeakDiscountPercent;
        this.offPeakWindows = Utils.copyList(builder.offPeakWindows);
        this.ownUsage = Utils.copyList(builder.ownUsage);
        this.state = builder.state;
        this.timeZone = builder.timeZone;
        this.windowDays = builder.windowDays;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Availability}.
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
        builder.load = Utils.mutableList(load);
        builder.model = model;
        builder.offPeakDiscountPercent = offPeakDiscountPercent;
        builder.offPeakWindows = Utils.mutableList(offPeakWindows);
        builder.ownUsage = Utils.mutableList(ownUsage);
        builder.state = state;
        builder.timeZone = timeZone;
        builder.windowDays = windowDays;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * 7 x 24 cells at most; empty on <code>no_capacity_data</code>.
     *
     * @return the value, never null
     */
    public List<LoadCell> load() {
        return Utils.required(load, "load");
    }

    /**
     * The {@code model} property.
     *
     * @return the value, never null
     */
    public String model() {
        return Utils.required(model, "model");
    }

    /**
     * The discount a call to this model earns off-peak, percent (the model's own, or the
     * platform's). Zero when the model is switched off.
     *
     * @return the value, never null
     */
    public Integer offPeakDiscountPercent() {
        return Utils.required(offPeakDiscountPercent, "off_peak_discount_percent");
    }

    /**
     * Off-peak windows of the next 7 days. Empty when the schedule is off.
     *
     * @return the value, never null
     */
    public List<OffPeakWindow> offPeakWindows() {
        return Utils.required(offPeakWindows, "off_peak_windows");
    }

    /**
     * The {@code own_usage} property.
     *
     * @return the value, never null
     */
    public List<OwnUsageCell> ownUsage() {
        return Utils.required(ownUsage, "own_usage");
    }

    /**
     * The {@code state} property.
     *
     * @return the value, never null
     */
    public AvailabilityState state() {
        return Utils.required(state, "state");
    }

    /**
     * The {@code time_zone} property.
     *
     * @return the value, never null
     */
    public String timeZone() {
        return Utils.required(timeZone, "time_zone");
    }

    /**
     * The {@code window_days} property.
     *
     * @return the value, never null
     */
    public Long windowDays() {
        return Utils.required(windowDays, "window_days");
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
        Availability that = (Availability) o;
        return Objects.equals(load, that.load)
                && Objects.equals(model, that.model)
                && Objects.equals(offPeakDiscountPercent, that.offPeakDiscountPercent)
                && Objects.equals(offPeakWindows, that.offPeakWindows)
                && Objects.equals(ownUsage, that.ownUsage)
                && Objects.equals(state, that.state)
                && Objects.equals(timeZone, that.timeZone)
                && Objects.equals(windowDays, that.windowDays)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                load,
                model,
                offPeakDiscountPercent,
                offPeakWindows,
                ownUsage,
                state,
                timeZone,
                windowDays,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "Availability{"
                + "load="
                + load
                + ", model="
                + model
                + ", offPeakDiscountPercent="
                + offPeakDiscountPercent
                + ", offPeakWindows="
                + offPeakWindows
                + ", ownUsage="
                + ownUsage
                + ", state="
                + state
                + ", timeZone="
                + timeZone
                + ", windowDays="
                + windowDays
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Availability}. */
    public static final class Builder {
        private List<LoadCell> load;
        private String model;
        private Integer offPeakDiscountPercent;
        private List<OffPeakWindow> offPeakWindows;
        private List<OwnUsageCell> ownUsage;
        private AvailabilityState state;
        private String timeZone;
        private Long windowDays;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * 7 x 24 cells at most; empty on <code>no_capacity_data</code>.
         *
         * @param load the value
         * @return this builder
         */
        public Builder load(List<LoadCell> load) {
            this.load = Utils.mutableList(load);
            return this;
        }

        /**
         * Adds an item to {@code load}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addLoadItem(LoadCell item) {
            if (this.load == null) {
                this.load = new ArrayList<>();
            }
            this.load.add(item);
            return this;
        }

        /**
         * The {@code model} property.
         *
         * @param model the value
         * @return this builder
         */
        public Builder model(String model) {
            this.model = model;
            return this;
        }

        /**
         * The discount a call to this model earns off-peak, percent (the model's own, or the
         * platform's). Zero when the model is switched off.
         *
         * @param offPeakDiscountPercent the value
         * @return this builder
         */
        public Builder offPeakDiscountPercent(Integer offPeakDiscountPercent) {
            this.offPeakDiscountPercent = offPeakDiscountPercent;
            return this;
        }

        /**
         * Off-peak windows of the next 7 days. Empty when the schedule is off.
         *
         * @param offPeakWindows the value
         * @return this builder
         */
        public Builder offPeakWindows(List<OffPeakWindow> offPeakWindows) {
            this.offPeakWindows = Utils.mutableList(offPeakWindows);
            return this;
        }

        /**
         * Adds an item to {@code off_peak_windows}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addOffPeakWindowsItem(OffPeakWindow item) {
            if (this.offPeakWindows == null) {
                this.offPeakWindows = new ArrayList<>();
            }
            this.offPeakWindows.add(item);
            return this;
        }

        /**
         * The {@code own_usage} property.
         *
         * @param ownUsage the value
         * @return this builder
         */
        public Builder ownUsage(List<OwnUsageCell> ownUsage) {
            this.ownUsage = Utils.mutableList(ownUsage);
            return this;
        }

        /**
         * Adds an item to {@code own_usage}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addOwnUsageItem(OwnUsageCell item) {
            if (this.ownUsage == null) {
                this.ownUsage = new ArrayList<>();
            }
            this.ownUsage.add(item);
            return this;
        }

        /**
         * The {@code state} property.
         *
         * @param state the value
         * @return this builder
         */
        public Builder state(AvailabilityState state) {
            this.state = state;
            return this;
        }

        /**
         * The {@code time_zone} property.
         *
         * @param timeZone the value
         * @return this builder
         */
        public Builder timeZone(String timeZone) {
            this.timeZone = timeZone;
            return this;
        }

        /**
         * The {@code window_days} property.
         *
         * @param windowDays the value
         * @return this builder
         */
        public Builder windowDays(Long windowDays) {
            this.windowDays = windowDays;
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
         * The {@code Availability}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Availability build() {
            Utils.checkRequired(load, "load");
            Utils.checkRequired(model, "model");
            Utils.checkRequired(offPeakDiscountPercent, "off_peak_discount_percent");
            Utils.checkRequired(offPeakWindows, "off_peak_windows");
            Utils.checkRequired(ownUsage, "own_usage");
            Utils.checkRequired(state, "state");
            Utils.checkRequired(timeZone, "time_zone");
            Utils.checkRequired(windowDays, "window_days");
            return new Availability(this);
        }
    }

    /**
     * Parse {@code json} as {@code Availability}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static Availability fromJson(String json) {
        return Utils.parse(json, Availability.class);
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
