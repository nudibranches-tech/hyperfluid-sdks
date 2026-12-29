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
public final class ManifestResult {
    @JsonProperty("code")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> code = JsonField.missing();

    @JsonProperty("index")
    private Long index;

    @JsonProperty("kind")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> kind = JsonField.missing();

    @JsonProperty("name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> name = JsonField.missing();

    @JsonProperty("outcome")
    private ManifestOutcome outcome;

    @JsonProperty("pointer")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> pointer = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ManifestResult() {}

    private ManifestResult(Builder builder) {
        this.code = builder.code;
        this.index = builder.index;
        this.kind = builder.kind;
        this.name = builder.name;
        this.outcome = builder.outcome;
        this.pointer = builder.pointer;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ManifestResult}.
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
        builder.code = code;
        builder.index = index;
        builder.kind = kind;
        builder.name = name;
        builder.outcome = outcome;
        builder.pointer = pointer;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Why a document is refused: a lint rule (<code>HC001</code> to <code>HC011</code>), the code
     * the resource's own create route answers, or an access refusal (<code>forbidden</code>, <code>
     * feature_disabled</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> code() {
        return code.asOptional();
    }

    /**
     * The document's position among the non-empty documents, from 0.
     *
     * @return the value, never null
     */
    public Long index() {
        return Utils.required(index, "index");
    }

    /**
     * The document's kind, when it is one of the five.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> kind() {
        return kind.asOptional();
    }

    /**
     * <code>metadata.name</code>, when it is a plain name.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> name() {
        return name.asOptional();
    }

    /**
     * The {@code outcome} property.
     *
     * @return the value, never null
     */
    public ManifestOutcome outcome() {
        return Utils.required(outcome, "outcome");
    }

    /**
     * Where in the document, as a JSON pointer.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> pointer() {
        return pointer.asOptional();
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
        ManifestResult that = (ManifestResult) o;
        return Objects.equals(code, that.code)
                && Objects.equals(index, that.index)
                && Objects.equals(kind, that.kind)
                && Objects.equals(name, that.name)
                && Objects.equals(outcome, that.outcome)
                && Objects.equals(pointer, that.pointer)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code, index, kind, name, outcome, pointer, additionalProperties);
    }

    @Override
    public String toString() {
        return "ManifestResult{"
                + "code="
                + code
                + ", index="
                + index
                + ", kind="
                + kind
                + ", name="
                + name
                + ", outcome="
                + outcome
                + ", pointer="
                + pointer
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ManifestResult}. */
    public static final class Builder {
        private JsonField<String> code = JsonField.missing();
        private Long index;
        private JsonField<String> kind = JsonField.missing();
        private JsonField<String> name = JsonField.missing();
        private ManifestOutcome outcome;
        private JsonField<String> pointer = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Why a document is refused: a lint rule (<code>HC001</code> to <code>HC011</code>), the
         * code the resource's own create route answers, or an access refusal (<code>forbidden
         * </code>, <code>feature_disabled</code>).
         *
         * @param code the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder code(String code) {
            this.code = JsonField.ofNullable(code);
            return this;
        }

        /**
         * The document's position among the non-empty documents, from 0.
         *
         * @param index the value
         * @return this builder
         */
        public Builder index(Long index) {
            this.index = index;
            return this;
        }

        /**
         * The document's kind, when it is one of the five.
         *
         * @param kind the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder kind(String kind) {
            this.kind = JsonField.ofNullable(kind);
            return this;
        }

        /**
         * <code>metadata.name</code>, when it is a plain name.
         *
         * @param name the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder name(String name) {
            this.name = JsonField.ofNullable(name);
            return this;
        }

        /**
         * The {@code outcome} property.
         *
         * @param outcome the value
         * @return this builder
         */
        public Builder outcome(ManifestOutcome outcome) {
            this.outcome = outcome;
            return this;
        }

        /**
         * Where in the document, as a JSON pointer.
         *
         * @param pointer the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder pointer(String pointer) {
            this.pointer = JsonField.ofNullable(pointer);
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
         * The {@code ManifestResult}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ManifestResult build() {
            Utils.checkRequired(index, "index");
            Utils.checkRequired(outcome, "outcome");
            return new ManifestResult(this);
        }
    }

    /**
     * Parse {@code json} as {@code ManifestResult}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ManifestResult fromJson(String json) {
        return Utils.parse(json, ManifestResult.class);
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
