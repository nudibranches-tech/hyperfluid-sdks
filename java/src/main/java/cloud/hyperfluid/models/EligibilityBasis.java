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
 * Why the viewer may decide.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class EligibilityBasis {
    @JsonProperty("keys")
    private List<String> keys;

    @JsonProperty("permanent")
    private Boolean permanent;

    @JsonProperty("via")
    private List<EligibilitySource> via;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private EligibilityBasis() {}

    private EligibilityBasis(Builder builder) {
        this.keys = Utils.copyList(builder.keys);
        this.permanent = builder.permanent;
        this.via = Utils.copyList(builder.via);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code EligibilityBasis}.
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
        builder.keys = Utils.mutableList(keys);
        builder.permanent = permanent;
        builder.via = Utils.mutableList(via);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * What the viewer must hold to decide this request.
     *
     * @return the value, never null
     */
    public List<String> keys() {
        return Utils.required(keys, "keys");
    }

    /**
     * The viewer holds all of it with no end.
     *
     * @return the value, never null
     */
    public Boolean permanent() {
        return Utils.required(permanent, "permanent");
    }

    /**
     * The {@code via} property.
     *
     * @return the value, never null
     */
    public List<EligibilitySource> via() {
        return Utils.required(via, "via");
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
        EligibilityBasis that = (EligibilityBasis) o;
        return Objects.equals(keys, that.keys)
                && Objects.equals(permanent, that.permanent)
                && Objects.equals(via, that.via)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(keys, permanent, via, additionalProperties);
    }

    @Override
    public String toString() {
        return "EligibilityBasis{"
                + "keys="
                + keys
                + ", permanent="
                + permanent
                + ", via="
                + via
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link EligibilityBasis}. */
    public static final class Builder {
        private List<String> keys;
        private Boolean permanent;
        private List<EligibilitySource> via;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * What the viewer must hold to decide this request.
         *
         * @param keys the value
         * @return this builder
         */
        public Builder keys(List<String> keys) {
            this.keys = Utils.mutableList(keys);
            return this;
        }

        /**
         * Adds an item to {@code keys}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addKeysItem(String item) {
            if (this.keys == null) {
                this.keys = new ArrayList<>();
            }
            this.keys.add(item);
            return this;
        }

        /**
         * The viewer holds all of it with no end.
         *
         * @param permanent the value
         * @return this builder
         */
        public Builder permanent(Boolean permanent) {
            this.permanent = permanent;
            return this;
        }

        /**
         * The {@code via} property.
         *
         * @param via the value
         * @return this builder
         */
        public Builder via(List<EligibilitySource> via) {
            this.via = Utils.mutableList(via);
            return this;
        }

        /**
         * Adds an item to {@code via}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addViaItem(EligibilitySource item) {
            if (this.via == null) {
                this.via = new ArrayList<>();
            }
            this.via.add(item);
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
         * The {@code EligibilityBasis}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public EligibilityBasis build() {
            Utils.checkRequired(keys, "keys");
            Utils.checkRequired(permanent, "permanent");
            Utils.checkRequired(via, "via");
            return new EligibilityBasis(this);
        }
    }

    /**
     * Parse {@code json} as {@code EligibilityBasis}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static EligibilityBasis fromJson(String json) {
        return Utils.parse(json, EligibilityBasis.class);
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
