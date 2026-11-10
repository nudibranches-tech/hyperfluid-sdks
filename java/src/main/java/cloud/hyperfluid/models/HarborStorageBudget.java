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
 * An org admin's budget for one harbor (<code>harbor_storage_budgets.budget</code>), inside the
 * organization's limits. GiB values, <code>-1</code> = unlimited, absent = the harbor shares the
 * organization's limits at that level.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class HarborStorageBudget {
    @JsonProperty("by_backend")
    private Map<String, Long> byBackend;

    @JsonProperty("by_product")
    private Map<String, Long> byProduct;

    @JsonProperty("total_gb")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> totalGb = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private HarborStorageBudget() {}

    private HarborStorageBudget(Builder builder) {
        this.byBackend = Utils.copyMap(builder.byBackend);
        this.byProduct = Utils.copyMap(builder.byProduct);
        this.totalGb = builder.totalGb;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code HarborStorageBudget}.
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
        builder.byProduct = Utils.mutableMap(byProduct);
        builder.totalGb = totalGb;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * GiB per backend id.
     *
     * @return the value, empty when unset
     */
    public Optional<Map<String, Long>> byBackend() {
        return Optional.ofNullable(byBackend);
    }

    /**
     * GiB per product.
     *
     * @return the value, empty when unset
     */
    public Optional<Map<String, Long>> byProduct() {
        return Optional.ofNullable(byProduct);
    }

    /**
     * GiB across every counted volume of the harbor.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> totalGb() {
        return totalGb.asOptional();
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
        HarborStorageBudget that = (HarborStorageBudget) o;
        return Objects.equals(byBackend, that.byBackend)
                && Objects.equals(byProduct, that.byProduct)
                && Objects.equals(totalGb, that.totalGb)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(byBackend, byProduct, totalGb, additionalProperties);
    }

    @Override
    public String toString() {
        return "HarborStorageBudget{"
                + "byBackend="
                + byBackend
                + ", byProduct="
                + byProduct
                + ", totalGb="
                + totalGb
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link HarborStorageBudget}. */
    public static final class Builder {
        private Map<String, Long> byBackend;
        private Map<String, Long> byProduct;
        private JsonField<Long> totalGb = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * GiB per backend id.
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
         * GiB per product.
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
         * GiB across every counted volume of the harbor.
         *
         * @param totalGb the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder totalGb(Long totalGb) {
            this.totalGb = JsonField.ofNullable(totalGb);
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
         * The {@code HarborStorageBudget}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public HarborStorageBudget build() {
            return new HarborStorageBudget(this);
        }
    }

    /**
     * Parse {@code json} as {@code HarborStorageBudget}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static HarborStorageBudget fromJson(String json) {
        return Utils.parse(json, HarborStorageBudget.class);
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
