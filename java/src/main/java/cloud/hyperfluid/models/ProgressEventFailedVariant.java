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

/**
 * The step under way failed: the status and the body the same request would have been refused with,
 * so that the page says it in the same words.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ProgressEventFailedVariant {
    @JsonProperty("problem")
    private Map<String, Object> problem;

    @JsonProperty("status")
    private Integer status;

    @JsonProperty("type")
    private String type = "failed";

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ProgressEventFailedVariant() {}

    private ProgressEventFailedVariant(Builder builder) {
        this.problem = Utils.copyMap(builder.problem);
        this.status = builder.status;
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ProgressEventFailedVariant}.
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
        builder.problem = Utils.mutableMap(problem);
        builder.status = status;
        builder.type = type;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code problem} property.
     *
     * @return the value, never null
     */
    public Map<String, Object> problem() {
        return Utils.required(problem, "problem");
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public Integer status() {
        return Utils.required(status, "status");
    }

    /**
     * The {@code type} property.
     *
     * @return the value, never null
     */
    public String type() {
        return Utils.required(type, "type");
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
        ProgressEventFailedVariant that = (ProgressEventFailedVariant) o;
        return Objects.equals(problem, that.problem)
                && Objects.equals(status, that.status)
                && Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(problem, status, type, additionalProperties);
    }

    @Override
    public String toString() {
        return "ProgressEventFailedVariant{"
                + "problem="
                + problem
                + ", status="
                + status
                + ", type="
                + type
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ProgressEventFailedVariant}. */
    public static final class Builder {
        private Map<String, Object> problem;
        private Integer status;
        private String type = "failed";
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code problem} property.
         *
         * @param problem the value
         * @return this builder
         */
        public Builder problem(Map<String, Object> problem) {
            this.problem = Utils.mutableMap(problem);
            return this;
        }

        /**
         * Puts an entry in {@code problem}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putProblemItem(String key, Object item) {
            if (this.problem == null) {
                this.problem = new LinkedHashMap<>();
            }
            this.problem.put(key, item);
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(Integer status) {
            this.status = status;
            return this;
        }

        /**
         * The {@code type} property.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(String type) {
            this.type = type;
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
         * The {@code ProgressEventFailedVariant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ProgressEventFailedVariant build() {
            Utils.checkRequired(problem, "problem");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(type, "type");
            return new ProgressEventFailedVariant(this);
        }
    }

    /**
     * Parse {@code json} as {@code ProgressEventFailedVariant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ProgressEventFailedVariant fromJson(String json) {
        return Utils.parse(json, ProgressEventFailedVariant.class);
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
