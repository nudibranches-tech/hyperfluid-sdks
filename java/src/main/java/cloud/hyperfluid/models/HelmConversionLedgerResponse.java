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
 * The accepted ledger. Model-written text: render it as plain text.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class HelmConversionLedgerResponse {
    @JsonProperty("entries")
    private List<HelmConversionLedgerEntry> entries;

    @JsonProperty("masked_values")
    private List<HelmConversionMaskedValue> maskedValues;

    @JsonProperty("secrets")
    private List<HelmConversionLedgerSecret> secrets;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private HelmConversionLedgerResponse() {}

    private HelmConversionLedgerResponse(Builder builder) {
        this.entries = Utils.copyList(builder.entries);
        this.maskedValues = Utils.copyList(builder.maskedValues);
        this.secrets = Utils.copyList(builder.secrets);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code HelmConversionLedgerResponse}.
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
        builder.entries = Utils.mutableList(entries);
        builder.maskedValues = Utils.mutableList(maskedValues);
        builder.secrets = Utils.mutableList(secrets);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code entries} property.
     *
     * @return the value, never null
     */
    public List<HelmConversionLedgerEntry> entries() {
        return Utils.required(entries, "entries");
    }

    /**
     * The {@code masked_values} property.
     *
     * @return the value, never null
     */
    public List<HelmConversionMaskedValue> maskedValues() {
        return Utils.required(maskedValues, "masked_values");
    }

    /**
     * The {@code secrets} property.
     *
     * @return the value, never null
     */
    public List<HelmConversionLedgerSecret> secrets() {
        return Utils.required(secrets, "secrets");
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
        HelmConversionLedgerResponse that = (HelmConversionLedgerResponse) o;
        return Objects.equals(entries, that.entries)
                && Objects.equals(maskedValues, that.maskedValues)
                && Objects.equals(secrets, that.secrets)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(entries, maskedValues, secrets, additionalProperties);
    }

    @Override
    public String toString() {
        return "HelmConversionLedgerResponse{"
                + "entries="
                + entries
                + ", maskedValues="
                + maskedValues
                + ", secrets="
                + secrets
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link HelmConversionLedgerResponse}. */
    public static final class Builder {
        private List<HelmConversionLedgerEntry> entries;
        private List<HelmConversionMaskedValue> maskedValues;
        private List<HelmConversionLedgerSecret> secrets;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code entries} property.
         *
         * @param entries the value
         * @return this builder
         */
        public Builder entries(List<HelmConversionLedgerEntry> entries) {
            this.entries = Utils.mutableList(entries);
            return this;
        }

        /**
         * Adds an item to {@code entries}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addEntriesItem(HelmConversionLedgerEntry item) {
            if (this.entries == null) {
                this.entries = new ArrayList<>();
            }
            this.entries.add(item);
            return this;
        }

        /**
         * The {@code masked_values} property.
         *
         * @param maskedValues the value
         * @return this builder
         */
        public Builder maskedValues(List<HelmConversionMaskedValue> maskedValues) {
            this.maskedValues = Utils.mutableList(maskedValues);
            return this;
        }

        /**
         * Adds an item to {@code masked_values}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addMaskedValuesItem(HelmConversionMaskedValue item) {
            if (this.maskedValues == null) {
                this.maskedValues = new ArrayList<>();
            }
            this.maskedValues.add(item);
            return this;
        }

        /**
         * The {@code secrets} property.
         *
         * @param secrets the value
         * @return this builder
         */
        public Builder secrets(List<HelmConversionLedgerSecret> secrets) {
            this.secrets = Utils.mutableList(secrets);
            return this;
        }

        /**
         * Adds an item to {@code secrets}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addSecretsItem(HelmConversionLedgerSecret item) {
            if (this.secrets == null) {
                this.secrets = new ArrayList<>();
            }
            this.secrets.add(item);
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
         * The {@code HelmConversionLedgerResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public HelmConversionLedgerResponse build() {
            Utils.checkRequired(entries, "entries");
            Utils.checkRequired(maskedValues, "masked_values");
            Utils.checkRequired(secrets, "secrets");
            return new HelmConversionLedgerResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code HelmConversionLedgerResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static HelmConversionLedgerResponse fromJson(String json) {
        return Utils.parse(json, HelmConversionLedgerResponse.class);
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
