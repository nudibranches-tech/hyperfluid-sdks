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
public final class PinPlan {
    @JsonProperty("from")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ReleaseSummary> from = JsonField.missing();

    @JsonProperty("notes")
    private List<DataNote> notes;

    @JsonProperty("to")
    private ReleaseSummary to;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PinPlan() {}

    private PinPlan(Builder builder) {
        this.from = builder.from;
        this.notes = Utils.copyList(builder.notes);
        this.to = builder.to;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PinPlan}.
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
        builder.from = from;
        builder.notes = Utils.mutableList(notes);
        builder.to = to;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code from} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ReleaseSummary> from() {
        return from.asOptional();
    }

    /**
     * The {@code notes} property.
     *
     * @return the value, never null
     */
    public List<DataNote> notes() {
        return Utils.required(notes, "notes");
    }

    /**
     * The {@code to} property.
     *
     * @return the value, never null
     */
    public ReleaseSummary to() {
        return Utils.required(to, "to");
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
        PinPlan that = (PinPlan) o;
        return Objects.equals(from, that.from)
                && Objects.equals(notes, that.notes)
                && Objects.equals(to, that.to)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(from, notes, to, additionalProperties);
    }

    @Override
    public String toString() {
        return "PinPlan{"
                + "from="
                + from
                + ", notes="
                + notes
                + ", to="
                + to
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PinPlan}. */
    public static final class Builder {
        private JsonField<ReleaseSummary> from = JsonField.missing();
        private List<DataNote> notes;
        private ReleaseSummary to;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code from} property.
         *
         * @param from the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder from(ReleaseSummary from) {
            this.from = JsonField.ofNullable(from);
            return this;
        }

        /**
         * The {@code notes} property.
         *
         * @param notes the value
         * @return this builder
         */
        public Builder notes(List<DataNote> notes) {
            this.notes = Utils.mutableList(notes);
            return this;
        }

        /**
         * Adds an item to {@code notes}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addNotesItem(DataNote item) {
            if (this.notes == null) {
                this.notes = new ArrayList<>();
            }
            this.notes.add(item);
            return this;
        }

        /**
         * The {@code to} property.
         *
         * @param to the value
         * @return this builder
         */
        public Builder to(ReleaseSummary to) {
            this.to = to;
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
         * The {@code PinPlan}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PinPlan build() {
            Utils.checkRequired(notes, "notes");
            Utils.checkRequired(to, "to");
            return new PinPlan(this);
        }
    }

    /**
     * Parse {@code json} as {@code PinPlan}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PinPlan fromJson(String json) {
        return Utils.parse(json, PinPlan.class);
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
