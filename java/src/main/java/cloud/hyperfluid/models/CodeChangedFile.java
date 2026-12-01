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
public final class CodeChangedFile {
    @JsonProperty("additions")
    private Long additions;

    @JsonProperty("deletions")
    private Long deletions;

    @JsonProperty("path")
    private String path;

    @JsonProperty("status")
    private String status;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CodeChangedFile() {}

    private CodeChangedFile(Builder builder) {
        this.additions = builder.additions;
        this.deletions = builder.deletions;
        this.path = builder.path;
        this.status = builder.status;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CodeChangedFile}.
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
     * The {@code additions} property.
     *
     * @return the value, never null
     */
    public Long additions() {
        return Utils.required(additions, "additions");
    }

    /**
     * The {@code deletions} property.
     *
     * @return the value, never null
     */
    public Long deletions() {
        return Utils.required(deletions, "deletions");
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
     * <code>added</code>, <code>deleted</code> or <code>modified</code>.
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
        CodeChangedFile that = (CodeChangedFile) o;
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
        return "CodeChangedFile{"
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

    /** Builds {@link CodeChangedFile}. */
    public static final class Builder {
        private Long additions;
        private Long deletions;
        private String path;
        private String status;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code additions} property.
         *
         * @param additions the value
         * @return this builder
         */
        public Builder additions(Long additions) {
            this.additions = additions;
            return this;
        }

        /**
         * The {@code deletions} property.
         *
         * @param deletions the value
         * @return this builder
         */
        public Builder deletions(Long deletions) {
            this.deletions = deletions;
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
         * <code>added</code>, <code>deleted</code> or <code>modified</code>.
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
         * The {@code CodeChangedFile}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CodeChangedFile build() {
            Utils.checkRequired(additions, "additions");
            Utils.checkRequired(deletions, "deletions");
            Utils.checkRequired(path, "path");
            Utils.checkRequired(status, "status");
            return new CodeChangedFile(this);
        }
    }

    /**
     * Parse {@code json} as {@code CodeChangedFile}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CodeChangedFile fromJson(String json) {
        return Utils.parse(json, CodeChangedFile.class);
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
