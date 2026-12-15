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
import java.util.Optional;

/**
 * What the workshop saves: the name it is listed by and its whole state.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SaveProductDraftRequest {
    @JsonProperty("form")
    private Map<String, Object> form;

    @JsonProperty("name")
    private String name;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SaveProductDraftRequest() {}

    private SaveProductDraftRequest(Builder builder) {
        this.form = Utils.copyMap(builder.form);
        this.name = builder.name;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SaveProductDraftRequest}.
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
        builder.form = Utils.mutableMap(form);
        builder.name = name;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The workshop's state, as the console writes it: a JSON object, at most 256 KiB.
     *
     * @return the value, never null
     */
    public Map<String, Object> form() {
        return Utils.required(form, "form");
    }

    /**
     * What the draft is listed by: the app's name once the Builder found one, else the need as the
     * person wrote it. Empty while there is none.
     *
     * @return the value, empty when unset
     */
    public Optional<String> name() {
        return Optional.ofNullable(name);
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
        SaveProductDraftRequest that = (SaveProductDraftRequest) o;
        return Objects.equals(form, that.form)
                && Objects.equals(name, that.name)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(form, name, additionalProperties);
    }

    @Override
    public String toString() {
        return "SaveProductDraftRequest{"
                + "form="
                + form
                + ", name="
                + name
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SaveProductDraftRequest}. */
    public static final class Builder {
        private Map<String, Object> form;
        private String name;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The workshop's state, as the console writes it: a JSON object, at most 256 KiB.
         *
         * @param form the value
         * @return this builder
         */
        public Builder form(Map<String, Object> form) {
            this.form = Utils.mutableMap(form);
            return this;
        }

        /**
         * Puts an entry in {@code form}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putFormItem(String key, Object item) {
            if (this.form == null) {
                this.form = new LinkedHashMap<>();
            }
            this.form.put(key, item);
            return this;
        }

        /**
         * What the draft is listed by: the app's name once the Builder found one, else the need as
         * the person wrote it. Empty while there is none.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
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
         * The {@code SaveProductDraftRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SaveProductDraftRequest build() {
            Utils.checkRequired(form, "form");
            return new SaveProductDraftRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code SaveProductDraftRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SaveProductDraftRequest fromJson(String json) {
        return Utils.parse(json, SaveProductDraftRequest.class);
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
