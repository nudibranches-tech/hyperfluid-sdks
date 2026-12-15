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
public final class ProposedEditView {
    @JsonProperty("delta")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ItemDelta> delta = JsonField.missing();

    @JsonProperty("edit")
    private ItemEdit edit;

    @JsonProperty("id")
    private String id;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ProposedEditView() {}

    private ProposedEditView(Builder builder) {
        this.delta = builder.delta;
        this.edit = builder.edit;
        this.id = builder.id;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ProposedEditView}.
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
        builder.delta = delta;
        builder.edit = edit;
        builder.id = id;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code delta} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ItemDelta> delta() {
        return delta.asOptional();
    }

    /**
     * The {@code edit} property.
     *
     * @return the value, never null
     */
    public ItemEdit edit() {
        return Utils.required(edit, "edit");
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
        ProposedEditView that = (ProposedEditView) o;
        return Objects.equals(delta, that.delta)
                && Objects.equals(edit, that.edit)
                && Objects.equals(id, that.id)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(delta, edit, id, additionalProperties);
    }

    @Override
    public String toString() {
        return "ProposedEditView{"
                + "delta="
                + delta
                + ", edit="
                + edit
                + ", id="
                + id
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ProposedEditView}. */
    public static final class Builder {
        private JsonField<ItemDelta> delta = JsonField.missing();
        private ItemEdit edit;
        private String id;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code delta} property.
         *
         * @param delta the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder delta(ItemDelta delta) {
            this.delta = JsonField.ofNullable(delta);
            return this;
        }

        /**
         * The {@code edit} property.
         *
         * @param edit the value
         * @return this builder
         */
        public Builder edit(ItemEdit edit) {
            this.edit = edit;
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
         * The {@code ProposedEditView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ProposedEditView build() {
            Utils.checkRequired(edit, "edit");
            Utils.checkRequired(id, "id");
            return new ProposedEditView(this);
        }
    }

    /**
     * Parse {@code json} as {@code ProposedEditView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ProposedEditView fromJson(String json) {
        return Utils.parse(json, ProposedEditView.class);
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
