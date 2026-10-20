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

/**
 * Whether the caller may exercise one verb on a table, and why not.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DataVerbDecision {
    @JsonProperty("allowed")
    private Boolean allowed;

    @JsonProperty("reasons")
    private List<RefusalReason> reasons;

    @JsonProperty("verb")
    private DataVerb verb;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DataVerbDecision() {}

    private DataVerbDecision(Builder builder) {
        this.allowed = builder.allowed;
        this.reasons = Utils.copyList(builder.reasons);
        this.verb = builder.verb;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DataVerbDecision}.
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
        builder.allowed = allowed;
        builder.reasons = Utils.mutableList(reasons);
        builder.verb = verb;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code allowed} property.
     *
     * @return the value, never null
     */
    public Boolean allowed() {
        return Utils.required(allowed, "allowed");
    }

    /**
     * The {@code reasons} property.
     *
     * @return the value, never null
     */
    public List<RefusalReason> reasons() {
        return Utils.required(reasons, "reasons");
    }

    /**
     * The {@code verb} property.
     *
     * @return the value, never null
     */
    public DataVerb verb() {
        return Utils.required(verb, "verb");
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
        DataVerbDecision that = (DataVerbDecision) o;
        return Objects.equals(allowed, that.allowed)
                && Objects.equals(reasons, that.reasons)
                && Objects.equals(verb, that.verb)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(allowed, reasons, verb, additionalProperties);
    }

    @Override
    public String toString() {
        return "DataVerbDecision{"
                + "allowed="
                + allowed
                + ", reasons="
                + reasons
                + ", verb="
                + verb
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DataVerbDecision}. */
    public static final class Builder {
        private Boolean allowed;
        private List<RefusalReason> reasons;
        private DataVerb verb;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code allowed} property.
         *
         * @param allowed the value
         * @return this builder
         */
        public Builder allowed(Boolean allowed) {
            this.allowed = allowed;
            return this;
        }

        /**
         * The {@code reasons} property.
         *
         * @param reasons the value
         * @return this builder
         */
        public Builder reasons(List<RefusalReason> reasons) {
            this.reasons = Utils.mutableList(reasons);
            return this;
        }

        /**
         * Adds an item to {@code reasons}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addReasonsItem(RefusalReason item) {
            if (this.reasons == null) {
                this.reasons = new ArrayList<>();
            }
            this.reasons.add(item);
            return this;
        }

        /**
         * The {@code verb} property.
         *
         * @param verb the value
         * @return this builder
         */
        public Builder verb(DataVerb verb) {
            this.verb = verb;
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
         * The {@code DataVerbDecision}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DataVerbDecision build() {
            Utils.checkRequired(allowed, "allowed");
            Utils.checkRequired(reasons, "reasons");
            Utils.checkRequired(verb, "verb");
            return new DataVerbDecision(this);
        }
    }

    /**
     * Parse {@code json} as {@code DataVerbDecision}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DataVerbDecision fromJson(String json) {
        return Utils.parse(json, DataVerbDecision.class);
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
