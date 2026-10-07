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
 * Antivirus scanning configuration. Disabled by default; ClamAV slot for future use.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AntivirusConfig {
    @JsonProperty("enabled")
    private Boolean enabled;

    @JsonProperty("endpoint")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> endpoint = JsonField.missing();

    @JsonProperty("quarantine_prefix")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> quarantinePrefix = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AntivirusConfig() {}

    private AntivirusConfig(Builder builder) {
        this.enabled = builder.enabled;
        this.endpoint = builder.endpoint;
        this.quarantinePrefix = builder.quarantinePrefix;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AntivirusConfig}.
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
        builder.enabled = enabled;
        builder.endpoint = endpoint;
        builder.quarantinePrefix = quarantinePrefix;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Enable AV scanning. Requires <code>endpoint</code> to be set.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> enabled() {
        return Optional.ofNullable(enabled);
    }

    /**
     * ClamAV clamd endpoint, e.g. <code>"tcp://clamav:3310"</code> or <code>
     * "unix:///var/run/clamav/clamd.sock"</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> endpoint() {
        return endpoint.asOptional();
    }

    /**
     * S3 prefix for quarantined attachments. Defaults to <code>
     * "&lt;destination_prefix&gt;/quarantine/"</code> when not set.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> quarantinePrefix() {
        return quarantinePrefix.asOptional();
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
        AntivirusConfig that = (AntivirusConfig) o;
        return Objects.equals(enabled, that.enabled)
                && Objects.equals(endpoint, that.endpoint)
                && Objects.equals(quarantinePrefix, that.quarantinePrefix)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(enabled, endpoint, quarantinePrefix, additionalProperties);
    }

    @Override
    public String toString() {
        return "AntivirusConfig{"
                + "enabled="
                + enabled
                + ", endpoint="
                + endpoint
                + ", quarantinePrefix="
                + quarantinePrefix
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AntivirusConfig}. */
    public static final class Builder {
        private Boolean enabled;
        private JsonField<String> endpoint = JsonField.missing();
        private JsonField<String> quarantinePrefix = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Enable AV scanning. Requires <code>endpoint</code> to be set.
         *
         * @param enabled the value
         * @return this builder
         */
        public Builder enabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }

        /**
         * ClamAV clamd endpoint, e.g. <code>"tcp://clamav:3310"</code> or <code>
         * "unix:///var/run/clamav/clamd.sock"</code>.
         *
         * @param endpoint the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder endpoint(String endpoint) {
            this.endpoint = JsonField.ofNullable(endpoint);
            return this;
        }

        /**
         * S3 prefix for quarantined attachments. Defaults to <code>
         * "&lt;destination_prefix&gt;/quarantine/"</code> when not set.
         *
         * @param quarantinePrefix the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder quarantinePrefix(String quarantinePrefix) {
            this.quarantinePrefix = JsonField.ofNullable(quarantinePrefix);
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
         * The {@code AntivirusConfig}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AntivirusConfig build() {
            return new AntivirusConfig(this);
        }
    }

    /**
     * Parse {@code json} as {@code AntivirusConfig}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AntivirusConfig fromJson(String json) {
        return Utils.parse(json, AntivirusConfig.class);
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
