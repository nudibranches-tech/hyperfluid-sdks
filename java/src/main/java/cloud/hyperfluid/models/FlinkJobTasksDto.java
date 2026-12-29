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
public final class FlinkJobTasksDto {
    @JsonProperty("canceled")
    private Long canceled;

    @JsonProperty("failed")
    private Long failed;

    @JsonProperty("finished")
    private Long finished;

    @JsonProperty("running")
    private Long running;

    @JsonProperty("total")
    private Long total;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private FlinkJobTasksDto() {}

    private FlinkJobTasksDto(Builder builder) {
        this.canceled = builder.canceled;
        this.failed = builder.failed;
        this.finished = builder.finished;
        this.running = builder.running;
        this.total = builder.total;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code FlinkJobTasksDto}.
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
        builder.canceled = canceled;
        builder.failed = failed;
        builder.finished = finished;
        builder.running = running;
        builder.total = total;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code canceled} property.
     *
     * @return the value, never null
     */
    public Long canceled() {
        return Utils.required(canceled, "canceled");
    }

    /**
     * The {@code failed} property.
     *
     * @return the value, never null
     */
    public Long failed() {
        return Utils.required(failed, "failed");
    }

    /**
     * The {@code finished} property.
     *
     * @return the value, never null
     */
    public Long finished() {
        return Utils.required(finished, "finished");
    }

    /**
     * The {@code running} property.
     *
     * @return the value, never null
     */
    public Long running() {
        return Utils.required(running, "running");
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
        FlinkJobTasksDto that = (FlinkJobTasksDto) o;
        return Objects.equals(canceled, that.canceled)
                && Objects.equals(failed, that.failed)
                && Objects.equals(finished, that.finished)
                && Objects.equals(running, that.running)
                && Objects.equals(total, that.total)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(canceled, failed, finished, running, total, additionalProperties);
    }

    @Override
    public String toString() {
        return "FlinkJobTasksDto{"
                + "canceled="
                + canceled
                + ", failed="
                + failed
                + ", finished="
                + finished
                + ", running="
                + running
                + ", total="
                + total
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link FlinkJobTasksDto}. */
    public static final class Builder {
        private Long canceled;
        private Long failed;
        private Long finished;
        private Long running;
        private Long total;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code canceled} property.
         *
         * @param canceled the value
         * @return this builder
         */
        public Builder canceled(Long canceled) {
            this.canceled = canceled;
            return this;
        }

        /**
         * The {@code failed} property.
         *
         * @param failed the value
         * @return this builder
         */
        public Builder failed(Long failed) {
            this.failed = failed;
            return this;
        }

        /**
         * The {@code finished} property.
         *
         * @param finished the value
         * @return this builder
         */
        public Builder finished(Long finished) {
            this.finished = finished;
            return this;
        }

        /**
         * The {@code running} property.
         *
         * @param running the value
         * @return this builder
         */
        public Builder running(Long running) {
            this.running = running;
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
         * The {@code FlinkJobTasksDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public FlinkJobTasksDto build() {
            Utils.checkRequired(canceled, "canceled");
            Utils.checkRequired(failed, "failed");
            Utils.checkRequired(finished, "finished");
            Utils.checkRequired(running, "running");
            Utils.checkRequired(total, "total");
            return new FlinkJobTasksDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code FlinkJobTasksDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static FlinkJobTasksDto fromJson(String json) {
        return Utils.parse(json, FlinkJobTasksDto.class);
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
