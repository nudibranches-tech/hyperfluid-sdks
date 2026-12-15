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
 * The screen (and the element of it) a comment points at; neither for a comment on the whole app
 * ("add a success screen", "make the buttons green").
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DraftFocus {
    @JsonProperty("element")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> element = JsonField.missing();

    @JsonProperty("screen")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> screen = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DraftFocus() {}

    private DraftFocus(Builder builder) {
        this.element = builder.element;
        this.screen = builder.screen;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DraftFocus}.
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
        builder.element = element;
        builder.screen = screen;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The element of the screen as the sketch names it (<code>field:freezer</code>, <code>
     * action:create</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> element() {
        return element.asOptional();
    }

    /**
     * The id of a Screen of the current draft (<code>s2</code>); absent for the whole app.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> screen() {
        return screen.asOptional();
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
        DraftFocus that = (DraftFocus) o;
        return Objects.equals(element, that.element)
                && Objects.equals(screen, that.screen)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(element, screen, additionalProperties);
    }

    @Override
    public String toString() {
        return "DraftFocus{"
                + "element="
                + element
                + ", screen="
                + screen
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DraftFocus}. */
    public static final class Builder {
        private JsonField<String> element = JsonField.missing();
        private JsonField<String> screen = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The element of the screen as the sketch names it (<code>field:freezer</code>, <code>
         * action:create</code>).
         *
         * @param element the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder element(String element) {
            this.element = JsonField.ofNullable(element);
            return this;
        }

        /**
         * The id of a Screen of the current draft (<code>s2</code>); absent for the whole app.
         *
         * @param screen the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder screen(String screen) {
            this.screen = JsonField.ofNullable(screen);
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
         * The {@code DraftFocus}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DraftFocus build() {
            return new DraftFocus(this);
        }
    }

    /**
     * Parse {@code json} as {@code DraftFocus}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DraftFocus fromJson(String json) {
        return Utils.parse(json, DraftFocus.class);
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
