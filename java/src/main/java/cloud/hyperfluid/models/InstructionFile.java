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
 * A file a run changed, between the head it started from and the head it pushed.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class InstructionFile {
    @JsonProperty("additions")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> additions = JsonField.missing();

    @JsonProperty("deletions")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> deletions = JsonField.missing();

    @JsonProperty("path")
    private String path;

    @JsonProperty("status")
    private InstructionFileStatus status;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private InstructionFile() {}

    private InstructionFile(Builder builder) {
        this.additions = builder.additions;
        this.deletions = builder.deletions;
        this.path = builder.path;
        this.status = builder.status;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code InstructionFile}.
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
        builder.additions = additions;
        builder.deletions = deletions;
        builder.path = path;
        builder.status = status;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Lines added; absent when the forge does not count them.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> additions() {
        return additions.asOptional();
    }

    /**
     * The {@code deletions} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> deletions() {
        return deletions.asOptional();
    }

    /**
     * The {@code path} property.
     *
     * @return the value, never null
     */
    public String path() {
        return Utils.required(path, "path");
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public InstructionFileStatus status() {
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
        InstructionFile that = (InstructionFile) o;
        return Objects.equals(additions, that.additions)
                && Objects.equals(deletions, that.deletions)
                && Objects.equals(path, that.path)
                && Objects.equals(status, that.status)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(additions, deletions, path, status, additionalProperties);
    }

    @Override
    public String toString() {
        return "InstructionFile{"
                + "additions="
                + additions
                + ", deletions="
                + deletions
                + ", path="
                + path
                + ", status="
                + status
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link InstructionFile}. */
    public static final class Builder {
        private JsonField<Integer> additions = JsonField.missing();
        private JsonField<Integer> deletions = JsonField.missing();
        private String path;
        private InstructionFileStatus status;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Lines added; absent when the forge does not count them.
         *
         * @param additions the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder additions(Integer additions) {
            this.additions = JsonField.ofNullable(additions);
            return this;
        }

        /**
         * The {@code deletions} property.
         *
         * @param deletions the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder deletions(Integer deletions) {
            this.deletions = JsonField.ofNullable(deletions);
            return this;
        }

        /**
         * The {@code path} property.
         *
         * @param path the value
         * @return this builder
         */
        public Builder path(String path) {
            this.path = path;
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(InstructionFileStatus status) {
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
         * The {@code InstructionFile}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public InstructionFile build() {
            Utils.checkRequired(path, "path");
            Utils.checkRequired(status, "status");
            return new InstructionFile(this);
        }
    }

    /**
     * Parse {@code json} as {@code InstructionFile}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static InstructionFile fromJson(String json) {
        return Utils.parse(json, InstructionFile.class);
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
