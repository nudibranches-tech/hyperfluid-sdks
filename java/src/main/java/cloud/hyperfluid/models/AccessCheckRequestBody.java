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
public final class AccessCheckRequestBody {
    @JsonProperty("checks")
    private List<AccessCheckItem> checks;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AccessCheckRequestBody() {}

    private AccessCheckRequestBody(Builder builder) {
        this.checks = Utils.copyList(builder.checks);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AccessCheckRequestBody}.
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
        builder.checks = Utils.mutableList(checks);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code checks} property.
     *
     * @return the value, never null
     */
    public List<AccessCheckItem> checks() {
        return Utils.required(checks, "checks");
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
        AccessCheckRequestBody that = (AccessCheckRequestBody) o;
        return Objects.equals(checks, that.checks)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(checks, additionalProperties);
    }

    @Override
    public String toString() {
        return "AccessCheckRequestBody{"
                + "checks="
                + checks
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AccessCheckRequestBody}. */
    public static final class Builder {
        private List<AccessCheckItem> checks;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code checks} property.
         *
         * @param checks the value
         * @return this builder
         */
        public Builder checks(List<AccessCheckItem> checks) {
            this.checks = Utils.mutableList(checks);
            return this;
        }

        /**
         * Adds an item to {@code checks}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addChecksItem(AccessCheckItem item) {
            if (this.checks == null) {
                this.checks = new ArrayList<>();
            }
            this.checks.add(item);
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
         * The {@code AccessCheckRequestBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AccessCheckRequestBody build() {
            Utils.checkRequired(checks, "checks");
            return new AccessCheckRequestBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code AccessCheckRequestBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AccessCheckRequestBody fromJson(String json) {
        return Utils.parse(json, AccessCheckRequestBody.class);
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
