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
 * One move of the deployment history: a pin of the ledger, with what it did to the data.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DeploymentEvent {
    @JsonProperty("data")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<DataNote>> data = JsonField.missing();

    @JsonProperty("pin")
    private PinLedgerRow pin;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DeploymentEvent() {}

    private DeploymentEvent(Builder builder) {
        this.data = builder.data.map(Utils::copyList);
        this.pin = builder.pin;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DeploymentEvent}.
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
        builder.data = data.map(Utils::mutableList);
        builder.pin = pin;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * What moving from the release the environment ran to this one did to the data (from the Spec
     * of each); empty on a first pin; absent when a Spec could not be read.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<DataNote>> data() {
        return data.asOptional();
    }

    /**
     * The {@code pin} property.
     *
     * @return the value, never null
     */
    public PinLedgerRow pin() {
        return Utils.required(pin, "pin");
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
        DeploymentEvent that = (DeploymentEvent) o;
        return Objects.equals(data, that.data)
                && Objects.equals(pin, that.pin)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(data, pin, additionalProperties);
    }

    @Override
    public String toString() {
        return "DeploymentEvent{"
                + "data="
                + data
                + ", pin="
                + pin
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DeploymentEvent}. */
    public static final class Builder {
        private JsonField<List<DataNote>> data = JsonField.missing();
        private PinLedgerRow pin;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * What moving from the release the environment ran to this one did to the data (from the
         * Spec of each); empty on a first pin; absent when a Spec could not be read.
         *
         * @param data the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder data(List<DataNote> data) {
            this.data = JsonField.ofNullable(Utils.mutableList(data));
            return this;
        }

        /**
         * Adds an item to {@code data}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addDataItem(DataNote item) {
            List<DataNote> items = this.data.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.data = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The {@code pin} property.
         *
         * @param pin the value
         * @return this builder
         */
        public Builder pin(PinLedgerRow pin) {
            this.pin = pin;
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
         * The {@code DeploymentEvent}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DeploymentEvent build() {
            Utils.checkRequired(pin, "pin");
            return new DeploymentEvent(this);
        }
    }

    /**
     * Parse {@code json} as {@code DeploymentEvent}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DeploymentEvent fromJson(String json) {
        return Utils.parse(json, DeploymentEvent.class);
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
