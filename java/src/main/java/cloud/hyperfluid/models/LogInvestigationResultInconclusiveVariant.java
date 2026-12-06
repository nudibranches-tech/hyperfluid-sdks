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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class LogInvestigationResultInconclusiveVariant {
    @JsonProperty("next")
    private List<NextAction> next;

    @JsonProperty("not_covered")
    private List<String> notCovered;

    @JsonProperty("outcome")
    private String outcome = "inconclusive";

    @JsonProperty("ruled_out")
    private List<RuledOut> ruledOut;

    @JsonProperty("summary")
    private String summary;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private LogInvestigationResultInconclusiveVariant() {}

    private LogInvestigationResultInconclusiveVariant(Builder builder) {
        this.next = Utils.copyList(builder.next);
        this.notCovered = Utils.copyList(builder.notCovered);
        this.outcome = builder.outcome;
        this.ruledOut = Utils.copyList(builder.ruledOut);
        this.summary = builder.summary;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code LogInvestigationResultInconclusiveVariant}.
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
        builder.next = Utils.mutableList(next);
        builder.notCovered = Utils.mutableList(notCovered);
        builder.outcome = outcome;
        builder.ruledOut = Utils.mutableList(ruledOut);
        builder.summary = summary;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code next} property.
     *
     * @return the value, never null
     */
    public List<NextAction> next() {
        return Utils.required(next, "next");
    }

    /**
     * 0 to 4 entries, at most 160 characters each.
     *
     * @return the value, never null
     */
    public List<String> notCovered() {
        return Utils.required(notCovered, "not_covered");
    }

    /**
     * The {@code outcome} property.
     *
     * @return the value, never null
     */
    public String outcome() {
        return Utils.required(outcome, "outcome");
    }

    /**
     * 0 to 8 entries.
     *
     * @return the value, never null
     */
    public List<RuledOut> ruledOut() {
        return Utils.required(ruledOut, "ruled_out");
    }

    /**
     * At most 600 characters.
     *
     * @return the value, never null
     */
    public String summary() {
        return Utils.required(summary, "summary");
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
        LogInvestigationResultInconclusiveVariant that =
                (LogInvestigationResultInconclusiveVariant) o;
        return Objects.equals(next, that.next)
                && Objects.equals(notCovered, that.notCovered)
                && Objects.equals(outcome, that.outcome)
                && Objects.equals(ruledOut, that.ruledOut)
                && Objects.equals(summary, that.summary)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(next, notCovered, outcome, ruledOut, summary, additionalProperties);
    }

    @Override
    public String toString() {
        return "LogInvestigationResultInconclusiveVariant{"
                + "next="
                + next
                + ", notCovered="
                + notCovered
                + ", outcome="
                + outcome
                + ", ruledOut="
                + ruledOut
                + ", summary="
                + summary
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link LogInvestigationResultInconclusiveVariant}. */
    public static final class Builder {
        private List<NextAction> next;
        private List<String> notCovered;
        private String outcome = "inconclusive";
        private List<RuledOut> ruledOut;
        private String summary;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code next} property.
         *
         * @param next the value
         * @return this builder
         */
        public Builder next(List<NextAction> next) {
            this.next = Utils.mutableList(next);
            return this;
        }

        /**
         * Adds an item to {@code next}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addNextItem(NextAction item) {
            if (this.next == null) {
                this.next = new ArrayList<>();
            }
            this.next.add(item);
            return this;
        }

        /**
         * 0 to 4 entries, at most 160 characters each.
         *
         * @param notCovered the value
         * @return this builder
         */
        public Builder notCovered(List<String> notCovered) {
            this.notCovered = Utils.mutableList(notCovered);
            return this;
        }

        /**
         * Adds an item to {@code not_covered}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addNotCoveredItem(String item) {
            if (this.notCovered == null) {
                this.notCovered = new ArrayList<>();
            }
            this.notCovered.add(item);
            return this;
        }

        /**
         * The {@code outcome} property.
         *
         * @param outcome the value
         * @return this builder
         */
        public Builder outcome(String outcome) {
            this.outcome = outcome;
            return this;
        }

        /**
         * 0 to 8 entries.
         *
         * @param ruledOut the value
         * @return this builder
         */
        public Builder ruledOut(List<RuledOut> ruledOut) {
            this.ruledOut = Utils.mutableList(ruledOut);
            return this;
        }

        /**
         * Adds an item to {@code ruled_out}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRuledOutItem(RuledOut item) {
            if (this.ruledOut == null) {
                this.ruledOut = new ArrayList<>();
            }
            this.ruledOut.add(item);
            return this;
        }

        /**
         * At most 600 characters.
         *
         * @param summary the value
         * @return this builder
         */
        public Builder summary(String summary) {
            this.summary = summary;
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
         * The {@code LogInvestigationResultInconclusiveVariant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public LogInvestigationResultInconclusiveVariant build() {
            Utils.checkRequired(next, "next");
            Utils.checkRequired(notCovered, "not_covered");
            Utils.checkRequired(outcome, "outcome");
            Utils.checkRequired(ruledOut, "ruled_out");
            Utils.checkRequired(summary, "summary");
            return new LogInvestigationResultInconclusiveVariant(this);
        }
    }

    /**
     * Parse {@code json} as {@code LogInvestigationResultInconclusiveVariant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static LogInvestigationResultInconclusiveVariant fromJson(String json) {
        return Utils.parse(json, LogInvestigationResultInconclusiveVariant.class);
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
