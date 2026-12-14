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

/**
 * <code>POST changes/{change_id}/ship</code>: how far Ship took the Change, and what stopped it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ShipResult {
    @JsonProperty("change")
    private ChangeView change;

    @JsonProperty("reached")
    private NextStep reached;

    @JsonProperty("stopped_by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Blocker> stoppedBy = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ShipResult() {}

    private ShipResult(Builder builder) {
        this.change = builder.change;
        this.reached = builder.reached;
        this.stoppedBy = builder.stoppedBy;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ShipResult}.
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
        builder.change = change;
        builder.reached = reached;
        builder.stoppedBy = stoppedBy;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code change} property.
     *
     * @return the value, never null
     */
    public ChangeView change() {
        return Utils.required(change, "change");
    }

    /**
     * The {@code reached} property.
     *
     * @return the value, never null
     */
    public NextStep reached() {
        return Utils.required(reached, "reached");
    }

    /**
     * The {@code stopped_by} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Blocker> stoppedBy() {
        return stoppedBy.asOptional();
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
        ShipResult that = (ShipResult) o;
        return Objects.equals(change, that.change)
                && Objects.equals(reached, that.reached)
                && Objects.equals(stoppedBy, that.stoppedBy)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(change, reached, stoppedBy, additionalProperties);
    }

    @Override
    public String toString() {
        return "ShipResult{"
                + "change="
                + change
                + ", reached="
                + reached
                + ", stoppedBy="
                + stoppedBy
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ShipResult}. */
    public static final class Builder {
        private ChangeView change;
        private NextStep reached;
        private JsonField<Blocker> stoppedBy = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code change} property.
         *
         * @param change the value
         * @return this builder
         */
        public Builder change(ChangeView change) {
            this.change = change;
            return this;
        }

        /**
         * The {@code reached} property.
         *
         * @param reached the value
         * @return this builder
         */
        public Builder reached(NextStep reached) {
            this.reached = reached;
            return this;
        }

        /**
         * The {@code stopped_by} property.
         *
         * @param stoppedBy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder stoppedBy(Blocker stoppedBy) {
            this.stoppedBy = JsonField.ofNullable(stoppedBy);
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
         * The {@code ShipResult}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ShipResult build() {
            Utils.checkRequired(change, "change");
            Utils.checkRequired(reached, "reached");
            return new ShipResult(this);
        }
    }

    /**
     * Parse {@code json} as {@code ShipResult}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ShipResult fromJson(String json) {
        return Utils.parse(json, ShipResult.class);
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
