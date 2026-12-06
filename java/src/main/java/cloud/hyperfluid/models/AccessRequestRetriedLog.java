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
 * An approver put a request that failed to apply back in the queue of the apply job. The apply that
 * follows is audited on its own.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AccessRequestRetriedLog {
    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("request_id")
    private UUID requestId;

    @JsonProperty("retried_by")
    private UUID retriedBy;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AccessRequestRetriedLog() {}

    private AccessRequestRetriedLog(Builder builder) {
        this.organizationId = builder.organizationId;
        this.requestId = builder.requestId;
        this.retriedBy = builder.retriedBy;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AccessRequestRetriedLog}.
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
        builder.organizationId = organizationId;
        builder.requestId = requestId;
        builder.retriedBy = retriedBy;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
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
     * The {@code request_id} property.
     *
     * @return the value, never null
     */
    public UUID requestId() {
        return Utils.required(requestId, "request_id");
    }

    /**
     * <code>users.id</code> of the approver who retried it; for a platform administrator, their
     * Keycloak subject (the platform realm has no <code>users</code> row), nil only when the
     * subject is not a UUID.
     *
     * @return the value, never null
     */
    public UUID retriedBy() {
        return Utils.required(retriedBy, "retried_by");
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
        AccessRequestRetriedLog that = (AccessRequestRetriedLog) o;
        return Objects.equals(organizationId, that.organizationId)
                && Objects.equals(requestId, that.requestId)
                && Objects.equals(retriedBy, that.retriedBy)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(organizationId, requestId, retriedBy, additionalProperties);
    }

    @Override
    public String toString() {
        return "AccessRequestRetriedLog{"
                + "organizationId="
                + organizationId
                + ", requestId="
                + requestId
                + ", retriedBy="
                + retriedBy
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AccessRequestRetriedLog}. */
    public static final class Builder {
        private UUID organizationId;
        private UUID requestId;
        private UUID retriedBy;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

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
         * The {@code request_id} property.
         *
         * @param requestId the value
         * @return this builder
         */
        public Builder requestId(UUID requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <code>users.id</code> of the approver who retried it; for a platform administrator, their
         * Keycloak subject (the platform realm has no <code>users</code> row), nil only when the
         * subject is not a UUID.
         *
         * @param retriedBy the value
         * @return this builder
         */
        public Builder retriedBy(UUID retriedBy) {
            this.retriedBy = retriedBy;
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
         * The {@code AccessRequestRetriedLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AccessRequestRetriedLog build() {
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(requestId, "request_id");
            Utils.checkRequired(retriedBy, "retried_by");
            return new AccessRequestRetriedLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code AccessRequestRetriedLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AccessRequestRetriedLog fromJson(String json) {
        return Utils.parse(json, AccessRequestRetriedLog.class);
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
