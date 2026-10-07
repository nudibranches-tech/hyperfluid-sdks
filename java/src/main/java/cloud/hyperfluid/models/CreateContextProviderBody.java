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
 * Request to create a context provider.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateContextProviderBody {
    @JsonProperty("config")
    private Object config;

    @JsonProperty("enabled")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> enabled = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("provider_type")
    private String providerType;

    @JsonProperty("sync_interval_seconds")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> syncIntervalSeconds = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateContextProviderBody() {}

    private CreateContextProviderBody(Builder builder) {
        this.config = builder.config;
        this.enabled = builder.enabled;
        this.name = builder.name;
        this.providerType = builder.providerType;
        this.syncIntervalSeconds = builder.syncIntervalSeconds;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateContextProviderBody}.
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
        builder.config = config;
        builder.enabled = enabled;
        builder.name = name;
        builder.providerType = providerType;
        builder.syncIntervalSeconds = syncIntervalSeconds;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Configuration JSON based on provider type
     *
     * @return the value, never null
     */
    public Object config() {
        return Utils.required(config, "config");
    }

    /**
     * The {@code enabled} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> enabled() {
        return enabled.asOptional();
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
     * Provider type: "csv" or "http_api"
     *
     * @return the value, never null
     */
    public String providerType() {
        return Utils.required(providerType, "provider_type");
    }

    /**
     * The {@code sync_interval_seconds} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> syncIntervalSeconds() {
        return syncIntervalSeconds.asOptional();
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
        CreateContextProviderBody that = (CreateContextProviderBody) o;
        return Objects.equals(config, that.config)
                && Objects.equals(enabled, that.enabled)
                && Objects.equals(name, that.name)
                && Objects.equals(providerType, that.providerType)
                && Objects.equals(syncIntervalSeconds, that.syncIntervalSeconds)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                config, enabled, name, providerType, syncIntervalSeconds, additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateContextProviderBody{"
                + "config="
                + config
                + ", enabled="
                + enabled
                + ", name="
                + name
                + ", providerType="
                + providerType
                + ", syncIntervalSeconds="
                + syncIntervalSeconds
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateContextProviderBody}. */
    public static final class Builder {
        private Object config;
        private JsonField<Boolean> enabled = JsonField.missing();
        private String name;
        private String providerType;
        private JsonField<Integer> syncIntervalSeconds = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Configuration JSON based on provider type
         *
         * @param config the value
         * @return this builder
         */
        public Builder config(Object config) {
            this.config = config;
            return this;
        }

        /**
         * The {@code enabled} property.
         *
         * @param enabled the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder enabled(Boolean enabled) {
            this.enabled = JsonField.ofNullable(enabled);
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
         * Provider type: "csv" or "http_api"
         *
         * @param providerType the value
         * @return this builder
         */
        public Builder providerType(String providerType) {
            this.providerType = providerType;
            return this;
        }

        /**
         * The {@code sync_interval_seconds} property.
         *
         * @param syncIntervalSeconds the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder syncIntervalSeconds(Integer syncIntervalSeconds) {
            this.syncIntervalSeconds = JsonField.ofNullable(syncIntervalSeconds);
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
         * The {@code CreateContextProviderBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateContextProviderBody build() {
            Utils.checkRequired(config, "config");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(providerType, "provider_type");
            return new CreateContextProviderBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateContextProviderBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateContextProviderBody fromJson(String json) {
        return Utils.parse(json, CreateContextProviderBody.class);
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
