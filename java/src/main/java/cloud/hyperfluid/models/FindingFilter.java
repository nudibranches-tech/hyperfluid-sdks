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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * Which findings count. A finding counts when it passes every filter set.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class FindingFilter {
    @JsonProperty("classes_any")
    private List<RiskClass> classesAny;

    @JsonProperty("fixable_only")
    private Boolean fixableOnly;

    @JsonProperty("kev_only")
    private Boolean kevOnly;

    @JsonProperty("min_cvss")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Double> minCvss = JsonField.missing();

    @JsonProperty("min_epss")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Double> minEpss = JsonField.missing();

    @JsonProperty("min_severity")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Severity> minSeverity = JsonField.missing();

    @JsonProperty("older_than_days")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> olderThanDays = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private FindingFilter() {}

    private FindingFilter(Builder builder) {
        this.classesAny = Utils.copyList(builder.classesAny);
        this.fixableOnly = builder.fixableOnly;
        this.kevOnly = builder.kevOnly;
        this.minCvss = builder.minCvss;
        this.minEpss = builder.minEpss;
        this.minSeverity = builder.minSeverity;
        this.olderThanDays = builder.olderThanDays;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code FindingFilter}.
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
        builder.classesAny = Utils.mutableList(classesAny);
        builder.fixableOnly = fixableOnly;
        builder.kevOnly = kevOnly;
        builder.minCvss = minCvss;
        builder.minEpss = minEpss;
        builder.minSeverity = minSeverity;
        builder.olderThanDays = olderThanDays;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The finding has at least one of these classes.
     *
     * @return the value, empty when unset
     */
    public Optional<List<RiskClass>> classesAny() {
        return Optional.ofNullable(classesAny);
    }

    /**
     * Only findings a fixed version exists for.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> fixableOnly() {
        return Optional.ofNullable(fixableOnly);
    }

    /**
     * Only known-exploited (CISA KEV) findings.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> kevOnly() {
        return Optional.ofNullable(kevOnly);
    }

    /**
     * CVSS base score at least this (0–10).
     *
     * @return the value, empty when unset or null
     */
    public Optional<Double> minCvss() {
        return minCvss.asOptional();
    }

    /**
     * EPSS probability at least this (0–1).
     *
     * @return the value, empty when unset or null
     */
    public Optional<Double> minEpss() {
        return minEpss.asOptional();
    }

    /**
     * The {@code min_severity} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Severity> minSeverity() {
        return minSeverity.asOptional();
    }

    /**
     * Only findings published more than this many days ago (the fix SLA).
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> olderThanDays() {
        return olderThanDays.asOptional();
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
        FindingFilter that = (FindingFilter) o;
        return Objects.equals(classesAny, that.classesAny)
                && Objects.equals(fixableOnly, that.fixableOnly)
                && Objects.equals(kevOnly, that.kevOnly)
                && Objects.equals(minCvss, that.minCvss)
                && Objects.equals(minEpss, that.minEpss)
                && Objects.equals(minSeverity, that.minSeverity)
                && Objects.equals(olderThanDays, that.olderThanDays)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                classesAny,
                fixableOnly,
                kevOnly,
                minCvss,
                minEpss,
                minSeverity,
                olderThanDays,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "FindingFilter{"
                + "classesAny="
                + classesAny
                + ", fixableOnly="
                + fixableOnly
                + ", kevOnly="
                + kevOnly
                + ", minCvss="
                + minCvss
                + ", minEpss="
                + minEpss
                + ", minSeverity="
                + minSeverity
                + ", olderThanDays="
                + olderThanDays
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link FindingFilter}. */
    public static final class Builder {
        private List<RiskClass> classesAny;
        private Boolean fixableOnly;
        private Boolean kevOnly;
        private JsonField<Double> minCvss = JsonField.missing();
        private JsonField<Double> minEpss = JsonField.missing();
        private JsonField<Severity> minSeverity = JsonField.missing();
        private JsonField<Integer> olderThanDays = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The finding has at least one of these classes.
         *
         * @param classesAny the value
         * @return this builder
         */
        public Builder classesAny(List<RiskClass> classesAny) {
            this.classesAny = Utils.mutableList(classesAny);
            return this;
        }

        /**
         * Adds an item to {@code classes_any}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addClassesAnyItem(RiskClass item) {
            if (this.classesAny == null) {
                this.classesAny = new ArrayList<>();
            }
            this.classesAny.add(item);
            return this;
        }

        /**
         * Only findings a fixed version exists for.
         *
         * @param fixableOnly the value
         * @return this builder
         */
        public Builder fixableOnly(Boolean fixableOnly) {
            this.fixableOnly = fixableOnly;
            return this;
        }

        /**
         * Only known-exploited (CISA KEV) findings.
         *
         * @param kevOnly the value
         * @return this builder
         */
        public Builder kevOnly(Boolean kevOnly) {
            this.kevOnly = kevOnly;
            return this;
        }

        /**
         * CVSS base score at least this (0–10).
         *
         * @param minCvss the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder minCvss(Double minCvss) {
            this.minCvss = JsonField.ofNullable(minCvss);
            return this;
        }

        /**
         * EPSS probability at least this (0–1).
         *
         * @param minEpss the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder minEpss(Double minEpss) {
            this.minEpss = JsonField.ofNullable(minEpss);
            return this;
        }

        /**
         * The {@code min_severity} property.
         *
         * @param minSeverity the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder minSeverity(Severity minSeverity) {
            this.minSeverity = JsonField.ofNullable(minSeverity);
            return this;
        }

        /**
         * Only findings published more than this many days ago (the fix SLA).
         *
         * @param olderThanDays the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder olderThanDays(Integer olderThanDays) {
            this.olderThanDays = JsonField.ofNullable(olderThanDays);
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
         * The {@code FindingFilter}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public FindingFilter build() {
            return new FindingFilter(this);
        }
    }

    /**
     * Parse {@code json} as {@code FindingFilter}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static FindingFilter fromJson(String json) {
        return Utils.parse(json, FindingFilter.class);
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
