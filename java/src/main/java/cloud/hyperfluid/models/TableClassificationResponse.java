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

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * Response for a table classification.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class TableClassificationResponse {
    @JsonProperty("ai_confidence")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Float> aiConfidence = JsonField.missing();

    @JsonProperty("ai_generated")
    private Boolean aiGenerated;

    @JsonProperty("ai_reasoning")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> aiReasoning = JsonField.missing();

    @JsonProperty("classified_at")
    private OffsetDateTime classifiedAt;

    @JsonProperty("classified_by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> classifiedBy = JsonField.missing();

    @JsonProperty("compliance_tags")
    private List<String> complianceTags;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("data_dock_id")
    private UUID dataDockId;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("sensitivity")
    private SensitivityLevel sensitivity;

    @JsonProperty("table_fqdn")
    private String tableFqdn;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private TableClassificationResponse() {}

    private TableClassificationResponse(Builder builder) {
        this.aiConfidence = builder.aiConfidence;
        this.aiGenerated = builder.aiGenerated;
        this.aiReasoning = builder.aiReasoning;
        this.classifiedAt = builder.classifiedAt;
        this.classifiedBy = builder.classifiedBy;
        this.complianceTags = Utils.copyList(builder.complianceTags);
        this.createdAt = builder.createdAt;
        this.dataDockId = builder.dataDockId;
        this.id = builder.id;
        this.organizationId = builder.organizationId;
        this.sensitivity = builder.sensitivity;
        this.tableFqdn = builder.tableFqdn;
        this.updatedAt = builder.updatedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code TableClassificationResponse}.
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
        builder.aiConfidence = aiConfidence;
        builder.aiGenerated = aiGenerated;
        builder.aiReasoning = aiReasoning;
        builder.classifiedAt = classifiedAt;
        builder.classifiedBy = classifiedBy;
        builder.complianceTags = Utils.mutableList(complianceTags);
        builder.createdAt = createdAt;
        builder.dataDockId = dataDockId;
        builder.id = id;
        builder.organizationId = organizationId;
        builder.sensitivity = sensitivity;
        builder.tableFqdn = tableFqdn;
        builder.updatedAt = updatedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code ai_confidence} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Float> aiConfidence() {
        return aiConfidence.asOptional();
    }

    /**
     * The {@code ai_generated} property.
     *
     * @return the value, never null
     */
    public Boolean aiGenerated() {
        return Utils.required(aiGenerated, "ai_generated");
    }

    /**
     * The {@code ai_reasoning} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> aiReasoning() {
        return aiReasoning.asOptional();
    }

    /**
     * The {@code classified_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime classifiedAt() {
        return Utils.required(classifiedAt, "classified_at");
    }

    /**
     * The {@code classified_by} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> classifiedBy() {
        return classifiedBy.asOptional();
    }

    /**
     * The {@code compliance_tags} property.
     *
     * @return the value, never null
     */
    public List<String> complianceTags() {
        return Utils.required(complianceTags, "compliance_tags");
    }

    /**
     * The {@code created_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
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
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public UUID id() {
        return Utils.required(id, "id");
    }

    /**
     * The {@code organization_id} property.
     *
     * @return the value, never null
     */
    public UUID organizationId() {
        return Utils.required(organizationId, "organization_id");
    }

    /**
     * The {@code sensitivity} property.
     *
     * @return the value, never null
     */
    public SensitivityLevel sensitivity() {
        return Utils.required(sensitivity, "sensitivity");
    }

    /**
     * The {@code table_fqdn} property.
     *
     * @return the value, never null
     */
    public String tableFqdn() {
        return Utils.required(tableFqdn, "table_fqdn");
    }

    /**
     * The {@code updated_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime updatedAt() {
        return Utils.required(updatedAt, "updated_at");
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
        TableClassificationResponse that = (TableClassificationResponse) o;
        return Objects.equals(aiConfidence, that.aiConfidence)
                && Objects.equals(aiGenerated, that.aiGenerated)
                && Objects.equals(aiReasoning, that.aiReasoning)
                && Objects.equals(classifiedAt, that.classifiedAt)
                && Objects.equals(classifiedBy, that.classifiedBy)
                && Objects.equals(complianceTags, that.complianceTags)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(dataDockId, that.dataDockId)
                && Objects.equals(id, that.id)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(sensitivity, that.sensitivity)
                && Objects.equals(tableFqdn, that.tableFqdn)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                aiConfidence,
                aiGenerated,
                aiReasoning,
                classifiedAt,
                classifiedBy,
                complianceTags,
                createdAt,
                dataDockId,
                id,
                organizationId,
                sensitivity,
                tableFqdn,
                updatedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "TableClassificationResponse{"
                + "aiConfidence="
                + aiConfidence
                + ", aiGenerated="
                + aiGenerated
                + ", aiReasoning="
                + aiReasoning
                + ", classifiedAt="
                + classifiedAt
                + ", classifiedBy="
                + classifiedBy
                + ", complianceTags="
                + complianceTags
                + ", createdAt="
                + createdAt
                + ", dataDockId="
                + dataDockId
                + ", id="
                + id
                + ", organizationId="
                + organizationId
                + ", sensitivity="
                + sensitivity
                + ", tableFqdn="
                + tableFqdn
                + ", updatedAt="
                + updatedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link TableClassificationResponse}. */
    public static final class Builder {
        private JsonField<Float> aiConfidence = JsonField.missing();
        private Boolean aiGenerated;
        private JsonField<String> aiReasoning = JsonField.missing();
        private OffsetDateTime classifiedAt;
        private JsonField<UUID> classifiedBy = JsonField.missing();
        private List<String> complianceTags;
        private OffsetDateTime createdAt;
        private UUID dataDockId;
        private UUID id;
        private UUID organizationId;
        private SensitivityLevel sensitivity;
        private String tableFqdn;
        private OffsetDateTime updatedAt;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code ai_confidence} property.
         *
         * @param aiConfidence the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder aiConfidence(Float aiConfidence) {
            this.aiConfidence = JsonField.ofNullable(aiConfidence);
            return this;
        }

        /**
         * The {@code ai_generated} property.
         *
         * @param aiGenerated the value
         * @return this builder
         */
        public Builder aiGenerated(Boolean aiGenerated) {
            this.aiGenerated = aiGenerated;
            return this;
        }

        /**
         * The {@code ai_reasoning} property.
         *
         * @param aiReasoning the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder aiReasoning(String aiReasoning) {
            this.aiReasoning = JsonField.ofNullable(aiReasoning);
            return this;
        }

        /**
         * The {@code classified_at} property.
         *
         * @param classifiedAt the value
         * @return this builder
         */
        public Builder classifiedAt(OffsetDateTime classifiedAt) {
            this.classifiedAt = classifiedAt;
            return this;
        }

        /**
         * The {@code classified_by} property.
         *
         * @param classifiedBy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder classifiedBy(UUID classifiedBy) {
            this.classifiedBy = JsonField.ofNullable(classifiedBy);
            return this;
        }

        /**
         * The {@code compliance_tags} property.
         *
         * @param complianceTags the value
         * @return this builder
         */
        public Builder complianceTags(List<String> complianceTags) {
            this.complianceTags = Utils.mutableList(complianceTags);
            return this;
        }

        /**
         * Adds an item to {@code compliance_tags}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addComplianceTagsItem(String item) {
            if (this.complianceTags == null) {
                this.complianceTags = new ArrayList<>();
            }
            this.complianceTags.add(item);
            return this;
        }

        /**
         * The {@code created_at} property.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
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
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        /**
         * The {@code organization_id} property.
         *
         * @param organizationId the value
         * @return this builder
         */
        public Builder organizationId(UUID organizationId) {
            this.organizationId = organizationId;
            return this;
        }

        /**
         * The {@code sensitivity} property.
         *
         * @param sensitivity the value
         * @return this builder
         */
        public Builder sensitivity(SensitivityLevel sensitivity) {
            this.sensitivity = sensitivity;
            return this;
        }

        /**
         * The {@code table_fqdn} property.
         *
         * @param tableFqdn the value
         * @return this builder
         */
        public Builder tableFqdn(String tableFqdn) {
            this.tableFqdn = tableFqdn;
            return this;
        }

        /**
         * The {@code updated_at} property.
         *
         * @param updatedAt the value
         * @return this builder
         */
        public Builder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = updatedAt;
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
         * The {@code TableClassificationResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public TableClassificationResponse build() {
            Utils.checkRequired(aiGenerated, "ai_generated");
            Utils.checkRequired(classifiedAt, "classified_at");
            Utils.checkRequired(complianceTags, "compliance_tags");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(dataDockId, "data_dock_id");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(sensitivity, "sensitivity");
            Utils.checkRequired(tableFqdn, "table_fqdn");
            Utils.checkRequired(updatedAt, "updated_at");
            return new TableClassificationResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code TableClassificationResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static TableClassificationResponse fromJson(String json) {
        return Utils.parse(json, TableClassificationResponse.class);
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
