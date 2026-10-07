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
 * One catalog that did not answer, and the reason it did not.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CatalogIntrospectionFailure {
    @JsonProperty("catalog_name")
    private String catalogName;

    @JsonProperty("error")
    private String error;

    @JsonProperty("kind")
    private CatalogFailureKind kind;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CatalogIntrospectionFailure() {}

    private CatalogIntrospectionFailure(Builder builder) {
        this.catalogName = builder.catalogName;
        this.error = builder.error;
        this.kind = builder.kind;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CatalogIntrospectionFailure}.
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
        builder.catalogName = catalogName;
        builder.error = error;
        builder.kind = kind;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code catalog_name} property.
     *
     * @return the value, never null
     */
    public String catalogName() {
        return Utils.required(catalogName, "catalog_name");
    }

    /**
     * Operator-facing explanation. Already enriched by the time it leaves the console for the kinds
     * that have an actionable remedy — see [<code>kind</code>].
     *
     * <p>[<code>kind</code>]: CatalogIntrospectionFailure::kind
     *
     * @return the value, never null
     */
    public String error() {
        return Utils.required(error, "error");
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public CatalogFailureKind kind() {
        return Utils.required(kind, "kind");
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
        CatalogIntrospectionFailure that = (CatalogIntrospectionFailure) o;
        return Objects.equals(catalogName, that.catalogName)
                && Objects.equals(error, that.error)
                && Objects.equals(kind, that.kind)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(catalogName, error, kind, additionalProperties);
    }

    @Override
    public String toString() {
        return "CatalogIntrospectionFailure{"
                + "catalogName="
                + catalogName
                + ", error="
                + error
                + ", kind="
                + kind
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CatalogIntrospectionFailure}. */
    public static final class Builder {
        private String catalogName;
        private String error;
        private CatalogFailureKind kind;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code catalog_name} property.
         *
         * @param catalogName the value
         * @return this builder
         */
        public Builder catalogName(String catalogName) {
            this.catalogName = catalogName;
            return this;
        }

        /**
         * Operator-facing explanation. Already enriched by the time it leaves the console for the
         * kinds that have an actionable remedy — see [<code>kind</code>].
         *
         * <p>[<code>kind</code>]: CatalogIntrospectionFailure::kind
         *
         * @param error the value
         * @return this builder
         */
        public Builder error(String error) {
            this.error = error;
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(CatalogFailureKind kind) {
            this.kind = kind;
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
         * The {@code CatalogIntrospectionFailure}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CatalogIntrospectionFailure build() {
            Utils.checkRequired(catalogName, "catalog_name");
            Utils.checkRequired(error, "error");
            Utils.checkRequired(kind, "kind");
            return new CatalogIntrospectionFailure(this);
        }
    }

    /**
     * Parse {@code json} as {@code CatalogIntrospectionFailure}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CatalogIntrospectionFailure fromJson(String json) {
        return Utils.parse(json, CatalogIntrospectionFailure.class);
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
