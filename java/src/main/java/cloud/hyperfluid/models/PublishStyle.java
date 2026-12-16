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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PublishStyle {
    @JsonProperty("note")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> note = JsonField.missing();

    @JsonProperty("revision")
    private Integer revision;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PublishStyle() {}

    private PublishStyle(Builder builder) {
        this.note = builder.note;
        this.revision = builder.revision;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PublishStyle}.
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
        builder.note = note;
        builder.revision = revision;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code note} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> note() {
        return note.asOptional();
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
        PublishStyle that = (PublishStyle) o;
        return Objects.equals(note, that.note)
                && Objects.equals(revision, that.revision)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(note, revision, additionalProperties);
    }

    @Override
    public String toString() {
        return "PublishStyle{"
                + "note="
                + note
                + ", revision="
                + revision
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PublishStyle}. */
    public static final class Builder {
        private JsonField<String> note = JsonField.missing();
        private Integer revision;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code note} property.
         *
         * @param note the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder note(String note) {
            this.note = JsonField.ofNullable(note);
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
         * The {@code PublishStyle}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PublishStyle build() {
            Utils.checkRequired(revision, "revision");
            return new PublishStyle(this);
        }
    }

    /**
     * Parse {@code json} as {@code PublishStyle}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PublishStyle fromJson(String json) {
        return Utils.parse(json, PublishStyle.class);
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
