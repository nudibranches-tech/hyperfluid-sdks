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
public final class EgressListImpactResponse {
    @JsonProperty("attached")
    private List<EgressAttacherDto> attached;

    @JsonProperty("count")
    private Integer count;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private EgressListImpactResponse() {}

    private EgressListImpactResponse(Builder builder) {
        this.attached = Utils.copyList(builder.attached);
        this.count = builder.count;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code EgressListImpactResponse}.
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
        builder.attached = Utils.mutableList(attached);
        builder.count = count;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code attached} property.
     *
     * @return the value, never null
     */
    public List<EgressAttacherDto> attached() {
        return Utils.required(attached, "attached");
    }

    /**
     * The {@code count} property.
     *
     * @return the value, never null
     */
    public Integer count() {
        return Utils.required(count, "count");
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
        EgressListImpactResponse that = (EgressListImpactResponse) o;
        return Objects.equals(attached, that.attached)
                && Objects.equals(count, that.count)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(attached, count, additionalProperties);
    }

    @Override
    public String toString() {
        return "EgressListImpactResponse{"
                + "attached="
                + attached
                + ", count="
                + count
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link EgressListImpactResponse}. */
    public static final class Builder {
        private List<EgressAttacherDto> attached;
        private Integer count;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code attached} property.
         *
         * @param attached the value
         * @return this builder
         */
        public Builder attached(List<EgressAttacherDto> attached) {
            this.attached = Utils.mutableList(attached);
            return this;
        }

        /**
         * Adds an item to {@code attached}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAttachedItem(EgressAttacherDto item) {
            if (this.attached == null) {
                this.attached = new ArrayList<>();
            }
            this.attached.add(item);
            return this;
        }

        /**
         * The {@code count} property.
         *
         * @param count the value
         * @return this builder
         */
        public Builder count(Integer count) {
            this.count = count;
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
         * The {@code EgressListImpactResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public EgressListImpactResponse build() {
            Utils.checkRequired(attached, "attached");
            Utils.checkRequired(count, "count");
            return new EgressListImpactResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code EgressListImpactResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static EgressListImpactResponse fromJson(String json) {
        return Utils.parse(json, EgressListImpactResponse.class);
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
