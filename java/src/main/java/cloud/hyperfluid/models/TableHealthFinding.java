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
 * One reason a table is not healthy.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class TableHealthFinding {
    @JsonProperty("kind")
    private TableHealthFindingKind kind;

    @JsonProperty("observed")
    private Double observed;

    @JsonProperty("remedy")
    private String remedy;

    @JsonProperty("severity")
    private TableHealthSeverity severity;

    @JsonProperty("threshold")
    private Double threshold;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private TableHealthFinding() {}

    private TableHealthFinding(Builder builder) {
        this.kind = builder.kind;
        this.observed = builder.observed;
        this.remedy = builder.remedy;
        this.severity = builder.severity;
        this.threshold = builder.threshold;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code TableHealthFinding}.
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
        builder.kind = kind;
        builder.observed = observed;
        builder.remedy = remedy;
        builder.severity = severity;
        builder.threshold = threshold;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public TableHealthFindingKind kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The measured value. Its unit depends on <code>kind</code>; see the variant docs.
     *
     * @return the value, never null
     */
    public Double observed() {
        return Utils.required(observed, "observed");
    }

    /**
     * The maintenance operation that fixes it — <code>compact_files</code>, <code>expire_snapshots
     * </code>.
     *
     * @return the value, never null
     */
    public String remedy() {
        return Utils.required(remedy, "remedy");
    }

    /**
     * The {@code severity} property.
     *
     * @return the value, never null
     */
    public TableHealthSeverity severity() {
        return Utils.required(severity, "severity");
    }

    /**
     * The value <code>observed</code> had to cross for this finding to fire, on the same scale.
     * Returned so the UI can say what the verdict was measured against instead of asking the reader
     * to trust it.
     *
     * @return the value, never null
     */
    public Double threshold() {
        return Utils.required(threshold, "threshold");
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
        TableHealthFinding that = (TableHealthFinding) o;
        return Objects.equals(kind, that.kind)
                && Objects.equals(observed, that.observed)
                && Objects.equals(remedy, that.remedy)
                && Objects.equals(severity, that.severity)
                && Objects.equals(threshold, that.threshold)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(kind, observed, remedy, severity, threshold, additionalProperties);
    }

    @Override
    public String toString() {
        return "TableHealthFinding{"
                + "kind="
                + kind
                + ", observed="
                + observed
                + ", remedy="
                + remedy
                + ", severity="
                + severity
                + ", threshold="
                + threshold
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link TableHealthFinding}. */
    public static final class Builder {
        private TableHealthFindingKind kind;
        private Double observed;
        private String remedy;
        private TableHealthSeverity severity;
        private Double threshold;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(TableHealthFindingKind kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The measured value. Its unit depends on <code>kind</code>; see the variant docs.
         *
         * @param observed the value
         * @return this builder
         */
        public Builder observed(Double observed) {
            this.observed = observed;
            return this;
        }

        /**
         * The maintenance operation that fixes it — <code>compact_files</code>, <code>
         * expire_snapshots</code>.
         *
         * @param remedy the value
         * @return this builder
         */
        public Builder remedy(String remedy) {
            this.remedy = remedy;
            return this;
        }

        /**
         * The {@code severity} property.
         *
         * @param severity the value
         * @return this builder
         */
        public Builder severity(TableHealthSeverity severity) {
            this.severity = severity;
            return this;
        }

        /**
         * The value <code>observed</code> had to cross for this finding to fire, on the same scale.
         * Returned so the UI can say what the verdict was measured against instead of asking the
         * reader to trust it.
         *
         * @param threshold the value
         * @return this builder
         */
        public Builder threshold(Double threshold) {
            this.threshold = threshold;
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
         * The {@code TableHealthFinding}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public TableHealthFinding build() {
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(observed, "observed");
            Utils.checkRequired(remedy, "remedy");
            Utils.checkRequired(severity, "severity");
            Utils.checkRequired(threshold, "threshold");
            return new TableHealthFinding(this);
        }
    }

    /**
     * Parse {@code json} as {@code TableHealthFinding}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static TableHealthFinding fromJson(String json) {
        return Utils.parse(json, TableHealthFinding.class);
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
