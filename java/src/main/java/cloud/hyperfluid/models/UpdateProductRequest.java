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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpdateProductRequest {
    @JsonProperty("clear_steward")
    private Boolean clearSteward;

    @JsonProperty("name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> name = JsonField.missing();

    @JsonProperty("owner_group_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> ownerGroupId = JsonField.missing();

    @JsonProperty("production_harbor_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> productionHarborId = JsonField.missing();

    @JsonProperty("staging_harbor_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> stagingHarborId = JsonField.missing();

    @JsonProperty("steward_group_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> stewardGroupId = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateProductRequest() {}

    private UpdateProductRequest(Builder builder) {
        this.clearSteward = builder.clearSteward;
        this.name = builder.name;
        this.ownerGroupId = builder.ownerGroupId;
        this.productionHarborId = builder.productionHarborId;
        this.stagingHarborId = builder.stagingHarborId;
        this.stewardGroupId = builder.stewardGroupId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateProductRequest}.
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
        builder.clearSteward = clearSteward;
        builder.name = name;
        builder.ownerGroupId = ownerGroupId;
        builder.productionHarborId = productionHarborId;
        builder.stagingHarborId = stagingHarborId;
        builder.stewardGroupId = stewardGroupId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code clear_steward} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> clearSteward() {
        return Optional.ofNullable(clearSteward);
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
     * The {@code owner_group_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> ownerGroupId() {
        return ownerGroupId.asOptional();
    }

    /**
     * Production's harbor, under the same rule.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> productionHarborId() {
        return productionHarborId.asOptional();
    }

    /**
     * Preview's harbor: only the catalog's own, the one every environment is in. Any other is
     * refused with 409 <code>harbor_not_in_catalog</code> (ADR-0060 D12).
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> stagingHarborId() {
        return stagingHarborId.asOptional();
    }

    /**
     * The {@code steward_group_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> stewardGroupId() {
        return stewardGroupId.asOptional();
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
        UpdateProductRequest that = (UpdateProductRequest) o;
        return Objects.equals(clearSteward, that.clearSteward)
                && Objects.equals(name, that.name)
                && Objects.equals(ownerGroupId, that.ownerGroupId)
                && Objects.equals(productionHarborId, that.productionHarborId)
                && Objects.equals(stagingHarborId, that.stagingHarborId)
                && Objects.equals(stewardGroupId, that.stewardGroupId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                clearSteward,
                name,
                ownerGroupId,
                productionHarborId,
                stagingHarborId,
                stewardGroupId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateProductRequest{"
                + "clearSteward="
                + clearSteward
                + ", name="
                + name
                + ", ownerGroupId="
                + ownerGroupId
                + ", productionHarborId="
                + productionHarborId
                + ", stagingHarborId="
                + stagingHarborId
                + ", stewardGroupId="
                + stewardGroupId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdateProductRequest}. */
    public static final class Builder {
        private Boolean clearSteward;
        private JsonField<String> name = JsonField.missing();
        private JsonField<UUID> ownerGroupId = JsonField.missing();
        private JsonField<UUID> productionHarborId = JsonField.missing();
        private JsonField<UUID> stagingHarborId = JsonField.missing();
        private JsonField<UUID> stewardGroupId = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code clear_steward} property.
         *
         * @param clearSteward the value
         * @return this builder
         */
        public Builder clearSteward(Boolean clearSteward) {
            this.clearSteward = clearSteward;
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
         * The {@code owner_group_id} property.
         *
         * @param ownerGroupId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder ownerGroupId(UUID ownerGroupId) {
            this.ownerGroupId = JsonField.ofNullable(ownerGroupId);
            return this;
        }

        /**
         * Production's harbor, under the same rule.
         *
         * @param productionHarborId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder productionHarborId(UUID productionHarborId) {
            this.productionHarborId = JsonField.ofNullable(productionHarborId);
            return this;
        }

        /**
         * Preview's harbor: only the catalog's own, the one every environment is in. Any other is
         * refused with 409 <code>harbor_not_in_catalog</code> (ADR-0060 D12).
         *
         * @param stagingHarborId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder stagingHarborId(UUID stagingHarborId) {
            this.stagingHarborId = JsonField.ofNullable(stagingHarborId);
            return this;
        }

        /**
         * The {@code steward_group_id} property.
         *
         * @param stewardGroupId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder stewardGroupId(UUID stewardGroupId) {
            this.stewardGroupId = JsonField.ofNullable(stewardGroupId);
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
         * The {@code UpdateProductRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateProductRequest build() {
            return new UpdateProductRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateProductRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UpdateProductRequest fromJson(String json) {
        return Utils.parse(json, UpdateProductRequest.class);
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
