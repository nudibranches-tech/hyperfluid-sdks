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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ManagedPostgresqlExtensionsResponse {
    @JsonProperty("engine")
    private String engine;

    @JsonProperty("extensions")
    private List<ExtensionCatalogItem> extensions;

    @JsonProperty("uncatalogued")
    private List<ExtensionStatus> uncatalogued;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ManagedPostgresqlExtensionsResponse() {}

    private ManagedPostgresqlExtensionsResponse(Builder builder) {
        this.engine = builder.engine;
        this.extensions = Utils.copyList(builder.extensions);
        this.uncatalogued = Utils.copyList(builder.uncatalogued);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ManagedPostgresqlExtensionsResponse}.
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
        builder.engine = engine;
        builder.extensions = Utils.mutableList(extensions);
        builder.uncatalogued = Utils.mutableList(uncatalogued);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The instance's engine: <code>postgresql</code>, <code>postgis</code> or <code>timescaledb
     * </code>.
     *
     * @return the value, never null
     */
    public String engine() {
        return Utils.required(engine, "engine");
    }

    /**
     * The whole catalog, in a stable order, each entry joined with this instance's declaration and
     * observed state.
     *
     * @return the value, never null
     */
    public List<ExtensionCatalogItem> extensions() {
        return Utils.required(extensions, "extensions");
    }

    /**
     * Observed entries that are not in the catalog (a manifest applied to the cluster named
     * something the platform does not offer). Always <code>failed</code>.
     *
     * @return the value, never null
     */
    public List<ExtensionStatus> uncatalogued() {
        return Utils.required(uncatalogued, "uncatalogued");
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
        ManagedPostgresqlExtensionsResponse that = (ManagedPostgresqlExtensionsResponse) o;
        return Objects.equals(engine, that.engine)
                && Objects.equals(extensions, that.extensions)
                && Objects.equals(uncatalogued, that.uncatalogued)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(engine, extensions, uncatalogued, additionalProperties);
    }

    @Override
    public String toString() {
        return "ManagedPostgresqlExtensionsResponse{"
                + "engine="
                + engine
                + ", extensions="
                + extensions
                + ", uncatalogued="
                + uncatalogued
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ManagedPostgresqlExtensionsResponse}. */
    public static final class Builder {
        private String engine;
        private List<ExtensionCatalogItem> extensions;
        private List<ExtensionStatus> uncatalogued;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The instance's engine: <code>postgresql</code>, <code>postgis</code> or <code>timescaledb
         * </code>.
         *
         * @param engine the value
         * @return this builder
         */
        public Builder engine(String engine) {
            this.engine = engine;
            return this;
        }

        /**
         * The whole catalog, in a stable order, each entry joined with this instance's declaration
         * and observed state.
         *
         * @param extensions the value
         * @return this builder
         */
        public Builder extensions(List<ExtensionCatalogItem> extensions) {
            this.extensions = Utils.mutableList(extensions);
            return this;
        }

        /**
         * Adds an item to {@code extensions}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addExtensionsItem(ExtensionCatalogItem item) {
            if (this.extensions == null) {
                this.extensions = new ArrayList<>();
            }
            this.extensions.add(item);
            return this;
        }

        /**
         * Observed entries that are not in the catalog (a manifest applied to the cluster named
         * something the platform does not offer). Always <code>failed</code>.
         *
         * @param uncatalogued the value
         * @return this builder
         */
        public Builder uncatalogued(List<ExtensionStatus> uncatalogued) {
            this.uncatalogued = Utils.mutableList(uncatalogued);
            return this;
        }

        /**
         * Adds an item to {@code uncatalogued}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addUncataloguedItem(ExtensionStatus item) {
            if (this.uncatalogued == null) {
                this.uncatalogued = new ArrayList<>();
            }
            this.uncatalogued.add(item);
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
         * The {@code ManagedPostgresqlExtensionsResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ManagedPostgresqlExtensionsResponse build() {
            Utils.checkRequired(engine, "engine");
            Utils.checkRequired(extensions, "extensions");
            Utils.checkRequired(uncatalogued, "uncatalogued");
            return new ManagedPostgresqlExtensionsResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code ManagedPostgresqlExtensionsResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ManagedPostgresqlExtensionsResponse fromJson(String json) {
        return Utils.parse(json, ManagedPostgresqlExtensionsResponse.class);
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
