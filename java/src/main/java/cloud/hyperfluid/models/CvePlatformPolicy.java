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

/**
 * Platform-wide switches (cockpit).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CvePlatformPolicy {
    @JsonProperty("enforcement_enabled")
    private Boolean enforcementEnabled;

    @JsonProperty("internal_registry_requires_scan")
    private Boolean internalRegistryRequiresScan;

    @JsonProperty("max_enforcements_per_hour")
    private Integer maxEnforcementsPerHour;

    @JsonProperty("preset")
    private CvePolicyPreset preset;

    @JsonProperty("updated_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> updatedAt = JsonField.missing();

    @JsonProperty("updated_by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> updatedBy = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CvePlatformPolicy() {}

    private CvePlatformPolicy(Builder builder) {
        this.enforcementEnabled = builder.enforcementEnabled;
        this.internalRegistryRequiresScan = builder.internalRegistryRequiresScan;
        this.maxEnforcementsPerHour = builder.maxEnforcementsPerHour;
        this.preset = builder.preset;
        this.updatedAt = builder.updatedAt;
        this.updatedBy = builder.updatedBy;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CvePlatformPolicy}.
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
        builder.enforcementEnabled = enforcementEnabled;
        builder.internalRegistryRequiresScan = internalRegistryRequiresScan;
        builder.maxEnforcementsPerHour = maxEnforcementsPerHour;
        builder.preset = preset;
        builder.updatedAt = updatedAt;
        builder.updatedBy = updatedBy;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Off: every rule acts at most as <code>warn</code> (global dry run).
     *
     * @return the value, never null
     */
    public Boolean enforcementEnabled() {
        return Utils.required(enforcementEnabled, "enforcement_enabled");
    }

    /**
     * "No run without scan" for images of a Hyperfluid registry.
     *
     * @return the value, never null
     */
    public Boolean internalRegistryRequiresScan() {
        return Utils.required(internalRegistryRequiresScan, "internal_registry_requires_scan");
    }

    /**
     * Circuit breaker: quarantines applied in the last hour beyond this are suppressed and the
     * platform is alerted.
     *
     * @return the value, never null
     */
    public Integer maxEnforcementsPerHour() {
        return Utils.required(maxEnforcementsPerHour, "max_enforcements_per_hour");
    }

    /**
     * The {@code preset} property.
     *
     * @return the value, never null
     */
    public CvePolicyPreset preset() {
        return Utils.required(preset, "preset");
    }

    /**
     * The {@code updated_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> updatedAt() {
        return updatedAt.asOptional();
    }

    /**
     * The {@code updated_by} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> updatedBy() {
        return updatedBy.asOptional();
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
        CvePlatformPolicy that = (CvePlatformPolicy) o;
        return Objects.equals(enforcementEnabled, that.enforcementEnabled)
                && Objects.equals(internalRegistryRequiresScan, that.internalRegistryRequiresScan)
                && Objects.equals(maxEnforcementsPerHour, that.maxEnforcementsPerHour)
                && Objects.equals(preset, that.preset)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(updatedBy, that.updatedBy)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                enforcementEnabled,
                internalRegistryRequiresScan,
                maxEnforcementsPerHour,
                preset,
                updatedAt,
                updatedBy,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CvePlatformPolicy{"
                + "enforcementEnabled="
                + enforcementEnabled
                + ", internalRegistryRequiresScan="
                + internalRegistryRequiresScan
                + ", maxEnforcementsPerHour="
                + maxEnforcementsPerHour
                + ", preset="
                + preset
                + ", updatedAt="
                + updatedAt
                + ", updatedBy="
                + updatedBy
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CvePlatformPolicy}. */
    public static final class Builder {
        private Boolean enforcementEnabled;
        private Boolean internalRegistryRequiresScan;
        private Integer maxEnforcementsPerHour;
        private CvePolicyPreset preset;
        private JsonField<OffsetDateTime> updatedAt = JsonField.missing();
        private JsonField<String> updatedBy = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Off: every rule acts at most as <code>warn</code> (global dry run).
         *
         * @param enforcementEnabled the value
         * @return this builder
         */
        public Builder enforcementEnabled(Boolean enforcementEnabled) {
            this.enforcementEnabled = enforcementEnabled;
            return this;
        }

        /**
         * "No run without scan" for images of a Hyperfluid registry.
         *
         * @param internalRegistryRequiresScan the value
         * @return this builder
         */
        public Builder internalRegistryRequiresScan(Boolean internalRegistryRequiresScan) {
            this.internalRegistryRequiresScan = internalRegistryRequiresScan;
            return this;
        }

        /**
         * Circuit breaker: quarantines applied in the last hour beyond this are suppressed and the
         * platform is alerted.
         *
         * @param maxEnforcementsPerHour the value
         * @return this builder
         */
        public Builder maxEnforcementsPerHour(Integer maxEnforcementsPerHour) {
            this.maxEnforcementsPerHour = maxEnforcementsPerHour;
            return this;
        }

        /**
         * The {@code preset} property.
         *
         * @param preset the value
         * @return this builder
         */
        public Builder preset(CvePolicyPreset preset) {
            this.preset = preset;
            return this;
        }

        /**
         * The {@code updated_at} property.
         *
         * @param updatedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = JsonField.ofNullable(updatedAt);
            return this;
        }

        /**
         * The {@code updated_by} property.
         *
         * @param updatedBy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder updatedBy(String updatedBy) {
            this.updatedBy = JsonField.ofNullable(updatedBy);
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
         * The {@code CvePlatformPolicy}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CvePlatformPolicy build() {
            Utils.checkRequired(enforcementEnabled, "enforcement_enabled");
            Utils.checkRequired(internalRegistryRequiresScan, "internal_registry_requires_scan");
            Utils.checkRequired(maxEnforcementsPerHour, "max_enforcements_per_hour");
            Utils.checkRequired(preset, "preset");
            return new CvePlatformPolicy(this);
        }
    }

    /**
     * Parse {@code json} as {@code CvePlatformPolicy}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CvePlatformPolicy fromJson(String json) {
        return Utils.parse(json, CvePlatformPolicy.class);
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
