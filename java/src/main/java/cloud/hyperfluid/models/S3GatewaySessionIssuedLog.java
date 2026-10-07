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
 * Never add <code>SecretAccessKey</code> or <code>SessionToken</code> here — the same line <code>
 * outbound::sts_service::redact::SECRET_ELEMENTS</code> draws.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class S3GatewaySessionIssuedLog {
    @JsonProperty("access_key_id")
    private String accessKeyId;

    @JsonProperty("endpoint")
    private String endpoint;

    @JsonProperty("expires_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> expiresAt = JsonField.missing();

    @JsonProperty("principal_type")
    private String principalType;

    @JsonProperty("resource_id")
    private String resourceId;

    @JsonProperty("subject_key")
    private String subjectKey;

    @JsonProperty("tenant")
    private String tenant;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private S3GatewaySessionIssuedLog() {}

    private S3GatewaySessionIssuedLog(Builder builder) {
        this.accessKeyId = builder.accessKeyId;
        this.endpoint = builder.endpoint;
        this.expiresAt = builder.expiresAt;
        this.principalType = builder.principalType;
        this.resourceId = builder.resourceId;
        this.subjectKey = builder.subjectKey;
        this.tenant = builder.tenant;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code S3GatewaySessionIssuedLog}.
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
        builder.accessKeyId = accessKeyId;
        builder.endpoint = endpoint;
        builder.expiresAt = expiresAt;
        builder.principalType = principalType;
        builder.resourceId = resourceId;
        builder.subjectKey = subjectKey;
        builder.tenant = tenant;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code access_key_id} property.
     *
     * @return the value, never null
     */
    public String accessKeyId() {
        return Utils.required(accessKeyId, "access_key_id");
    }

    /**
     * The {@code endpoint} property.
     *
     * @return the value, never null
     */
    public String endpoint() {
        return Utils.required(endpoint, "endpoint");
    }

    /**
     * RFC 3339 UTC, as reported by the gateway.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> expiresAt() {
        return expiresAt.asOptional();
    }

    /**
     * <code>user</code> or <code>service_account</code>, spelled exactly as the gateway spells
     * them.
     *
     * @return the value, never null
     */
    public String principalType() {
        return Utils.required(principalType, "principal_type");
    }

    /**
     * The harbor slug, named <code>resource_id</code> so the audit-log API's existing <code>
     * resource_id</code> filter (<code>event-&gt;'data'-&gt;&gt;'resource_id'</code>) reaches this
     * event.
     *
     * @return the value, never null
     */
    public String resourceId() {
        return Utils.required(resourceId, "resource_id");
    }

    /**
     * The prefixed bundle subject key (<code>user:&lt;oidc sub&gt;</code> / <code>
     * sa:&lt;keycloak client id&gt;</code>), as the gateway's decision records key it.
     *
     * @return the value, never null
     */
    public String subjectKey() {
        return Utils.required(subjectKey, "subject_key");
    }

    /**
     * The {@code tenant} property.
     *
     * @return the value, never null
     */
    public String tenant() {
        return Utils.required(tenant, "tenant");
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
        S3GatewaySessionIssuedLog that = (S3GatewaySessionIssuedLog) o;
        return Objects.equals(accessKeyId, that.accessKeyId)
                && Objects.equals(endpoint, that.endpoint)
                && Objects.equals(expiresAt, that.expiresAt)
                && Objects.equals(principalType, that.principalType)
                && Objects.equals(resourceId, that.resourceId)
                && Objects.equals(subjectKey, that.subjectKey)
                && Objects.equals(tenant, that.tenant)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                accessKeyId,
                endpoint,
                expiresAt,
                principalType,
                resourceId,
                subjectKey,
                tenant,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "S3GatewaySessionIssuedLog{"
                + "accessKeyId="
                + accessKeyId
                + ", endpoint="
                + endpoint
                + ", expiresAt="
                + expiresAt
                + ", principalType="
                + principalType
                + ", resourceId="
                + resourceId
                + ", subjectKey="
                + subjectKey
                + ", tenant="
                + tenant
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link S3GatewaySessionIssuedLog}. */
    public static final class Builder {
        private String accessKeyId;
        private String endpoint;
        private JsonField<String> expiresAt = JsonField.missing();
        private String principalType;
        private String resourceId;
        private String subjectKey;
        private String tenant;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code access_key_id} property.
         *
         * @param accessKeyId the value
         * @return this builder
         */
        public Builder accessKeyId(String accessKeyId) {
            this.accessKeyId = accessKeyId;
            return this;
        }

        /**
         * The {@code endpoint} property.
         *
         * @param endpoint the value
         * @return this builder
         */
        public Builder endpoint(String endpoint) {
            this.endpoint = endpoint;
            return this;
        }

        /**
         * RFC 3339 UTC, as reported by the gateway.
         *
         * @param expiresAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder expiresAt(String expiresAt) {
            this.expiresAt = JsonField.ofNullable(expiresAt);
            return this;
        }

        /**
         * <code>user</code> or <code>service_account</code>, spelled exactly as the gateway spells
         * them.
         *
         * @param principalType the value
         * @return this builder
         */
        public Builder principalType(String principalType) {
            this.principalType = principalType;
            return this;
        }

        /**
         * The harbor slug, named <code>resource_id</code> so the audit-log API's existing <code>
         * resource_id</code> filter (<code>event-&gt;'data'-&gt;&gt;'resource_id'</code>) reaches
         * this event.
         *
         * @param resourceId the value
         * @return this builder
         */
        public Builder resourceId(String resourceId) {
            this.resourceId = resourceId;
            return this;
        }

        /**
         * The prefixed bundle subject key (<code>user:&lt;oidc sub&gt;</code> / <code>
         * sa:&lt;keycloak client id&gt;</code>), as the gateway's decision records key it.
         *
         * @param subjectKey the value
         * @return this builder
         */
        public Builder subjectKey(String subjectKey) {
            this.subjectKey = subjectKey;
            return this;
        }

        /**
         * The {@code tenant} property.
         *
         * @param tenant the value
         * @return this builder
         */
        public Builder tenant(String tenant) {
            this.tenant = tenant;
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
         * The {@code S3GatewaySessionIssuedLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public S3GatewaySessionIssuedLog build() {
            Utils.checkRequired(accessKeyId, "access_key_id");
            Utils.checkRequired(endpoint, "endpoint");
            Utils.checkRequired(principalType, "principal_type");
            Utils.checkRequired(resourceId, "resource_id");
            Utils.checkRequired(subjectKey, "subject_key");
            Utils.checkRequired(tenant, "tenant");
            return new S3GatewaySessionIssuedLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code S3GatewaySessionIssuedLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static S3GatewaySessionIssuedLog fromJson(String json) {
        return Utils.parse(json, S3GatewaySessionIssuedLog.class);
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
