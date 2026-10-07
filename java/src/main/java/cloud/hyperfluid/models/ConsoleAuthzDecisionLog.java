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
 * Structured projection of a **control-plane** (console) authorization decision, distilled from the
 * raw OPA decision log for <code>console/authz/decision</code>. This is the <code>event</code>
 * payload stored for the <code>console_authz_decision</code> audit-log type and rendered by the
 * audit-log UI. <code>organization_id</code> is the trusted scoping key (set by the PEP from the
 * authenticated request, never the client). Per-org isolation on read relies on it: the read path
 * filters <code>WHERE organization_id = $1</code> after an <code>is_viewer</code> check, so a
 * correctly-attributed org here is what prevents cross-org leakage.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ConsoleAuthzDecisionLog {
    @JsonProperty("action")
    private String action;

    @JsonProperty("allow")
    private Boolean allow;

    @JsonProperty("client_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> clientId = JsonField.missing();

    @JsonProperty("decision_id")
    private String decisionId;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("principal_kind")
    private String principalKind;

    @JsonProperty("resource_hrn")
    private String resourceHrn;

    @JsonProperty("resource_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> resourceId = JsonField.missing();

    @JsonProperty("resource_type")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> resourceType = JsonField.missing();

    @JsonProperty("span_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> spanId = JsonField.missing();

    @JsonProperty("subject")
    private String subject;

    @JsonProperty("trace_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> traceId = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ConsoleAuthzDecisionLog() {}

    private ConsoleAuthzDecisionLog(Builder builder) {
        this.action = builder.action;
        this.allow = builder.allow;
        this.clientId = builder.clientId;
        this.decisionId = builder.decisionId;
        this.organizationId = builder.organizationId;
        this.principalKind = builder.principalKind;
        this.resourceHrn = builder.resourceHrn;
        this.resourceId = builder.resourceId;
        this.resourceType = builder.resourceType;
        this.spanId = builder.spanId;
        this.subject = builder.subject;
        this.traceId = builder.traceId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ConsoleAuthzDecisionLog}.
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
        builder.allow = allow;
        builder.clientId = clientId;
        builder.decisionId = decisionId;
        builder.organizationId = organizationId;
        builder.principalKind = principalKind;
        builder.resourceHrn = resourceHrn;
        builder.resourceId = resourceId;
        builder.resourceType = resourceType;
        builder.spanId = spanId;
        builder.subject = subject;
        builder.traceId = traceId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The requested action key, e.g. <code>secret:create</code>.
     *
     * @return the value, never null
     */
    public String action() {
        return Utils.required(action, "action");
    }

    /**
     * The decision outcome — <code>true</code> = allowed, <code>false</code> = denied.
     *
     * @return the value, never null
     */
    public Boolean allow() {
        return Utils.required(allow, "allow");
    }

    /**
     * The {@code client_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> clientId() {
        return clientId.asOptional();
    }

    /**
     * The {@code decision_id} property.
     *
     * @return the value, never null
     */
    public String decisionId() {
        return Utils.required(decisionId, "decision_id");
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
     * "user" | "service_account" | "unknown".
     *
     * @return the value, never null
     */
    public String principalKind() {
        return Utils.required(principalKind, "principal_kind");
    }

    /**
     * Canonical resource name the request targeted, <code>hrn:&lt;org&gt;:&lt;type&gt;:&lt;id&gt;
     * </code>.
     *
     * @return the value, never null
     */
    public String resourceHrn() {
        return Utils.required(resourceHrn, "resource_hrn");
    }

    /**
     * The <code>&lt;id&gt;</code> segment of the HRN (empty for collection/type-level requests).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> resourceId() {
        return resourceId.asOptional();
    }

    /**
     * The <code>&lt;resource_type&gt;</code> half of the action key, e.g. <code>secret</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> resourceType() {
        return resourceType.asOptional();
    }

    /**
     * The {@code span_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> spanId() {
        return spanId.asOptional();
    }

    /**
     * The principal's OPA subject (a user's OIDC <code>sub</code>, or a service account's <code>
     * client_id</code>).
     *
     * @return the value, never null
     */
    public String subject() {
        return Utils.required(subject, "subject");
    }

    /**
     * The {@code trace_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> traceId() {
        return traceId.asOptional();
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
        ConsoleAuthzDecisionLog that = (ConsoleAuthzDecisionLog) o;
        return Objects.equals(action, that.action)
                && Objects.equals(allow, that.allow)
                && Objects.equals(clientId, that.clientId)
                && Objects.equals(decisionId, that.decisionId)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(principalKind, that.principalKind)
                && Objects.equals(resourceHrn, that.resourceHrn)
                && Objects.equals(resourceId, that.resourceId)
                && Objects.equals(resourceType, that.resourceType)
                && Objects.equals(spanId, that.spanId)
                && Objects.equals(subject, that.subject)
                && Objects.equals(traceId, that.traceId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                action,
                allow,
                clientId,
                decisionId,
                organizationId,
                principalKind,
                resourceHrn,
                resourceId,
                resourceType,
                spanId,
                subject,
                traceId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ConsoleAuthzDecisionLog{"
                + "action="
                + action
                + ", allow="
                + allow
                + ", clientId="
                + clientId
                + ", decisionId="
                + decisionId
                + ", organizationId="
                + organizationId
                + ", principalKind="
                + principalKind
                + ", resourceHrn="
                + resourceHrn
                + ", resourceId="
                + resourceId
                + ", resourceType="
                + resourceType
                + ", spanId="
                + spanId
                + ", subject="
                + subject
                + ", traceId="
                + traceId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ConsoleAuthzDecisionLog}. */
    public static final class Builder {
        private String action;
        private Boolean allow;
        private JsonField<String> clientId = JsonField.missing();
        private String decisionId;
        private UUID organizationId;
        private String principalKind;
        private String resourceHrn;
        private JsonField<String> resourceId = JsonField.missing();
        private JsonField<String> resourceType = JsonField.missing();
        private JsonField<String> spanId = JsonField.missing();
        private String subject;
        private JsonField<String> traceId = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The requested action key, e.g. <code>secret:create</code>.
         *
         * @param action the value
         * @return this builder
         */
        public Builder action(String action) {
            this.action = action;
            return this;
        }

        /**
         * The decision outcome — <code>true</code> = allowed, <code>false</code> = denied.
         *
         * @param allow the value
         * @return this builder
         */
        public Builder allow(Boolean allow) {
            this.allow = allow;
            return this;
        }

        /**
         * The {@code client_id} property.
         *
         * @param clientId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder clientId(String clientId) {
            this.clientId = JsonField.ofNullable(clientId);
            return this;
        }

        /**
         * The {@code decision_id} property.
         *
         * @param decisionId the value
         * @return this builder
         */
        public Builder decisionId(String decisionId) {
            this.decisionId = decisionId;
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
         * "user" | "service_account" | "unknown".
         *
         * @param principalKind the value
         * @return this builder
         */
        public Builder principalKind(String principalKind) {
            this.principalKind = principalKind;
            return this;
        }

        /**
         * Canonical resource name the request targeted, <code>
         * hrn:&lt;org&gt;:&lt;type&gt;:&lt;id&gt;</code>.
         *
         * @param resourceHrn the value
         * @return this builder
         */
        public Builder resourceHrn(String resourceHrn) {
            this.resourceHrn = resourceHrn;
            return this;
        }

        /**
         * The <code>&lt;id&gt;</code> segment of the HRN (empty for collection/type-level
         * requests).
         *
         * @param resourceId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder resourceId(String resourceId) {
            this.resourceId = JsonField.ofNullable(resourceId);
            return this;
        }

        /**
         * The <code>&lt;resource_type&gt;</code> half of the action key, e.g. <code>secret</code>.
         *
         * @param resourceType the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder resourceType(String resourceType) {
            this.resourceType = JsonField.ofNullable(resourceType);
            return this;
        }

        /**
         * The {@code span_id} property.
         *
         * @param spanId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder spanId(String spanId) {
            this.spanId = JsonField.ofNullable(spanId);
            return this;
        }

        /**
         * The principal's OPA subject (a user's OIDC <code>sub</code>, or a service account's
         * <code>client_id</code>).
         *
         * @param subject the value
         * @return this builder
         */
        public Builder subject(String subject) {
            this.subject = subject;
            return this;
        }

        /**
         * The {@code trace_id} property.
         *
         * @param traceId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder traceId(String traceId) {
            this.traceId = JsonField.ofNullable(traceId);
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
         * The {@code ConsoleAuthzDecisionLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ConsoleAuthzDecisionLog build() {
            Utils.checkRequired(action, "action");
            Utils.checkRequired(allow, "allow");
            Utils.checkRequired(decisionId, "decision_id");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(principalKind, "principal_kind");
            Utils.checkRequired(resourceHrn, "resource_hrn");
            Utils.checkRequired(subject, "subject");
            return new ConsoleAuthzDecisionLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code ConsoleAuthzDecisionLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ConsoleAuthzDecisionLog fromJson(String json) {
        return Utils.parse(json, ConsoleAuthzDecisionLog.class);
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
