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

/**
 * A logo as the console shows it: never the raw bytes, a <code>data:</code> URL built by the
 * server.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class StyleLogoView {
    @JsonProperty("bytes")
    private Integer bytes;

    @JsonProperty("data_url")
    private String dataUrl;

    @JsonProperty("media_type")
    private LogoMediaType mediaType;

    @JsonProperty("sha256")
    private String sha256;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private StyleLogoView() {}

    private StyleLogoView(Builder builder) {
        this.bytes = builder.bytes;
        this.dataUrl = builder.dataUrl;
        this.mediaType = builder.mediaType;
        this.sha256 = builder.sha256;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code StyleLogoView}.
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
        builder.bytes = bytes;
        builder.dataUrl = dataUrl;
        builder.mediaType = mediaType;
        builder.sha256 = sha256;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code bytes} property.
     *
     * @return the value, never null
     */
    public Integer bytes() {
        return Utils.required(bytes, "bytes");
    }

    /**
     * The {@code data_url} property.
     *
     * @return the value, never null
     */
    public String dataUrl() {
        return Utils.required(dataUrl, "data_url");
    }

    /**
     * The {@code media_type} property.
     *
     * @return the value, never null
     */
    public LogoMediaType mediaType() {
        return Utils.required(mediaType, "media_type");
    }

    /**
     * The {@code sha256} property.
     *
     * @return the value, never null
     */
    public String sha256() {
        return Utils.required(sha256, "sha256");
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
        StyleLogoView that = (StyleLogoView) o;
        return Objects.equals(bytes, that.bytes)
                && Objects.equals(dataUrl, that.dataUrl)
                && Objects.equals(mediaType, that.mediaType)
                && Objects.equals(sha256, that.sha256)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bytes, dataUrl, mediaType, sha256, additionalProperties);
    }

    @Override
    public String toString() {
        return "StyleLogoView{"
                + "bytes="
                + bytes
                + ", dataUrl="
                + dataUrl
                + ", mediaType="
                + mediaType
                + ", sha256="
                + sha256
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link StyleLogoView}. */
    public static final class Builder {
        private Integer bytes;
        private String dataUrl;
        private LogoMediaType mediaType;
        private String sha256;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code bytes} property.
         *
         * @param bytes the value
         * @return this builder
         */
        public Builder bytes(Integer bytes) {
            this.bytes = bytes;
            return this;
        }

        /**
         * The {@code data_url} property.
         *
         * @param dataUrl the value
         * @return this builder
         */
        public Builder dataUrl(String dataUrl) {
            this.dataUrl = dataUrl;
            return this;
        }

        /**
         * The {@code media_type} property.
         *
         * @param mediaType the value
         * @return this builder
         */
        public Builder mediaType(LogoMediaType mediaType) {
            this.mediaType = mediaType;
            return this;
        }

        /**
         * The {@code sha256} property.
         *
         * @param sha256 the value
         * @return this builder
         */
        public Builder sha256(String sha256) {
            this.sha256 = sha256;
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
         * The {@code StyleLogoView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public StyleLogoView build() {
            Utils.checkRequired(bytes, "bytes");
            Utils.checkRequired(dataUrl, "data_url");
            Utils.checkRequired(mediaType, "media_type");
            Utils.checkRequired(sha256, "sha256");
            return new StyleLogoView(this);
        }
    }

    /**
     * Parse {@code json} as {@code StyleLogoView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static StyleLogoView fromJson(String json) {
        return Utils.parse(json, StyleLogoView.class);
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
