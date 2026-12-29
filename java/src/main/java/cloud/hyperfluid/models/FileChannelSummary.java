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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * File transfer part of the summary.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class FileChannelSummary {
    @JsonProperty("extensions")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> extensions = JsonField.missing();

    @JsonProperty("from_desktop")
    private ChannelState fromDesktop;

    @JsonProperty("max_bytes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> maxBytes = JsonField.missing();

    @JsonProperty("to_desktop")
    private ChannelState toDesktop;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private FileChannelSummary() {}

    private FileChannelSummary(Builder builder) {
        this.extensions = builder.extensions.map(Utils::copyList);
        this.fromDesktop = builder.fromDesktop;
        this.maxBytes = builder.maxBytes;
        this.toDesktop = builder.toDesktop;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code FileChannelSummary}.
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
        builder.extensions = extensions.map(Utils::mutableList);
        builder.fromDesktop = fromDesktop;
        builder.maxBytes = maxBytes;
        builder.toDesktop = toDesktop;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Allowed extensions; absent: any.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> extensions() {
        return extensions.asOptional();
    }

    /**
     * The {@code from_desktop} property.
     *
     * @return the value, never null
     */
    public ChannelState fromDesktop() {
        return Utils.required(fromDesktop, "from_desktop");
    }

    /**
     * Largest file the token allows a file transfer, bytes (with a file grant). The shared folder
     * has no size or type limit.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> maxBytes() {
        return maxBytes.asOptional();
    }

    /**
     * The {@code to_desktop} property.
     *
     * @return the value, never null
     */
    public ChannelState toDesktop() {
        return Utils.required(toDesktop, "to_desktop");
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
        FileChannelSummary that = (FileChannelSummary) o;
        return Objects.equals(extensions, that.extensions)
                && Objects.equals(fromDesktop, that.fromDesktop)
                && Objects.equals(maxBytes, that.maxBytes)
                && Objects.equals(toDesktop, that.toDesktop)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(extensions, fromDesktop, maxBytes, toDesktop, additionalProperties);
    }

    @Override
    public String toString() {
        return "FileChannelSummary{"
                + "extensions="
                + extensions
                + ", fromDesktop="
                + fromDesktop
                + ", maxBytes="
                + maxBytes
                + ", toDesktop="
                + toDesktop
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link FileChannelSummary}. */
    public static final class Builder {
        private JsonField<List<String>> extensions = JsonField.missing();
        private ChannelState fromDesktop;
        private JsonField<Long> maxBytes = JsonField.missing();
        private ChannelState toDesktop;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Allowed extensions; absent: any.
         *
         * @param extensions the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder extensions(List<String> extensions) {
            this.extensions = JsonField.ofNullable(Utils.mutableList(extensions));
            return this;
        }

        /**
         * Adds an item to {@code extensions}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addExtensionsItem(String item) {
            List<String> items = this.extensions.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.extensions = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The {@code from_desktop} property.
         *
         * @param fromDesktop the value
         * @return this builder
         */
        public Builder fromDesktop(ChannelState fromDesktop) {
            this.fromDesktop = fromDesktop;
            return this;
        }

        /**
         * Largest file the token allows a file transfer, bytes (with a file grant). The shared
         * folder has no size or type limit.
         *
         * @param maxBytes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder maxBytes(Long maxBytes) {
            this.maxBytes = JsonField.ofNullable(maxBytes);
            return this;
        }

        /**
         * The {@code to_desktop} property.
         *
         * @param toDesktop the value
         * @return this builder
         */
        public Builder toDesktop(ChannelState toDesktop) {
            this.toDesktop = toDesktop;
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
         * The {@code FileChannelSummary}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public FileChannelSummary build() {
            Utils.checkRequired(fromDesktop, "from_desktop");
            Utils.checkRequired(toDesktop, "to_desktop");
            return new FileChannelSummary(this);
        }
    }

    /**
     * Parse {@code json} as {@code FileChannelSummary}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static FileChannelSummary fromJson(String json) {
        return Utils.parse(json, FileChannelSummary.class);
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
