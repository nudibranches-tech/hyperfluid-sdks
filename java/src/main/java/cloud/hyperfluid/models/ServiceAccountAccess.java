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
 * The access of a service account (ADR-0077 cycle 2, B14).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ServiceAccountAccess {
    @JsonProperty("can_act_as")
    private List<PersonRef> canActAs;

    @JsonProperty("hidden_lines")
    private Integer hiddenLines;

    @JsonProperty("lines")
    private List<AccessLine> lines;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ServiceAccountAccess() {}

    private ServiceAccountAccess(Builder builder) {
        this.canActAs = Utils.copyList(builder.canActAs);
        this.hiddenLines = builder.hiddenLines;
        this.lines = Utils.copyList(builder.lines);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ServiceAccountAccess}.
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
        builder.canActAs = Utils.mutableList(canActAs);
        builder.hiddenLines = hiddenLines;
        builder.lines = Utils.mutableList(lines);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Members who can use the account's credentials or change it.
     *
     * @return the value, never null
     */
    public List<PersonRef> canActAs() {
        return Utils.required(canActAs, "can_act_as");
    }

    /**
     * Lines in environments the reader cannot read, counted and never listed.
     *
     * @return the value, never null
     */
    public Integer hiddenLines() {
        return Utils.required(hiddenLines, "hidden_lines");
    }

    /**
     * The {@code lines} property.
     *
     * @return the value, never null
     */
    public List<AccessLine> lines() {
        return Utils.required(lines, "lines");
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
        ServiceAccountAccess that = (ServiceAccountAccess) o;
        return Objects.equals(canActAs, that.canActAs)
                && Objects.equals(hiddenLines, that.hiddenLines)
                && Objects.equals(lines, that.lines)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(canActAs, hiddenLines, lines, additionalProperties);
    }

    @Override
    public String toString() {
        return "ServiceAccountAccess{"
                + "canActAs="
                + canActAs
                + ", hiddenLines="
                + hiddenLines
                + ", lines="
                + lines
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ServiceAccountAccess}. */
    public static final class Builder {
        private List<PersonRef> canActAs;
        private Integer hiddenLines;
        private List<AccessLine> lines;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Members who can use the account's credentials or change it.
         *
         * @param canActAs the value
         * @return this builder
         */
        public Builder canActAs(List<PersonRef> canActAs) {
            this.canActAs = Utils.mutableList(canActAs);
            return this;
        }

        /**
         * Adds an item to {@code can_act_as}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addCanActAsItem(PersonRef item) {
            if (this.canActAs == null) {
                this.canActAs = new ArrayList<>();
            }
            this.canActAs.add(item);
            return this;
        }

        /**
         * Lines in environments the reader cannot read, counted and never listed.
         *
         * @param hiddenLines the value
         * @return this builder
         */
        public Builder hiddenLines(Integer hiddenLines) {
            this.hiddenLines = hiddenLines;
            return this;
        }

        /**
         * The {@code lines} property.
         *
         * @param lines the value
         * @return this builder
         */
        public Builder lines(List<AccessLine> lines) {
            this.lines = Utils.mutableList(lines);
            return this;
        }

        /**
         * Adds an item to {@code lines}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addLinesItem(AccessLine item) {
            if (this.lines == null) {
                this.lines = new ArrayList<>();
            }
            this.lines.add(item);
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
         * The {@code ServiceAccountAccess}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ServiceAccountAccess build() {
            Utils.checkRequired(canActAs, "can_act_as");
            Utils.checkRequired(hiddenLines, "hidden_lines");
            Utils.checkRequired(lines, "lines");
            return new ServiceAccountAccess(this);
        }
    }

    /**
     * Parse {@code json} as {@code ServiceAccountAccess}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ServiceAccountAccess fromJson(String json) {
        return Utils.parse(json, ServiceAccountAccess.class);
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
