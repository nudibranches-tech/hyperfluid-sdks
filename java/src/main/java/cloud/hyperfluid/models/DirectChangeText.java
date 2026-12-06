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
 * What a member wrote about a change. It is untrusted text: a client shows it as text, never as
 * markup, a link or an instruction, and it reaches neither an email nor the audit log.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DirectChangeText {
    @JsonProperty("acknowledgement_note")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> acknowledgementNote = JsonField.missing();

    @JsonProperty("reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> reason = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DirectChangeText() {}

    private DirectChangeText(Builder builder) {
        this.acknowledgementNote = builder.acknowledgementNote;
        this.reason = builder.reason;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DirectChangeText}.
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
        builder.acknowledgementNote = acknowledgementNote;
        builder.reason = reason;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code acknowledgement_note} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> acknowledgementNote() {
        return acknowledgementNote.asOptional();
    }

    /**
     * The reason the member gave when they made the change.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> reason() {
        return reason.asOptional();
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
        DirectChangeText that = (DirectChangeText) o;
        return Objects.equals(acknowledgementNote, that.acknowledgementNote)
                && Objects.equals(reason, that.reason)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(acknowledgementNote, reason, additionalProperties);
    }

    @Override
    public String toString() {
        return "DirectChangeText{"
                + "acknowledgementNote="
                + acknowledgementNote
                + ", reason="
                + reason
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DirectChangeText}. */
    public static final class Builder {
        private JsonField<String> acknowledgementNote = JsonField.missing();
        private JsonField<String> reason = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code acknowledgement_note} property.
         *
         * @param acknowledgementNote the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder acknowledgementNote(String acknowledgementNote) {
            this.acknowledgementNote = JsonField.ofNullable(acknowledgementNote);
            return this;
        }

        /**
         * The reason the member gave when they made the change.
         *
         * @param reason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = JsonField.ofNullable(reason);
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
         * The {@code DirectChangeText}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DirectChangeText build() {
            return new DirectChangeText(this);
        }
    }

    /**
     * Parse {@code json} as {@code DirectChangeText}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DirectChangeText fromJson(String json) {
        return Utils.parse(json, DirectChangeText.class);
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
