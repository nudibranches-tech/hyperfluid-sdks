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
 * A saved query's cron schedule and everything about its scheduled execution — grouped into one
 * type so "does this query have a schedule" and "what's its run state" can't drift apart into
 * independently optional columns that are only ever meaningful together. <code>None</code> on
 * <code>SavedQuery.schedule</code> means on-demand execution only; every field here is otherwise
 * only ever read once that's <code>Some</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ScheduleState {
    @JsonProperty("alert_on_failure")
    private Boolean alertOnFailure;

    @JsonProperty("consecutive_failures")
    private Integer consecutiveFailures;

    @JsonProperty("cron")
    private String cron;

    @JsonProperty("last_error")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> lastError = JsonField.missing();

    @JsonProperty("last_run_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> lastRunAt = JsonField.missing();

    @JsonProperty("last_status")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ScheduledRunStatus> lastStatus = JsonField.missing();

    @JsonProperty("last_success_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> lastSuccessAt = JsonField.missing();

    @JsonProperty("next_run_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> nextRunAt = JsonField.missing();

    @JsonProperty("service_account_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> serviceAccountId = JsonField.missing();

    @JsonProperty("suspended")
    private Boolean suspended;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ScheduleState() {}

    private ScheduleState(Builder builder) {
        this.alertOnFailure = builder.alertOnFailure;
        this.consecutiveFailures = builder.consecutiveFailures;
        this.cron = builder.cron;
        this.lastError = builder.lastError;
        this.lastRunAt = builder.lastRunAt;
        this.lastStatus = builder.lastStatus;
        this.lastSuccessAt = builder.lastSuccessAt;
        this.nextRunAt = builder.nextRunAt;
        this.serviceAccountId = builder.serviceAccountId;
        this.suspended = builder.suspended;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ScheduleState}.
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
        builder.alertOnFailure = alertOnFailure;
        builder.consecutiveFailures = consecutiveFailures;
        builder.cron = cron;
        builder.lastError = lastError;
        builder.lastRunAt = lastRunAt;
        builder.lastStatus = lastStatus;
        builder.lastSuccessAt = lastSuccessAt;
        builder.nextRunAt = nextRunAt;
        builder.serviceAccountId = serviceAccountId;
        builder.suspended = suspended;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Whether the query has its default "keeps failing" alert rule. The rule itself lives on the
     * Alerting page, where it can be tuned.
     *
     * @return the value, never null
     */
    public Boolean alertOnFailure() {
        return Utils.required(alertOnFailure, "alert_on_failure");
    }

    /**
     * Consecutive scheduled-run failures, reset to 0 on a successful run. Lets the UI distinguish a
     * single blip from a schedule that's been failing repeatedly.
     *
     * @return the value, never null
     */
    public Integer consecutiveFailures() {
        return Utils.required(consecutiveFailures, "consecutive_failures");
    }

    /**
     * Cron expression in the platform's shared dialect — the same grammar Pipelines accept (5
     * fields with ranges/steps/lists and <code>JAN</code>/<code>MON</code> names, or a <code>
     * &#64;daily</code>/<code>&#64;every 1h</code> shorthand), validated by <code>
     * hf_lib_domain_pipeline::models::validate_schedule</code>.
     *
     * <p>Always evaluated in **UTC**, like every other cron on the platform (Pipeline CronJobs,
     * Iceberg optimize, CNPG scheduled backups). There is deliberately no per-query timezone:
     * adding one is a product decision that has to cover DST for all of them at once, not just this
     * surface.
     *
     * @return the value, never null
     */
    public String cron() {
        return Utils.required(cron, "cron");
    }

    /**
     * Why the last run failed. **Redacted to <code>None</code> for every reader except the query's
     * owner** (see <code>SavedQuery::redact_for</code>): engine errors name catalogs, schemas,
     * tables and columns, and any org member can read any saved query today, so a raw passthrough
     * would route Trino's error text around the dock's OPA column policy.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> lastError() {
        return lastError.asOptional();
    }

    /**
     * The {@code last_run_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> lastRunAt() {
        return lastRunAt.asOptional();
    }

    /**
     * The {@code last_status} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ScheduledRunStatus> lastStatus() {
        return lastStatus.asOptional();
    }

    /**
     * When this schedule last completed successfully, distinct from <code>last_run_at</code> (which
     * updates on every attempt, success or failure). <code>None</code> if it has never succeeded.
     * Measures staleness in wall-clock time — <code>consecutive_failures</code> alone can't tell a
     * 5-minute schedule apart from a daily one that's failed the same number of times.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> lastSuccessAt() {
        return lastSuccessAt.asOptional();
    }

    /**
     * When the next run is due. <code>None</code> means "due at the next poll" — the scheduler's
     * claim predicate is <code>(next_run_at IS NULL OR next_run_at &lt;= now())</code>, so a
     * freshly created or freshly re-scheduled query runs on the next tick rather than waiting for
     * something to compute an occurrence first. It stays <code>None</code> until the first run:
     * <code>scheduled_query_runner_job</code> is the only writer, advancing it via <code>
     * next_occurrence</code> after each attempt. A UI must therefore read <code>None</code> as
     * "imminent", never as "not scheduled".
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> nextRunAt() {
        return nextRunAt.asOptional();
    }

    /**
     * The service account this schedule runs as. Its token is what reaches Trino, so this — not the
     * query's <code>created_by</code> — is the identity OPA authorizes the run against (see
     * ADR-0041). <code>None</code> only ever describes a schedule that cannot currently run: a
     * pre-ADR-0041 row suspended by the migration and still awaiting an assignment, or one whose
     * account was removed. The DB mirrors exactly that (<code>
     * saved_queries_active_schedule_needs_service_account</code>), and <code>claim_due</code> skips
     * such rows, so an active schedule always has one.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> serviceAccountId() {
        return serviceAccountId.asOptional();
    }

    /**
     * While <code>true</code>, the poller's <code>claim_due</code> never claims this row, even past
     * its stored <code>next_run_at</code> — a schedule can be paused without losing its cron or its
     * run history.
     *
     * @return the value, never null
     */
    public Boolean suspended() {
        return Utils.required(suspended, "suspended");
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
        ScheduleState that = (ScheduleState) o;
        return Objects.equals(alertOnFailure, that.alertOnFailure)
                && Objects.equals(consecutiveFailures, that.consecutiveFailures)
                && Objects.equals(cron, that.cron)
                && Objects.equals(lastError, that.lastError)
                && Objects.equals(lastRunAt, that.lastRunAt)
                && Objects.equals(lastStatus, that.lastStatus)
                && Objects.equals(lastSuccessAt, that.lastSuccessAt)
                && Objects.equals(nextRunAt, that.nextRunAt)
                && Objects.equals(serviceAccountId, that.serviceAccountId)
                && Objects.equals(suspended, that.suspended)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                alertOnFailure,
                consecutiveFailures,
                cron,
                lastError,
                lastRunAt,
                lastStatus,
                lastSuccessAt,
                nextRunAt,
                serviceAccountId,
                suspended,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ScheduleState{"
                + "alertOnFailure="
                + alertOnFailure
                + ", consecutiveFailures="
                + consecutiveFailures
                + ", cron="
                + cron
                + ", lastError="
                + lastError
                + ", lastRunAt="
                + lastRunAt
                + ", lastStatus="
                + lastStatus
                + ", lastSuccessAt="
                + lastSuccessAt
                + ", nextRunAt="
                + nextRunAt
                + ", serviceAccountId="
                + serviceAccountId
                + ", suspended="
                + suspended
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ScheduleState}. */
    public static final class Builder {
        private Boolean alertOnFailure;
        private Integer consecutiveFailures;
        private String cron;
        private JsonField<String> lastError = JsonField.missing();
        private JsonField<OffsetDateTime> lastRunAt = JsonField.missing();
        private JsonField<ScheduledRunStatus> lastStatus = JsonField.missing();
        private JsonField<OffsetDateTime> lastSuccessAt = JsonField.missing();
        private JsonField<OffsetDateTime> nextRunAt = JsonField.missing();
        private JsonField<UUID> serviceAccountId = JsonField.missing();
        private Boolean suspended;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Whether the query has its default "keeps failing" alert rule. The rule itself lives on
         * the Alerting page, where it can be tuned.
         *
         * @param alertOnFailure the value
         * @return this builder
         */
        public Builder alertOnFailure(Boolean alertOnFailure) {
            this.alertOnFailure = alertOnFailure;
            return this;
        }

        /**
         * Consecutive scheduled-run failures, reset to 0 on a successful run. Lets the UI
         * distinguish a single blip from a schedule that's been failing repeatedly.
         *
         * @param consecutiveFailures the value
         * @return this builder
         */
        public Builder consecutiveFailures(Integer consecutiveFailures) {
            this.consecutiveFailures = consecutiveFailures;
            return this;
        }

        /**
         * Cron expression in the platform's shared dialect — the same grammar Pipelines accept (5
         * fields with ranges/steps/lists and <code>JAN</code>/<code>MON</code> names, or a <code>
         * &#64;daily</code>/<code>&#64;every 1h</code> shorthand), validated by <code>
         * hf_lib_domain_pipeline::models::validate_schedule</code>.
         *
         * <p>Always evaluated in **UTC**, like every other cron on the platform (Pipeline CronJobs,
         * Iceberg optimize, CNPG scheduled backups). There is deliberately no per-query timezone:
         * adding one is a product decision that has to cover DST for all of them at once, not just
         * this surface.
         *
         * @param cron the value
         * @return this builder
         */
        public Builder cron(String cron) {
            this.cron = cron;
            return this;
        }

        /**
         * Why the last run failed. **Redacted to <code>None</code> for every reader except the
         * query's owner** (see <code>SavedQuery::redact_for</code>): engine errors name catalogs,
         * schemas, tables and columns, and any org member can read any saved query today, so a raw
         * passthrough would route Trino's error text around the dock's OPA column policy.
         *
         * @param lastError the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastError(String lastError) {
            this.lastError = JsonField.ofNullable(lastError);
            return this;
        }

        /**
         * The {@code last_run_at} property.
         *
         * @param lastRunAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastRunAt(OffsetDateTime lastRunAt) {
            this.lastRunAt = JsonField.ofNullable(lastRunAt);
            return this;
        }

        /**
         * The {@code last_status} property.
         *
         * @param lastStatus the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastStatus(ScheduledRunStatus lastStatus) {
            this.lastStatus = JsonField.ofNullable(lastStatus);
            return this;
        }

        /**
         * When this schedule last completed successfully, distinct from <code>last_run_at</code>
         * (which updates on every attempt, success or failure). <code>None</code> if it has never
         * succeeded. Measures staleness in wall-clock time — <code>consecutive_failures</code>
         * alone can't tell a 5-minute schedule apart from a daily one that's failed the same number
         * of times.
         *
         * @param lastSuccessAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastSuccessAt(OffsetDateTime lastSuccessAt) {
            this.lastSuccessAt = JsonField.ofNullable(lastSuccessAt);
            return this;
        }

        /**
         * When the next run is due. <code>None</code> means "due at the next poll" — the
         * scheduler's claim predicate is <code>(next_run_at IS NULL OR next_run_at &lt;= now())
         * </code>, so a freshly created or freshly re-scheduled query runs on the next tick rather
         * than waiting for something to compute an occurrence first. It stays <code>None</code>
         * until the first run: <code>scheduled_query_runner_job</code> is the only writer,
         * advancing it via <code>next_occurrence</code> after each attempt. A UI must therefore
         * read <code>None</code> as "imminent", never as "not scheduled".
         *
         * @param nextRunAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder nextRunAt(OffsetDateTime nextRunAt) {
            this.nextRunAt = JsonField.ofNullable(nextRunAt);
            return this;
        }

        /**
         * The service account this schedule runs as. Its token is what reaches Trino, so this — not
         * the query's <code>created_by</code> — is the identity OPA authorizes the run against (see
         * ADR-0041). <code>None</code> only ever describes a schedule that cannot currently run: a
         * pre-ADR-0041 row suspended by the migration and still awaiting an assignment, or one
         * whose account was removed. The DB mirrors exactly that (<code>
         * saved_queries_active_schedule_needs_service_account</code>), and <code>claim_due</code>
         * skips such rows, so an active schedule always has one.
         *
         * @param serviceAccountId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder serviceAccountId(UUID serviceAccountId) {
            this.serviceAccountId = JsonField.ofNullable(serviceAccountId);
            return this;
        }

        /**
         * While <code>true</code>, the poller's <code>claim_due</code> never claims this row, even
         * past its stored <code>next_run_at</code> — a schedule can be paused without losing its
         * cron or its run history.
         *
         * @param suspended the value
         * @return this builder
         */
        public Builder suspended(Boolean suspended) {
            this.suspended = suspended;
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
         * The {@code ScheduleState}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ScheduleState build() {
            Utils.checkRequired(alertOnFailure, "alert_on_failure");
            Utils.checkRequired(consecutiveFailures, "consecutive_failures");
            Utils.checkRequired(cron, "cron");
            Utils.checkRequired(suspended, "suspended");
            return new ScheduleState(this);
        }
    }

    /**
     * Parse {@code json} as {@code ScheduleState}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ScheduleState fromJson(String json) {
        return Utils.parse(json, ScheduleState.class);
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
