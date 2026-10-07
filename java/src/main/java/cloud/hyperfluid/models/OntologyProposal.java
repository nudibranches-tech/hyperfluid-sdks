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
 * The full AI-proposed semantic model, returned by <code>generate</code> and the request body
 * <code>apply</code> persists (after the user has reviewed/edited it).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class OntologyProposal {
    @JsonProperty("link_types")
    private List<ProposedLinkType> linkTypes;

    @JsonProperty("notes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> notes = JsonField.missing();

    @JsonProperty("object_types")
    private List<ProposedObjectType> objectTypes;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private OntologyProposal() {}

    private OntologyProposal(Builder builder) {
        this.linkTypes = Utils.copyList(builder.linkTypes);
        this.notes = builder.notes;
        this.objectTypes = Utils.copyList(builder.objectTypes);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code OntologyProposal}.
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
        builder.linkTypes = Utils.mutableList(linkTypes);
        builder.notes = notes;
        builder.objectTypes = Utils.mutableList(objectTypes);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code link_types} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<ProposedLinkType>> linkTypes() {
        return Optional.ofNullable(linkTypes);
    }

    /**
     * Copilot commentary (assumptions, caveats), shown to the reviewer.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> notes() {
        return notes.asOptional();
    }

    /**
     * The {@code object_types} property.
     *
     * @return the value, never null
     */
    public List<ProposedObjectType> objectTypes() {
        return Utils.required(objectTypes, "object_types");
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
        OntologyProposal that = (OntologyProposal) o;
        return Objects.equals(linkTypes, that.linkTypes)
                && Objects.equals(notes, that.notes)
                && Objects.equals(objectTypes, that.objectTypes)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(linkTypes, notes, objectTypes, additionalProperties);
    }

    @Override
    public String toString() {
        return "OntologyProposal{"
                + "linkTypes="
                + linkTypes
                + ", notes="
                + notes
                + ", objectTypes="
                + objectTypes
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link OntologyProposal}. */
    public static final class Builder {
        private List<ProposedLinkType> linkTypes;
        private JsonField<String> notes = JsonField.missing();
        private List<ProposedObjectType> objectTypes;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code link_types} property.
         *
         * @param linkTypes the value
         * @return this builder
         */
        public Builder linkTypes(List<ProposedLinkType> linkTypes) {
            this.linkTypes = Utils.mutableList(linkTypes);
            return this;
        }

        /**
         * Adds an item to {@code link_types}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addLinkTypesItem(ProposedLinkType item) {
            if (this.linkTypes == null) {
                this.linkTypes = new ArrayList<>();
            }
            this.linkTypes.add(item);
            return this;
        }

        /**
         * Copilot commentary (assumptions, caveats), shown to the reviewer.
         *
         * @param notes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder notes(String notes) {
            this.notes = JsonField.ofNullable(notes);
            return this;
        }

        /**
         * The {@code object_types} property.
         *
         * @param objectTypes the value
         * @return this builder
         */
        public Builder objectTypes(List<ProposedObjectType> objectTypes) {
            this.objectTypes = Utils.mutableList(objectTypes);
            return this;
        }

        /**
         * Adds an item to {@code object_types}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addObjectTypesItem(ProposedObjectType item) {
            if (this.objectTypes == null) {
                this.objectTypes = new ArrayList<>();
            }
            this.objectTypes.add(item);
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
         * The {@code OntologyProposal}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public OntologyProposal build() {
            Utils.checkRequired(objectTypes, "object_types");
            return new OntologyProposal(this);
        }
    }

    /**
     * Parse {@code json} as {@code OntologyProposal}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static OntologyProposal fromJson(String json) {
        return Utils.parse(json, OntologyProposal.class);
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
