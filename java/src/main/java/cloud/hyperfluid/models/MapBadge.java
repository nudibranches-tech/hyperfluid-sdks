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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class MapBadge {
    @JsonProperty("critical")
    private Integer critical;

    @JsonProperty("exposed")
    private Boolean exposed;

    @JsonProperty("fixable")
    private Integer fixable;

    @JsonProperty("fixable_high")
    private Integer fixableHigh;

    @JsonProperty("high")
    private Integer high;

    @JsonProperty("kind")
    private WorkloadKind kind;

    @JsonProperty("name")
    private String name;

    @JsonProperty("scan_state")
    private ScanState scanState;

    @JsonProperty("severity_max")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> severityMax = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private MapBadge() {}

    private MapBadge(Builder builder) {
        this.critical = builder.critical;
        this.exposed = builder.exposed;
        this.fixable = builder.fixable;
        this.fixableHigh = builder.fixableHigh;
        this.high = builder.high;
        this.kind = builder.kind;
        this.name = builder.name;
        this.scanState = builder.scanState;
        this.severityMax = builder.severityMax;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code MapBadge}.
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
        builder.critical = critical;
        builder.exposed = exposed;
        builder.fixable = fixable;
        builder.fixableHigh = fixableHigh;
        builder.high = high;
        builder.kind = kind;
        builder.name = name;
        builder.scanState = scanState;
        builder.severityMax = severityMax;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code critical} property.
     *
     * @return the value, never null
     */
    public Integer critical() {
        return Utils.required(critical, "critical");
    }

    /**
     * The {@code exposed} property.
     *
     * @return the value, never null
     */
    public Boolean exposed() {
        return Utils.required(exposed, "exposed");
    }

    /**
     * The {@code fixable} property.
     *
     * @return the value, never null
     */
    public Integer fixable() {
        return Utils.required(fixable, "fixable");
    }

    /**
     * <code>FixableCounts.high</code> — fixable findings that are specifically HIGH-severity,
     * mirroring how <code>high</code> above is "high-severity, fixable or not" and <code>fixable
     * </code> above is "fixable, any severity". Lets the map badge show "N fixable highs" without
     * deriving it client-side.
     *
     * @return the value, never null
     */
    public Integer fixableHigh() {
        return Utils.required(fixableHigh, "fixable_high");
    }

    /**
     * The {@code high} property.
     *
     * @return the value, never null
     */
    public Integer high() {
        return Utils.required(high, "high");
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public WorkloadKind kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code scan_state} property.
     *
     * @return the value, never null
     */
    public ScanState scanState() {
        return Utils.required(scanState, "scan_state");
    }

    /**
     * The {@code severity_max} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> severityMax() {
        return severityMax.asOptional();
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
        MapBadge that = (MapBadge) o;
        return Objects.equals(critical, that.critical)
                && Objects.equals(exposed, that.exposed)
                && Objects.equals(fixable, that.fixable)
                && Objects.equals(fixableHigh, that.fixableHigh)
                && Objects.equals(high, that.high)
                && Objects.equals(kind, that.kind)
                && Objects.equals(name, that.name)
                && Objects.equals(scanState, that.scanState)
                && Objects.equals(severityMax, that.severityMax)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                critical,
                exposed,
                fixable,
                fixableHigh,
                high,
                kind,
                name,
                scanState,
                severityMax,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "MapBadge{"
                + "critical="
                + critical
                + ", exposed="
                + exposed
                + ", fixable="
                + fixable
                + ", fixableHigh="
                + fixableHigh
                + ", high="
                + high
                + ", kind="
                + kind
                + ", name="
                + name
                + ", scanState="
                + scanState
                + ", severityMax="
                + severityMax
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link MapBadge}. */
    public static final class Builder {
        private Integer critical;
        private Boolean exposed;
        private Integer fixable;
        private Integer fixableHigh;
        private Integer high;
        private WorkloadKind kind;
        private String name;
        private ScanState scanState;
        private JsonField<String> severityMax = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code critical} property.
         *
         * @param critical the value
         * @return this builder
         */
        public Builder critical(Integer critical) {
            this.critical = critical;
            return this;
        }

        /**
         * The {@code exposed} property.
         *
         * @param exposed the value
         * @return this builder
         */
        public Builder exposed(Boolean exposed) {
            this.exposed = exposed;
            return this;
        }

        /**
         * The {@code fixable} property.
         *
         * @param fixable the value
         * @return this builder
         */
        public Builder fixable(Integer fixable) {
            this.fixable = fixable;
            return this;
        }

        /**
         * <code>FixableCounts.high</code> — fixable findings that are specifically HIGH-severity,
         * mirroring how <code>high</code> above is "high-severity, fixable or not" and <code>
         * fixable</code> above is "fixable, any severity". Lets the map badge show "N fixable
         * highs" without deriving it client-side.
         *
         * @param fixableHigh the value
         * @return this builder
         */
        public Builder fixableHigh(Integer fixableHigh) {
            this.fixableHigh = fixableHigh;
            return this;
        }

        /**
         * The {@code high} property.
         *
         * @param high the value
         * @return this builder
         */
        public Builder high(Integer high) {
            this.high = high;
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(WorkloadKind kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The {@code name} property.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code scan_state} property.
         *
         * @param scanState the value
         * @return this builder
         */
        public Builder scanState(ScanState scanState) {
            this.scanState = scanState;
            return this;
        }

        /**
         * The {@code severity_max} property.
         *
         * @param severityMax the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder severityMax(String severityMax) {
            this.severityMax = JsonField.ofNullable(severityMax);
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
         * The {@code MapBadge}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public MapBadge build() {
            Utils.checkRequired(critical, "critical");
            Utils.checkRequired(exposed, "exposed");
            Utils.checkRequired(fixable, "fixable");
            Utils.checkRequired(fixableHigh, "fixable_high");
            Utils.checkRequired(high, "high");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(scanState, "scan_state");
            return new MapBadge(this);
        }
    }

    /**
     * Parse {@code json} as {@code MapBadge}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static MapBadge fromJson(String json) {
        return Utils.parse(json, MapBadge.class);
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
