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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Typical load of a model for one hour of the week, in platform local time.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class LoadCell {
    @JsonProperty("busy_load")
    private Double busyLoad;

    @JsonProperty("hour")
    private Integer hour;

    @JsonProperty("samples")
    private Integer samples;

    @JsonProperty("typical_load")
    private Double typicalLoad;

    @JsonProperty("weekday")
    private Integer weekday;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private LoadCell() {}

    private LoadCell(Builder builder) {
        this.busyLoad = builder.busyLoad;
        this.hour = builder.hour;
        this.samples = builder.samples;
        this.typicalLoad = builder.typicalLoad;
        this.weekday = builder.weekday;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code LoadCell}.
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
        builder.busyLoad = busyLoad;
        builder.hour = hour;
        builder.samples = samples;
        builder.typicalLoad = typicalLoad;
        builder.weekday = weekday;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * 90th percentile of the same ratio: how busy the busy days get.
     *
     * @return the value, never null
     */
    public Double busyLoad() {
        return Utils.required(busyLoad, "busy_load");
    }

    /**
     * 0..=23.
     *
     * @return the value, never null
     */
    public Integer hour() {
        return Utils.required(hour, "hour");
    }

    /**
     * Hourly samples behind the cell.
     *
     * @return the value, never null
     */
    public Integer samples() {
        return Utils.required(samples, "samples");
    }

    /**
     * Median of in-flight / capacity over the window, 0 = idle, 1 = full.
     *
     * @return the value, never null
     */
    public Double typicalLoad() {
        return Utils.required(typicalLoad, "typical_load");
    }

    /**
     * 0 = Monday ... 6 = Sunday.
     *
     * @return the value, never null
     */
    public Integer weekday() {
        return Utils.required(weekday, "weekday");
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
        LoadCell that = (LoadCell) o;
        return Objects.equals(busyLoad, that.busyLoad)
                && Objects.equals(hour, that.hour)
                && Objects.equals(samples, that.samples)
                && Objects.equals(typicalLoad, that.typicalLoad)
                && Objects.equals(weekday, that.weekday)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(busyLoad, hour, samples, typicalLoad, weekday, additionalProperties);
    }

    @Override
    public String toString() {
        return "LoadCell{"
                + "busyLoad="
                + busyLoad
                + ", hour="
                + hour
                + ", samples="
                + samples
                + ", typicalLoad="
                + typicalLoad
                + ", weekday="
                + weekday
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link LoadCell}. */
    public static final class Builder {
        private Double busyLoad;
        private Integer hour;
        private Integer samples;
        private Double typicalLoad;
        private Integer weekday;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * 90th percentile of the same ratio: how busy the busy days get.
         *
         * @param busyLoad the value
         * @return this builder
         */
        public Builder busyLoad(Double busyLoad) {
            this.busyLoad = busyLoad;
            return this;
        }

        /**
         * 0..=23.
         *
         * @param hour the value
         * @return this builder
         */
        public Builder hour(Integer hour) {
            this.hour = hour;
            return this;
        }

        /**
         * Hourly samples behind the cell.
         *
         * @param samples the value
         * @return this builder
         */
        public Builder samples(Integer samples) {
            this.samples = samples;
            return this;
        }

        /**
         * Median of in-flight / capacity over the window, 0 = idle, 1 = full.
         *
         * @param typicalLoad the value
         * @return this builder
         */
        public Builder typicalLoad(Double typicalLoad) {
            this.typicalLoad = typicalLoad;
            return this;
        }

        /**
         * 0 = Monday ... 6 = Sunday.
         *
         * @param weekday the value
         * @return this builder
         */
        public Builder weekday(Integer weekday) {
            this.weekday = weekday;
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
         * The {@code LoadCell}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public LoadCell build() {
            Utils.checkRequired(busyLoad, "busy_load");
            Utils.checkRequired(hour, "hour");
            Utils.checkRequired(samples, "samples");
            Utils.checkRequired(typicalLoad, "typical_load");
            Utils.checkRequired(weekday, "weekday");
            return new LoadCell(this);
        }
    }

    /**
     * Parse {@code json} as {@code LoadCell}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static LoadCell fromJson(String json) {
        return Utils.parse(json, LoadCell.class);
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
