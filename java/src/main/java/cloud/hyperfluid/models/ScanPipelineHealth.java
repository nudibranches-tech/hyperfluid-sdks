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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * The pipeline's own health, independent of any single scan's outcome — see [<code>
 * crate::hf_console::domain::workload_security::risk::pipeline_health</code>].
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ScanPipelineHealth {
    @JsonProperty("broken")
    private Boolean broken;

    @JsonProperty("degraded")
    private Boolean degraded;

    @JsonProperty("disabled")
    private Boolean disabled;

    @JsonProperty("failed")
    private Long failed;

    @JsonProperty("inflight")
    private Long inflight;

    @JsonProperty("inventory_age_seconds")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> inventoryAgeSeconds = JsonField.missing();

    @JsonProperty("oldest_success_age_seconds")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> oldestSuccessAgeSeconds = JsonField.missing();

    @JsonProperty("reasons")
    private List<String> reasons;

    @JsonProperty("trivy_db_age_hours")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> trivyDbAgeHours = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ScanPipelineHealth() {}

    private ScanPipelineHealth(Builder builder) {
        this.broken = builder.broken;
        this.degraded = builder.degraded;
        this.disabled = builder.disabled;
        this.failed = builder.failed;
        this.inflight = builder.inflight;
        this.inventoryAgeSeconds = builder.inventoryAgeSeconds;
        this.oldestSuccessAgeSeconds = builder.oldestSuccessAgeSeconds;
        this.reasons = Utils.copyList(builder.reasons);
        this.trivyDbAgeHours = builder.trivyDbAgeHours;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ScanPipelineHealth}.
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
        builder.broken = broken;
        builder.degraded = degraded;
        builder.disabled = disabled;
        builder.failed = failed;
        builder.inflight = inflight;
        builder.inventoryAgeSeconds = inventoryAgeSeconds;
        builder.oldestSuccessAgeSeconds = oldestSuccessAgeSeconds;
        builder.reasons = Utils.mutableList(reasons);
        builder.trivyDbAgeHours = trivyDbAgeHours;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The pipeline cannot be trusted at all right now (stale inventory, no successful scan far past
     * the interval while digests exist, or a dangerously outdated vulnerability database) — the UI
     * should show a blocking banner, not just a warning badge.
     *
     * @return the value, never null
     */
    public Boolean broken() {
        return Utils.required(broken, "broken");
    }

    /**
     * Degraded but still trustworthy (elevated failure rate, or a backed-up queue) — worth a
     * warning, not a blocking banner.
     *
     * @return the value, never null
     */
    public Boolean degraded() {
        return Utils.required(degraded, "degraded");
    }

    /**
     * <code>true</code> when <code>workload_security.enabled = false</code> (chart/config) — the
     * feature was deliberately switched off, so <code>broken</code>/<code>degraded</code> are
     * always <code>false</code> here too (a disabled feature is not a pipeline failure, and the
     * chart-gated vmalert rules key on <code>broken</code>/ <code>degraded</code>, so a disabled
     * deployment must not spuriously page).
     *
     * @return the value, never null
     */
    public Boolean disabled() {
        return Utils.required(disabled, "disabled");
    }

    /**
     * The {@code failed} property.
     *
     * @return the value, never null
     */
    public Long failed() {
        return Utils.required(failed, "failed");
    }

    /**
     * The {@code inflight} property.
     *
     * @return the value, never null
     */
    public Long inflight() {
        return Utils.required(inflight, "inflight");
    }

    /**
     * The {@code inventory_age_seconds} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> inventoryAgeSeconds() {
        return inventoryAgeSeconds.asOptional();
    }

    /**
     * The {@code oldest_success_age_seconds} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> oldestSuccessAgeSeconds() {
        return oldestSuccessAgeSeconds.asOptional();
    }

    /**
     * The {@code reasons} property.
     *
     * @return the value, never null
     */
    public List<String> reasons() {
        return Utils.required(reasons, "reasons");
    }

    /**
     * The {@code trivy_db_age_hours} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> trivyDbAgeHours() {
        return trivyDbAgeHours.asOptional();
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
        ScanPipelineHealth that = (ScanPipelineHealth) o;
        return Objects.equals(broken, that.broken)
                && Objects.equals(degraded, that.degraded)
                && Objects.equals(disabled, that.disabled)
                && Objects.equals(failed, that.failed)
                && Objects.equals(inflight, that.inflight)
                && Objects.equals(inventoryAgeSeconds, that.inventoryAgeSeconds)
                && Objects.equals(oldestSuccessAgeSeconds, that.oldestSuccessAgeSeconds)
                && Objects.equals(reasons, that.reasons)
                && Objects.equals(trivyDbAgeHours, that.trivyDbAgeHours)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                broken,
                degraded,
                disabled,
                failed,
                inflight,
                inventoryAgeSeconds,
                oldestSuccessAgeSeconds,
                reasons,
                trivyDbAgeHours,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ScanPipelineHealth{"
                + "broken="
                + broken
                + ", degraded="
                + degraded
                + ", disabled="
                + disabled
                + ", failed="
                + failed
                + ", inflight="
                + inflight
                + ", inventoryAgeSeconds="
                + inventoryAgeSeconds
                + ", oldestSuccessAgeSeconds="
                + oldestSuccessAgeSeconds
                + ", reasons="
                + reasons
                + ", trivyDbAgeHours="
                + trivyDbAgeHours
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ScanPipelineHealth}. */
    public static final class Builder {
        private Boolean broken;
        private Boolean degraded;
        private Boolean disabled;
        private Long failed;
        private Long inflight;
        private JsonField<Long> inventoryAgeSeconds = JsonField.missing();
        private JsonField<Long> oldestSuccessAgeSeconds = JsonField.missing();
        private List<String> reasons;
        private JsonField<Long> trivyDbAgeHours = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The pipeline cannot be trusted at all right now (stale inventory, no successful scan far
         * past the interval while digests exist, or a dangerously outdated vulnerability database)
         * — the UI should show a blocking banner, not just a warning badge.
         *
         * @param broken the value
         * @return this builder
         */
        public Builder broken(Boolean broken) {
            this.broken = broken;
            return this;
        }

        /**
         * Degraded but still trustworthy (elevated failure rate, or a backed-up queue) — worth a
         * warning, not a blocking banner.
         *
         * @param degraded the value
         * @return this builder
         */
        public Builder degraded(Boolean degraded) {
            this.degraded = degraded;
            return this;
        }

        /**
         * <code>true</code> when <code>workload_security.enabled = false</code> (chart/config) —
         * the feature was deliberately switched off, so <code>broken</code>/<code>degraded</code>
         * are always <code>false</code> here too (a disabled feature is not a pipeline failure, and
         * the chart-gated vmalert rules key on <code>broken</code>/ <code>degraded</code>, so a
         * disabled deployment must not spuriously page).
         *
         * @param disabled the value
         * @return this builder
         */
        public Builder disabled(Boolean disabled) {
            this.disabled = disabled;
            return this;
        }

        /**
         * The {@code failed} property.
         *
         * @param failed the value
         * @return this builder
         */
        public Builder failed(Long failed) {
            this.failed = failed;
            return this;
        }

        /**
         * The {@code inflight} property.
         *
         * @param inflight the value
         * @return this builder
         */
        public Builder inflight(Long inflight) {
            this.inflight = inflight;
            return this;
        }

        /**
         * The {@code inventory_age_seconds} property.
         *
         * @param inventoryAgeSeconds the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder inventoryAgeSeconds(Long inventoryAgeSeconds) {
            this.inventoryAgeSeconds = JsonField.ofNullable(inventoryAgeSeconds);
            return this;
        }

        /**
         * The {@code oldest_success_age_seconds} property.
         *
         * @param oldestSuccessAgeSeconds the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder oldestSuccessAgeSeconds(Long oldestSuccessAgeSeconds) {
            this.oldestSuccessAgeSeconds = JsonField.ofNullable(oldestSuccessAgeSeconds);
            return this;
        }

        /**
         * The {@code reasons} property.
         *
         * @param reasons the value
         * @return this builder
         */
        public Builder reasons(List<String> reasons) {
            this.reasons = Utils.mutableList(reasons);
            return this;
        }

        /**
         * Adds an item to {@code reasons}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addReasonsItem(String item) {
            if (this.reasons == null) {
                this.reasons = new ArrayList<>();
            }
            this.reasons.add(item);
            return this;
        }

        /**
         * The {@code trivy_db_age_hours} property.
         *
         * @param trivyDbAgeHours the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder trivyDbAgeHours(Long trivyDbAgeHours) {
            this.trivyDbAgeHours = JsonField.ofNullable(trivyDbAgeHours);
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
         * The {@code ScanPipelineHealth}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ScanPipelineHealth build() {
            Utils.checkRequired(broken, "broken");
            Utils.checkRequired(degraded, "degraded");
            Utils.checkRequired(disabled, "disabled");
            Utils.checkRequired(failed, "failed");
            Utils.checkRequired(inflight, "inflight");
            Utils.checkRequired(reasons, "reasons");
            return new ScanPipelineHealth(this);
        }
    }

    /**
     * Parse {@code json} as {@code ScanPipelineHealth}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ScanPipelineHealth fromJson(String json) {
        return Utils.parse(json, ScanPipelineHealth.class);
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
