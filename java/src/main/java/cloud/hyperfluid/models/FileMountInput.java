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
public final class FileMountInput {
    @JsonProperty("mode")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> mode = JsonField.missing();

    @JsonProperty("mount_path")
    private String mountPath;

    @JsonProperty("source")
    private FileMountSourceInput source;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private FileMountInput() {}

    private FileMountInput(Builder builder) {
        this.mode = builder.mode;
        this.mountPath = builder.mountPath;
        this.source = builder.source;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code FileMountInput}.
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
        builder.mode = mode;
        builder.mountPath = mountPath;
        builder.source = source;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Octal file mode as a string (e.g. <code>"0644"</code>, <code>"0400"</code>). Optional — the
     * platform defaults to <code>0644</code> for inline files and <code>0400</code> for
     * secret-backed files.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> mode() {
        return mode.asOptional();
    }

    /**
     * Absolute filesystem path inside the container, e.g. <code>/etc/nginx/conf.d/site.conf</code>.
     * Must start with <code>/</code>.
     *
     * @return the value, never null
     */
    public String mountPath() {
        return Utils.required(mountPath, "mount_path");
    }

    /**
     * The {@code source} property.
     *
     * @return the value, never null
     */
    public FileMountSourceInput source() {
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
        FileMountInput that = (FileMountInput) o;
        return Objects.equals(mode, that.mode)
                && Objects.equals(mountPath, that.mountPath)
                && Objects.equals(source, that.source)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(mode, mountPath, source, additionalProperties);
    }

    @Override
    public String toString() {
        return "FileMountInput{"
                + "mode="
                + mode
                + ", mountPath="
                + mountPath
                + ", source="
                + source
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link FileMountInput}. */
    public static final class Builder {
        private JsonField<String> mode = JsonField.missing();
        private String mountPath;
        private FileMountSourceInput source;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Octal file mode as a string (e.g. <code>"0644"</code>, <code>"0400"</code>). Optional —
         * the platform defaults to <code>0644</code> for inline files and <code>0400</code> for
         * secret-backed files.
         *
         * @param mode the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder mode(String mode) {
            this.mode = JsonField.ofNullable(mode);
            return this;
        }

        /**
         * Absolute filesystem path inside the container, e.g. <code>/etc/nginx/conf.d/site.conf
         * </code>. Must start with <code>/</code>.
         *
         * @param mountPath the value
         * @return this builder
         */
        public Builder mountPath(String mountPath) {
            this.mountPath = mountPath;
            return this;
        }

        /**
         * The {@code source} property.
         *
         * @param source the value
         * @return this builder
         */
        public Builder source(FileMountSourceInput source) {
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
         * The {@code FileMountInput}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public FileMountInput build() {
            Utils.checkRequired(mountPath, "mount_path");
            Utils.checkRequired(source, "source");
            return new FileMountInput(this);
        }
    }

    /**
     * Parse {@code json} as {@code FileMountInput}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static FileMountInput fromJson(String json) {
        return Utils.parse(json, FileMountInput.class);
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
