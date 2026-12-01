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
 * The profile's setup script, run once per sandbox before the first prompt.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CodeSetupDto {
    @JsonProperty("message")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> message = JsonField.missing();

    @JsonProperty("state")
    private CodeSetupStateDto state;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CodeSetupDto() {}

    private CodeSetupDto(Builder builder) {
        this.message = builder.message;
        this.state = builder.state;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CodeSetupDto}.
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
        builder.message = message;
        builder.state = state;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code message} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> message() {
        return message.asOptional();
    }

    /**
     * The {@code state} property.
     *
     * @return the value, never null
     */
    public CodeSetupStateDto state() {
        return Utils.required(state, "state");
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
        CodeSetupDto that = (CodeSetupDto) o;
        return Objects.equals(message, that.message)
                && Objects.equals(state, that.state)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(message, state, additionalProperties);
    }

    @Override
    public String toString() {
        return "CodeSetupDto{"
                + "message="
                + message
                + ", state="
                + state
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CodeSetupDto}. */
    public static final class Builder {
        private JsonField<String> message = JsonField.missing();
        private CodeSetupStateDto state;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code message} property.
         *
         * @param message the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder message(String message) {
            this.message = JsonField.ofNullable(message);
            return this;
        }

        /**
         * The {@code state} property.
         *
         * @param state the value
         * @return this builder
         */
        public Builder state(CodeSetupStateDto state) {
            this.state = state;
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
         * The {@code CodeSetupDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CodeSetupDto build() {
            Utils.checkRequired(state, "state");
            return new CodeSetupDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code CodeSetupDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CodeSetupDto fromJson(String json) {
        return Utils.parse(json, CodeSetupDto.class);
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
