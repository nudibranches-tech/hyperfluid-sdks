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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SetThresholdsBody {
    @JsonProperty("critical_pct")
    private Integer criticalPct;

    @JsonProperty("warning_pct")
    private Integer warningPct;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SetThresholdsBody() {}

    private SetThresholdsBody(Builder builder) {
        this.criticalPct = builder.criticalPct;
        this.warningPct = builder.warningPct;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SetThresholdsBody}.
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
        builder.criticalPct = criticalPct;
        builder.warningPct = warningPct;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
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
        SetThresholdsBody that = (SetThresholdsBody) o;
        return Objects.equals(criticalPct, that.criticalPct)
                && Objects.equals(warningPct, that.warningPct)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(criticalPct, warningPct, additionalProperties);
    }

    @Override
    public String toString() {
        return "SetThresholdsBody{"
                + "criticalPct="
                + criticalPct
                + ", warningPct="
                + warningPct
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SetThresholdsBody}. */
    public static final class Builder {
        private Integer criticalPct;
        private Integer warningPct;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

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
         * The {@code SetThresholdsBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SetThresholdsBody build() {
            Utils.checkRequired(criticalPct, "critical_pct");
            Utils.checkRequired(warningPct, "warning_pct");
            return new SetThresholdsBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code SetThresholdsBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SetThresholdsBody fromJson(String json) {
        return Utils.parse(json, SetThresholdsBody.class);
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
