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
 * Per-harbor posture rollup within one [<code>OrganizationWorkloadView</code>] — the SAME field
 * shape as [<code>OrgPosture</code>]'s scan-derived counts, scoped one level narrower (harbor
 * instead of org/platform/unattributed).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class HarborPosture {
    @JsonProperty("critical")
    private Long critical;

    @JsonProperty("exposed_with_critical")
    private Long exposedWithCritical;

    @JsonProperty("fixable")
    private Long fixable;

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("harbor_slug")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> harborSlug = JsonField.missing();

    @JsonProperty("high")
    private Long high;

    @JsonProperty("images")
    private Long images;

    @JsonProperty("no_policy")
    private Long noPolicy;

    @JsonProperty("stale_scans")
    private Long staleScans;

    @JsonProperty("workloads")
    private Long workloads;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private HarborPosture() {}

    private HarborPosture(Builder builder) {
        this.critical = builder.critical;
        this.exposedWithCritical = builder.exposedWithCritical;
        this.fixable = builder.fixable;
        this.harborId = builder.harborId;
        this.harborSlug = builder.harborSlug;
        this.high = builder.high;
        this.images = builder.images;
        this.noPolicy = builder.noPolicy;
        this.staleScans = builder.staleScans;
        this.workloads = builder.workloads;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code HarborPosture}.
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
        builder.critical = critical;
        builder.exposedWithCritical = exposedWithCritical;
        builder.fixable = fixable;
        builder.harborId = harborId;
        builder.harborSlug = harborSlug;
        builder.high = high;
        builder.images = images;
        builder.noPolicy = noPolicy;
        builder.staleScans = staleScans;
        builder.workloads = workloads;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code critical} property.
     *
     * @return the value, never null
     */
    public Long critical() {
        return Utils.required(critical, "critical");
    }

    /**
     * The {@code exposed_with_critical} property.
     *
     * @return the value, never null
     */
    public Long exposedWithCritical() {
        return Utils.required(exposedWithCritical, "exposed_with_critical");
    }

    /**
     * The {@code fixable} property.
     *
     * @return the value, never null
     */
    public Long fixable() {
        return Utils.required(fixable, "fixable");
    }

    /**
     * The {@code harbor_id} property.
     *
     * @return the value, never null
     */
    public UUID harborId() {
        return Utils.required(harborId, "harbor_id");
    }

    /**
     * The {@code harbor_slug} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> harborSlug() {
        return harborSlug.asOptional();
    }

    /**
     * The {@code high} property.
     *
     * @return the value, never null
     */
    public Long high() {
        return Utils.required(high, "high");
    }

    /**
     * The {@code images} property.
     *
     * @return the value, never null
     */
    public Long images() {
        return Utils.required(images, "images");
    }

    /**
     * The {@code no_policy} property.
     *
     * @return the value, never null
     */
    public Long noPolicy() {
        return Utils.required(noPolicy, "no_policy");
    }

    /**
     * The {@code stale_scans} property.
     *
     * @return the value, never null
     */
    public Long staleScans() {
        return Utils.required(staleScans, "stale_scans");
    }

    /**
     * The {@code workloads} property.
     *
     * @return the value, never null
     */
    public Long workloads() {
        return Utils.required(workloads, "workloads");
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
        HarborPosture that = (HarborPosture) o;
        return Objects.equals(critical, that.critical)
                && Objects.equals(exposedWithCritical, that.exposedWithCritical)
                && Objects.equals(fixable, that.fixable)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(harborSlug, that.harborSlug)
                && Objects.equals(high, that.high)
                && Objects.equals(images, that.images)
                && Objects.equals(noPolicy, that.noPolicy)
                && Objects.equals(staleScans, that.staleScans)
                && Objects.equals(workloads, that.workloads)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                critical,
                exposedWithCritical,
                fixable,
                harborId,
                harborSlug,
                high,
                images,
                noPolicy,
                staleScans,
                workloads,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "HarborPosture{"
                + "critical="
                + critical
                + ", exposedWithCritical="
                + exposedWithCritical
                + ", fixable="
                + fixable
                + ", harborId="
                + harborId
                + ", harborSlug="
                + harborSlug
                + ", high="
                + high
                + ", images="
                + images
                + ", noPolicy="
                + noPolicy
                + ", staleScans="
                + staleScans
                + ", workloads="
                + workloads
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link HarborPosture}. */
    public static final class Builder {
        private Long critical;
        private Long exposedWithCritical;
        private Long fixable;
        private UUID harborId;
        private JsonField<String> harborSlug = JsonField.missing();
        private Long high;
        private Long images;
        private Long noPolicy;
        private Long staleScans;
        private Long workloads;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code critical} property.
         *
         * @param critical the value
         * @return this builder
         */
        public Builder critical(Long critical) {
            this.critical = critical;
            return this;
        }

        /**
         * The {@code exposed_with_critical} property.
         *
         * @param exposedWithCritical the value
         * @return this builder
         */
        public Builder exposedWithCritical(Long exposedWithCritical) {
            this.exposedWithCritical = exposedWithCritical;
            return this;
        }

        /**
         * The {@code fixable} property.
         *
         * @param fixable the value
         * @return this builder
         */
        public Builder fixable(Long fixable) {
            this.fixable = fixable;
            return this;
        }

        /**
         * The {@code harbor_id} property.
         *
         * @param harborId the value
         * @return this builder
         */
        public Builder harborId(UUID harborId) {
            this.harborId = harborId;
            return this;
        }

        /**
         * The {@code harbor_slug} property.
         *
         * @param harborSlug the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder harborSlug(String harborSlug) {
            this.harborSlug = JsonField.ofNullable(harborSlug);
            return this;
        }

        /**
         * The {@code high} property.
         *
         * @param high the value
         * @return this builder
         */
        public Builder high(Long high) {
            this.high = high;
            return this;
        }

        /**
         * The {@code images} property.
         *
         * @param images the value
         * @return this builder
         */
        public Builder images(Long images) {
            this.images = images;
            return this;
        }

        /**
         * The {@code no_policy} property.
         *
         * @param noPolicy the value
         * @return this builder
         */
        public Builder noPolicy(Long noPolicy) {
            this.noPolicy = noPolicy;
            return this;
        }

        /**
         * The {@code stale_scans} property.
         *
         * @param staleScans the value
         * @return this builder
         */
        public Builder staleScans(Long staleScans) {
            this.staleScans = staleScans;
            return this;
        }

        /**
         * The {@code workloads} property.
         *
         * @param workloads the value
         * @return this builder
         */
        public Builder workloads(Long workloads) {
            this.workloads = workloads;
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
         * The {@code HarborPosture}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public HarborPosture build() {
            Utils.checkRequired(critical, "critical");
            Utils.checkRequired(exposedWithCritical, "exposed_with_critical");
            Utils.checkRequired(fixable, "fixable");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(high, "high");
            Utils.checkRequired(images, "images");
            Utils.checkRequired(noPolicy, "no_policy");
            Utils.checkRequired(staleScans, "stale_scans");
            Utils.checkRequired(workloads, "workloads");
            return new HarborPosture(this);
        }
    }

    /**
     * Parse {@code json} as {@code HarborPosture}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static HarborPosture fromJson(String json) {
        return Utils.parse(json, HarborPosture.class);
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
