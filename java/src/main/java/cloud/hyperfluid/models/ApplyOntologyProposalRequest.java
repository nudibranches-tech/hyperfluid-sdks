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
import java.util.UUID;

/**
 * Body for <code>POST /ontology/apply</code> — the reviewed proposal plus the grounding (data
 * dock/catalog/schema) every object type it creates is stamped with.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ApplyOntologyProposalRequest {
    @JsonProperty("catalog")
    private String catalog;

    @JsonProperty("data_dock_id")
    private UUID dataDockId;

    @JsonProperty("proposal")
    private OntologyProposal proposal;

    @JsonProperty("schema")
    private String schema;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ApplyOntologyProposalRequest() {}

    private ApplyOntologyProposalRequest(Builder builder) {
        this.catalog = builder.catalog;
        this.dataDockId = builder.dataDockId;
        this.proposal = builder.proposal;
        this.schema = builder.schema;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ApplyOntologyProposalRequest}.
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
        builder.catalog = catalog;
        builder.dataDockId = dataDockId;
        builder.proposal = proposal;
        builder.schema = schema;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code catalog} property.
     *
     * @return the value, never null
     */
    public String catalog() {
        return Utils.required(catalog, "catalog");
    }

    /**
     * The {@code data_dock_id} property.
     *
     * @return the value, never null
     */
    public UUID dataDockId() {
        return Utils.required(dataDockId, "data_dock_id");
    }

    /**
     * The {@code proposal} property.
     *
     * @return the value, never null
     */
    public OntologyProposal proposal() {
        return Utils.required(proposal, "proposal");
    }

    /**
     * The {@code schema} property.
     *
     * @return the value, never null
     */
    public String schema() {
        return Utils.required(schema, "schema");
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
        ApplyOntologyProposalRequest that = (ApplyOntologyProposalRequest) o;
        return Objects.equals(catalog, that.catalog)
                && Objects.equals(dataDockId, that.dataDockId)
                && Objects.equals(proposal, that.proposal)
                && Objects.equals(schema, that.schema)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(catalog, dataDockId, proposal, schema, additionalProperties);
    }

    @Override
    public String toString() {
        return "ApplyOntologyProposalRequest{"
                + "catalog="
                + catalog
                + ", dataDockId="
                + dataDockId
                + ", proposal="
                + proposal
                + ", schema="
                + schema
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ApplyOntologyProposalRequest}. */
    public static final class Builder {
        private String catalog;
        private UUID dataDockId;
        private OntologyProposal proposal;
        private String schema;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code catalog} property.
         *
         * @param catalog the value
         * @return this builder
         */
        public Builder catalog(String catalog) {
            this.catalog = catalog;
            return this;
        }

        /**
         * The {@code data_dock_id} property.
         *
         * @param dataDockId the value
         * @return this builder
         */
        public Builder dataDockId(UUID dataDockId) {
            this.dataDockId = dataDockId;
            return this;
        }

        /**
         * The {@code proposal} property.
         *
         * @param proposal the value
         * @return this builder
         */
        public Builder proposal(OntologyProposal proposal) {
            this.proposal = proposal;
            return this;
        }

        /**
         * The {@code schema} property.
         *
         * @param schema the value
         * @return this builder
         */
        public Builder schema(String schema) {
            this.schema = schema;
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
         * The {@code ApplyOntologyProposalRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ApplyOntologyProposalRequest build() {
            Utils.checkRequired(catalog, "catalog");
            Utils.checkRequired(dataDockId, "data_dock_id");
            Utils.checkRequired(proposal, "proposal");
            Utils.checkRequired(schema, "schema");
            return new ApplyOntologyProposalRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code ApplyOntologyProposalRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ApplyOntologyProposalRequest fromJson(String json) {
        return Utils.parse(json, ApplyOntologyProposalRequest.class);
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
