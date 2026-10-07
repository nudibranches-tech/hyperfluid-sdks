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
public final class CreditLedgerResponse {
    @JsonProperty("lines")
    private List<CreditLedgerLine> lines;

    @JsonProperty("total")
    private Long total;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreditLedgerResponse() {}

    private CreditLedgerResponse(Builder builder) {
        this.lines = Utils.copyList(builder.lines);
        this.total = builder.total;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreditLedgerResponse}.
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
        builder.lines = Utils.mutableList(lines);
        builder.total = total;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code lines} property.
     *
     * @return the value, never null
     */
    public List<CreditLedgerLine> lines() {
        return Utils.required(lines, "lines");
    }

    /**
     * The {@code total} property.
     *
     * @return the value, never null
     */
    public Long total() {
        return Utils.required(total, "total");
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
        CreditLedgerResponse that = (CreditLedgerResponse) o;
        return Objects.equals(lines, that.lines)
                && Objects.equals(total, that.total)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(lines, total, additionalProperties);
    }

    @Override
    public String toString() {
        return "CreditLedgerResponse{"
                + "lines="
                + lines
                + ", total="
                + total
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreditLedgerResponse}. */
    public static final class Builder {
        private List<CreditLedgerLine> lines;
        private Long total;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code lines} property.
         *
         * @param lines the value
         * @return this builder
         */
        public Builder lines(List<CreditLedgerLine> lines) {
            this.lines = Utils.mutableList(lines);
            return this;
        }

        /**
         * Adds an item to {@code lines}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addLinesItem(CreditLedgerLine item) {
            if (this.lines == null) {
                this.lines = new ArrayList<>();
            }
            this.lines.add(item);
            return this;
        }

        /**
         * The {@code total} property.
         *
         * @param total the value
         * @return this builder
         */
        public Builder total(Long total) {
            this.total = total;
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
         * The {@code CreditLedgerResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreditLedgerResponse build() {
            Utils.checkRequired(lines, "lines");
            Utils.checkRequired(total, "total");
            return new CreditLedgerResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreditLedgerResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreditLedgerResponse fromJson(String json) {
        return Utils.parse(json, CreditLedgerResponse.class);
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
