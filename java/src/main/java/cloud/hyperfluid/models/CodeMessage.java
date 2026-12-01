// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.JsonField;
import cloud.hyperfluid.internal.Unions;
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
 * A message of the session's conversation: opencode's, normalized, plus who sent it. <code>author
 * </code> is absent on assistant messages and on user messages the console did not send (a slash
 * command, a terminal client).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CodeMessage {
    @JsonProperty("author")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<CodeMessageAuthor> author = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CodeMessage() {}

    private CodeMessage(Builder builder) {
        this.author = builder.author;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CodeMessage}.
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
        builder.author = author;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The properties of {@link NormalizedMessage}, which this schema extends.
     *
     * @return the properties of this part
     */
    public NormalizedMessage normalizedMessage() {
        return Unions.convert(additionalProperties, NormalizedMessage.class);
    }

    /**
     * The {@code author} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<CodeMessageAuthor> author() {
        return author.asOptional();
    }

    /**
     * Properties this version of the SDK does not know, kept as received and sent back.
     *
     * @return the properties by name, unmodifiable
     */
    public Map<String, JsonNode> additionalProperties() {
        Map<String, JsonNode> unknown = new LinkedHashMap<>(additionalProperties);
        unknown.keySet().retainAll(normalizedMessage().additionalProperties().keySet());
        return Collections.unmodifiableMap(unknown);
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
        CodeMessage that = (CodeMessage) o;
        return Objects.equals(author, that.author)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(author, additionalProperties);
    }

    @Override
    public String toString() {
        return "CodeMessage{"
                + "author="
                + author
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CodeMessage}. */
    public static final class Builder {
        private JsonField<CodeMessageAuthor> author = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Sets the properties of {@link NormalizedMessage}, which this schema extends.
         *
         * @param normalizedMessage the properties
         * @return this builder
         */
        public Builder normalizedMessage(NormalizedMessage normalizedMessage) {
            additionalProperties.putAll(Utils.properties(normalizedMessage));
            return this;
        }

        /**
         * The {@code author} property.
         *
         * @param author the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder author(CodeMessageAuthor author) {
            this.author = JsonField.ofNullable(author);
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
         * The {@code CodeMessage}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CodeMessage build() {
            return new CodeMessage(this);
        }
    }

    /**
     * Parse {@code json} as {@code CodeMessage}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CodeMessage fromJson(String json) {
        return Utils.parse(json, CodeMessage.class);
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
