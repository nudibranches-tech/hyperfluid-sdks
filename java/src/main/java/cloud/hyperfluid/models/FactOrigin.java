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
 * Where a fact comes from: a file and its line, a release, the template, the platform.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class FactOrigin {
    @JsonProperty("detail")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> detail = JsonField.missing();

    @JsonProperty("line")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> line = JsonField.missing();

    @JsonProperty("path")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> path = JsonField.missing();

    @JsonProperty("source")
    private FactSource source;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private FactOrigin() {}

    private FactOrigin(Builder builder) {
        this.detail = builder.detail;
        this.line = builder.line;
        this.path = builder.path;
        this.source = builder.source;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code FactOrigin}.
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
        builder.detail = detail;
        builder.line = line;
        builder.path = path;
        builder.source = source;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The template's name, or the release's number.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> detail() {
        return detail.asOptional();
    }

    /**
     * 1-based.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> line() {
        return line.asOptional();
    }

    /**
     * From the repository root.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> path() {
        return path.asOptional();
    }

    /**
     * The {@code source} property.
     *
     * @return the value, never null
     */
    public FactSource source() {
        return Utils.required(source, "source");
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
        FactOrigin that = (FactOrigin) o;
        return Objects.equals(detail, that.detail)
                && Objects.equals(line, that.line)
                && Objects.equals(path, that.path)
                && Objects.equals(source, that.source)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(detail, line, path, source, additionalProperties);
    }

    @Override
    public String toString() {
        return "FactOrigin{"
                + "detail="
                + detail
                + ", line="
                + line
                + ", path="
                + path
                + ", source="
                + source
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link FactOrigin}. */
    public static final class Builder {
        private JsonField<String> detail = JsonField.missing();
        private JsonField<Integer> line = JsonField.missing();
        private JsonField<String> path = JsonField.missing();
        private FactSource source;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The template's name, or the release's number.
         *
         * @param detail the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder detail(String detail) {
            this.detail = JsonField.ofNullable(detail);
            return this;
        }

        /**
         * 1-based.
         *
         * @param line the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder line(Integer line) {
            this.line = JsonField.ofNullable(line);
            return this;
        }

        /**
         * From the repository root.
         *
         * @param path the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder path(String path) {
            this.path = JsonField.ofNullable(path);
            return this;
        }

        /**
         * The {@code source} property.
         *
         * @param source the value
         * @return this builder
         */
        public Builder source(FactSource source) {
            this.source = source;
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
         * The {@code FactOrigin}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public FactOrigin build() {
            Utils.checkRequired(source, "source");
            return new FactOrigin(this);
        }
    }

    /**
     * Parse {@code json} as {@code FactOrigin}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static FactOrigin fromJson(String json) {
        return Utils.parse(json, FactOrigin.class);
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
