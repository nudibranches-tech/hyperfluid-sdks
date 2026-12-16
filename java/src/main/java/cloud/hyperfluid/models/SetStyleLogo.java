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
public final class SetStyleLogo {
    @JsonProperty("data_base64")
    private String dataBase64;

    @JsonProperty("media_type")
    private LogoMediaType mediaType;

    @JsonProperty("revision")
    private Integer revision;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SetStyleLogo() {}

    private SetStyleLogo(Builder builder) {
        this.dataBase64 = builder.dataBase64;
        this.mediaType = builder.mediaType;
        this.revision = builder.revision;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SetStyleLogo}.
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
        builder.dataBase64 = dataBase64;
        builder.mediaType = mediaType;
        builder.revision = revision;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code data_base64} property.
     *
     * @return the value, never null
     */
    public String dataBase64() {
        return Utils.required(dataBase64, "data_base64");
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
     * The {@code revision} property.
     *
     * @return the value, never null
     */
    public Integer revision() {
        return Utils.required(revision, "revision");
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
        SetStyleLogo that = (SetStyleLogo) o;
        return Objects.equals(dataBase64, that.dataBase64)
                && Objects.equals(mediaType, that.mediaType)
                && Objects.equals(revision, that.revision)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(dataBase64, mediaType, revision, additionalProperties);
    }

    @Override
    public String toString() {
        return "SetStyleLogo{"
                + "dataBase64="
                + dataBase64
                + ", mediaType="
                + mediaType
                + ", revision="
                + revision
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SetStyleLogo}. */
    public static final class Builder {
        private String dataBase64;
        private LogoMediaType mediaType;
        private Integer revision;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code data_base64} property.
         *
         * @param dataBase64 the value
         * @return this builder
         */
        public Builder dataBase64(String dataBase64) {
            this.dataBase64 = dataBase64;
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
         * The {@code revision} property.
         *
         * @param revision the value
         * @return this builder
         */
        public Builder revision(Integer revision) {
            this.revision = revision;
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
         * The {@code SetStyleLogo}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SetStyleLogo build() {
            Utils.checkRequired(dataBase64, "data_base64");
            Utils.checkRequired(mediaType, "media_type");
            Utils.checkRequired(revision, "revision");
            return new SetStyleLogo(this);
        }
    }

    /**
     * Parse {@code json} as {@code SetStyleLogo}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SetStyleLogo fromJson(String json) {
        return Utils.parse(json, SetStyleLogo.class);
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
