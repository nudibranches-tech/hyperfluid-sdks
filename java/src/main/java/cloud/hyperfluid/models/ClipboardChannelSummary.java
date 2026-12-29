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
 * Clipboard part of the summary.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ClipboardChannelSummary {
    @JsonProperty("from_desktop")
    private ChannelState fromDesktop;

    @JsonProperty("max_bytes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> maxBytes = JsonField.missing();

    @JsonProperty("to_desktop")
    private ChannelState toDesktop;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ClipboardChannelSummary() {}

    private ClipboardChannelSummary(Builder builder) {
        this.fromDesktop = builder.fromDesktop;
        this.maxBytes = builder.maxBytes;
        this.toDesktop = builder.toDesktop;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ClipboardChannelSummary}.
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
        builder.fromDesktop = fromDesktop;
        builder.maxBytes = maxBytes;
        builder.toDesktop = toDesktop;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code from_desktop} property.
     *
     * @return the value, never null
     */
    public ChannelState fromDesktop() {
        return Utils.required(fromDesktop, "from_desktop");
    }

    /**
     * Largest transfer the token allows, bytes (with a clipboard grant).
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> maxBytes() {
        return maxBytes.asOptional();
    }

    /**
     * The {@code to_desktop} property.
     *
     * @return the value, never null
     */
    public ChannelState toDesktop() {
        return Utils.required(toDesktop, "to_desktop");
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
        ClipboardChannelSummary that = (ClipboardChannelSummary) o;
        return Objects.equals(fromDesktop, that.fromDesktop)
                && Objects.equals(maxBytes, that.maxBytes)
                && Objects.equals(toDesktop, that.toDesktop)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fromDesktop, maxBytes, toDesktop, additionalProperties);
    }

    @Override
    public String toString() {
        return "ClipboardChannelSummary{"
                + "fromDesktop="
                + fromDesktop
                + ", maxBytes="
                + maxBytes
                + ", toDesktop="
                + toDesktop
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ClipboardChannelSummary}. */
    public static final class Builder {
        private ChannelState fromDesktop;
        private JsonField<Long> maxBytes = JsonField.missing();
        private ChannelState toDesktop;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code from_desktop} property.
         *
         * @param fromDesktop the value
         * @return this builder
         */
        public Builder fromDesktop(ChannelState fromDesktop) {
            this.fromDesktop = fromDesktop;
            return this;
        }

        /**
         * Largest transfer the token allows, bytes (with a clipboard grant).
         *
         * @param maxBytes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder maxBytes(Long maxBytes) {
            this.maxBytes = JsonField.ofNullable(maxBytes);
            return this;
        }

        /**
         * The {@code to_desktop} property.
         *
         * @param toDesktop the value
         * @return this builder
         */
        public Builder toDesktop(ChannelState toDesktop) {
            this.toDesktop = toDesktop;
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
         * The {@code ClipboardChannelSummary}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ClipboardChannelSummary build() {
            Utils.checkRequired(fromDesktop, "from_desktop");
            Utils.checkRequired(toDesktop, "to_desktop");
            return new ClipboardChannelSummary(this);
        }
    }

    /**
     * Parse {@code json} as {@code ClipboardChannelSummary}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ClipboardChannelSummary fromJson(String json) {
        return Utils.parse(json, ClipboardChannelSummary.class);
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
