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
 * One signal's effective thresholds. <code>*_is_override</code> tells the UI whether it is showing
 * a platform default or the org's own value, so "reset to default" can be offered only when it
 * means something.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SignalThresholdsDto {
    @JsonProperty("critical_is_override")
    private Boolean criticalIsOverride;

    @JsonProperty("critical_pct")
    private Integer criticalPct;

    @JsonProperty("signal")
    private String signal;

    @JsonProperty("warning_is_override")
    private Boolean warningIsOverride;

    @JsonProperty("warning_pct")
    private Integer warningPct;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SignalThresholdsDto() {}

    private SignalThresholdsDto(Builder builder) {
        this.criticalIsOverride = builder.criticalIsOverride;
        this.criticalPct = builder.criticalPct;
        this.signal = builder.signal;
        this.warningIsOverride = builder.warningIsOverride;
        this.warningPct = builder.warningPct;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SignalThresholdsDto}.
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
        builder.criticalIsOverride = criticalIsOverride;
        builder.criticalPct = criticalPct;
        builder.signal = signal;
        builder.warningIsOverride = warningIsOverride;
        builder.warningPct = warningPct;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code critical_is_override} property.
     *
     * @return the value, never null
     */
    public Boolean criticalIsOverride() {
        return Utils.required(criticalIsOverride, "critical_is_override");
    }

    /**
     * The {@code critical_pct} property.
     *
     * @return the value, never null
     */
    public Integer criticalPct() {
        return Utils.required(criticalPct, "critical_pct");
    }

    /**
     * <code>pvc_disk</code> | <code>bucket_quota</code> | <code>storage_limit</code>. <code>
     * cfs_throttling</code> never appears here — its threshold is fixed platform-wide (see <code>
     * AlertSignal::is_overridable</code>).
     *
     * @return the value, never null
     */
    public String signal() {
        return Utils.required(signal, "signal");
    }

    /**
     * The {@code warning_is_override} property.
     *
     * @return the value, never null
     */
    public Boolean warningIsOverride() {
        return Utils.required(warningIsOverride, "warning_is_override");
    }

    /**
     * The {@code warning_pct} property.
     *
     * @return the value, never null
     */
    public Integer warningPct() {
        return Utils.required(warningPct, "warning_pct");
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
        SignalThresholdsDto that = (SignalThresholdsDto) o;
        return Objects.equals(criticalIsOverride, that.criticalIsOverride)
                && Objects.equals(criticalPct, that.criticalPct)
                && Objects.equals(signal, that.signal)
                && Objects.equals(warningIsOverride, that.warningIsOverride)
                && Objects.equals(warningPct, that.warningPct)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                criticalIsOverride,
                criticalPct,
                signal,
                warningIsOverride,
                warningPct,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "SignalThresholdsDto{"
                + "criticalIsOverride="
                + criticalIsOverride
                + ", criticalPct="
                + criticalPct
                + ", signal="
                + signal
                + ", warningIsOverride="
                + warningIsOverride
                + ", warningPct="
                + warningPct
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SignalThresholdsDto}. */
    public static final class Builder {
        private Boolean criticalIsOverride;
        private Integer criticalPct;
        private String signal;
        private Boolean warningIsOverride;
        private Integer warningPct;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code critical_is_override} property.
         *
         * @param criticalIsOverride the value
         * @return this builder
         */
        public Builder criticalIsOverride(Boolean criticalIsOverride) {
            this.criticalIsOverride = criticalIsOverride;
            return this;
        }

        /**
         * The {@code critical_pct} property.
         *
         * @param criticalPct the value
         * @return this builder
         */
        public Builder criticalPct(Integer criticalPct) {
            this.criticalPct = criticalPct;
            return this;
        }

        /**
         * <code>pvc_disk</code> | <code>bucket_quota</code> | <code>storage_limit</code>. <code>
         * cfs_throttling</code> never appears here — its threshold is fixed platform-wide (see
         * <code>AlertSignal::is_overridable</code>).
         *
         * @param signal the value
         * @return this builder
         */
        public Builder signal(String signal) {
            this.signal = signal;
            return this;
        }

        /**
         * The {@code warning_is_override} property.
         *
         * @param warningIsOverride the value
         * @return this builder
         */
        public Builder warningIsOverride(Boolean warningIsOverride) {
            this.warningIsOverride = warningIsOverride;
            return this;
        }

        /**
         * The {@code warning_pct} property.
         *
         * @param warningPct the value
         * @return this builder
         */
        public Builder warningPct(Integer warningPct) {
            this.warningPct = warningPct;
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
         * The {@code SignalThresholdsDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SignalThresholdsDto build() {
            Utils.checkRequired(criticalIsOverride, "critical_is_override");
            Utils.checkRequired(criticalPct, "critical_pct");
            Utils.checkRequired(signal, "signal");
            Utils.checkRequired(warningIsOverride, "warning_is_override");
            Utils.checkRequired(warningPct, "warning_pct");
            return new SignalThresholdsDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code SignalThresholdsDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SignalThresholdsDto fromJson(String json) {
        return Utils.parse(json, SignalThresholdsDto.class);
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
