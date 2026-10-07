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
 * Request to update a context provider.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpdateContextProviderBody {
    @JsonProperty("config")
    private Object config;

    @JsonProperty("enabled")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> enabled = JsonField.missing();

    @JsonProperty("name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> name = JsonField.missing();

    @JsonProperty("sync_interval_seconds")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> syncIntervalSeconds = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateContextProviderBody() {}

    private UpdateContextProviderBody(Builder builder) {
        this.config = builder.config;
        this.enabled = builder.enabled;
        this.name = builder.name;
        this.syncIntervalSeconds = builder.syncIntervalSeconds;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateContextProviderBody}.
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
        builder.syncIntervalSeconds = syncIntervalSeconds;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code config} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Object> config() {
        return Optional.ofNullable(config);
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
     * @return the value, empty when unset or null
     */
    public Optional<String> name() {
        return name.asOptional();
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
        UpdateContextProviderBody that = (UpdateContextProviderBody) o;
        return Objects.equals(config, that.config)
                && Objects.equals(enabled, that.enabled)
                && Objects.equals(name, that.name)
                && Objects.equals(syncIntervalSeconds, that.syncIntervalSeconds)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(config, enabled, name, syncIntervalSeconds, additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateContextProviderBody{"
                + "config="
                + config
                + ", enabled="
                + enabled
                + ", name="
                + name
                + ", syncIntervalSeconds="
                + syncIntervalSeconds
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdateContextProviderBody}. */
    public static final class Builder {
        private Object config;
        private JsonField<Boolean> enabled = JsonField.missing();
        private JsonField<String> name = JsonField.missing();
        private JsonField<Integer> syncIntervalSeconds = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code config} property.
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
         * @param name the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder name(String name) {
            this.name = JsonField.ofNullable(name);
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
         * The {@code UpdateContextProviderBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateContextProviderBody build() {
            return new UpdateContextProviderBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateContextProviderBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UpdateContextProviderBody fromJson(String json) {
        return Utils.parse(json, UpdateContextProviderBody.class);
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
