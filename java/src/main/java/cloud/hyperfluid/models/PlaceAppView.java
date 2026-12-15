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
 * An app of a place as the page shows it: what is stored, and what its live read says.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PlaceAppView {
    @JsonProperty("active_runs")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> activeRuns = JsonField.missing();

    @JsonProperty("app_slug")
    private String appSlug;

    @JsonProperty("container_app_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> containerAppId = JsonField.missing();

    @JsonProperty("endpoint")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> endpoint = JsonField.missing();

    @JsonProperty("kind")
    private String kind;

    @JsonProperty("last_run_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> lastRunAt = JsonField.missing();

    @JsonProperty("last_success_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> lastSuccessAt = JsonField.missing();

    @JsonProperty("orphaned")
    private Boolean orphaned;

    @JsonProperty("part")
    private String part;

    @JsonProperty("schedule")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> schedule = JsonField.missing();

    @JsonProperty("status")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> status = JsonField.missing();

    @JsonProperty("suspended")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> suspended = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PlaceAppView() {}

    private PlaceAppView(Builder builder) {
        this.activeRuns = builder.activeRuns;
        this.appSlug = builder.appSlug;
        this.containerAppId = builder.containerAppId;
        this.endpoint = builder.endpoint;
        this.kind = builder.kind;
        this.lastRunAt = builder.lastRunAt;
        this.lastSuccessAt = builder.lastSuccessAt;
        this.orphaned = builder.orphaned;
        this.part = builder.part;
        this.schedule = builder.schedule;
        this.status = builder.status;
        this.suspended = builder.suspended;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PlaceAppView}.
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
        builder.activeRuns = activeRuns;
        builder.appSlug = appSlug;
        builder.containerAppId = containerAppId;
        builder.endpoint = endpoint;
        builder.kind = kind;
        builder.lastRunAt = lastRunAt;
        builder.lastSuccessAt = lastSuccessAt;
        builder.orphaned = orphaned;
        builder.part = part;
        builder.schedule = schedule;
        builder.status = status;
        builder.suspended = suspended;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * A <code>job</code> app: the runs going right now.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> activeRuns() {
        return activeRuns.asOptional();
    }

    /**
     * The {@code app_slug} property.
     *
     * @return the value, never null
     */
    public String appSlug() {
        return Utils.required(appSlug, "app_slug");
    }

    /**
     * The {@code container_app_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> containerAppId() {
        return containerAppId.asOptional();
    }

    /**
     * The {@code endpoint} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> endpoint() {
        return endpoint.asOptional();
    }

    /**
     * <code>web</code>, <code>service</code> or <code>job</code>.
     *
     * @return the value, never null
     */
    public String kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * A <code>job</code> app: when it last started a run (RFC 3339); absent before the first.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> lastRunAt() {
        return lastRunAt.asOptional();
    }

    /**
     * A <code>job</code> app: when a run last succeeded (RFC 3339); absent until one has.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> lastSuccessAt() {
        return lastSuccessAt.asOptional();
    }

    /**
     * The app of a part the pinned release no longer has: it still runs, Yggdrasil never deletes
     * it, a person removes it.
     *
     * @return the value, never null
     */
    public Boolean orphaned() {
        return Utils.required(orphaned, "orphaned");
    }

    /**
     * The {@code part} property.
     *
     * @return the value, never null
     */
    public String part() {
        return Utils.required(part, "part");
    }

    /**
     * A <code>job</code> app: when it runs (its cron expression, read in UTC), as read from the
     * app.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> schedule() {
        return schedule.asOptional();
    }

    /**
     * <code>ready</code>, <code>starting</code>, <code>missing</code>, <code>unreadable</code>;
     * absent when the app was not read. A <code>job</code> app is <code>ready</code> once its
     * CronJob is in place (suspended or not), whatever its last run did.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> status() {
        return status.asOptional();
    }

    /**
     * A <code>job</code> app: no run starts on its own (every Preview's job is suspended: draft
     * code never runs on a schedule by itself).
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> suspended() {
        return suspended.asOptional();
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
        PlaceAppView that = (PlaceAppView) o;
        return Objects.equals(activeRuns, that.activeRuns)
                && Objects.equals(appSlug, that.appSlug)
                && Objects.equals(containerAppId, that.containerAppId)
                && Objects.equals(endpoint, that.endpoint)
                && Objects.equals(kind, that.kind)
                && Objects.equals(lastRunAt, that.lastRunAt)
                && Objects.equals(lastSuccessAt, that.lastSuccessAt)
                && Objects.equals(orphaned, that.orphaned)
                && Objects.equals(part, that.part)
                && Objects.equals(schedule, that.schedule)
                && Objects.equals(status, that.status)
                && Objects.equals(suspended, that.suspended)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                activeRuns,
                appSlug,
                containerAppId,
                endpoint,
                kind,
                lastRunAt,
                lastSuccessAt,
                orphaned,
                part,
                schedule,
                status,
                suspended,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "PlaceAppView{"
                + "activeRuns="
                + activeRuns
                + ", appSlug="
                + appSlug
                + ", containerAppId="
                + containerAppId
                + ", endpoint="
                + endpoint
                + ", kind="
                + kind
                + ", lastRunAt="
                + lastRunAt
                + ", lastSuccessAt="
                + lastSuccessAt
                + ", orphaned="
                + orphaned
                + ", part="
                + part
                + ", schedule="
                + schedule
                + ", status="
                + status
                + ", suspended="
                + suspended
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PlaceAppView}. */
    public static final class Builder {
        private JsonField<Integer> activeRuns = JsonField.missing();
        private String appSlug;
        private JsonField<UUID> containerAppId = JsonField.missing();
        private JsonField<String> endpoint = JsonField.missing();
        private String kind;
        private JsonField<String> lastRunAt = JsonField.missing();
        private JsonField<String> lastSuccessAt = JsonField.missing();
        private Boolean orphaned;
        private String part;
        private JsonField<String> schedule = JsonField.missing();
        private JsonField<String> status = JsonField.missing();
        private JsonField<Boolean> suspended = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * A <code>job</code> app: the runs going right now.
         *
         * @param activeRuns the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder activeRuns(Integer activeRuns) {
            this.activeRuns = JsonField.ofNullable(activeRuns);
            return this;
        }

        /**
         * The {@code app_slug} property.
         *
         * @param appSlug the value
         * @return this builder
         */
        public Builder appSlug(String appSlug) {
            this.appSlug = appSlug;
            return this;
        }

        /**
         * The {@code container_app_id} property.
         *
         * @param containerAppId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder containerAppId(UUID containerAppId) {
            this.containerAppId = JsonField.ofNullable(containerAppId);
            return this;
        }

        /**
         * The {@code endpoint} property.
         *
         * @param endpoint the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder endpoint(String endpoint) {
            this.endpoint = JsonField.ofNullable(endpoint);
            return this;
        }

        /**
         * <code>web</code>, <code>service</code> or <code>job</code>.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(String kind) {
            this.kind = kind;
            return this;
        }

        /**
         * A <code>job</code> app: when it last started a run (RFC 3339); absent before the first.
         *
         * @param lastRunAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastRunAt(String lastRunAt) {
            this.lastRunAt = JsonField.ofNullable(lastRunAt);
            return this;
        }

        /**
         * A <code>job</code> app: when a run last succeeded (RFC 3339); absent until one has.
         *
         * @param lastSuccessAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastSuccessAt(String lastSuccessAt) {
            this.lastSuccessAt = JsonField.ofNullable(lastSuccessAt);
            return this;
        }

        /**
         * The app of a part the pinned release no longer has: it still runs, Yggdrasil never
         * deletes it, a person removes it.
         *
         * @param orphaned the value
         * @return this builder
         */
        public Builder orphaned(Boolean orphaned) {
            this.orphaned = orphaned;
            return this;
        }

        /**
         * The {@code part} property.
         *
         * @param part the value
         * @return this builder
         */
        public Builder part(String part) {
            this.part = part;
            return this;
        }

        /**
         * A <code>job</code> app: when it runs (its cron expression, read in UTC), as read from the
         * app.
         *
         * @param schedule the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder schedule(String schedule) {
            this.schedule = JsonField.ofNullable(schedule);
            return this;
        }

        /**
         * <code>ready</code>, <code>starting</code>, <code>missing</code>, <code>unreadable</code>;
         * absent when the app was not read. A <code>job</code> app is <code>ready</code> once its
         * CronJob is in place (suspended or not), whatever its last run did.
         *
         * @param status the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder status(String status) {
            this.status = JsonField.ofNullable(status);
            return this;
        }

        /**
         * A <code>job</code> app: no run starts on its own (every Preview's job is suspended: draft
         * code never runs on a schedule by itself).
         *
         * @param suspended the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder suspended(Boolean suspended) {
            this.suspended = JsonField.ofNullable(suspended);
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
         * The {@code PlaceAppView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PlaceAppView build() {
            Utils.checkRequired(appSlug, "app_slug");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(orphaned, "orphaned");
            Utils.checkRequired(part, "part");
            return new PlaceAppView(this);
        }
    }

    /**
     * Parse {@code json} as {@code PlaceAppView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PlaceAppView fromJson(String json) {
        return Utils.parse(json, PlaceAppView.class);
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
