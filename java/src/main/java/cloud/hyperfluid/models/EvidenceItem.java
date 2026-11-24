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
public final class EvidenceItem {
    @JsonProperty("description")
    private String description;

    @JsonProperty("file")
    private String file;

    @JsonProperty("line")
    private Long line;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private EvidenceItem() {}

    private EvidenceItem(Builder builder) {
        this.description = builder.description;
        this.file = builder.file;
        this.line = builder.line;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code EvidenceItem}.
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
        builder.description = description;
        builder.file = file;
        builder.line = line;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code description} property.
     *
     * @return the value, never null
     */
    public String description() {
        return Utils.required(description, "description");
    }

    /**
     * The {@code file} property.
     *
     * @return the value, never null
     */
    public String file() {
        return Utils.required(file, "file");
    }

    /**
     * The {@code line} property.
     *
     * @return the value, never null
     */
    public Long line() {
        return Utils.required(line, "line");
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
        EvidenceItem that = (EvidenceItem) o;
        return Objects.equals(description, that.description)
                && Objects.equals(file, that.file)
                && Objects.equals(line, that.line)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(description, file, line, additionalProperties);
    }

    @Override
    public String toString() {
        return "EvidenceItem{"
                + "description="
                + description
                + ", file="
                + file
                + ", line="
                + line
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link EvidenceItem}. */
    public static final class Builder {
        private String description;
        private String file;
        private Long line;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code description} property.
         *
         * @param description the value
         * @return this builder
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * The {@code file} property.
         *
         * @param file the value
         * @return this builder
         */
        public Builder file(String file) {
            this.file = file;
            return this;
        }

        /**
         * The {@code line} property.
         *
         * @param line the value
         * @return this builder
         */
        public Builder line(Long line) {
            this.line = line;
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
         * The {@code EvidenceItem}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public EvidenceItem build() {
            Utils.checkRequired(description, "description");
            Utils.checkRequired(file, "file");
            Utils.checkRequired(line, "line");
            return new EvidenceItem(this);
        }
    }

    /**
     * Parse {@code json} as {@code EvidenceItem}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static EvidenceItem fromJson(String json) {
        return Utils.parse(json, EvidenceItem.class);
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
