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

/**
 * A runtime-security detection fired on a node. Emitted by Falco and ingested through the internal
 * runtime-security router.
 *
 * <p>Attribution is best-effort: the enclosing request's <code>organization_id</code> is <code>None
 * </code> for platform namespaces and for anything the namespace-label resolver could not place.
 * Those are surfaced as "unattributed", never silently dropped — see <code>
 * runtime_security::attribution</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AuditLogEventRuntimeSecurityAlertVariant {
    @JsonProperty("data")
    private RuntimeSecurityAlertLog data;

    @JsonProperty("type")
    private String type = "runtime_security_alert";

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AuditLogEventRuntimeSecurityAlertVariant() {}

    private AuditLogEventRuntimeSecurityAlertVariant(Builder builder) {
        this.data = builder.data;
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AuditLogEventRuntimeSecurityAlertVariant}.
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
        builder.data = data;
        builder.type = type;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code data} property.
     *
     * @return the value, never null
     */
    public RuntimeSecurityAlertLog data() {
        return Utils.required(data, "data");
    }

    /**
     * The {@code type} property.
     *
     * @return the value, never null
     */
    public String type() {
        return Utils.required(type, "type");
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
        AuditLogEventRuntimeSecurityAlertVariant that =
                (AuditLogEventRuntimeSecurityAlertVariant) o;
        return Objects.equals(data, that.data)
                && Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(data, type, additionalProperties);
    }

    @Override
    public String toString() {
        return "AuditLogEventRuntimeSecurityAlertVariant{"
                + "data="
                + data
                + ", type="
                + type
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AuditLogEventRuntimeSecurityAlertVariant}. */
    public static final class Builder {
        private RuntimeSecurityAlertLog data;
        private String type = "runtime_security_alert";
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code data} property.
         *
         * @param data the value
         * @return this builder
         */
        public Builder data(RuntimeSecurityAlertLog data) {
            this.data = data;
            return this;
        }

        /**
         * The {@code type} property.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(String type) {
            this.type = type;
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
         * The {@code AuditLogEventRuntimeSecurityAlertVariant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AuditLogEventRuntimeSecurityAlertVariant build() {
            Utils.checkRequired(data, "data");
            Utils.checkRequired(type, "type");
            return new AuditLogEventRuntimeSecurityAlertVariant(this);
        }
    }

    /**
     * Parse {@code json} as {@code AuditLogEventRuntimeSecurityAlertVariant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AuditLogEventRuntimeSecurityAlertVariant fromJson(String json) {
        return Utils.parse(json, AuditLogEventRuntimeSecurityAlertVariant.class);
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
