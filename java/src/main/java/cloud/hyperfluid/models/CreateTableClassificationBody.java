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
import java.util.UUID;

/**
 * Request to create a table classification.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateTableClassificationBody {
    @JsonProperty("compliance_tags")
    private List<String> complianceTags;

    @JsonProperty("data_dock_id")
    private UUID dataDockId;

    @JsonProperty("sensitivity")
    private SensitivityLevel sensitivity;

    @JsonProperty("table_fqdn")
    private String tableFqdn;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateTableClassificationBody() {}

    private CreateTableClassificationBody(Builder builder) {
        this.complianceTags = Utils.copyList(builder.complianceTags);
        this.dataDockId = builder.dataDockId;
        this.sensitivity = builder.sensitivity;
        this.tableFqdn = builder.tableFqdn;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateTableClassificationBody}.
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
        builder.complianceTags = Utils.mutableList(complianceTags);
        builder.dataDockId = dataDockId;
        builder.sensitivity = sensitivity;
        builder.tableFqdn = tableFqdn;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code compliance_tags} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> complianceTags() {
        return Optional.ofNullable(complianceTags);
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
     * The {@code sensitivity} property.
     *
     * @return the value, never null
     */
    public SensitivityLevel sensitivity() {
        return Utils.required(sensitivity, "sensitivity");
    }

    /**
     * Fully qualified table name: "catalog.schema.table"
     *
     * @return the value, never null
     */
    public String tableFqdn() {
        return Utils.required(tableFqdn, "table_fqdn");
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
        CreateTableClassificationBody that = (CreateTableClassificationBody) o;
        return Objects.equals(complianceTags, that.complianceTags)
                && Objects.equals(dataDockId, that.dataDockId)
                && Objects.equals(sensitivity, that.sensitivity)
                && Objects.equals(tableFqdn, that.tableFqdn)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                complianceTags, dataDockId, sensitivity, tableFqdn, additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateTableClassificationBody{"
                + "complianceTags="
                + complianceTags
                + ", dataDockId="
                + dataDockId
                + ", sensitivity="
                + sensitivity
                + ", tableFqdn="
                + tableFqdn
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateTableClassificationBody}. */
    public static final class Builder {
        private List<String> complianceTags;
        private UUID dataDockId;
        private SensitivityLevel sensitivity;
        private String tableFqdn;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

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
         * Fully qualified table name: "catalog.schema.table"
         *
         * @param tableFqdn the value
         * @return this builder
         */
        public Builder tableFqdn(String tableFqdn) {
            this.tableFqdn = tableFqdn;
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
         * The {@code CreateTableClassificationBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateTableClassificationBody build() {
            Utils.checkRequired(dataDockId, "data_dock_id");
            Utils.checkRequired(sensitivity, "sensitivity");
            Utils.checkRequired(tableFqdn, "table_fqdn");
            return new CreateTableClassificationBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateTableClassificationBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateTableClassificationBody fromJson(String json) {
        return Utils.parse(json, CreateTableClassificationBody.class);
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
