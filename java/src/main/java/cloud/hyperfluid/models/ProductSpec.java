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

/**
 * The human-facing half of a product's Spec that is not a feature's: its Roles, Journeys and
 * Vocabulary, and the languages it speaks.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ProductSpec {
    @JsonProperty("journeys")
    private List<Journey> journeys;

    @JsonProperty("languages")
    private List<String> languages;

    @JsonProperty("roles")
    private List<SpecRole> roles;

    @JsonProperty("terms")
    private List<Term> terms;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ProductSpec() {}

    private ProductSpec(Builder builder) {
        this.journeys = Utils.copyList(builder.journeys);
        this.languages = Utils.copyList(builder.languages);
        this.roles = Utils.copyList(builder.roles);
        this.terms = Utils.copyList(builder.terms);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ProductSpec}.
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
        builder.journeys = Utils.mutableList(journeys);
        builder.languages = Utils.mutableList(languages);
        builder.roles = Utils.mutableList(roles);
        builder.terms = Utils.mutableList(terms);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code journeys} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<Journey>> journeys() {
        return Optional.ofNullable(journeys);
    }

    /**
     * The languages the product declares (<code>languages: [en, fr]</code> in <code>project.md
     * </code>'s front matter).
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> languages() {
        return Optional.ofNullable(languages);
    }

    /**
     * The {@code roles} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<SpecRole>> roles() {
        return Optional.ofNullable(roles);
    }

    /**
     * The {@code terms} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<Term>> terms() {
        return Optional.ofNullable(terms);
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
        ProductSpec that = (ProductSpec) o;
        return Objects.equals(journeys, that.journeys)
                && Objects.equals(languages, that.languages)
                && Objects.equals(roles, that.roles)
                && Objects.equals(terms, that.terms)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(journeys, languages, roles, terms, additionalProperties);
    }

    @Override
    public String toString() {
        return "ProductSpec{"
                + "journeys="
                + journeys
                + ", languages="
                + languages
                + ", roles="
                + roles
                + ", terms="
                + terms
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ProductSpec}. */
    public static final class Builder {
        private List<Journey> journeys;
        private List<String> languages;
        private List<SpecRole> roles;
        private List<Term> terms;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code journeys} property.
         *
         * @param journeys the value
         * @return this builder
         */
        public Builder journeys(List<Journey> journeys) {
            this.journeys = Utils.mutableList(journeys);
            return this;
        }

        /**
         * Adds an item to {@code journeys}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addJourneysItem(Journey item) {
            if (this.journeys == null) {
                this.journeys = new ArrayList<>();
            }
            this.journeys.add(item);
            return this;
        }

        /**
         * The languages the product declares (<code>languages: [en, fr]</code> in <code>project.md
         * </code>'s front matter).
         *
         * @param languages the value
         * @return this builder
         */
        public Builder languages(List<String> languages) {
            this.languages = Utils.mutableList(languages);
            return this;
        }

        /**
         * Adds an item to {@code languages}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addLanguagesItem(String item) {
            if (this.languages == null) {
                this.languages = new ArrayList<>();
            }
            this.languages.add(item);
            return this;
        }

        /**
         * The {@code roles} property.
         *
         * @param roles the value
         * @return this builder
         */
        public Builder roles(List<SpecRole> roles) {
            this.roles = Utils.mutableList(roles);
            return this;
        }

        /**
         * Adds an item to {@code roles}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRolesItem(SpecRole item) {
            if (this.roles == null) {
                this.roles = new ArrayList<>();
            }
            this.roles.add(item);
            return this;
        }

        /**
         * The {@code terms} property.
         *
         * @param terms the value
         * @return this builder
         */
        public Builder terms(List<Term> terms) {
            this.terms = Utils.mutableList(terms);
            return this;
        }

        /**
         * Adds an item to {@code terms}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTermsItem(Term item) {
            if (this.terms == null) {
                this.terms = new ArrayList<>();
            }
            this.terms.add(item);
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
         * The {@code ProductSpec}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ProductSpec build() {
            return new ProductSpec(this);
        }
    }

    /**
     * Parse {@code json} as {@code ProductSpec}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ProductSpec fromJson(String json) {
        return Utils.parse(json, ProductSpec.class);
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
