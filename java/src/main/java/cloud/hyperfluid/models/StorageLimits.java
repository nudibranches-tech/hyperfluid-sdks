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
 * Granular volume limits of an organization: on a plan (<code>quota_profiles.storage_limits</code>)
 * and, merged per key on top of it, in the org's <code>custom_limits.storage_limits</code>. GiB
 * values, <code>-1</code> = unlimited.
 *
 * <p>Backend keys are backend ids (DNS-1123 labels). A key naming no backend of this cluster is
 * inert: a plan is platform-wide. Product keys are the D5 product names; only [<code>
 * VolumeProduct::COUNTED</code>] products are accepted.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class StorageLimits {
    @JsonProperty("by_backend")
    private Map<String, Long> byBackend;

    @JsonProperty("by_backend_product")
    private Map<String, Map<String, Long>> byBackendProduct;

    @JsonProperty("by_product")
    private Map<String, Long> byProduct;

    @JsonProperty("max_volume_gb")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> maxVolumeGb = JsonField.missing();

    @JsonProperty("max_volumes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> maxVolumes = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private StorageLimits() {}

    private StorageLimits(Builder builder) {
        this.byBackend = Utils.copyMap(builder.byBackend);
        this.byBackendProduct = Utils.copyMap(builder.byBackendProduct);
        this.byProduct = Utils.copyMap(builder.byProduct);
        this.maxVolumeGb = builder.maxVolumeGb;
        this.maxVolumes = builder.maxVolumes;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code StorageLimits}.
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
        builder.byBackend = Utils.mutableMap(byBackend);
        builder.byBackendProduct = Utils.mutableMap(byBackendProduct);
        builder.byProduct = Utils.mutableMap(byProduct);
        builder.maxVolumeGb = maxVolumeGb;
        builder.maxVolumes = maxVolumes;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * GiB per backend id, every counted product together.
     *
     * @return the value, empty when unset
     */
    public Optional<Map<String, Long>> byBackend() {
        return Optional.ofNullable(byBackend);
    }

    /**
     * GiB per product on one backend: <code>{ backend: { product: GiB } }</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<Map<String, Map<String, Long>>> byBackendProduct() {
        return Optional.ofNullable(byBackendProduct);
    }

    /**
     * GiB per product, every backend together.
     *
     * @return the value, empty when unset
     */
    public Optional<Map<String, Long>> byProduct() {
        return Optional.ofNullable(byProduct);
    }

    /**
     * Largest single volume, in GiB (no instance/replica multiplier).
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> maxVolumeGb() {
        return maxVolumeGb.asOptional();
    }

    /**
     * Number of volumes (each instance, broker or per-replica claim counts).
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> maxVolumes() {
        return maxVolumes.asOptional();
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
        StorageLimits that = (StorageLimits) o;
        return Objects.equals(byBackend, that.byBackend)
                && Objects.equals(byBackendProduct, that.byBackendProduct)
                && Objects.equals(byProduct, that.byProduct)
                && Objects.equals(maxVolumeGb, that.maxVolumeGb)
                && Objects.equals(maxVolumes, that.maxVolumes)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                byBackend,
                byBackendProduct,
                byProduct,
                maxVolumeGb,
                maxVolumes,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "StorageLimits{"
                + "byBackend="
                + byBackend
                + ", byBackendProduct="
                + byBackendProduct
                + ", byProduct="
                + byProduct
                + ", maxVolumeGb="
                + maxVolumeGb
                + ", maxVolumes="
                + maxVolumes
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link StorageLimits}. */
    public static final class Builder {
        private Map<String, Long> byBackend;
        private Map<String, Map<String, Long>> byBackendProduct;
        private Map<String, Long> byProduct;
        private JsonField<Long> maxVolumeGb = JsonField.missing();
        private JsonField<Long> maxVolumes = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * GiB per backend id, every counted product together.
         *
         * @param byBackend the value
         * @return this builder
         */
        public Builder byBackend(Map<String, Long> byBackend) {
            this.byBackend = Utils.mutableMap(byBackend);
            return this;
        }

        /**
         * Puts an entry in {@code by_backend}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putByBackendItem(String key, Long item) {
            if (this.byBackend == null) {
                this.byBackend = new LinkedHashMap<>();
            }
            this.byBackend.put(key, item);
            return this;
        }

        /**
         * GiB per product on one backend: <code>{ backend: { product: GiB } }</code>.
         *
         * @param byBackendProduct the value
         * @return this builder
         */
        public Builder byBackendProduct(Map<String, Map<String, Long>> byBackendProduct) {
            this.byBackendProduct = Utils.mutableMap(byBackendProduct);
            return this;
        }

        /**
         * Puts an entry in {@code by_backend_product}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putByBackendProductItem(String key, Map<String, Long> item) {
            if (this.byBackendProduct == null) {
                this.byBackendProduct = new LinkedHashMap<>();
            }
            this.byBackendProduct.put(key, item);
            return this;
        }

        /**
         * GiB per product, every backend together.
         *
         * @param byProduct the value
         * @return this builder
         */
        public Builder byProduct(Map<String, Long> byProduct) {
            this.byProduct = Utils.mutableMap(byProduct);
            return this;
        }

        /**
         * Puts an entry in {@code by_product}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putByProductItem(String key, Long item) {
            if (this.byProduct == null) {
                this.byProduct = new LinkedHashMap<>();
            }
            this.byProduct.put(key, item);
            return this;
        }

        /**
         * Largest single volume, in GiB (no instance/replica multiplier).
         *
         * @param maxVolumeGb the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder maxVolumeGb(Long maxVolumeGb) {
            this.maxVolumeGb = JsonField.ofNullable(maxVolumeGb);
            return this;
        }

        /**
         * Number of volumes (each instance, broker or per-replica claim counts).
         *
         * @param maxVolumes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder maxVolumes(Long maxVolumes) {
            this.maxVolumes = JsonField.ofNullable(maxVolumes);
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
         * The {@code StorageLimits}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public StorageLimits build() {
            return new StorageLimits(this);
        }
    }

    /**
     * Parse {@code json} as {@code StorageLimits}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static StorageLimits fromJson(String json) {
        return Utils.parse(json, StorageLimits.class);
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
