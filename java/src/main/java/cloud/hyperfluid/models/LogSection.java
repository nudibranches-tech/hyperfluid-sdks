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

/**
 * Where a job's output sits in the Build's kept log.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class LogSection {
    @JsonProperty("line")
    private Integer line;

    @JsonProperty("lines")
    private Integer lines;

    @JsonProperty("part")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> part = JsonField.missing();

    @JsonProperty("step")
    private BuildStep step;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private LogSection() {}

    private LogSection(Builder builder) {
        this.line = builder.line;
        this.lines = builder.lines;
        this.part = builder.part;
        this.step = builder.step;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code LogSection}.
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
        builder.line = line;
        builder.lines = lines;
        builder.part = part;
        builder.step = step;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The first line (from 1) of the section.
     *
     * @return the value, never null
     */
    public Integer line() {
        return Utils.required(line, "line");
    }

    /**
     * How many lines it holds.
     *
     * @return the value, never null
     */
    public Integer lines() {
        return Utils.required(lines, "lines");
    }

    /**
     * The Part whose tests the section holds, in a Build of several Parts.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> part() {
        return part.asOptional();
    }

    /**
     * The {@code step} property.
     *
     * @return the value, never null
     */
    public BuildStep step() {
        return Utils.required(step, "step");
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
        LogSection that = (LogSection) o;
        return Objects.equals(line, that.line)
                && Objects.equals(lines, that.lines)
                && Objects.equals(part, that.part)
                && Objects.equals(step, that.step)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(line, lines, part, step, additionalProperties);
    }

    @Override
    public String toString() {
        return "LogSection{"
                + "line="
                + line
                + ", lines="
                + lines
                + ", part="
                + part
                + ", step="
                + step
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link LogSection}. */
    public static final class Builder {
        private Integer line;
        private Integer lines;
        private JsonField<String> part = JsonField.missing();
        private BuildStep step;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The first line (from 1) of the section.
         *
         * @param line the value
         * @return this builder
         */
        public Builder line(Integer line) {
            this.line = line;
            return this;
        }

        /**
         * How many lines it holds.
         *
         * @param lines the value
         * @return this builder
         */
        public Builder lines(Integer lines) {
            this.lines = lines;
            return this;
        }

        /**
         * The Part whose tests the section holds, in a Build of several Parts.
         *
         * @param part the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder part(String part) {
            this.part = JsonField.ofNullable(part);
            return this;
        }

        /**
         * The {@code step} property.
         *
         * @param step the value
         * @return this builder
         */
        public Builder step(BuildStep step) {
            this.step = step;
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
         * The {@code LogSection}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public LogSection build() {
            Utils.checkRequired(line, "line");
            Utils.checkRequired(lines, "lines");
            Utils.checkRequired(step, "step");
            return new LogSection(this);
        }
    }

    /**
     * Parse {@code json} as {@code LogSection}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static LogSection fromJson(String json) {
        return Utils.parse(json, LogSection.class);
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
