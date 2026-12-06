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
 * <code>GET .../sapience/budgets</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class BudgetsOverview {
    @JsonProperty("default_class")
    private String defaultClass;

    @JsonProperty("enforce_monthly")
    private Boolean enforceMonthly;

    @JsonProperty("models")
    private List<ModelServiceClass> models;

    @JsonProperty("month_end")
    private OffsetDateTime monthEnd;

    @JsonProperty("month_start")
    private OffsetDateTime monthStart;

    @JsonProperty("off_peak")
    private OffPeakState offPeak;

    @JsonProperty("offpeak_eligible")
    private Boolean offpeakEligible;

    @JsonProperty("scopes")
    private List<ScopeBudget> scopes;

    @JsonProperty("slot_end")
    private OffsetDateTime slotEnd;

    @JsonProperty("slot_start")
    private OffsetDateTime slotStart;

    @JsonProperty("time_zone")
    private String timeZone;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private BudgetsOverview() {}

    private BudgetsOverview(Builder builder) {
        this.defaultClass = builder.defaultClass;
        this.enforceMonthly = builder.enforceMonthly;
        this.models = Utils.copyList(builder.models);
        this.monthEnd = builder.monthEnd;
        this.monthStart = builder.monthStart;
        this.offPeak = builder.offPeak;
        this.offpeakEligible = builder.offpeakEligible;
        this.scopes = Utils.copyList(builder.scopes);
        this.slotEnd = builder.slotEnd;
        this.slotStart = builder.slotStart;
        this.timeZone = builder.timeZone;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code BudgetsOverview}.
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
        builder.defaultClass = defaultClass;
        builder.enforceMonthly = enforceMonthly;
        builder.models = Utils.mutableList(models);
        builder.monthEnd = monthEnd;
        builder.monthStart = monthStart;
        builder.offPeak = offPeak;
        builder.offpeakEligible = offpeakEligible;
        builder.scopes = Utils.mutableList(scopes);
        builder.slotEnd = slotEnd;
        builder.slotStart = slotStart;
        builder.timeZone = timeZone;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The class the organization gets on a model whose policy does not list it.
     *
     * @return the value, never null
     */
    public String defaultClass() {
        return Utils.required(defaultClass, "default_class");
    }

    /**
     * Month budgets are enforced (D7). Month limits are listed either way.
     *
     * @return the value, never null
     */
    public Boolean enforceMonthly() {
        return Utils.required(enforceMonthly, "enforce_monthly");
    }

    /**
     * The {@code models} property.
     *
     * @return the value, never null
     */
    public List<ModelServiceClass> models() {
        return Utils.required(models, "models");
    }

    /**
     * First instant of the next calendar month.
     *
     * @return the value, never null
     */
    public OffsetDateTime monthEnd() {
        return Utils.required(monthEnd, "month_end");
    }

    /**
     * First instant of the current calendar month.
     *
     * @return the value, never null
     */
    public OffsetDateTime monthStart() {
        return Utils.required(monthStart, "month_start");
    }

    /**
     * The {@code off_peak} property.
     *
     * @return the value, never null
     */
    public OffPeakState offPeak() {
        return Utils.required(offPeak, "off_peak");
    }

    /**
     * The organization may use off-peak-only keys and earn the discount.
     *
     * @return the value, never null
     */
    public Boolean offpeakEligible() {
        return Utils.required(offpeakEligible, "offpeak_eligible");
    }

    /**
     * The {@code scopes} property.
     *
     * @return the value, never null
     */
    public List<ScopeBudget> scopes() {
        return Utils.required(scopes, "scopes");
    }

    /**
     * First instant of the next slot.
     *
     * @return the value, never null
     */
    public OffsetDateTime slotEnd() {
        return Utils.required(slotEnd, "slot_end");
    }

    /**
     * First instant of the current 2h slot.
     *
     * @return the value, never null
     */
    public OffsetDateTime slotStart() {
        return Utils.required(slotStart, "slot_start");
    }

    /**
     * IANA name of the platform time zone the slots and the month follow.
     *
     * @return the value, never null
     */
    public String timeZone() {
        return Utils.required(timeZone, "time_zone");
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
        BudgetsOverview that = (BudgetsOverview) o;
        return Objects.equals(defaultClass, that.defaultClass)
                && Objects.equals(enforceMonthly, that.enforceMonthly)
                && Objects.equals(models, that.models)
                && Objects.equals(monthEnd, that.monthEnd)
                && Objects.equals(monthStart, that.monthStart)
                && Objects.equals(offPeak, that.offPeak)
                && Objects.equals(offpeakEligible, that.offpeakEligible)
                && Objects.equals(scopes, that.scopes)
                && Objects.equals(slotEnd, that.slotEnd)
                && Objects.equals(slotStart, that.slotStart)
                && Objects.equals(timeZone, that.timeZone)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                defaultClass,
                enforceMonthly,
                models,
                monthEnd,
                monthStart,
                offPeak,
                offpeakEligible,
                scopes,
                slotEnd,
                slotStart,
                timeZone,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "BudgetsOverview{"
                + "defaultClass="
                + defaultClass
                + ", enforceMonthly="
                + enforceMonthly
                + ", models="
                + models
                + ", monthEnd="
                + monthEnd
                + ", monthStart="
                + monthStart
                + ", offPeak="
                + offPeak
                + ", offpeakEligible="
                + offpeakEligible
                + ", scopes="
                + scopes
                + ", slotEnd="
                + slotEnd
                + ", slotStart="
                + slotStart
                + ", timeZone="
                + timeZone
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link BudgetsOverview}. */
    public static final class Builder {
        private String defaultClass;
        private Boolean enforceMonthly;
        private List<ModelServiceClass> models;
        private OffsetDateTime monthEnd;
        private OffsetDateTime monthStart;
        private OffPeakState offPeak;
        private Boolean offpeakEligible;
        private List<ScopeBudget> scopes;
        private OffsetDateTime slotEnd;
        private OffsetDateTime slotStart;
        private String timeZone;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The class the organization gets on a model whose policy does not list it.
         *
         * @param defaultClass the value
         * @return this builder
         */
        public Builder defaultClass(String defaultClass) {
            this.defaultClass = defaultClass;
            return this;
        }

        /**
         * Month budgets are enforced (D7). Month limits are listed either way.
         *
         * @param enforceMonthly the value
         * @return this builder
         */
        public Builder enforceMonthly(Boolean enforceMonthly) {
            this.enforceMonthly = enforceMonthly;
            return this;
        }

        /**
         * The {@code models} property.
         *
         * @param models the value
         * @return this builder
         */
        public Builder models(List<ModelServiceClass> models) {
            this.models = Utils.mutableList(models);
            return this;
        }

        /**
         * Adds an item to {@code models}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addModelsItem(ModelServiceClass item) {
            if (this.models == null) {
                this.models = new ArrayList<>();
            }
            this.models.add(item);
            return this;
        }

        /**
         * First instant of the next calendar month.
         *
         * @param monthEnd the value
         * @return this builder
         */
        public Builder monthEnd(OffsetDateTime monthEnd) {
            this.monthEnd = monthEnd;
            return this;
        }

        /**
         * First instant of the current calendar month.
         *
         * @param monthStart the value
         * @return this builder
         */
        public Builder monthStart(OffsetDateTime monthStart) {
            this.monthStart = monthStart;
            return this;
        }

        /**
         * The {@code off_peak} property.
         *
         * @param offPeak the value
         * @return this builder
         */
        public Builder offPeak(OffPeakState offPeak) {
            this.offPeak = offPeak;
            return this;
        }

        /**
         * The organization may use off-peak-only keys and earn the discount.
         *
         * @param offpeakEligible the value
         * @return this builder
         */
        public Builder offpeakEligible(Boolean offpeakEligible) {
            this.offpeakEligible = offpeakEligible;
            return this;
        }

        /**
         * The {@code scopes} property.
         *
         * @param scopes the value
         * @return this builder
         */
        public Builder scopes(List<ScopeBudget> scopes) {
            this.scopes = Utils.mutableList(scopes);
            return this;
        }

        /**
         * Adds an item to {@code scopes}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addScopesItem(ScopeBudget item) {
            if (this.scopes == null) {
                this.scopes = new ArrayList<>();
            }
            this.scopes.add(item);
            return this;
        }

        /**
         * First instant of the next slot.
         *
         * @param slotEnd the value
         * @return this builder
         */
        public Builder slotEnd(OffsetDateTime slotEnd) {
            this.slotEnd = slotEnd;
            return this;
        }

        /**
         * First instant of the current 2h slot.
         *
         * @param slotStart the value
         * @return this builder
         */
        public Builder slotStart(OffsetDateTime slotStart) {
            this.slotStart = slotStart;
            return this;
        }

        /**
         * IANA name of the platform time zone the slots and the month follow.
         *
         * @param timeZone the value
         * @return this builder
         */
        public Builder timeZone(String timeZone) {
            this.timeZone = timeZone;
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
         * The {@code BudgetsOverview}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public BudgetsOverview build() {
            Utils.checkRequired(defaultClass, "default_class");
            Utils.checkRequired(enforceMonthly, "enforce_monthly");
            Utils.checkRequired(models, "models");
            Utils.checkRequired(monthEnd, "month_end");
            Utils.checkRequired(monthStart, "month_start");
            Utils.checkRequired(offPeak, "off_peak");
            Utils.checkRequired(offpeakEligible, "offpeak_eligible");
            Utils.checkRequired(scopes, "scopes");
            Utils.checkRequired(slotEnd, "slot_end");
            Utils.checkRequired(slotStart, "slot_start");
            Utils.checkRequired(timeZone, "time_zone");
            return new BudgetsOverview(this);
        }
    }

    /**
     * Parse {@code json} as {@code BudgetsOverview}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static BudgetsOverview fromJson(String json) {
        return Utils.parse(json, BudgetsOverview.class);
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
