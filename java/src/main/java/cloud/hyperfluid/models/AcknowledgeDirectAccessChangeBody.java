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

/**
 * Why a change of access stands.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AcknowledgeDirectAccessChangeBody {
    @JsonProperty("note")
    private String note;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AcknowledgeDirectAccessChangeBody() {}

    private AcknowledgeDirectAccessChangeBody(Builder builder) {
        this.note = builder.note;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AcknowledgeDirectAccessChangeBody}.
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
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * What the member checked and why the change is right; 2000 characters at most. Untrusted text
     * for whoever reads it back.
     *
     * @return the value, never null
     */
    public String note() {
        return Utils.required(note, "note");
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
        AcknowledgeDirectAccessChangeBody that = (AcknowledgeDirectAccessChangeBody) o;
        return Objects.equals(note, that.note)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(note, additionalProperties);
    }

    @Override
    public String toString() {
        return "AcknowledgeDirectAccessChangeBody{"
                + "note="
                + note
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AcknowledgeDirectAccessChangeBody}. */
    public static final class Builder {
        private String note;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * What the member checked and why the change is right; 2000 characters at most. Untrusted
         * text for whoever reads it back.
         *
         * @param note the value
         * @return this builder
         */
        public Builder note(String note) {
            this.note = note;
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
         * The {@code AcknowledgeDirectAccessChangeBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AcknowledgeDirectAccessChangeBody build() {
            Utils.checkRequired(note, "note");
            return new AcknowledgeDirectAccessChangeBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code AcknowledgeDirectAccessChangeBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AcknowledgeDirectAccessChangeBody fromJson(String json) {
        return Utils.parse(json, AcknowledgeDirectAccessChangeBody.class);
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
