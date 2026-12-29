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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class FlinkJobGraphVertex {
    @JsonProperty("backpressure")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> backpressure = JsonField.missing();

    @JsonProperty("id")
    private String id;

    @JsonProperty("name")
    private String name;

    @JsonProperty("parallelism")
    private Long parallelism;

    @JsonProperty("records_in")
    private Long recordsIn;

    @JsonProperty("records_out")
    private Long recordsOut;

    @JsonProperty("status")
    private String status;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private FlinkJobGraphVertex() {}

    private FlinkJobGraphVertex(Builder builder) {
        this.backpressure = builder.backpressure;
        this.id = builder.id;
        this.name = builder.name;
        this.parallelism = builder.parallelism;
        this.recordsIn = builder.recordsIn;
        this.recordsOut = builder.recordsOut;
        this.status = builder.status;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code FlinkJobGraphVertex}.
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
        builder.backpressure = backpressure;
        builder.id = id;
        builder.name = name;
        builder.parallelism = parallelism;
        builder.recordsIn = recordsIn;
        builder.recordsOut = recordsOut;
        builder.status = status;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>ok</code>, <code>low</code> or <code>high</code>; absent while Flink has not sampled
     * the vertex.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> backpressure() {
        return backpressure.asOptional();
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code parallelism} property.
     *
     * @return the value, never null
     */
    public Long parallelism() {
        return Utils.required(parallelism, "parallelism");
    }

    /**
     * The {@code records_in} property.
     *
     * @return the value, never null
     */
    public Long recordsIn() {
        return Utils.required(recordsIn, "records_in");
    }

    /**
     * The {@code records_out} property.
     *
     * @return the value, never null
     */
    public Long recordsOut() {
        return Utils.required(recordsOut, "records_out");
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public String status() {
        return Utils.required(status, "status");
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
        FlinkJobGraphVertex that = (FlinkJobGraphVertex) o;
        return Objects.equals(backpressure, that.backpressure)
                && Objects.equals(id, that.id)
                && Objects.equals(name, that.name)
                && Objects.equals(parallelism, that.parallelism)
                && Objects.equals(recordsIn, that.recordsIn)
                && Objects.equals(recordsOut, that.recordsOut)
                && Objects.equals(status, that.status)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                backpressure,
                id,
                name,
                parallelism,
                recordsIn,
                recordsOut,
                status,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "FlinkJobGraphVertex{"
                + "backpressure="
                + backpressure
                + ", id="
                + id
                + ", name="
                + name
                + ", parallelism="
                + parallelism
                + ", recordsIn="
                + recordsIn
                + ", recordsOut="
                + recordsOut
                + ", status="
                + status
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link FlinkJobGraphVertex}. */
    public static final class Builder {
        private JsonField<String> backpressure = JsonField.missing();
        private String id;
        private String name;
        private Long parallelism;
        private Long recordsIn;
        private Long recordsOut;
        private String status;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>ok</code>, <code>low</code> or <code>high</code>; absent while Flink has not
         * sampled the vertex.
         *
         * @param backpressure the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder backpressure(String backpressure) {
            this.backpressure = JsonField.ofNullable(backpressure);
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * The {@code name} property.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code parallelism} property.
         *
         * @param parallelism the value
         * @return this builder
         */
        public Builder parallelism(Long parallelism) {
            this.parallelism = parallelism;
            return this;
        }

        /**
         * The {@code records_in} property.
         *
         * @param recordsIn the value
         * @return this builder
         */
        public Builder recordsIn(Long recordsIn) {
            this.recordsIn = recordsIn;
            return this;
        }

        /**
         * The {@code records_out} property.
         *
         * @param recordsOut the value
         * @return this builder
         */
        public Builder recordsOut(Long recordsOut) {
            this.recordsOut = recordsOut;
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(String status) {
            this.status = status;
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
         * The {@code FlinkJobGraphVertex}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public FlinkJobGraphVertex build() {
            Utils.checkRequired(id, "id");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(parallelism, "parallelism");
            Utils.checkRequired(recordsIn, "records_in");
            Utils.checkRequired(recordsOut, "records_out");
            Utils.checkRequired(status, "status");
            return new FlinkJobGraphVertex(this);
        }
    }

    /**
     * Parse {@code json} as {@code FlinkJobGraphVertex}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static FlinkJobGraphVertex fromJson(String json) {
        return Utils.parse(json, FlinkJobGraphVertex.class);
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
