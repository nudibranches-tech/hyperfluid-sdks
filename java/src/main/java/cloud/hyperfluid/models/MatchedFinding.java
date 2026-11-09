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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class MatchedFinding {
    @JsonProperty("classes")
    private List<RiskClass> classes;

    @JsonProperty("cvss")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Double> cvss = JsonField.missing();

    @JsonProperty("id")
    private String id;

    @JsonProperty("severity")
    private Severity severity;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private MatchedFinding() {}

    private MatchedFinding(Builder builder) {
        this.classes = Utils.copyList(builder.classes);
        this.cvss = builder.cvss;
        this.id = builder.id;
        this.severity = builder.severity;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code MatchedFinding}.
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
        builder.classes = Utils.mutableList(classes);
        builder.cvss = cvss;
        builder.id = id;
        builder.severity = severity;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code classes} property.
     *
     * @return the value, never null
     */
    public List<RiskClass> classes() {
        return Utils.required(classes, "classes");
    }

    /**
     * The {@code cvss} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Double> cvss() {
        return cvss.asOptional();
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * The {@code severity} property.
     *
     * @return the value, never null
     */
    public Severity severity() {
        return Utils.required(severity, "severity");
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
        MatchedFinding that = (MatchedFinding) o;
        return Objects.equals(classes, that.classes)
                && Objects.equals(cvss, that.cvss)
                && Objects.equals(id, that.id)
                && Objects.equals(severity, that.severity)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(classes, cvss, id, severity, additionalProperties);
    }

    @Override
    public String toString() {
        return "MatchedFinding{"
                + "classes="
                + classes
                + ", cvss="
                + cvss
                + ", id="
                + id
                + ", severity="
                + severity
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link MatchedFinding}. */
    public static final class Builder {
        private List<RiskClass> classes;
        private JsonField<Double> cvss = JsonField.missing();
        private String id;
        private Severity severity;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code classes} property.
         *
         * @param classes the value
         * @return this builder
         */
        public Builder classes(List<RiskClass> classes) {
            this.classes = Utils.mutableList(classes);
            return this;
        }

        /**
         * Adds an item to {@code classes}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addClassesItem(RiskClass item) {
            if (this.classes == null) {
                this.classes = new ArrayList<>();
            }
            this.classes.add(item);
            return this;
        }

        /**
         * The {@code cvss} property.
         *
         * @param cvss the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder cvss(Double cvss) {
            this.cvss = JsonField.ofNullable(cvss);
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * The {@code severity} property.
         *
         * @param severity the value
         * @return this builder
         */
        public Builder severity(Severity severity) {
            this.severity = severity;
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
         * The {@code MatchedFinding}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public MatchedFinding build() {
            Utils.checkRequired(classes, "classes");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(severity, "severity");
            return new MatchedFinding(this);
        }
    }

    /**
     * Parse {@code json} as {@code MatchedFinding}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static MatchedFinding fromJson(String json) {
        return Utils.parse(json, MatchedFinding.class);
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
