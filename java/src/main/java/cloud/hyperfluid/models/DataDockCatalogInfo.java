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

/**
 * Status of one catalog, as returned by <code>GET /api/v1/data-docks/{data_dock_id}/catalogs</code>
 * .
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DataDockCatalogInfo {
    @JsonProperty("egress")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<WorkloadEgress> egress = JsonField.missing();

    @JsonProperty("egress_status")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<WorkloadEgressStatus> egressStatus = JsonField.missing();

    @JsonProperty("kind")
    private String kind;

    @JsonProperty("message")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> message = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("phase")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> phase = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DataDockCatalogInfo() {}

    private DataDockCatalogInfo(Builder builder) {
        this.egress = builder.egress;
        this.egressStatus = builder.egressStatus;
        this.kind = builder.kind;
        this.message = builder.message;
        this.name = builder.name;
        this.phase = builder.phase;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DataDockCatalogInfo}.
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
        builder.egress = egress;
        builder.egressStatus = egressStatus;
        builder.kind = kind;
        builder.message = message;
        builder.name = name;
        builder.phase = phase;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code egress} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<WorkloadEgress> egress() {
        return egress.asOptional();
    }

    /**
     * The {@code egress_status} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<WorkloadEgressStatus> egressStatus() {
        return egressStatus.asOptional();
    }

    /**
     * Connector kind as a lowercase string (e.g. <code>"iceberg"</code>, <code>"tpch"</code>).
     * Derived from <code>spec.type</code> via <code>TrinoCatalogType</code>'s <code>Display</code>
     * impl.
     *
     * @return the value, never null
     */
    public String kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * Human-readable operator message (<code>status.message</code>), or <code>null</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> message() {
        return message.asOptional();
    }

    /**
     * Catalog name.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * Current phase of the catalog, or <code>null</code> when the platform has not reported one
     * yet.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> phase() {
        return phase.asOptional();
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
        DataDockCatalogInfo that = (DataDockCatalogInfo) o;
        return Objects.equals(egress, that.egress)
                && Objects.equals(egressStatus, that.egressStatus)
                && Objects.equals(kind, that.kind)
                && Objects.equals(message, that.message)
                && Objects.equals(name, that.name)
                && Objects.equals(phase, that.phase)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(egress, egressStatus, kind, message, name, phase, additionalProperties);
    }

    @Override
    public String toString() {
        return "DataDockCatalogInfo{"
                + "egress="
                + egress
                + ", egressStatus="
                + egressStatus
                + ", kind="
                + kind
                + ", message="
                + message
                + ", name="
                + name
                + ", phase="
                + phase
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DataDockCatalogInfo}. */
    public static final class Builder {
        private JsonField<WorkloadEgress> egress = JsonField.missing();
        private JsonField<WorkloadEgressStatus> egressStatus = JsonField.missing();
        private String kind;
        private JsonField<String> message = JsonField.missing();
        private String name;
        private JsonField<String> phase = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code egress} property.
         *
         * @param egress the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder egress(WorkloadEgress egress) {
            this.egress = JsonField.ofNullable(egress);
            return this;
        }

        /**
         * The {@code egress_status} property.
         *
         * @param egressStatus the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder egressStatus(WorkloadEgressStatus egressStatus) {
            this.egressStatus = JsonField.ofNullable(egressStatus);
            return this;
        }

        /**
         * Connector kind as a lowercase string (e.g. <code>"iceberg"</code>, <code>"tpch"</code>).
         * Derived from <code>spec.type</code> via <code>TrinoCatalogType</code>'s <code>Display
         * </code> impl.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(String kind) {
            this.kind = kind;
            return this;
        }

        /**
         * Human-readable operator message (<code>status.message</code>), or <code>null</code>.
         *
         * @param message the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder message(String message) {
            this.message = JsonField.ofNullable(message);
            return this;
        }

        /**
         * Catalog name.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * Current phase of the catalog, or <code>null</code> when the platform has not reported one
         * yet.
         *
         * @param phase the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder phase(String phase) {
            this.phase = JsonField.ofNullable(phase);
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
         * The {@code DataDockCatalogInfo}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DataDockCatalogInfo build() {
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(name, "name");
            return new DataDockCatalogInfo(this);
        }
    }

    /**
     * Parse {@code json} as {@code DataDockCatalogInfo}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DataDockCatalogInfo fromJson(String json) {
        return Utils.parse(json, DataDockCatalogInfo.class);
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
