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
 * One field a save changed: <code>model</code>, from <code>claude-sonnet-4-5</code> to <code>
 * claude-sonnet-5-5</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SettingsChange {
    @JsonProperty("field")
    private String field;

    @JsonProperty("from")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> from = JsonField.missing();

    @JsonProperty("to")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> to = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SettingsChange() {}

    private SettingsChange(Builder builder) {
        this.field = builder.field;
        this.from = builder.from;
        this.to = builder.to;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SettingsChange}.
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
        builder.field = field;
        builder.from = from;
        builder.to = to;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * A key of [<code>rule</code>].
     *
     * @return the value, never null
     */
    public String field() {
        return Utils.required(field, "field");
    }

    /**
     * The {@code from} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> from() {
        return from.asOptional();
    }

    /**
     * The {@code to} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> to() {
        return to.asOptional();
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
        SettingsChange that = (SettingsChange) o;
        return Objects.equals(field, that.field)
                && Objects.equals(from, that.from)
                && Objects.equals(to, that.to)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(field, from, to, additionalProperties);
    }

    @Override
    public String toString() {
        return "SettingsChange{"
                + "field="
                + field
                + ", from="
                + from
                + ", to="
                + to
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SettingsChange}. */
    public static final class Builder {
        private String field;
        private JsonField<String> from = JsonField.missing();
        private JsonField<String> to = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * A key of [<code>rule</code>].
         *
         * @param field the value
         * @return this builder
         */
        public Builder field(String field) {
            this.field = field;
            return this;
        }

        /**
         * The {@code from} property.
         *
         * @param from the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder from(String from) {
            this.from = JsonField.ofNullable(from);
            return this;
        }

        /**
         * The {@code to} property.
         *
         * @param to the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder to(String to) {
            this.to = JsonField.ofNullable(to);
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
         * The {@code SettingsChange}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SettingsChange build() {
            Utils.checkRequired(field, "field");
            return new SettingsChange(this);
        }
    }

    /**
     * Parse {@code json} as {@code SettingsChange}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SettingsChange fromJson(String json) {
        return Utils.parse(json, SettingsChange.class);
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
