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
 * The observed state of one extension.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ExtensionStatus {
    @JsonProperty("availableVersion")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> availableVersion = JsonField.missing();

    @JsonProperty("installedVersion")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> installedVersion = JsonField.missing();

    @JsonProperty("message")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> message = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("phase")
    private ExtensionPhase phase;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ExtensionStatus() {}

    private ExtensionStatus(Builder builder) {
        this.availableVersion = builder.availableVersion;
        this.installedVersion = builder.installedVersion;
        this.message = builder.message;
        this.name = builder.name;
        this.phase = builder.phase;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ExtensionStatus}.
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
        builder.availableVersion = availableVersion;
        builder.installedVersion = installedVersion;
        builder.message = message;
        builder.name = name;
        builder.phase = phase;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Default version the running image ships.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> availableVersion() {
        return availableVersion.asOptional();
    }

    /**
     * Version installed in the database right now.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> installedVersion() {
        return installedVersion.asOptional();
    }

    /**
     * Reason, for <code>failed</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> message() {
        return message.asOptional();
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
     * The {@code phase} property.
     *
     * @return the value, never null
     */
    public ExtensionPhase phase() {
        return Utils.required(phase, "phase");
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
        ExtensionStatus that = (ExtensionStatus) o;
        return Objects.equals(availableVersion, that.availableVersion)
                && Objects.equals(installedVersion, that.installedVersion)
                && Objects.equals(message, that.message)
                && Objects.equals(name, that.name)
                && Objects.equals(phase, that.phase)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                availableVersion, installedVersion, message, name, phase, additionalProperties);
    }

    @Override
    public String toString() {
        return "ExtensionStatus{"
                + "availableVersion="
                + availableVersion
                + ", installedVersion="
                + installedVersion
                + ", message="
                + message
                + ", name="
                + name
                + ", phase="
                + phase
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ExtensionStatus}. */
    public static final class Builder {
        private JsonField<String> availableVersion = JsonField.missing();
        private JsonField<String> installedVersion = JsonField.missing();
        private JsonField<String> message = JsonField.missing();
        private String name;
        private ExtensionPhase phase;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Default version the running image ships.
         *
         * @param availableVersion the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder availableVersion(String availableVersion) {
            this.availableVersion = JsonField.ofNullable(availableVersion);
            return this;
        }

        /**
         * Version installed in the database right now.
         *
         * @param installedVersion the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder installedVersion(String installedVersion) {
            this.installedVersion = JsonField.ofNullable(installedVersion);
            return this;
        }

        /**
         * Reason, for <code>failed</code>.
         *
         * @param message the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder message(String message) {
            this.message = JsonField.ofNullable(message);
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
         * The {@code phase} property.
         *
         * @param phase the value
         * @return this builder
         */
        public Builder phase(ExtensionPhase phase) {
            this.phase = phase;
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
         * The {@code ExtensionStatus}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ExtensionStatus build() {
            Utils.checkRequired(name, "name");
            Utils.checkRequired(phase, "phase");
            return new ExtensionStatus(this);
        }
    }

    /**
     * Parse {@code json} as {@code ExtensionStatus}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ExtensionStatus fromJson(String json) {
        return Utils.parse(json, ExtensionStatus.class);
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
