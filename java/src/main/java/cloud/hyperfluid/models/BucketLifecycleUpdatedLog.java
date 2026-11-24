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
import java.util.Optional;

/**
 * Audit payload of a lifecycle change: the rules before and after.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class BucketLifecycleUpdatedLog {
    @JsonProperty("actor")
    private String actor;

    @JsonProperty("current")
    private List<LifecycleRuleAudit> current;

    @JsonProperty("origin")
    private String origin;

    @JsonProperty("previous")
    private List<LifecycleRuleAudit> previous;

    @JsonProperty("resource_id")
    private String resourceId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private BucketLifecycleUpdatedLog() {}

    private BucketLifecycleUpdatedLog(Builder builder) {
        this.actor = builder.actor;
        this.current = Utils.copyList(builder.current);
        this.origin = builder.origin;
        this.previous = Utils.copyList(builder.previous);
        this.resourceId = builder.resourceId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code BucketLifecycleUpdatedLog}.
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
        builder.actor = actor;
        builder.current = Utils.mutableList(current);
        builder.origin = origin;
        builder.previous = Utils.mutableList(previous);
        builder.resourceId = resourceId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>user:&lt;user id&gt;</code> or <code>sa:&lt;client id&gt;</code>.
     *
     * @return the value, never null
     */
    public String actor() {
        return Utils.required(actor, "actor");
    }

    /**
     * The {@code current} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<LifecycleRuleAudit>> current() {
        return Optional.ofNullable(current);
    }

    /**
     * <code>console</code> (REST) or <code>s3</code> (delegated).
     *
     * @return the value, never null
     */
    public String origin() {
        return Utils.required(origin, "origin");
    }

    /**
     * The {@code previous} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<LifecycleRuleAudit>> previous() {
        return Optional.ofNullable(previous);
    }

    /**
     * <code>&lt;environment slug&gt;/&lt;object name&gt;</code>.
     *
     * @return the value, never null
     */
    public String resourceId() {
        return Utils.required(resourceId, "resource_id");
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
        BucketLifecycleUpdatedLog that = (BucketLifecycleUpdatedLog) o;
        return Objects.equals(actor, that.actor)
                && Objects.equals(current, that.current)
                && Objects.equals(origin, that.origin)
                && Objects.equals(previous, that.previous)
                && Objects.equals(resourceId, that.resourceId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(actor, current, origin, previous, resourceId, additionalProperties);
    }

    @Override
    public String toString() {
        return "BucketLifecycleUpdatedLog{"
                + "actor="
                + actor
                + ", current="
                + current
                + ", origin="
                + origin
                + ", previous="
                + previous
                + ", resourceId="
                + resourceId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link BucketLifecycleUpdatedLog}. */
    public static final class Builder {
        private String actor;
        private List<LifecycleRuleAudit> current;
        private String origin;
        private List<LifecycleRuleAudit> previous;
        private String resourceId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>user:&lt;user id&gt;</code> or <code>sa:&lt;client id&gt;</code>.
         *
         * @param actor the value
         * @return this builder
         */
        public Builder actor(String actor) {
            this.actor = actor;
            return this;
        }

        /**
         * The {@code current} property.
         *
         * @param current the value
         * @return this builder
         */
        public Builder current(List<LifecycleRuleAudit> current) {
            this.current = Utils.mutableList(current);
            return this;
        }

        /**
         * Adds an item to {@code current}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addCurrentItem(LifecycleRuleAudit item) {
            if (this.current == null) {
                this.current = new ArrayList<>();
            }
            this.current.add(item);
            return this;
        }

        /**
         * <code>console</code> (REST) or <code>s3</code> (delegated).
         *
         * @param origin the value
         * @return this builder
         */
        public Builder origin(String origin) {
            this.origin = origin;
            return this;
        }

        /**
         * The {@code previous} property.
         *
         * @param previous the value
         * @return this builder
         */
        public Builder previous(List<LifecycleRuleAudit> previous) {
            this.previous = Utils.mutableList(previous);
            return this;
        }

        /**
         * Adds an item to {@code previous}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPreviousItem(LifecycleRuleAudit item) {
            if (this.previous == null) {
                this.previous = new ArrayList<>();
            }
            this.previous.add(item);
            return this;
        }

        /**
         * <code>&lt;environment slug&gt;/&lt;object name&gt;</code>.
         *
         * @param resourceId the value
         * @return this builder
         */
        public Builder resourceId(String resourceId) {
            this.resourceId = resourceId;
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
         * The {@code BucketLifecycleUpdatedLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public BucketLifecycleUpdatedLog build() {
            Utils.checkRequired(actor, "actor");
            Utils.checkRequired(origin, "origin");
            Utils.checkRequired(resourceId, "resource_id");
            return new BucketLifecycleUpdatedLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code BucketLifecycleUpdatedLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static BucketLifecycleUpdatedLog fromJson(String json) {
        return Utils.parse(json, BucketLifecycleUpdatedLog.class);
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
