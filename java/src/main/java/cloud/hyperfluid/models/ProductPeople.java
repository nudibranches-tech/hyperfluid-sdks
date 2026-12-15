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

/**
 * Who is on a product: the people of its two teams.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ProductPeople {
    @JsonProperty("owner_team")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Team> ownerTeam = JsonField.missing();

    @JsonProperty("people")
    private List<ProductPerson> people;

    @JsonProperty("technical_team")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Team> technicalTeam = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ProductPeople() {}

    private ProductPeople(Builder builder) {
        this.ownerTeam = builder.ownerTeam;
        this.people = Utils.copyList(builder.people);
        this.technicalTeam = builder.technicalTeam;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ProductPeople}.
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
        builder.ownerTeam = ownerTeam;
        builder.people = Utils.mutableList(people);
        builder.technicalTeam = technicalTeam;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code owner_team} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Team> ownerTeam() {
        return ownerTeam.asOptional();
    }

    /**
     * The people of the owner team, then the technical team's.
     *
     * @return the value, never null
     */
    public List<ProductPerson> people() {
        return Utils.required(people, "people");
    }

    /**
     * The {@code technical_team} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Team> technicalTeam() {
        return technicalTeam.asOptional();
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
        ProductPeople that = (ProductPeople) o;
        return Objects.equals(ownerTeam, that.ownerTeam)
                && Objects.equals(people, that.people)
                && Objects.equals(technicalTeam, that.technicalTeam)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ownerTeam, people, technicalTeam, additionalProperties);
    }

    @Override
    public String toString() {
        return "ProductPeople{"
                + "ownerTeam="
                + ownerTeam
                + ", people="
                + people
                + ", technicalTeam="
                + technicalTeam
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ProductPeople}. */
    public static final class Builder {
        private JsonField<Team> ownerTeam = JsonField.missing();
        private List<ProductPerson> people;
        private JsonField<Team> technicalTeam = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code owner_team} property.
         *
         * @param ownerTeam the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder ownerTeam(Team ownerTeam) {
            this.ownerTeam = JsonField.ofNullable(ownerTeam);
            return this;
        }

        /**
         * The people of the owner team, then the technical team's.
         *
         * @param people the value
         * @return this builder
         */
        public Builder people(List<ProductPerson> people) {
            this.people = Utils.mutableList(people);
            return this;
        }

        /**
         * Adds an item to {@code people}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPeopleItem(ProductPerson item) {
            if (this.people == null) {
                this.people = new ArrayList<>();
            }
            this.people.add(item);
            return this;
        }

        /**
         * The {@code technical_team} property.
         *
         * @param technicalTeam the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder technicalTeam(Team technicalTeam) {
            this.technicalTeam = JsonField.ofNullable(technicalTeam);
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
         * The {@code ProductPeople}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ProductPeople build() {
            Utils.checkRequired(people, "people");
            return new ProductPeople(this);
        }
    }

    /**
     * Parse {@code json} as {@code ProductPeople}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ProductPeople fromJson(String json) {
        return Utils.parse(json, ProductPeople.class);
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
