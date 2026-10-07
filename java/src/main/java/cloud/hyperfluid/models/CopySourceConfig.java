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
 * Copy pipeline source configuration (Import API)
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CopySourceConfig {
    @JsonProperty("extra_filter")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ImportApiExtraFilter> extraFilter = JsonField.missing();

    @JsonProperty("import_api_key")
    private String importApiKey;

    @JsonProperty("import_api_url")
    private String importApiUrl;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CopySourceConfig() {}

    private CopySourceConfig(Builder builder) {
        this.extraFilter = builder.extraFilter;
        this.importApiKey = builder.importApiKey;
        this.importApiUrl = builder.importApiUrl;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CopySourceConfig}.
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
        builder.extraFilter = extraFilter;
        builder.importApiKey = importApiKey;
        builder.importApiUrl = importApiUrl;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code extra_filter} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ImportApiExtraFilter> extraFilter() {
        return extraFilter.asOptional();
    }

    /**
     * Import API Key for authentication
     *
     * @return the value, never null
     */
    public String importApiKey() {
        return Utils.required(importApiKey, "import_api_key");
    }

    /**
     * Import API URL (source endpoint)
     *
     * @return the value, never null
     */
    public String importApiUrl() {
        return Utils.required(importApiUrl, "import_api_url");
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
        CopySourceConfig that = (CopySourceConfig) o;
        return Objects.equals(extraFilter, that.extraFilter)
                && Objects.equals(importApiKey, that.importApiKey)
                && Objects.equals(importApiUrl, that.importApiUrl)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(extraFilter, importApiKey, importApiUrl, additionalProperties);
    }

    @Override
    public String toString() {
        return "CopySourceConfig{"
                + "extraFilter="
                + extraFilter
                + ", importApiKey="
                + importApiKey
                + ", importApiUrl="
                + importApiUrl
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CopySourceConfig}. */
    public static final class Builder {
        private JsonField<ImportApiExtraFilter> extraFilter = JsonField.missing();
        private String importApiKey;
        private String importApiUrl;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code extra_filter} property.
         *
         * @param extraFilter the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder extraFilter(ImportApiExtraFilter extraFilter) {
            this.extraFilter = JsonField.ofNullable(extraFilter);
            return this;
        }

        /**
         * Import API Key for authentication
         *
         * @param importApiKey the value
         * @return this builder
         */
        public Builder importApiKey(String importApiKey) {
            this.importApiKey = importApiKey;
            return this;
        }

        /**
         * Import API URL (source endpoint)
         *
         * @param importApiUrl the value
         * @return this builder
         */
        public Builder importApiUrl(String importApiUrl) {
            this.importApiUrl = importApiUrl;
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
         * The {@code CopySourceConfig}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CopySourceConfig build() {
            Utils.checkRequired(importApiKey, "import_api_key");
            Utils.checkRequired(importApiUrl, "import_api_url");
            return new CopySourceConfig(this);
        }
    }

    /**
     * Parse {@code json} as {@code CopySourceConfig}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CopySourceConfig fromJson(String json) {
        return Utils.parse(json, CopySourceConfig.class);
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
