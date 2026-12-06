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
 * <code>PUT .../sapience/budgets/limits</code> body: the WHOLE list of the organization's rows. A
 * row absent from it is deleted, and sending the same list twice changes nothing.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SetSelfLimitsRequest {
    @JsonProperty("limits")
    private List<SelfLimitInput> limits;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SetSelfLimitsRequest() {}

    private SetSelfLimitsRequest(Builder builder) {
        this.limits = Utils.copyList(builder.limits);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SetSelfLimitsRequest}.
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
        builder.limits = Utils.mutableList(limits);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code limits} property.
     *
     * @return the value, never null
     */
    public List<SelfLimitInput> limits() {
        return Utils.required(limits, "limits");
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
        SetSelfLimitsRequest that = (SetSelfLimitsRequest) o;
        return Objects.equals(limits, that.limits)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(limits, additionalProperties);
    }

    @Override
    public String toString() {
        return "SetSelfLimitsRequest{"
                + "limits="
                + limits
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SetSelfLimitsRequest}. */
    public static final class Builder {
        private List<SelfLimitInput> limits;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code limits} property.
         *
         * @param limits the value
         * @return this builder
         */
        public Builder limits(List<SelfLimitInput> limits) {
            this.limits = Utils.mutableList(limits);
            return this;
        }

        /**
         * Adds an item to {@code limits}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addLimitsItem(SelfLimitInput item) {
            if (this.limits == null) {
                this.limits = new ArrayList<>();
            }
            this.limits.add(item);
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
         * The {@code SetSelfLimitsRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SetSelfLimitsRequest build() {
            Utils.checkRequired(limits, "limits");
            return new SetSelfLimitsRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code SetSelfLimitsRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SetSelfLimitsRequest fromJson(String json) {
        return Utils.parse(json, SetSelfLimitsRequest.class);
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
