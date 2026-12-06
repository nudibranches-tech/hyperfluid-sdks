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
 * The job ended a time-limited quota raise (ADR-0077 cycle 2, D-C2-11). <code>outcome</code> is
 * <code>reverted</code> when the limit went back to what it was, <code>settled</code> when it
 * already was, <code>needs_review</code> when someone changed it in the meantime (nothing was
 * written; a platform administrator decides).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class QuotaTemporaryRaiseRevertedLog {
    @JsonProperty("field")
    private String field;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("outcome")
    private String outcome;

    @JsonProperty("raised_to")
    private Long raisedTo;

    @JsonProperty("request_id")
    private UUID requestId;

    @JsonProperty("reverted_to")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> revertedTo = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private QuotaTemporaryRaiseRevertedLog() {}

    private QuotaTemporaryRaiseRevertedLog(Builder builder) {
        this.field = builder.field;
        this.organizationId = builder.organizationId;
        this.outcome = builder.outcome;
        this.raisedTo = builder.raisedTo;
        this.requestId = builder.requestId;
        this.revertedTo = builder.revertedTo;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code QuotaTemporaryRaiseRevertedLog}.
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
        builder.field = field;
        builder.organizationId = organizationId;
        builder.outcome = outcome;
        builder.raisedTo = raisedTo;
        builder.requestId = requestId;
        builder.revertedTo = revertedTo;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The limit, by its name in the organization's custom limits.
     *
     * @return the value, never null
     */
    public String field() {
        return Utils.required(field, "field");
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
     * The {@code outcome} property.
     *
     * @return the value, never null
     */
    public String outcome() {
        return Utils.required(outcome, "outcome");
    }

    /**
     * The {@code raised_to} property.
     *
     * @return the value, never null
     */
    public Long raisedTo() {
        return Utils.required(raisedTo, "raised_to");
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
     * The override it goes back to; absent when it had none (the plan applies).
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> revertedTo() {
        return revertedTo.asOptional();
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
        QuotaTemporaryRaiseRevertedLog that = (QuotaTemporaryRaiseRevertedLog) o;
        return Objects.equals(field, that.field)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(outcome, that.outcome)
                && Objects.equals(raisedTo, that.raisedTo)
                && Objects.equals(requestId, that.requestId)
                && Objects.equals(revertedTo, that.revertedTo)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                field,
                organizationId,
                outcome,
                raisedTo,
                requestId,
                revertedTo,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "QuotaTemporaryRaiseRevertedLog{"
                + "field="
                + field
                + ", organizationId="
                + organizationId
                + ", outcome="
                + outcome
                + ", raisedTo="
                + raisedTo
                + ", requestId="
                + requestId
                + ", revertedTo="
                + revertedTo
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link QuotaTemporaryRaiseRevertedLog}. */
    public static final class Builder {
        private String field;
        private UUID organizationId;
        private String outcome;
        private Long raisedTo;
        private UUID requestId;
        private JsonField<Long> revertedTo = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The limit, by its name in the organization's custom limits.
         *
         * @param field the value
         * @return this builder
         */
        public Builder field(String field) {
            this.field = field;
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
         * The {@code outcome} property.
         *
         * @param outcome the value
         * @return this builder
         */
        public Builder outcome(String outcome) {
            this.outcome = outcome;
            return this;
        }

        /**
         * The {@code raised_to} property.
         *
         * @param raisedTo the value
         * @return this builder
         */
        public Builder raisedTo(Long raisedTo) {
            this.raisedTo = raisedTo;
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
         * The override it goes back to; absent when it had none (the plan applies).
         *
         * @param revertedTo the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder revertedTo(Long revertedTo) {
            this.revertedTo = JsonField.ofNullable(revertedTo);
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
         * The {@code QuotaTemporaryRaiseRevertedLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public QuotaTemporaryRaiseRevertedLog build() {
            Utils.checkRequired(field, "field");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(outcome, "outcome");
            Utils.checkRequired(raisedTo, "raised_to");
            Utils.checkRequired(requestId, "request_id");
            return new QuotaTemporaryRaiseRevertedLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code QuotaTemporaryRaiseRevertedLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static QuotaTemporaryRaiseRevertedLog fromJson(String json) {
        return Utils.parse(json, QuotaTemporaryRaiseRevertedLog.class);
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
