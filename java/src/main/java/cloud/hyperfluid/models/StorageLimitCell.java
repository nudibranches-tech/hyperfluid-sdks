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

/**
 * One cell of the organization's limits.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class StorageLimitCell {
    @JsonProperty("backend")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> backend = JsonField.missing();

    @JsonProperty("effective")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> effective = JsonField.missing();

    @JsonProperty("inert")
    private Boolean inert;

    @JsonProperty("key")
    private String key;

    @JsonProperty("over_limit")
    private Boolean overLimit;

    @JsonProperty("override_limit")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> overrideLimit = JsonField.missing();

    @JsonProperty("plan")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> plan = JsonField.missing();

    @JsonProperty("product")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<VolumeProduct> product = JsonField.missing();

    @JsonProperty("scope")
    private StorageLimitScope scope;

    @JsonProperty("status")
    private QuotaStatus status;

    @JsonProperty("unit")
    private String unit;

    @JsonProperty("usage")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> usage = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private StorageLimitCell() {}

    private StorageLimitCell(Builder builder) {
        this.backend = builder.backend;
        this.effective = builder.effective;
        this.inert = builder.inert;
        this.key = builder.key;
        this.overLimit = builder.overLimit;
        this.overrideLimit = builder.overrideLimit;
        this.plan = builder.plan;
        this.product = builder.product;
        this.scope = builder.scope;
        this.status = builder.status;
        this.unit = builder.unit;
        this.usage = builder.usage;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code StorageLimitCell}.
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
        builder.backend = backend;
        builder.effective = effective;
        builder.inert = inert;
        builder.key = key;
        builder.overLimit = overLimit;
        builder.overrideLimit = overrideLimit;
        builder.plan = plan;
        builder.product = product;
        builder.scope = scope;
        builder.status = status;
        builder.unit = unit;
        builder.usage = usage;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code backend} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> backend() {
        return backend.asOptional();
    }

    /**
     * What applies, <code>-1</code> = unlimited. Absent: no limit at this cell.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> effective() {
        return effective.asOptional();
    }

    /**
     * The key names a backend this cluster does not have: the limit is inert (a plan is
     * platform-wide, so this is legal, just worth a look).
     *
     * @return the value, never null
     */
    public Boolean inert() {
        return Utils.required(inert, "inert");
    }

    /**
     * The key in <code>storage_limits</code>, e.g. <code>by_backend.ceph-block</code>.
     *
     * @return the value, never null
     */
    public String key() {
        return Utils.required(key, "key");
    }

    /**
     * Usage is above the effective limit (a limit lowered below what is in use). Nothing is
     * deleted; the cell just cannot grow.
     *
     * @return the value, never null
     */
    public Boolean overLimit() {
        return Utils.required(overLimit, "over_limit");
    }

    /**
     * The organization's override, <code>-1</code> = unlimited. Absent: none, or the view carries
     * no plan provenance.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> overrideLimit() {
        return overrideLimit.asOptional();
    }

    /**
     * The plan's value, <code>-1</code> = unlimited. Absent: the plan sets none, or the view
     * carries no plan provenance.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> plan() {
        return plan.asOptional();
    }

    /**
     * The {@code product} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<VolumeProduct> product() {
        return product.asOptional();
    }

    /**
     * The {@code scope} property.
     *
     * @return the value, never null
     */
    public StorageLimitScope scope() {
        return Utils.required(scope, "scope");
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public QuotaStatus status() {
        return Utils.required(status, "status");
    }

    /**
     * <code>GiB</code> or <code>volumes</code>.
     *
     * @return the value, never null
     */
    public String unit() {
        return Utils.required(unit, "unit");
    }

    /**
     * What is in use at this cell. Absent for <code>max_volume_gb</code> (a per-volume ceiling has
     * no running total).
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> usage() {
        return usage.asOptional();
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
        StorageLimitCell that = (StorageLimitCell) o;
        return Objects.equals(backend, that.backend)
                && Objects.equals(effective, that.effective)
                && Objects.equals(inert, that.inert)
                && Objects.equals(key, that.key)
                && Objects.equals(overLimit, that.overLimit)
                && Objects.equals(overrideLimit, that.overrideLimit)
                && Objects.equals(plan, that.plan)
                && Objects.equals(product, that.product)
                && Objects.equals(scope, that.scope)
                && Objects.equals(status, that.status)
                && Objects.equals(unit, that.unit)
                && Objects.equals(usage, that.usage)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                backend,
                effective,
                inert,
                key,
                overLimit,
                overrideLimit,
                plan,
                product,
                scope,
                status,
                unit,
                usage,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "StorageLimitCell{"
                + "backend="
                + backend
                + ", effective="
                + effective
                + ", inert="
                + inert
                + ", key="
                + key
                + ", overLimit="
                + overLimit
                + ", overrideLimit="
                + overrideLimit
                + ", plan="
                + plan
                + ", product="
                + product
                + ", scope="
                + scope
                + ", status="
                + status
                + ", unit="
                + unit
                + ", usage="
                + usage
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link StorageLimitCell}. */
    public static final class Builder {
        private JsonField<String> backend = JsonField.missing();
        private JsonField<Long> effective = JsonField.missing();
        private Boolean inert;
        private String key;
        private Boolean overLimit;
        private JsonField<Long> overrideLimit = JsonField.missing();
        private JsonField<Long> plan = JsonField.missing();
        private JsonField<VolumeProduct> product = JsonField.missing();
        private StorageLimitScope scope;
        private QuotaStatus status;
        private String unit;
        private JsonField<Long> usage = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code backend} property.
         *
         * @param backend the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder backend(String backend) {
            this.backend = JsonField.ofNullable(backend);
            return this;
        }

        /**
         * What applies, <code>-1</code> = unlimited. Absent: no limit at this cell.
         *
         * @param effective the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder effective(Long effective) {
            this.effective = JsonField.ofNullable(effective);
            return this;
        }

        /**
         * The key names a backend this cluster does not have: the limit is inert (a plan is
         * platform-wide, so this is legal, just worth a look).
         *
         * @param inert the value
         * @return this builder
         */
        public Builder inert(Boolean inert) {
            this.inert = inert;
            return this;
        }

        /**
         * The key in <code>storage_limits</code>, e.g. <code>by_backend.ceph-block</code>.
         *
         * @param key the value
         * @return this builder
         */
        public Builder key(String key) {
            this.key = key;
            return this;
        }

        /**
         * Usage is above the effective limit (a limit lowered below what is in use). Nothing is
         * deleted; the cell just cannot grow.
         *
         * @param overLimit the value
         * @return this builder
         */
        public Builder overLimit(Boolean overLimit) {
            this.overLimit = overLimit;
            return this;
        }

        /**
         * The organization's override, <code>-1</code> = unlimited. Absent: none, or the view
         * carries no plan provenance.
         *
         * @param overrideLimit the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder overrideLimit(Long overrideLimit) {
            this.overrideLimit = JsonField.ofNullable(overrideLimit);
            return this;
        }

        /**
         * The plan's value, <code>-1</code> = unlimited. Absent: the plan sets none, or the view
         * carries no plan provenance.
         *
         * @param plan the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder plan(Long plan) {
            this.plan = JsonField.ofNullable(plan);
            return this;
        }

        /**
         * The {@code product} property.
         *
         * @param product the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder product(VolumeProduct product) {
            this.product = JsonField.ofNullable(product);
            return this;
        }

        /**
         * The {@code scope} property.
         *
         * @param scope the value
         * @return this builder
         */
        public Builder scope(StorageLimitScope scope) {
            this.scope = scope;
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(QuotaStatus status) {
            this.status = status;
            return this;
        }

        /**
         * <code>GiB</code> or <code>volumes</code>.
         *
         * @param unit the value
         * @return this builder
         */
        public Builder unit(String unit) {
            this.unit = unit;
            return this;
        }

        /**
         * What is in use at this cell. Absent for <code>max_volume_gb</code> (a per-volume ceiling
         * has no running total).
         *
         * @param usage the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder usage(Long usage) {
            this.usage = JsonField.ofNullable(usage);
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
         * The {@code StorageLimitCell}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public StorageLimitCell build() {
            Utils.checkRequired(inert, "inert");
            Utils.checkRequired(key, "key");
            Utils.checkRequired(overLimit, "over_limit");
            Utils.checkRequired(scope, "scope");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(unit, "unit");
            return new StorageLimitCell(this);
        }
    }

    /**
     * Parse {@code json} as {@code StorageLimitCell}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static StorageLimitCell fromJson(String json) {
        return Utils.parse(json, StorageLimitCell.class);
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
