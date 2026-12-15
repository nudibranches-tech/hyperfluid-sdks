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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * A drafted Spec, before anything is written. With <code>product_id</code>, it is compared with
 * what that product's Production runs and exposes the parts that product's <code>main</code>
 * exposes; without, it is a first version on the default template, exposing that template's <code>
 * web</code> parts.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class EvaluateRulesRequestDraftVariant {
    @JsonProperty("from")
    private String from = "draft";

    @JsonProperty("product_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> productId = JsonField.missing();

    @JsonProperty("resources")
    private List<Resource> resources;

    @JsonProperty("spec")
    private DraftSpec spec;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private EvaluateRulesRequestDraftVariant() {}

    private EvaluateRulesRequestDraftVariant(Builder builder) {
        this.from = builder.from;
        this.productId = builder.productId;
        this.resources = Utils.copyList(builder.resources);
        this.spec = builder.spec;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code EvaluateRulesRequestDraftVariant}.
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
        builder.from = from;
        builder.productId = productId;
        builder.resources = Utils.mutableList(resources);
        builder.spec = spec;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code from} property.
     *
     * @return the value, never null
     */
    public String from() {
        return Utils.required(from, "from");
    }

    /**
     * The {@code product_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> productId() {
        return productId.asOptional();
    }

    /**
     * The resources the version needs beside those its <code>spec.versions</code> say they need.
     *
     * @return the value, empty when unset
     */
    public Optional<List<Resource>> resources() {
        return Optional.ofNullable(resources);
    }

    /**
     * The {@code spec} property.
     *
     * @return the value, never null
     */
    public DraftSpec spec() {
        return Utils.required(spec, "spec");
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
        EvaluateRulesRequestDraftVariant that = (EvaluateRulesRequestDraftVariant) o;
        return Objects.equals(from, that.from)
                && Objects.equals(productId, that.productId)
                && Objects.equals(resources, that.resources)
                && Objects.equals(spec, that.spec)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(from, productId, resources, spec, additionalProperties);
    }

    @Override
    public String toString() {
        return "EvaluateRulesRequestDraftVariant{"
                + "from="
                + from
                + ", productId="
                + productId
                + ", resources="
                + resources
                + ", spec="
                + spec
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link EvaluateRulesRequestDraftVariant}. */
    public static final class Builder {
        private String from = "draft";
        private JsonField<UUID> productId = JsonField.missing();
        private List<Resource> resources;
        private DraftSpec spec;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code from} property.
         *
         * @param from the value
         * @return this builder
         */
        public Builder from(String from) {
            this.from = from;
            return this;
        }

        /**
         * The {@code product_id} property.
         *
         * @param productId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder productId(UUID productId) {
            this.productId = JsonField.ofNullable(productId);
            return this;
        }

        /**
         * The resources the version needs beside those its <code>spec.versions</code> say they
         * need.
         *
         * @param resources the value
         * @return this builder
         */
        public Builder resources(List<Resource> resources) {
            this.resources = Utils.mutableList(resources);
            return this;
        }

        /**
         * Adds an item to {@code resources}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addResourcesItem(Resource item) {
            if (this.resources == null) {
                this.resources = new ArrayList<>();
            }
            this.resources.add(item);
            return this;
        }

        /**
         * The {@code spec} property.
         *
         * @param spec the value
         * @return this builder
         */
        public Builder spec(DraftSpec spec) {
            this.spec = spec;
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
         * The {@code EvaluateRulesRequestDraftVariant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public EvaluateRulesRequestDraftVariant build() {
            Utils.checkRequired(from, "from");
            Utils.checkRequired(spec, "spec");
            return new EvaluateRulesRequestDraftVariant(this);
        }
    }

    /**
     * Parse {@code json} as {@code EvaluateRulesRequestDraftVariant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static EvaluateRulesRequestDraftVariant fromJson(String json) {
        return Utils.parse(json, EvaluateRulesRequestDraftVariant.class);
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
