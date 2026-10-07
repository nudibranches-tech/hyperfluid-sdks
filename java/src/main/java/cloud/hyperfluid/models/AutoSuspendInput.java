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
import java.util.Optional;

/**
 * Idle auto-suspend policy.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AutoSuspendInput {
    @JsonProperty("enabled")
    private Boolean enabled;

    @JsonProperty("idle_minutes")
    private Integer idleMinutes;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AutoSuspendInput() {}

    private AutoSuspendInput(Builder builder) {
        this.enabled = builder.enabled;
        this.idleMinutes = builder.idleMinutes;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AutoSuspendInput}.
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
        builder.idleMinutes = idleMinutes;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code enabled} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> enabled() {
        return Optional.ofNullable(enabled);
    }

    /**
     * The {@code idle_minutes} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> idleMinutes() {
        return Optional.ofNullable(idleMinutes);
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
        AutoSuspendInput that = (AutoSuspendInput) o;
        return Objects.equals(enabled, that.enabled)
                && Objects.equals(idleMinutes, that.idleMinutes)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(enabled, idleMinutes, additionalProperties);
    }

    @Override
    public String toString() {
        return "AutoSuspendInput{"
                + "enabled="
                + enabled
                + ", idleMinutes="
                + idleMinutes
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AutoSuspendInput}. */
    public static final class Builder {
        private Boolean enabled;
        private Integer idleMinutes;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code enabled} property.
         *
         * @param enabled the value
         * @return this builder
         */
        public Builder enabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }

        /**
         * The {@code idle_minutes} property.
         *
         * @param idleMinutes the value
         * @return this builder
         */
        public Builder idleMinutes(Integer idleMinutes) {
            this.idleMinutes = idleMinutes;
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
         * The {@code AutoSuspendInput}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AutoSuspendInput build() {
            return new AutoSuspendInput(this);
        }
    }

    /**
     * Parse {@code json} as {@code AutoSuspendInput}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AutoSuspendInput fromJson(String json) {
        return Utils.parse(json, AutoSuspendInput.class);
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
