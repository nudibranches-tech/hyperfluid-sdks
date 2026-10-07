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
public final class OciRegistryConfigValue {
    @JsonProperty("auths")
    private Map<String, OciRegistryAuth> auths;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private OciRegistryConfigValue() {}

    private OciRegistryConfigValue(Builder builder) {
        this.auths = Utils.copyMap(builder.auths);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code OciRegistryConfigValue}.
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
        builder.auths = Utils.mutableMap(auths);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code auths} property.
     *
     * @return the value, never null
     */
    public Map<String, OciRegistryAuth> auths() {
        return Utils.required(auths, "auths");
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
        OciRegistryConfigValue that = (OciRegistryConfigValue) o;
        return Objects.equals(auths, that.auths)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(auths, additionalProperties);
    }

    @Override
    public String toString() {
        return "OciRegistryConfigValue{"
                + "auths="
                + auths
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link OciRegistryConfigValue}. */
    public static final class Builder {
        private Map<String, OciRegistryAuth> auths;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code auths} property.
         *
         * @param auths the value
         * @return this builder
         */
        public Builder auths(Map<String, OciRegistryAuth> auths) {
            this.auths = Utils.mutableMap(auths);
            return this;
        }

        /**
         * Puts an entry in {@code auths}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putAuthsItem(String key, OciRegistryAuth item) {
            if (this.auths == null) {
                this.auths = new LinkedHashMap<>();
            }
            this.auths.put(key, item);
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
         * The {@code OciRegistryConfigValue}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public OciRegistryConfigValue build() {
            Utils.checkRequired(auths, "auths");
            return new OciRegistryConfigValue(this);
        }
    }

    /**
     * Parse {@code json} as {@code OciRegistryConfigValue}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static OciRegistryConfigValue fromJson(String json) {
        return Utils.parse(json, OciRegistryConfigValue.class);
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
