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
 * Per-org (or platform/unattributed bucket) aggregate posture tile.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class OrgPosture {
    @JsonProperty("best_risk_tier")
    private Integer bestRiskTier;

    @JsonProperty("critical")
    private Long critical;

    @JsonProperty("exposed_with_critical")
    private Long exposedWithCritical;

    @JsonProperty("fixable")
    private Long fixable;

    @JsonProperty("high")
    private Long high;

    @JsonProperty("images")
    private Long images;

    @JsonProperty("name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> name = JsonField.missing();

    @JsonProperty("no_policy")
    private Long noPolicy;

    @JsonProperty("organization_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> organizationId = JsonField.missing();

    @JsonProperty("platform")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> platform = JsonField.missing();

    @JsonProperty("slug")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> slug = JsonField.missing();

    @JsonProperty("stale_scans")
    private Long staleScans;

    @JsonProperty("workloads")
    private Long workloads;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private OrgPosture() {}

    private OrgPosture(Builder builder) {
        this.bestRiskTier = builder.bestRiskTier;
        this.critical = builder.critical;
        this.exposedWithCritical = builder.exposedWithCritical;
        this.fixable = builder.fixable;
        this.high = builder.high;
        this.images = builder.images;
        this.name = builder.name;
        this.noPolicy = builder.noPolicy;
        this.organizationId = builder.organizationId;
        this.platform = builder.platform;
        this.slug = builder.slug;
        this.staleScans = builder.staleScans;
        this.workloads = builder.workloads;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code OrgPosture}.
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
        builder.bestRiskTier = bestRiskTier;
        builder.critical = critical;
        builder.exposedWithCritical = exposedWithCritical;
        builder.fixable = fixable;
        builder.high = high;
        builder.images = images;
        builder.name = name;
        builder.noPolicy = noPolicy;
        builder.organizationId = organizationId;
        builder.platform = platform;
        builder.slug = slug;
        builder.staleScans = staleScans;
        builder.workloads = workloads;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code best_risk_tier} property.
     *
     * @return the value, never null
     */
    public Integer bestRiskTier() {
        return Utils.required(bestRiskTier, "best_risk_tier");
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
     * The {@code name} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> name() {
        return name.asOptional();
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
     * The {@code organization_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> organizationId() {
        return organizationId.asOptional();
    }

    /**
     * <code>true</code> for the platform bucket, <code>false</code> for unattributed, <code>None
     * </code> for a real organization.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> platform() {
        return platform.asOptional();
    }

    /**
     * The {@code slug} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> slug() {
        return slug.asOptional();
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
        OrgPosture that = (OrgPosture) o;
        return Objects.equals(bestRiskTier, that.bestRiskTier)
                && Objects.equals(critical, that.critical)
                && Objects.equals(exposedWithCritical, that.exposedWithCritical)
                && Objects.equals(fixable, that.fixable)
                && Objects.equals(high, that.high)
                && Objects.equals(images, that.images)
                && Objects.equals(name, that.name)
                && Objects.equals(noPolicy, that.noPolicy)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(platform, that.platform)
                && Objects.equals(slug, that.slug)
                && Objects.equals(staleScans, that.staleScans)
                && Objects.equals(workloads, that.workloads)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                bestRiskTier,
                critical,
                exposedWithCritical,
                fixable,
                high,
                images,
                name,
                noPolicy,
                organizationId,
                platform,
                slug,
                staleScans,
                workloads,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "OrgPosture{"
                + "bestRiskTier="
                + bestRiskTier
                + ", critical="
                + critical
                + ", exposedWithCritical="
                + exposedWithCritical
                + ", fixable="
                + fixable
                + ", high="
                + high
                + ", images="
                + images
                + ", name="
                + name
                + ", noPolicy="
                + noPolicy
                + ", organizationId="
                + organizationId
                + ", platform="
                + platform
                + ", slug="
                + slug
                + ", staleScans="
                + staleScans
                + ", workloads="
                + workloads
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link OrgPosture}. */
    public static final class Builder {
        private Integer bestRiskTier;
        private Long critical;
        private Long exposedWithCritical;
        private Long fixable;
        private Long high;
        private Long images;
        private JsonField<String> name = JsonField.missing();
        private Long noPolicy;
        private JsonField<UUID> organizationId = JsonField.missing();
        private JsonField<Boolean> platform = JsonField.missing();
        private JsonField<String> slug = JsonField.missing();
        private Long staleScans;
        private Long workloads;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code best_risk_tier} property.
         *
         * @param bestRiskTier the value
         * @return this builder
         */
        public Builder bestRiskTier(Integer bestRiskTier) {
            this.bestRiskTier = bestRiskTier;
            return this;
        }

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
         * The {@code name} property.
         *
         * @param name the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder name(String name) {
            this.name = JsonField.ofNullable(name);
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
         * The {@code organization_id} property.
         *
         * @param organizationId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder organizationId(UUID organizationId) {
            this.organizationId = JsonField.ofNullable(organizationId);
            return this;
        }

        /**
         * <code>true</code> for the platform bucket, <code>false</code> for unattributed, <code>
         * None</code> for a real organization.
         *
         * @param platform the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder platform(Boolean platform) {
            this.platform = JsonField.ofNullable(platform);
            return this;
        }

        /**
         * The {@code slug} property.
         *
         * @param slug the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder slug(String slug) {
            this.slug = JsonField.ofNullable(slug);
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
         * The {@code OrgPosture}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public OrgPosture build() {
            Utils.checkRequired(bestRiskTier, "best_risk_tier");
            Utils.checkRequired(critical, "critical");
            Utils.checkRequired(exposedWithCritical, "exposed_with_critical");
            Utils.checkRequired(fixable, "fixable");
            Utils.checkRequired(high, "high");
            Utils.checkRequired(images, "images");
            Utils.checkRequired(noPolicy, "no_policy");
            Utils.checkRequired(staleScans, "stale_scans");
            Utils.checkRequired(workloads, "workloads");
            return new OrgPosture(this);
        }
    }

    /**
     * Parse {@code json} as {@code OrgPosture}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static OrgPosture fromJson(String json) {
        return Utils.parse(json, OrgPosture.class);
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
