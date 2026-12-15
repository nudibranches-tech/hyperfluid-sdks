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
 * A page of a feature, with its states. <code>screen</code> is absent for a remove.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DraftEventScreenVariant {
    @JsonProperty("capability")
    private String capability;

    @JsonProperty("id")
    private String id;

    @JsonProperty("op")
    private EditOp op;

    @JsonProperty("screen")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Screen> screen = JsonField.missing();

    @JsonProperty("type")
    private String type = "screen";

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DraftEventScreenVariant() {}

    private DraftEventScreenVariant(Builder builder) {
        this.capability = builder.capability;
        this.id = builder.id;
        this.op = builder.op;
        this.screen = builder.screen;
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DraftEventScreenVariant}.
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
        builder.capability = capability;
        builder.id = id;
        builder.op = op;
        builder.screen = screen;
        builder.type = type;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code capability} property.
     *
     * @return the value, never null
     */
    public String capability() {
        return Utils.required(capability, "capability");
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * The {@code op} property.
     *
     * @return the value, never null
     */
    public EditOp op() {
        return Utils.required(op, "op");
    }

    /**
     * The {@code screen} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Screen> screen() {
        return screen.asOptional();
    }

    /**
     * The {@code type} property.
     *
     * @return the value, never null
     */
    public String type() {
        return Utils.required(type, "type");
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
        DraftEventScreenVariant that = (DraftEventScreenVariant) o;
        return Objects.equals(capability, that.capability)
                && Objects.equals(id, that.id)
                && Objects.equals(op, that.op)
                && Objects.equals(screen, that.screen)
                && Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(capability, id, op, screen, type, additionalProperties);
    }

    @Override
    public String toString() {
        return "DraftEventScreenVariant{"
                + "capability="
                + capability
                + ", id="
                + id
                + ", op="
                + op
                + ", screen="
                + screen
                + ", type="
                + type
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DraftEventScreenVariant}. */
    public static final class Builder {
        private String capability;
        private String id;
        private EditOp op;
        private JsonField<Screen> screen = JsonField.missing();
        private String type = "screen";
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code capability} property.
         *
         * @param capability the value
         * @return this builder
         */
        public Builder capability(String capability) {
            this.capability = capability;
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * The {@code op} property.
         *
         * @param op the value
         * @return this builder
         */
        public Builder op(EditOp op) {
            this.op = op;
            return this;
        }

        /**
         * The {@code screen} property.
         *
         * @param screen the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder screen(Screen screen) {
            this.screen = JsonField.ofNullable(screen);
            return this;
        }

        /**
         * The {@code type} property.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(String type) {
            this.type = type;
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
         * The {@code DraftEventScreenVariant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DraftEventScreenVariant build() {
            Utils.checkRequired(capability, "capability");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(op, "op");
            Utils.checkRequired(type, "type");
            return new DraftEventScreenVariant(this);
        }
    }

    /**
     * Parse {@code json} as {@code DraftEventScreenVariant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DraftEventScreenVariant fromJson(String json) {
        return Utils.parse(json, DraftEventScreenVariant.class);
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
