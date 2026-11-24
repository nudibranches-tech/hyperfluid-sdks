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
 * Audit payload for a service account's credentials taken or renewed. The enclosing request's
 * <code>oauth_id</code> is the caller's Keycloak subject.
 *
 * <p>Never carries the secret: only who took which account's.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ServiceAccountCredentialsIssuedLog {
    @JsonProperty("action")
    private ServiceAccountCredentialsAction action;

    @JsonProperty("actor")
    private String actor;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("service_account_id")
    private UUID serviceAccountId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ServiceAccountCredentialsIssuedLog() {}

    private ServiceAccountCredentialsIssuedLog(Builder builder) {
        this.action = builder.action;
        this.actor = builder.actor;
        this.organizationId = builder.organizationId;
        this.serviceAccountId = builder.serviceAccountId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ServiceAccountCredentialsIssuedLog}.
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
        builder.action = action;
        builder.actor = actor;
        builder.organizationId = organizationId;
        builder.serviceAccountId = serviceAccountId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code action} property.
     *
     * @return the value, never null
     */
    public ServiceAccountCredentialsAction action() {
        return Utils.required(action, "action");
    }

    /**
     * The caller as <code>&lt;kind&gt;:&lt;console id&gt;</code> (<code>user:&lt;uuid&gt;</code>,
     * <code>service_account:&lt;uuid&gt;</code>), the way a service link names its creator.
     *
     * @return the value, never null
     */
    public String actor() {
        return Utils.required(actor, "actor");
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
     * The service account whose credentials were taken or renewed.
     *
     * @return the value, never null
     */
    public UUID serviceAccountId() {
        return Utils.required(serviceAccountId, "service_account_id");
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
        ServiceAccountCredentialsIssuedLog that = (ServiceAccountCredentialsIssuedLog) o;
        return Objects.equals(action, that.action)
                && Objects.equals(actor, that.actor)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(serviceAccountId, that.serviceAccountId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(action, actor, organizationId, serviceAccountId, additionalProperties);
    }

    @Override
    public String toString() {
        return "ServiceAccountCredentialsIssuedLog{"
                + "action="
                + action
                + ", actor="
                + actor
                + ", organizationId="
                + organizationId
                + ", serviceAccountId="
                + serviceAccountId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ServiceAccountCredentialsIssuedLog}. */
    public static final class Builder {
        private ServiceAccountCredentialsAction action;
        private String actor;
        private UUID organizationId;
        private UUID serviceAccountId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code action} property.
         *
         * @param action the value
         * @return this builder
         */
        public Builder action(ServiceAccountCredentialsAction action) {
            this.action = action;
            return this;
        }

        /**
         * The caller as <code>&lt;kind&gt;:&lt;console id&gt;</code> (<code>user:&lt;uuid&gt;
         * </code>, <code>service_account:&lt;uuid&gt;</code>), the way a service link names its
         * creator.
         *
         * @param actor the value
         * @return this builder
         */
        public Builder actor(String actor) {
            this.actor = actor;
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
         * The service account whose credentials were taken or renewed.
         *
         * @param serviceAccountId the value
         * @return this builder
         */
        public Builder serviceAccountId(UUID serviceAccountId) {
            this.serviceAccountId = serviceAccountId;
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
         * The {@code ServiceAccountCredentialsIssuedLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ServiceAccountCredentialsIssuedLog build() {
            Utils.checkRequired(action, "action");
            Utils.checkRequired(actor, "actor");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(serviceAccountId, "service_account_id");
            return new ServiceAccountCredentialsIssuedLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code ServiceAccountCredentialsIssuedLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ServiceAccountCredentialsIssuedLog fromJson(String json) {
        return Utils.parse(json, ServiceAccountCredentialsIssuedLog.class);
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
