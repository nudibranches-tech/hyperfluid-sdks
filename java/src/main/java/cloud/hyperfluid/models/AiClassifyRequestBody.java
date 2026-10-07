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
 * Request for AI classification.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AiClassifyRequestBody {
    @JsonProperty("data_dock_id")
    private UUID dataDockId;

    @JsonProperty("model_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> modelName = JsonField.missing();

    @JsonProperty("table_fqdns")
    private List<String> tableFqdns;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AiClassifyRequestBody() {}

    private AiClassifyRequestBody(Builder builder) {
        this.dataDockId = builder.dataDockId;
        this.modelName = builder.modelName;
        this.tableFqdns = Utils.copyList(builder.tableFqdns);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AiClassifyRequestBody}.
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
        builder.dataDockId = dataDockId;
        builder.modelName = modelName;
        builder.tableFqdns = Utils.mutableList(tableFqdns);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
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
     * Optional model name (defaults to org's configured model)
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> modelName() {
        return modelName.asOptional();
    }

    /**
     * List of fully qualified table names to classify
     *
     * @return the value, never null
     */
    public List<String> tableFqdns() {
        return Utils.required(tableFqdns, "table_fqdns");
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
        AiClassifyRequestBody that = (AiClassifyRequestBody) o;
        return Objects.equals(dataDockId, that.dataDockId)
                && Objects.equals(modelName, that.modelName)
                && Objects.equals(tableFqdns, that.tableFqdns)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(dataDockId, modelName, tableFqdns, additionalProperties);
    }

    @Override
    public String toString() {
        return "AiClassifyRequestBody{"
                + "dataDockId="
                + dataDockId
                + ", modelName="
                + modelName
                + ", tableFqdns="
                + tableFqdns
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AiClassifyRequestBody}. */
    public static final class Builder {
        private UUID dataDockId;
        private JsonField<String> modelName = JsonField.missing();
        private List<String> tableFqdns;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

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
         * Optional model name (defaults to org's configured model)
         *
         * @param modelName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder modelName(String modelName) {
            this.modelName = JsonField.ofNullable(modelName);
            return this;
        }

        /**
         * List of fully qualified table names to classify
         *
         * @param tableFqdns the value
         * @return this builder
         */
        public Builder tableFqdns(List<String> tableFqdns) {
            this.tableFqdns = Utils.mutableList(tableFqdns);
            return this;
        }

        /**
         * Adds an item to {@code table_fqdns}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTableFqdnsItem(String item) {
            if (this.tableFqdns == null) {
                this.tableFqdns = new ArrayList<>();
            }
            this.tableFqdns.add(item);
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
         * The {@code AiClassifyRequestBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AiClassifyRequestBody build() {
            Utils.checkRequired(dataDockId, "data_dock_id");
            Utils.checkRequired(tableFqdns, "table_fqdns");
            return new AiClassifyRequestBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code AiClassifyRequestBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AiClassifyRequestBody fromJson(String json) {
        return Utils.parse(json, AiClassifyRequestBody.class);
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
