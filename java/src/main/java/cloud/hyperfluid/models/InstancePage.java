// This file is @generated
package cloud.hyperfluid.models;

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
import java.util.UUID;

/**
 * A page of instances plus the cursor echoed back and whether more rows exist.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class InstancePage {
    @JsonProperty("has_more")
    private Boolean hasMore;

    @JsonProperty("instances")
    private List<ObjectInstance> instances;

    @JsonProperty("limit")
    private Long limit;

    @JsonProperty("object_type_id")
    private UUID objectTypeId;

    @JsonProperty("offset")
    private Long offset;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private InstancePage() {}

    private InstancePage(Builder builder) {
        this.hasMore = builder.hasMore;
        this.instances = Utils.copyList(builder.instances);
        this.limit = builder.limit;
        this.objectTypeId = builder.objectTypeId;
        this.offset = builder.offset;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code InstancePage}.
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
        builder.hasMore = hasMore;
        builder.instances = Utils.mutableList(instances);
        builder.limit = limit;
        builder.objectTypeId = objectTypeId;
        builder.offset = offset;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>true</code> when the backing table has at least one more row past this page (computed
     * by over-fetching one row, so it needs no <code>COUNT(*)</code>).
     *
     * @return the value, never null
     */
    public Boolean hasMore() {
        return Utils.required(hasMore, "has_more");
    }

    /**
     * The {@code instances} property.
     *
     * @return the value, never null
     */
    public List<ObjectInstance> instances() {
        return Utils.required(instances, "instances");
    }

    /**
     * The {@code limit} property.
     *
     * @return the value, never null
     */
    public Long limit() {
        return Utils.required(limit, "limit");
    }

    /**
     * The {@code object_type_id} property.
     *
     * @return the value, never null
     */
    public UUID objectTypeId() {
        return Utils.required(objectTypeId, "object_type_id");
    }

    /**
     * The {@code offset} property.
     *
     * @return the value, never null
     */
    public Long offset() {
        return Utils.required(offset, "offset");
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
        InstancePage that = (InstancePage) o;
        return Objects.equals(hasMore, that.hasMore)
                && Objects.equals(instances, that.instances)
                && Objects.equals(limit, that.limit)
                && Objects.equals(objectTypeId, that.objectTypeId)
                && Objects.equals(offset, that.offset)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(hasMore, instances, limit, objectTypeId, offset, additionalProperties);
    }

    @Override
    public String toString() {
        return "InstancePage{"
                + "hasMore="
                + hasMore
                + ", instances="
                + instances
                + ", limit="
                + limit
                + ", objectTypeId="
                + objectTypeId
                + ", offset="
                + offset
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link InstancePage}. */
    public static final class Builder {
        private Boolean hasMore;
        private List<ObjectInstance> instances;
        private Long limit;
        private UUID objectTypeId;
        private Long offset;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>true</code> when the backing table has at least one more row past this page
         * (computed by over-fetching one row, so it needs no <code>COUNT(*)</code>).
         *
         * @param hasMore the value
         * @return this builder
         */
        public Builder hasMore(Boolean hasMore) {
            this.hasMore = hasMore;
            return this;
        }

        /**
         * The {@code instances} property.
         *
         * @param instances the value
         * @return this builder
         */
        public Builder instances(List<ObjectInstance> instances) {
            this.instances = Utils.mutableList(instances);
            return this;
        }

        /**
         * Adds an item to {@code instances}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addInstancesItem(ObjectInstance item) {
            if (this.instances == null) {
                this.instances = new ArrayList<>();
            }
            this.instances.add(item);
            return this;
        }

        /**
         * The {@code limit} property.
         *
         * @param limit the value
         * @return this builder
         */
        public Builder limit(Long limit) {
            this.limit = limit;
            return this;
        }

        /**
         * The {@code object_type_id} property.
         *
         * @param objectTypeId the value
         * @return this builder
         */
        public Builder objectTypeId(UUID objectTypeId) {
            this.objectTypeId = objectTypeId;
            return this;
        }

        /**
         * The {@code offset} property.
         *
         * @param offset the value
         * @return this builder
         */
        public Builder offset(Long offset) {
            this.offset = offset;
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
         * The {@code InstancePage}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public InstancePage build() {
            Utils.checkRequired(hasMore, "has_more");
            Utils.checkRequired(instances, "instances");
            Utils.checkRequired(limit, "limit");
            Utils.checkRequired(objectTypeId, "object_type_id");
            Utils.checkRequired(offset, "offset");
            return new InstancePage(this);
        }
    }

    /**
     * Parse {@code json} as {@code InstancePage}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static InstancePage fromJson(String json) {
        return Utils.parse(json, InstancePage.class);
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
