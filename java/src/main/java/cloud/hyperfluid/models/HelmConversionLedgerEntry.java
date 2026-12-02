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
public final class HelmConversionLedgerEntry {
    @JsonProperty("note")
    private String note;

    @JsonProperty("outcome")
    private String outcome;

    @JsonProperty("source_kind")
    private String sourceKind;

    @JsonProperty("source_name")
    private String sourceName;

    @JsonProperty("targets")
    private List<HelmConversionObjectRef> targets;

    @JsonProperty("template")
    private String template;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private HelmConversionLedgerEntry() {}

    private HelmConversionLedgerEntry(Builder builder) {
        this.note = builder.note;
        this.outcome = builder.outcome;
        this.sourceKind = builder.sourceKind;
        this.sourceName = builder.sourceName;
        this.targets = Utils.copyList(builder.targets);
        this.template = builder.template;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code HelmConversionLedgerEntry}.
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
        builder.note = note;
        builder.outcome = outcome;
        builder.sourceKind = sourceKind;
        builder.sourceName = sourceName;
        builder.targets = Utils.mutableList(targets);
        builder.template = template;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code note} property.
     *
     * @return the value, never null
     */
    public String note() {
        return Utils.required(note, "note");
    }

    /**
     * <code>converted</code>, <code>approximated</code> or <code>not_converted</code>.
     *
     * @return the value, never null
     */
    public String outcome() {
        return Utils.required(outcome, "outcome");
    }

    /**
     * The {@code source_kind} property.
     *
     * @return the value, never null
     */
    public String sourceKind() {
        return Utils.required(sourceKind, "source_kind");
    }

    /**
     * The {@code source_name} property.
     *
     * @return the value, never null
     */
    public String sourceName() {
        return Utils.required(sourceName, "source_name");
    }

    /**
     * The {@code targets} property.
     *
     * @return the value, never null
     */
    public List<HelmConversionObjectRef> targets() {
        return Utils.required(targets, "targets");
    }

    /**
     * The {@code template} property.
     *
     * @return the value, never null
     */
    public String template() {
        return Utils.required(template, "template");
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
        HelmConversionLedgerEntry that = (HelmConversionLedgerEntry) o;
        return Objects.equals(note, that.note)
                && Objects.equals(outcome, that.outcome)
                && Objects.equals(sourceKind, that.sourceKind)
                && Objects.equals(sourceName, that.sourceName)
                && Objects.equals(targets, that.targets)
                && Objects.equals(template, that.template)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                note, outcome, sourceKind, sourceName, targets, template, additionalProperties);
    }

    @Override
    public String toString() {
        return "HelmConversionLedgerEntry{"
                + "note="
                + note
                + ", outcome="
                + outcome
                + ", sourceKind="
                + sourceKind
                + ", sourceName="
                + sourceName
                + ", targets="
                + targets
                + ", template="
                + template
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link HelmConversionLedgerEntry}. */
    public static final class Builder {
        private String note;
        private String outcome;
        private String sourceKind;
        private String sourceName;
        private List<HelmConversionObjectRef> targets;
        private String template;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code note} property.
         *
         * @param note the value
         * @return this builder
         */
        public Builder note(String note) {
            this.note = note;
            return this;
        }

        /**
         * <code>converted</code>, <code>approximated</code> or <code>not_converted</code>.
         *
         * @param outcome the value
         * @return this builder
         */
        public Builder outcome(String outcome) {
            this.outcome = outcome;
            return this;
        }

        /**
         * The {@code source_kind} property.
         *
         * @param sourceKind the value
         * @return this builder
         */
        public Builder sourceKind(String sourceKind) {
            this.sourceKind = sourceKind;
            return this;
        }

        /**
         * The {@code source_name} property.
         *
         * @param sourceName the value
         * @return this builder
         */
        public Builder sourceName(String sourceName) {
            this.sourceName = sourceName;
            return this;
        }

        /**
         * The {@code targets} property.
         *
         * @param targets the value
         * @return this builder
         */
        public Builder targets(List<HelmConversionObjectRef> targets) {
            this.targets = Utils.mutableList(targets);
            return this;
        }

        /**
         * Adds an item to {@code targets}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTargetsItem(HelmConversionObjectRef item) {
            if (this.targets == null) {
                this.targets = new ArrayList<>();
            }
            this.targets.add(item);
            return this;
        }

        /**
         * The {@code template} property.
         *
         * @param template the value
         * @return this builder
         */
        public Builder template(String template) {
            this.template = template;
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
         * The {@code HelmConversionLedgerEntry}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public HelmConversionLedgerEntry build() {
            Utils.checkRequired(note, "note");
            Utils.checkRequired(outcome, "outcome");
            Utils.checkRequired(sourceKind, "source_kind");
            Utils.checkRequired(sourceName, "source_name");
            Utils.checkRequired(targets, "targets");
            Utils.checkRequired(template, "template");
            return new HelmConversionLedgerEntry(this);
        }
    }

    /**
     * Parse {@code json} as {@code HelmConversionLedgerEntry}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static HelmConversionLedgerEntry fromJson(String json) {
        return Utils.parse(json, HelmConversionLedgerEntry.class);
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
