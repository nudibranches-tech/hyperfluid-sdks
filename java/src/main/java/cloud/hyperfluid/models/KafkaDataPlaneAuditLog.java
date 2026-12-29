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
 * Audit payload for an action through the Kafka data plane. The caller is the enclosing request's
 * <code>oauth_id</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class KafkaDataPlaneAuditLog {
    @JsonProperty("actor")
    private String actor;

    @JsonProperty("details")
    private Map<String, Object> details;

    @JsonProperty("event")
    private String event;

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("resource")
    private String resource;

    @JsonProperty("service_id")
    private UUID serviceId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private KafkaDataPlaneAuditLog() {}

    private KafkaDataPlaneAuditLog(Builder builder) {
        this.actor = builder.actor;
        this.details = Utils.copyMap(builder.details);
        this.event = builder.event;
        this.harborId = builder.harborId;
        this.organizationId = builder.organizationId;
        this.resource = builder.resource;
        this.serviceId = builder.serviceId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code KafkaDataPlaneAuditLog}.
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
        builder.actor = actor;
        builder.details = Utils.mutableMap(details);
        builder.event = event;
        builder.harborId = harborId;
        builder.organizationId = organizationId;
        builder.resource = resource;
        builder.serviceId = serviceId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The caller as <code>&lt;kind&gt;:&lt;console id&gt;</code> (<code>user:&lt;uuid&gt;</code>,
     * <code>service_account:&lt;uuid&gt;</code>).
     *
     * @return the value, never null
     */
    public String actor() {
        return Utils.required(actor, "actor");
    }

    /**
     * The {@code details} property.
     *
     * @return the value, never null
     */
    public Map<String, Object> details() {
        return Utils.required(details, "details");
    }

    /**
     * The stable event name, e.g. <code>kafka.messages.read</code>.
     *
     * @return the value, never null
     */
    public String event() {
        return Utils.required(event, "event");
    }

    /**
     * The {@code harbor_id} property.
     *
     * @return the value, never null
     */
    public UUID harborId() {
        return Utils.required(harborId, "harbor_id");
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
     * What was touched: the topic, the consumer group or the schema subject.
     *
     * @return the value, never null
     */
    public String resource() {
        return Utils.required(resource, "resource");
    }

    /**
     * The Kafka service the action went through.
     *
     * @return the value, never null
     */
    public UUID serviceId() {
        return Utils.required(serviceId, "service_id");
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
        KafkaDataPlaneAuditLog that = (KafkaDataPlaneAuditLog) o;
        return Objects.equals(actor, that.actor)
                && Objects.equals(details, that.details)
                && Objects.equals(event, that.event)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(resource, that.resource)
                && Objects.equals(serviceId, that.serviceId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                actor,
                details,
                event,
                harborId,
                organizationId,
                resource,
                serviceId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "KafkaDataPlaneAuditLog{"
                + "actor="
                + actor
                + ", details="
                + details
                + ", event="
                + event
                + ", harborId="
                + harborId
                + ", organizationId="
                + organizationId
                + ", resource="
                + resource
                + ", serviceId="
                + serviceId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link KafkaDataPlaneAuditLog}. */
    public static final class Builder {
        private String actor;
        private Map<String, Object> details;
        private String event;
        private UUID harborId;
        private UUID organizationId;
        private String resource;
        private UUID serviceId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The caller as <code>&lt;kind&gt;:&lt;console id&gt;</code> (<code>user:&lt;uuid&gt;
         * </code>, <code>service_account:&lt;uuid&gt;</code>).
         *
         * @param actor the value
         * @return this builder
         */
        public Builder actor(String actor) {
            this.actor = actor;
            return this;
        }

        /**
         * The {@code details} property.
         *
         * @param details the value
         * @return this builder
         */
        public Builder details(Map<String, Object> details) {
            this.details = Utils.mutableMap(details);
            return this;
        }

        /**
         * Puts an entry in {@code details}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putDetailsItem(String key, Object item) {
            if (this.details == null) {
                this.details = new LinkedHashMap<>();
            }
            this.details.put(key, item);
            return this;
        }

        /**
         * The stable event name, e.g. <code>kafka.messages.read</code>.
         *
         * @param event the value
         * @return this builder
         */
        public Builder event(String event) {
            this.event = event;
            return this;
        }

        /**
         * The {@code harbor_id} property.
         *
         * @param harborId the value
         * @return this builder
         */
        public Builder harborId(UUID harborId) {
            this.harborId = harborId;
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
         * What was touched: the topic, the consumer group or the schema subject.
         *
         * @param resource the value
         * @return this builder
         */
        public Builder resource(String resource) {
            this.resource = resource;
            return this;
        }

        /**
         * The Kafka service the action went through.
         *
         * @param serviceId the value
         * @return this builder
         */
        public Builder serviceId(UUID serviceId) {
            this.serviceId = serviceId;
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
         * The {@code KafkaDataPlaneAuditLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public KafkaDataPlaneAuditLog build() {
            Utils.checkRequired(actor, "actor");
            Utils.checkRequired(details, "details");
            Utils.checkRequired(event, "event");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(resource, "resource");
            Utils.checkRequired(serviceId, "service_id");
            return new KafkaDataPlaneAuditLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code KafkaDataPlaneAuditLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static KafkaDataPlaneAuditLog fromJson(String json) {
        return Utils.parse(json, KafkaDataPlaneAuditLog.class);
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
