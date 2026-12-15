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
 * A drafted Spec, by capability: the files a Change writes are per capability, which a flat <code>
 * Spec</code> cannot say.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DraftSpec {
    @JsonProperty("capabilities")
    private List<DraftCapability> capabilities;

    @JsonProperty("journeys")
    private List<Journey> journeys;

    @JsonProperty("roles")
    private List<SpecRole> roles;

    @JsonProperty("terms")
    private List<Term> terms;

    @JsonProperty("versions")
    private List<DraftVersion> versions;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DraftSpec() {}

    private DraftSpec(Builder builder) {
        this.capabilities = Utils.copyList(builder.capabilities);
        this.journeys = Utils.copyList(builder.journeys);
        this.roles = Utils.copyList(builder.roles);
        this.terms = Utils.copyList(builder.terms);
        this.versions = Utils.copyList(builder.versions);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DraftSpec}.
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
        builder.capabilities = Utils.mutableList(capabilities);
        builder.journeys = Utils.mutableList(journeys);
        builder.roles = Utils.mutableList(roles);
        builder.terms = Utils.mutableList(terms);
        builder.versions = Utils.mutableList(versions);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code capabilities} property.
     *
     * @return the value, never null
     */
    public List<DraftCapability> capabilities() {
        return Utils.required(capabilities, "capabilities");
    }

    /**
     * The ordered steps a Role takes through Needs and Screens (<code>project.md</code>'s
     * Journeys).
     *
     * @return the value, empty when unset
     */
    public Optional<List<Journey>> journeys() {
        return Optional.ofNullable(journeys);
    }

    /**
     * Who uses the product (<code>project.md</code>'s Roles, ADR-0060 D14).
     *
     * @return the value, empty when unset
     */
    public Optional<List<SpecRole>> roles() {
        return Optional.ofNullable(roles);
    }

    /**
     * The words of the product (<code>project.md</code>'s Vocabulary).
     *
     * @return the value, empty when unset
     */
    public Optional<List<Term>> terms() {
        return Optional.ofNullable(terms);
    }

    /**
     * The versions the draft is sliced into ("Choose a first version"): version 1 first. Not
     * written to the repository: a product is created from one version, the others are kept beside
     * it ([<code>super::versions::NextVersion</code>]).
     *
     * @return the value, empty when unset
     */
    public Optional<List<DraftVersion>> versions() {
        return Optional.ofNullable(versions);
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
        DraftSpec that = (DraftSpec) o;
        return Objects.equals(capabilities, that.capabilities)
                && Objects.equals(journeys, that.journeys)
                && Objects.equals(roles, that.roles)
                && Objects.equals(terms, that.terms)
                && Objects.equals(versions, that.versions)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(capabilities, journeys, roles, terms, versions, additionalProperties);
    }

    @Override
    public String toString() {
        return "DraftSpec{"
                + "capabilities="
                + capabilities
                + ", journeys="
                + journeys
                + ", roles="
                + roles
                + ", terms="
                + terms
                + ", versions="
                + versions
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DraftSpec}. */
    public static final class Builder {
        private List<DraftCapability> capabilities;
        private List<Journey> journeys;
        private List<SpecRole> roles;
        private List<Term> terms;
        private List<DraftVersion> versions;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code capabilities} property.
         *
         * @param capabilities the value
         * @return this builder
         */
        public Builder capabilities(List<DraftCapability> capabilities) {
            this.capabilities = Utils.mutableList(capabilities);
            return this;
        }

        /**
         * Adds an item to {@code capabilities}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addCapabilitiesItem(DraftCapability item) {
            if (this.capabilities == null) {
                this.capabilities = new ArrayList<>();
            }
            this.capabilities.add(item);
            return this;
        }

        /**
         * The ordered steps a Role takes through Needs and Screens (<code>project.md</code>'s
         * Journeys).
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
         * Who uses the product (<code>project.md</code>'s Roles, ADR-0060 D14).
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
         * The words of the product (<code>project.md</code>'s Vocabulary).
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
         * The versions the draft is sliced into ("Choose a first version"): version 1 first. Not
         * written to the repository: a product is created from one version, the others are kept
         * beside it ([<code>super::versions::NextVersion</code>]).
         *
         * @param versions the value
         * @return this builder
         */
        public Builder versions(List<DraftVersion> versions) {
            this.versions = Utils.mutableList(versions);
            return this;
        }

        /**
         * Adds an item to {@code versions}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addVersionsItem(DraftVersion item) {
            if (this.versions == null) {
                this.versions = new ArrayList<>();
            }
            this.versions.add(item);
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
         * The {@code DraftSpec}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DraftSpec build() {
            Utils.checkRequired(capabilities, "capabilities");
            return new DraftSpec(this);
        }
    }

    /**
     * Parse {@code json} as {@code DraftSpec}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DraftSpec fromJson(String json) {
        return Utils.parse(json, DraftSpec.class);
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
