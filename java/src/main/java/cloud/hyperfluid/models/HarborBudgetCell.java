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
 * One harbor budget cell, with the organization's limit at the same level.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class HarborBudgetCell {
    @JsonProperty("backend")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> backend = JsonField.missing();

    @JsonProperty("budget")
    private Long budget;

    @JsonProperty("clipped")
    private Boolean clipped;

    @JsonProperty("effective")
    private Long effective;

    @JsonProperty("key")
    private String key;

    @JsonProperty("organization_limit")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> organizationLimit = JsonField.missing();

    @JsonProperty("over_limit")
    private Boolean overLimit;

    @JsonProperty("product")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<VolumeProduct> product = JsonField.missing();

    @JsonProperty("scope")
    private StorageLimitScope scope;

    @JsonProperty("status")
    private QuotaStatus status;

    @JsonProperty("usage")
    private Long usage;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private HarborBudgetCell() {}

    private HarborBudgetCell(Builder builder) {
        this.backend = builder.backend;
        this.budget = builder.budget;
        this.clipped = builder.clipped;
        this.effective = builder.effective;
        this.key = builder.key;
        this.organizationLimit = builder.organizationLimit;
        this.overLimit = builder.overLimit;
        this.product = builder.product;
        this.scope = builder.scope;
        this.status = builder.status;
        this.usage = builder.usage;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code HarborBudgetCell}.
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
        builder.budget = budget;
        builder.clipped = clipped;
        builder.effective = effective;
        builder.key = key;
        builder.organizationLimit = organizationLimit;
        builder.overLimit = overLimit;
        builder.product = product;
        builder.scope = scope;
        builder.status = status;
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
     * The budget, GiB, <code>-1</code> = unlimited.
     *
     * @return the value, never null
     */
    public Long budget() {
        return Utils.required(budget, "budget");
    }

    /**
     * The organization's limit is the tighter one, so it clips the budget (an org limit lowered
     * below a budget never rewrites the budget).
     *
     * @return the value, never null
     */
    public Boolean clipped() {
        return Utils.required(clipped, "clipped");
    }

    /**
     * <code>min(budget, organization limit)</code>: what actually bounds the harbor at this level.
     * <code>-1</code> = unlimited.
     *
     * @return the value, never null
     */
    public Long effective() {
        return Utils.required(effective, "effective");
    }

    /**
     * <code>total_gb</code>, <code>by_backend.&lt;backend&gt;</code> or <code>
     * by_product.&lt;Product&gt;</code>.
     *
     * @return the value, never null
     */
    public String key() {
        return Utils.required(key, "key");
    }

    /**
     * The organization's effective limit at the same level, when it has one (<code>-1</code> =
     * unlimited). <code>total_gb</code> has none: it counts Kafka, which <code>max_storage_gb
     * </code> does not, so the two are not compared.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> organizationLimit() {
        return organizationLimit.asOptional();
    }

    /**
     * The {@code over_limit} property.
     *
     * @return the value, never null
     */
    public Boolean overLimit() {
        return Utils.required(overLimit, "over_limit");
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
     * GiB the harbor holds at this level.
     *
     * @return the value, never null
     */
    public Long usage() {
        return Utils.required(usage, "usage");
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
        HarborBudgetCell that = (HarborBudgetCell) o;
        return Objects.equals(backend, that.backend)
                && Objects.equals(budget, that.budget)
                && Objects.equals(clipped, that.clipped)
                && Objects.equals(effective, that.effective)
                && Objects.equals(key, that.key)
                && Objects.equals(organizationLimit, that.organizationLimit)
                && Objects.equals(overLimit, that.overLimit)
                && Objects.equals(product, that.product)
                && Objects.equals(scope, that.scope)
                && Objects.equals(status, that.status)
                && Objects.equals(usage, that.usage)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                backend,
                budget,
                clipped,
                effective,
                key,
                organizationLimit,
                overLimit,
                product,
                scope,
                status,
                usage,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "HarborBudgetCell{"
                + "backend="
                + backend
                + ", budget="
                + budget
                + ", clipped="
                + clipped
                + ", effective="
                + effective
                + ", key="
                + key
                + ", organizationLimit="
                + organizationLimit
                + ", overLimit="
                + overLimit
                + ", product="
                + product
                + ", scope="
                + scope
                + ", status="
                + status
                + ", usage="
                + usage
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link HarborBudgetCell}. */
    public static final class Builder {
        private JsonField<String> backend = JsonField.missing();
        private Long budget;
        private Boolean clipped;
        private Long effective;
        private String key;
        private JsonField<Long> organizationLimit = JsonField.missing();
        private Boolean overLimit;
        private JsonField<VolumeProduct> product = JsonField.missing();
        private StorageLimitScope scope;
        private QuotaStatus status;
        private Long usage;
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
         * The budget, GiB, <code>-1</code> = unlimited.
         *
         * @param budget the value
         * @return this builder
         */
        public Builder budget(Long budget) {
            this.budget = budget;
            return this;
        }

        /**
         * The organization's limit is the tighter one, so it clips the budget (an org limit lowered
         * below a budget never rewrites the budget).
         *
         * @param clipped the value
         * @return this builder
         */
        public Builder clipped(Boolean clipped) {
            this.clipped = clipped;
            return this;
        }

        /**
         * <code>min(budget, organization limit)</code>: what actually bounds the harbor at this
         * level. <code>-1</code> = unlimited.
         *
         * @param effective the value
         * @return this builder
         */
        public Builder effective(Long effective) {
            this.effective = effective;
            return this;
        }

        /**
         * <code>total_gb</code>, <code>by_backend.&lt;backend&gt;</code> or <code>
         * by_product.&lt;Product&gt;</code>.
         *
         * @param key the value
         * @return this builder
         */
        public Builder key(String key) {
            this.key = key;
            return this;
        }

        /**
         * The organization's effective limit at the same level, when it has one (<code>-1</code> =
         * unlimited). <code>total_gb</code> has none: it counts Kafka, which <code>max_storage_gb
         * </code> does not, so the two are not compared.
         *
         * @param organizationLimit the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder organizationLimit(Long organizationLimit) {
            this.organizationLimit = JsonField.ofNullable(organizationLimit);
            return this;
        }

        /**
         * The {@code over_limit} property.
         *
         * @param overLimit the value
         * @return this builder
         */
        public Builder overLimit(Boolean overLimit) {
            this.overLimit = overLimit;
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
         * GiB the harbor holds at this level.
         *
         * @param usage the value
         * @return this builder
         */
        public Builder usage(Long usage) {
            this.usage = usage;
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
         * The {@code HarborBudgetCell}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public HarborBudgetCell build() {
            Utils.checkRequired(budget, "budget");
            Utils.checkRequired(clipped, "clipped");
            Utils.checkRequired(effective, "effective");
            Utils.checkRequired(key, "key");
            Utils.checkRequired(overLimit, "over_limit");
            Utils.checkRequired(scope, "scope");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(usage, "usage");
            return new HarborBudgetCell(this);
        }
    }

    /**
     * Parse {@code json} as {@code HarborBudgetCell}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static HarborBudgetCell fromJson(String json) {
        return Utils.parse(json, HarborBudgetCell.class);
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
