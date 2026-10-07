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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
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
public final class TrinoMetadata {
    @JsonProperty("catalogs")
    private List<TrinoCatalog> catalogs;

    @JsonProperty("failed_catalogs")
    private List<CatalogIntrospectionFailure> failedCatalogs;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private TrinoMetadata() {}

    private TrinoMetadata(Builder builder) {
        this.catalogs = Utils.copyList(builder.catalogs);
        this.failedCatalogs = Utils.copyList(builder.failedCatalogs);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code TrinoMetadata}.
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
        builder.catalogs = Utils.mutableList(catalogs);
        builder.failedCatalogs = Utils.mutableList(failedCatalogs);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code catalogs} property.
     *
     * @return the value, never null
     */
    public List<TrinoCatalog> catalogs() {
        return Utils.required(catalogs, "catalogs");
    }

    /**
     * The catalogs that could not be introspected, and why.
     *
     * <p>Introspection is one query per catalog and one catalog is one external system, so a single
     * unreachable connector used to fail the entire call and leave the schema browser with nothing
     * (#4331). Failures land here instead: every catalog that answered is still returned, and the
     * ones that did not are *named* rather than silently absent — a catalog missing from <code>
     * catalogs</code> with nothing in this list genuinely has no content.
     *
     * @return the value, empty when unset
     */
    public Optional<List<CatalogIntrospectionFailure>> failedCatalogs() {
        return Optional.ofNullable(failedCatalogs);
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
        TrinoMetadata that = (TrinoMetadata) o;
        return Objects.equals(catalogs, that.catalogs)
                && Objects.equals(failedCatalogs, that.failedCatalogs)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(catalogs, failedCatalogs, additionalProperties);
    }

    @Override
    public String toString() {
        return "TrinoMetadata{"
                + "catalogs="
                + catalogs
                + ", failedCatalogs="
                + failedCatalogs
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link TrinoMetadata}. */
    public static final class Builder {
        private List<TrinoCatalog> catalogs;
        private List<CatalogIntrospectionFailure> failedCatalogs;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code catalogs} property.
         *
         * @param catalogs the value
         * @return this builder
         */
        public Builder catalogs(List<TrinoCatalog> catalogs) {
            this.catalogs = Utils.mutableList(catalogs);
            return this;
        }

        /**
         * Adds an item to {@code catalogs}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addCatalogsItem(TrinoCatalog item) {
            if (this.catalogs == null) {
                this.catalogs = new ArrayList<>();
            }
            this.catalogs.add(item);
            return this;
        }

        /**
         * The catalogs that could not be introspected, and why.
         *
         * <p>Introspection is one query per catalog and one catalog is one external system, so a
         * single unreachable connector used to fail the entire call and leave the schema browser
         * with nothing (#4331). Failures land here instead: every catalog that answered is still
         * returned, and the ones that did not are *named* rather than silently absent — a catalog
         * missing from <code>catalogs</code> with nothing in this list genuinely has no content.
         *
         * @param failedCatalogs the value
         * @return this builder
         */
        public Builder failedCatalogs(List<CatalogIntrospectionFailure> failedCatalogs) {
            this.failedCatalogs = Utils.mutableList(failedCatalogs);
            return this;
        }

        /**
         * Adds an item to {@code failed_catalogs}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addFailedCatalogsItem(CatalogIntrospectionFailure item) {
            if (this.failedCatalogs == null) {
                this.failedCatalogs = new ArrayList<>();
            }
            this.failedCatalogs.add(item);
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
         * The {@code TrinoMetadata}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public TrinoMetadata build() {
            Utils.checkRequired(catalogs, "catalogs");
            return new TrinoMetadata(this);
        }
    }

    /**
     * Parse {@code json} as {@code TrinoMetadata}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static TrinoMetadata fromJson(String json) {
        return Utils.parse(json, TrinoMetadata.class);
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
