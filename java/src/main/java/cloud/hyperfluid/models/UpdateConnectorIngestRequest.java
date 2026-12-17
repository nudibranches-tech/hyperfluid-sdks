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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * Edit an open data import run by a connector.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpdateConnectorIngestRequest {
    @JsonProperty("connector_slug")
    private String connectorSlug;

    @JsonProperty("data_container_id")
    private UUID dataContainerId;

    @JsonProperty("params")
    private Map<String, Object> params;

    @JsonProperty("schedule")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> schedule = JsonField.missing();

    @JsonProperty("schema_name")
    private String schemaName;

    @JsonProperty("table_name")
    private String tableName;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateConnectorIngestRequest() {}

    private UpdateConnectorIngestRequest(Builder builder) {
        this.connectorSlug = builder.connectorSlug;
        this.dataContainerId = builder.dataContainerId;
        this.params = Utils.copyMap(builder.params);
        this.schedule = builder.schedule;
        this.schemaName = builder.schemaName;
        this.tableName = builder.tableName;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateConnectorIngestRequest}.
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
        builder.connectorSlug = connectorSlug;
        builder.dataContainerId = dataContainerId;
        builder.params = Utils.mutableMap(params);
        builder.schedule = schedule;
        builder.schemaName = schemaName;
        builder.tableName = tableName;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code connector_slug} property.
     *
     * @return the value, never null
     */
    public String connectorSlug() {
        return Utils.required(connectorSlug, "connector_slug");
    }

    /**
     * The {@code data_container_id} property.
     *
     * @return the value, never null
     */
    public UUID dataContainerId() {
        return Utils.required(dataContainerId, "data_container_id");
    }

    /**
     * The {@code params} property.
     *
     * @return the value, never null
     */
    public Map<String, Object> params() {
        return Utils.required(params, "params");
    }

    /**
     * The {@code schedule} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> schedule() {
        return schedule.asOptional();
    }

    /**
     * The {@code schema_name} property.
     *
     * @return the value, never null
     */
    public String schemaName() {
        return Utils.required(schemaName, "schema_name");
    }

    /**
     * The {@code table_name} property.
     *
     * @return the value, never null
     */
    public String tableName() {
        return Utils.required(tableName, "table_name");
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
        UpdateConnectorIngestRequest that = (UpdateConnectorIngestRequest) o;
        return Objects.equals(connectorSlug, that.connectorSlug)
                && Objects.equals(dataContainerId, that.dataContainerId)
                && Objects.equals(params, that.params)
                && Objects.equals(schedule, that.schedule)
                && Objects.equals(schemaName, that.schemaName)
                && Objects.equals(tableName, that.tableName)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                connectorSlug,
                dataContainerId,
                params,
                schedule,
                schemaName,
                tableName,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateConnectorIngestRequest{"
                + "connectorSlug="
                + connectorSlug
                + ", dataContainerId="
                + dataContainerId
                + ", params="
                + params
                + ", schedule="
                + schedule
                + ", schemaName="
                + schemaName
                + ", tableName="
                + tableName
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdateConnectorIngestRequest}. */
    public static final class Builder {
        private String connectorSlug;
        private UUID dataContainerId;
        private Map<String, Object> params;
        private JsonField<String> schedule = JsonField.missing();
        private String schemaName;
        private String tableName;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code connector_slug} property.
         *
         * @param connectorSlug the value
         * @return this builder
         */
        public Builder connectorSlug(String connectorSlug) {
            this.connectorSlug = connectorSlug;
            return this;
        }

        /**
         * The {@code data_container_id} property.
         *
         * @param dataContainerId the value
         * @return this builder
         */
        public Builder dataContainerId(UUID dataContainerId) {
            this.dataContainerId = dataContainerId;
            return this;
        }

        /**
         * The {@code params} property.
         *
         * @param params the value
         * @return this builder
         */
        public Builder params(Map<String, Object> params) {
            this.params = Utils.mutableMap(params);
            return this;
        }

        /**
         * Puts an entry in {@code params}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putParamsItem(String key, Object item) {
            if (this.params == null) {
                this.params = new LinkedHashMap<>();
            }
            this.params.put(key, item);
            return this;
        }

        /**
         * The {@code schedule} property.
         *
         * @param schedule the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder schedule(String schedule) {
            this.schedule = JsonField.ofNullable(schedule);
            return this;
        }

        /**
         * The {@code schema_name} property.
         *
         * @param schemaName the value
         * @return this builder
         */
        public Builder schemaName(String schemaName) {
            this.schemaName = schemaName;
            return this;
        }

        /**
         * The {@code table_name} property.
         *
         * @param tableName the value
         * @return this builder
         */
        public Builder tableName(String tableName) {
            this.tableName = tableName;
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
         * The {@code UpdateConnectorIngestRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateConnectorIngestRequest build() {
            Utils.checkRequired(connectorSlug, "connector_slug");
            Utils.checkRequired(dataContainerId, "data_container_id");
            Utils.checkRequired(params, "params");
            Utils.checkRequired(schemaName, "schema_name");
            Utils.checkRequired(tableName, "table_name");
            return new UpdateConnectorIngestRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateConnectorIngestRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UpdateConnectorIngestRequest fromJson(String json) {
        return Utils.parse(json, UpdateConnectorIngestRequest.class);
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
