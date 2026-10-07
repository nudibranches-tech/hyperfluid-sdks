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
 * A downstream resource that will be affected by the delete. Currently scoped to child tables for a
 * schema preview; the shape is generic so we can add pipelines / queries later without breaking the
 * contract.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DeletePreviewDownstream {
    @JsonProperty("detail")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> detail = JsonField.missing();

    @JsonProperty("kind")
    private String kind;

    @JsonProperty("name")
    private String name;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DeletePreviewDownstream() {}

    private DeletePreviewDownstream(Builder builder) {
        this.detail = builder.detail;
        this.kind = builder.kind;
        this.name = builder.name;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DeletePreviewDownstream}.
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
        builder.detail = detail;
        builder.kind = kind;
        builder.name = name;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Optional hint surfaced next to the name (e.g. owner of the child table, next run time for a
     * pipeline).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> detail() {
        return detail.asOptional();
    }

    /**
     * <code>trino_table</code> / <code>pipeline</code> — a short tag the UI switches on.
     *
     * @return the value, never null
     */
    public String kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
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
        DeletePreviewDownstream that = (DeletePreviewDownstream) o;
        return Objects.equals(detail, that.detail)
                && Objects.equals(kind, that.kind)
                && Objects.equals(name, that.name)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(detail, kind, name, additionalProperties);
    }

    @Override
    public String toString() {
        return "DeletePreviewDownstream{"
                + "detail="
                + detail
                + ", kind="
                + kind
                + ", name="
                + name
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DeletePreviewDownstream}. */
    public static final class Builder {
        private JsonField<String> detail = JsonField.missing();
        private String kind;
        private String name;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Optional hint surfaced next to the name (e.g. owner of the child table, next run time for
         * a pipeline).
         *
         * @param detail the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder detail(String detail) {
            this.detail = JsonField.ofNullable(detail);
            return this;
        }

        /**
         * <code>trino_table</code> / <code>pipeline</code> — a short tag the UI switches on.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(String kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The {@code name} property.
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
         * The {@code DeletePreviewDownstream}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DeletePreviewDownstream build() {
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(name, "name");
            return new DeletePreviewDownstream(this);
        }
    }

    /**
     * Parse {@code json} as {@code DeletePreviewDownstream}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DeletePreviewDownstream fromJson(String json) {
        return Utils.parse(json, DeletePreviewDownstream.class);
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
