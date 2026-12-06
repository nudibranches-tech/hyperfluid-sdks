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

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * A platform admin approved an escalated request. The platform realm has no <code>users</code> row,
 * so the decision is named by its <code>platform:</code> subject.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AccessRequestPlatformApprovedLog {
    @JsonProperty("approved_value")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> approvedValue = JsonField.missing();

    @JsonProperty("decided_by")
    private String decidedBy;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("request_id")
    private UUID requestId;

    @JsonProperty("until")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> until = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AccessRequestPlatformApprovedLog() {}

    private AccessRequestPlatformApprovedLog(Builder builder) {
        this.approvedValue = builder.approvedValue;
        this.decidedBy = builder.decidedBy;
        this.organizationId = builder.organizationId;
        this.requestId = builder.requestId;
        this.until = builder.until;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AccessRequestPlatformApprovedLog}.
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
        builder.approvedValue = approvedValue;
        builder.decidedBy = decidedBy;
        builder.organizationId = organizationId;
        builder.requestId = requestId;
        builder.until = until;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The value approved when it is lower than the one asked (a quota).
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> approvedValue() {
        return approvedValue.asOptional();
    }

    /**
     * <code>platform:</code>.
     *
     * @return the value, never null
     */
    public String decidedBy() {
        return Utils.required(decidedBy, "decided_by");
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
     * The end of a time-limited raise: the quota returns to what it was then.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> until() {
        return until.asOptional();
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
        AccessRequestPlatformApprovedLog that = (AccessRequestPlatformApprovedLog) o;
        return Objects.equals(approvedValue, that.approvedValue)
                && Objects.equals(decidedBy, that.decidedBy)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(requestId, that.requestId)
                && Objects.equals(until, that.until)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                approvedValue, decidedBy, organizationId, requestId, until, additionalProperties);
    }

    @Override
    public String toString() {
        return "AccessRequestPlatformApprovedLog{"
                + "approvedValue="
                + approvedValue
                + ", decidedBy="
                + decidedBy
                + ", organizationId="
                + organizationId
                + ", requestId="
                + requestId
                + ", until="
                + until
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AccessRequestPlatformApprovedLog}. */
    public static final class Builder {
        private JsonField<Long> approvedValue = JsonField.missing();
        private String decidedBy;
        private UUID organizationId;
        private UUID requestId;
        private JsonField<OffsetDateTime> until = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The value approved when it is lower than the one asked (a quota).
         *
         * @param approvedValue the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder approvedValue(Long approvedValue) {
            this.approvedValue = JsonField.ofNullable(approvedValue);
            return this;
        }

        /**
         * <code>platform:</code>.
         *
         * @param decidedBy the value
         * @return this builder
         */
        public Builder decidedBy(String decidedBy) {
            this.decidedBy = decidedBy;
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
         * The end of a time-limited raise: the quota returns to what it was then.
         *
         * @param until the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder until(OffsetDateTime until) {
            this.until = JsonField.ofNullable(until);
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
         * The {@code AccessRequestPlatformApprovedLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AccessRequestPlatformApprovedLog build() {
            Utils.checkRequired(decidedBy, "decided_by");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(requestId, "request_id");
            return new AccessRequestPlatformApprovedLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code AccessRequestPlatformApprovedLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AccessRequestPlatformApprovedLog fromJson(String json) {
        return Utils.parse(json, AccessRequestPlatformApprovedLog.class);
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
