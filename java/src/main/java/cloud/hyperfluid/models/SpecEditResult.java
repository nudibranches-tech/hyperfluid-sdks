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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SpecEditResult {
    @JsonProperty("change")
    private ChangeView change;

    @JsonProperty("created")
    private Boolean created;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SpecEditResult() {}

    private SpecEditResult(Builder builder) {
        this.change = builder.change;
        this.created = builder.created;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SpecEditResult}.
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
        builder.created = created;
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
     * The edits opened a new draft.
     *
     * @return the value, never null
     */
    public Boolean created() {
        return Utils.required(created, "created");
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
        SpecEditResult that = (SpecEditResult) o;
        return Objects.equals(change, that.change)
                && Objects.equals(created, that.created)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(change, created, additionalProperties);
    }

    @Override
    public String toString() {
        return "SpecEditResult{"
                + "change="
                + change
                + ", created="
                + created
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SpecEditResult}. */
    public static final class Builder {
        private ChangeView change;
        private Boolean created;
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
         * The edits opened a new draft.
         *
         * @param created the value
         * @return this builder
         */
        public Builder created(Boolean created) {
            this.created = created;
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
         * The {@code SpecEditResult}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SpecEditResult build() {
            Utils.checkRequired(change, "change");
            Utils.checkRequired(created, "created");
            return new SpecEditResult(this);
        }
    }

    /**
     * Parse {@code json} as {@code SpecEditResult}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SpecEditResult fromJson(String json) {
        return Utils.parse(json, SpecEditResult.class);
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
