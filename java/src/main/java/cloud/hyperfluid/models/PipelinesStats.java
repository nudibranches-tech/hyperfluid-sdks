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

/**
 * Response for <code>GET /organizations/{organization_id}/pipelines/stats</code> — every number the
 * pipelines overview page needs, aggregated in SQL rather than derived client-side from a fetched
 * page of rows (which silently undercounts past the list endpoint's page-size ceiling).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PipelinesStats {
    @JsonProperty("active")
    private Long active;

    @JsonProperty("by_type")
    private List<PipelineTypeCount> byType;

    @JsonProperty("recent")
    private List<PipelineResponseData> recent;

    @JsonProperty("suspended")
    private Long suspended;

    @JsonProperty("total")
    private Long total;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PipelinesStats() {}

    private PipelinesStats(Builder builder) {
        this.active = builder.active;
        this.byType = Utils.copyList(builder.byType);
        this.recent = Utils.copyList(builder.recent);
        this.suspended = builder.suspended;
        this.total = builder.total;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PipelinesStats}.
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
        builder.active = active;
        builder.byType = Utils.mutableList(byType);
        builder.recent = Utils.mutableList(recent);
        builder.suspended = suspended;
        builder.total = total;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Pipelines currently scheduling runs (<code>suspended = false</code>).
     *
     * @return the value, never null
     */
    public Long active() {
        return Utils.required(active, "active");
    }

    /**
     * Per-type counts, most common type first.
     *
     * @return the value, never null
     */
    public List<PipelineTypeCount> byType() {
        return Utils.required(byType, "by_type");
    }

    /**
     * The most recently created pipelines, newest first. Capped at 6 to match <code>RECENT_LIMIT
     * </code> in the console's <code>pipelines/overview.tsx</code>.
     *
     * @return the value, never null
     */
    public List<PipelineResponseData> recent() {
        return Utils.required(recent, "recent");
    }

    /**
     * Pipelines with no new scheduled runs (<code>suspended = true</code>).
     *
     * @return the value, never null
     */
    public Long suspended() {
        return Utils.required(suspended, "suspended");
    }

    /**
     * Total pipelines matching the request's scope, across every type and suspend state.
     *
     * @return the value, never null
     */
    public Long total() {
        return Utils.required(total, "total");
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
        PipelinesStats that = (PipelinesStats) o;
        return Objects.equals(active, that.active)
                && Objects.equals(byType, that.byType)
                && Objects.equals(recent, that.recent)
                && Objects.equals(suspended, that.suspended)
                && Objects.equals(total, that.total)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(active, byType, recent, suspended, total, additionalProperties);
    }

    @Override
    public String toString() {
        return "PipelinesStats{"
                + "active="
                + active
                + ", byType="
                + byType
                + ", recent="
                + recent
                + ", suspended="
                + suspended
                + ", total="
                + total
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PipelinesStats}. */
    public static final class Builder {
        private Long active;
        private List<PipelineTypeCount> byType;
        private List<PipelineResponseData> recent;
        private Long suspended;
        private Long total;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Pipelines currently scheduling runs (<code>suspended = false</code>).
         *
         * @param active the value
         * @return this builder
         */
        public Builder active(Long active) {
            this.active = active;
            return this;
        }

        /**
         * Per-type counts, most common type first.
         *
         * @param byType the value
         * @return this builder
         */
        public Builder byType(List<PipelineTypeCount> byType) {
            this.byType = Utils.mutableList(byType);
            return this;
        }

        /**
         * Adds an item to {@code by_type}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addByTypeItem(PipelineTypeCount item) {
            if (this.byType == null) {
                this.byType = new ArrayList<>();
            }
            this.byType.add(item);
            return this;
        }

        /**
         * The most recently created pipelines, newest first. Capped at 6 to match <code>
         * RECENT_LIMIT</code> in the console's <code>pipelines/overview.tsx</code>.
         *
         * @param recent the value
         * @return this builder
         */
        public Builder recent(List<PipelineResponseData> recent) {
            this.recent = Utils.mutableList(recent);
            return this;
        }

        /**
         * Adds an item to {@code recent}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRecentItem(PipelineResponseData item) {
            if (this.recent == null) {
                this.recent = new ArrayList<>();
            }
            this.recent.add(item);
            return this;
        }

        /**
         * Pipelines with no new scheduled runs (<code>suspended = true</code>).
         *
         * @param suspended the value
         * @return this builder
         */
        public Builder suspended(Long suspended) {
            this.suspended = suspended;
            return this;
        }

        /**
         * Total pipelines matching the request's scope, across every type and suspend state.
         *
         * @param total the value
         * @return this builder
         */
        public Builder total(Long total) {
            this.total = total;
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
         * The {@code PipelinesStats}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PipelinesStats build() {
            Utils.checkRequired(active, "active");
            Utils.checkRequired(byType, "by_type");
            Utils.checkRequired(recent, "recent");
            Utils.checkRequired(suspended, "suspended");
            Utils.checkRequired(total, "total");
            return new PipelinesStats(this);
        }
    }

    /**
     * Parse {@code json} as {@code PipelinesStats}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PipelinesStats fromJson(String json) {
        return Utils.parse(json, PipelinesStats.class);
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
