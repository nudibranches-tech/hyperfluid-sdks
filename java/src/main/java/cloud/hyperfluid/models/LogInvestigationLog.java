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
 * One audited step of a log investigation run.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class LogInvestigationLog {
    @JsonProperty("action")
    private LogInvestigationAction action;

    @JsonProperty("count")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> count = JsonField.missing();

    @JsonProperty("detail")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> detail = JsonField.missing();

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("owner_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> ownerId = JsonField.missing();

    @JsonProperty("run_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> runId = JsonField.missing();

    @JsonProperty("subject_kind")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> subjectKind = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private LogInvestigationLog() {}

    private LogInvestigationLog(Builder builder) {
        this.action = builder.action;
        this.count = builder.count;
        this.detail = builder.detail;
        this.organizationId = builder.organizationId;
        this.ownerId = builder.ownerId;
        this.runId = builder.runId;
        this.subjectKind = builder.subjectKind;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code LogInvestigationLog}.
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
        builder.count = count;
        builder.detail = detail;
        builder.organizationId = organizationId;
        builder.ownerId = ownerId;
        builder.runId = runId;
        builder.subjectKind = subjectKind;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code action} property.
     *
     * @return the value, never null
     */
    public LogInvestigationAction action() {
        return Utils.required(action, "action");
    }

    /**
     * Runs deleted by a purge; steps or lines for the other actions.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> count() {
        return count.asOptional();
    }

    /**
     * The outcome of a <code>finished</code> run, the filters of a purge, the target of a model
     * call: a short machine key, never free text from a log.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> detail() {
        return detail.asOptional();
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
     * <code>users.id</code> or OIDC subject of whoever acted, as the audit entry's <code>oauth_id
     * </code> names them; the run's owner for a run-scoped action.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> ownerId() {
        return ownerId.asOptional();
    }

    /**
     * <code>None</code> for a purge, which names no single run.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> runId() {
        return runId.asOptional();
    }

    /**
     * <code>container_app</code>, <code>managed_postgresql</code>, <code>organization</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> subjectKind() {
        return subjectKind.asOptional();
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
        LogInvestigationLog that = (LogInvestigationLog) o;
        return Objects.equals(action, that.action)
                && Objects.equals(count, that.count)
                && Objects.equals(detail, that.detail)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(ownerId, that.ownerId)
                && Objects.equals(runId, that.runId)
                && Objects.equals(subjectKind, that.subjectKind)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                action,
                count,
                detail,
                organizationId,
                ownerId,
                runId,
                subjectKind,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "LogInvestigationLog{"
                + "action="
                + action
                + ", count="
                + count
                + ", detail="
                + detail
                + ", organizationId="
                + organizationId
                + ", ownerId="
                + ownerId
                + ", runId="
                + runId
                + ", subjectKind="
                + subjectKind
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link LogInvestigationLog}. */
    public static final class Builder {
        private LogInvestigationAction action;
        private JsonField<Integer> count = JsonField.missing();
        private JsonField<String> detail = JsonField.missing();
        private UUID organizationId;
        private JsonField<String> ownerId = JsonField.missing();
        private JsonField<UUID> runId = JsonField.missing();
        private JsonField<String> subjectKind = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code action} property.
         *
         * @param action the value
         * @return this builder
         */
        public Builder action(LogInvestigationAction action) {
            this.action = action;
            return this;
        }

        /**
         * Runs deleted by a purge; steps or lines for the other actions.
         *
         * @param count the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder count(Integer count) {
            this.count = JsonField.ofNullable(count);
            return this;
        }

        /**
         * The outcome of a <code>finished</code> run, the filters of a purge, the target of a model
         * call: a short machine key, never free text from a log.
         *
         * @param detail the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder detail(String detail) {
            this.detail = JsonField.ofNullable(detail);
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
         * <code>users.id</code> or OIDC subject of whoever acted, as the audit entry's <code>
         * oauth_id</code> names them; the run's owner for a run-scoped action.
         *
         * @param ownerId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder ownerId(String ownerId) {
            this.ownerId = JsonField.ofNullable(ownerId);
            return this;
        }

        /**
         * <code>None</code> for a purge, which names no single run.
         *
         * @param runId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder runId(UUID runId) {
            this.runId = JsonField.ofNullable(runId);
            return this;
        }

        /**
         * <code>container_app</code>, <code>managed_postgresql</code>, <code>organization</code>.
         *
         * @param subjectKind the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder subjectKind(String subjectKind) {
            this.subjectKind = JsonField.ofNullable(subjectKind);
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
         * The {@code LogInvestigationLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public LogInvestigationLog build() {
            Utils.checkRequired(action, "action");
            Utils.checkRequired(organizationId, "organization_id");
            return new LogInvestigationLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code LogInvestigationLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static LogInvestigationLog fromJson(String json) {
        return Utils.parse(json, LogInvestigationLog.class);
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
