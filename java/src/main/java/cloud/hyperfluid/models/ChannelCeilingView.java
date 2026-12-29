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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * What the organization may allow at most (layers 1 and 2).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ChannelCeilingView {
    @JsonProperty("clipboard_max_bytes")
    private Long clipboardMaxBytes;

    @JsonProperty("families")
    private List<ChannelFamilyCeiling> families;

    @JsonProperty("file_max_bytes")
    private Long fileMaxBytes;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ChannelCeilingView() {}

    private ChannelCeilingView(Builder builder) {
        this.clipboardMaxBytes = builder.clipboardMaxBytes;
        this.families = Utils.copyList(builder.families);
        this.fileMaxBytes = builder.fileMaxBytes;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ChannelCeilingView}.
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
        builder.clipboardMaxBytes = clipboardMaxBytes;
        builder.families = Utils.mutableList(families);
        builder.fileMaxBytes = fileMaxBytes;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Largest clipboard limit the organization may set, bytes.
     *
     * @return the value, never null
     */
    public Long clipboardMaxBytes() {
        return Utils.required(clipboardMaxBytes, "clipboard_max_bytes");
    }

    /**
     * The {@code families} property.
     *
     * @return the value, never null
     */
    public List<ChannelFamilyCeiling> families() {
        return Utils.required(families, "families");
    }

    /**
     * Largest file limit the organization may set, bytes. File transfer only: the shared folder has
     * no size limit.
     *
     * @return the value, never null
     */
    public Long fileMaxBytes() {
        return Utils.required(fileMaxBytes, "file_max_bytes");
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
        ChannelCeilingView that = (ChannelCeilingView) o;
        return Objects.equals(clipboardMaxBytes, that.clipboardMaxBytes)
                && Objects.equals(families, that.families)
                && Objects.equals(fileMaxBytes, that.fileMaxBytes)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(clipboardMaxBytes, families, fileMaxBytes, additionalProperties);
    }

    @Override
    public String toString() {
        return "ChannelCeilingView{"
                + "clipboardMaxBytes="
                + clipboardMaxBytes
                + ", families="
                + families
                + ", fileMaxBytes="
                + fileMaxBytes
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ChannelCeilingView}. */
    public static final class Builder {
        private Long clipboardMaxBytes;
        private List<ChannelFamilyCeiling> families;
        private Long fileMaxBytes;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Largest clipboard limit the organization may set, bytes.
         *
         * @param clipboardMaxBytes the value
         * @return this builder
         */
        public Builder clipboardMaxBytes(Long clipboardMaxBytes) {
            this.clipboardMaxBytes = clipboardMaxBytes;
            return this;
        }

        /**
         * The {@code families} property.
         *
         * @param families the value
         * @return this builder
         */
        public Builder families(List<ChannelFamilyCeiling> families) {
            this.families = Utils.mutableList(families);
            return this;
        }

        /**
         * Adds an item to {@code families}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addFamiliesItem(ChannelFamilyCeiling item) {
            if (this.families == null) {
                this.families = new ArrayList<>();
            }
            this.families.add(item);
            return this;
        }

        /**
         * Largest file limit the organization may set, bytes. File transfer only: the shared folder
         * has no size limit.
         *
         * @param fileMaxBytes the value
         * @return this builder
         */
        public Builder fileMaxBytes(Long fileMaxBytes) {
            this.fileMaxBytes = fileMaxBytes;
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
         * The {@code ChannelCeilingView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ChannelCeilingView build() {
            Utils.checkRequired(clipboardMaxBytes, "clipboard_max_bytes");
            Utils.checkRequired(families, "families");
            Utils.checkRequired(fileMaxBytes, "file_max_bytes");
            return new ChannelCeilingView(this);
        }
    }

    /**
     * Parse {@code json} as {@code ChannelCeilingView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ChannelCeilingView fromJson(String json) {
        return Utils.parse(json, ChannelCeilingView.class);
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
