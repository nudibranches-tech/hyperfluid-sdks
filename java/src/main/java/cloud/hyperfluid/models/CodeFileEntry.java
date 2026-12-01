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
public final class CodeFileEntry {
    @JsonProperty("ignored")
    private Boolean ignored;

    @JsonProperty("is_dir")
    private Boolean isDir;

    @JsonProperty("name")
    private String name;

    @JsonProperty("path")
    private String path;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CodeFileEntry() {}

    private CodeFileEntry(Builder builder) {
        this.ignored = builder.ignored;
        this.isDir = builder.isDir;
        this.name = builder.name;
        this.path = builder.path;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CodeFileEntry}.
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
        builder.ignored = ignored;
        builder.isDir = isDir;
        builder.name = name;
        builder.path = path;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Ignored by the repository's <code>.gitignore</code>.
     *
     * @return the value, never null
     */
    public Boolean ignored() {
        return Utils.required(ignored, "ignored");
    }

    /**
     * The {@code is_dir} property.
     *
     * @return the value, never null
     */
    public Boolean isDir() {
        return Utils.required(isDir, "is_dir");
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
     * The {@code path} property.
     *
     * @return the value, never null
     */
    public String path() {
        return Utils.required(path, "path");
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
        CodeFileEntry that = (CodeFileEntry) o;
        return Objects.equals(ignored, that.ignored)
                && Objects.equals(isDir, that.isDir)
                && Objects.equals(name, that.name)
                && Objects.equals(path, that.path)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ignored, isDir, name, path, additionalProperties);
    }

    @Override
    public String toString() {
        return "CodeFileEntry{"
                + "ignored="
                + ignored
                + ", isDir="
                + isDir
                + ", name="
                + name
                + ", path="
                + path
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CodeFileEntry}. */
    public static final class Builder {
        private Boolean ignored;
        private Boolean isDir;
        private String name;
        private String path;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Ignored by the repository's <code>.gitignore</code>.
         *
         * @param ignored the value
         * @return this builder
         */
        public Builder ignored(Boolean ignored) {
            this.ignored = ignored;
            return this;
        }

        /**
         * The {@code is_dir} property.
         *
         * @param isDir the value
         * @return this builder
         */
        public Builder isDir(Boolean isDir) {
            this.isDir = isDir;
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
         * The {@code CodeFileEntry}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CodeFileEntry build() {
            Utils.checkRequired(ignored, "ignored");
            Utils.checkRequired(isDir, "is_dir");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(path, "path");
            return new CodeFileEntry(this);
        }
    }

    /**
     * Parse {@code json} as {@code CodeFileEntry}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CodeFileEntry fromJson(String json) {
        return Utils.parse(json, CodeFileEntry.class);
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
