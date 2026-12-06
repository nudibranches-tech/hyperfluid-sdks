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
 * One permission the request would confer.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ImpactKey {
    @JsonProperty("description")
    private String description;

    @JsonProperty("held_by_target")
    private Boolean heldByTarget;

    @JsonProperty("key")
    private String key;

    @JsonProperty("outlives_access")
    private Boolean outlivesAccess;

    @JsonProperty("risk_tags")
    private List<RiskTag> riskTags;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ImpactKey() {}

    private ImpactKey(Builder builder) {
        this.description = builder.description;
        this.heldByTarget = builder.heldByTarget;
        this.key = builder.key;
        this.outlivesAccess = builder.outlivesAccess;
        this.riskTags = Utils.copyList(builder.riskTags);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ImpactKey}.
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
        builder.description = description;
        builder.heldByTarget = heldByTarget;
        builder.key = key;
        builder.outlivesAccess = outlivesAccess;
        builder.riskTags = Utils.mutableList(riskTags);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * What the permission lets its holder do; empty for a key the catalog of this release does not
     * know.
     *
     * @return the value, never null
     */
    public String description() {
        return Utils.required(description, "description");
    }

    /**
     * The requester already holds the key on the scope for as long as asked.
     *
     * @return the value, never null
     */
    public Boolean heldByTarget() {
        return Utils.required(heldByTarget, "held_by_target");
    }

    /**
     * The {@code key} property.
     *
     * @return the value, never null
     */
    public String key() {
        return Utils.required(key, "key");
    }

    /**
     * The key mints a credential that keeps working after the access that created it ends (so an
     * approver must hold it permanently).
     *
     * @return the value, never null
     */
    public Boolean outlivesAccess() {
        return Utils.required(outlivesAccess, "outlives_access");
    }

    /**
     * Why the key is risky. No tag on a key the release does not know reads as "unknown impact" and
     * counts as sensitive.
     *
     * @return the value, never null
     */
    public List<RiskTag> riskTags() {
        return Utils.required(riskTags, "risk_tags");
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
        ImpactKey that = (ImpactKey) o;
        return Objects.equals(description, that.description)
                && Objects.equals(heldByTarget, that.heldByTarget)
                && Objects.equals(key, that.key)
                && Objects.equals(outlivesAccess, that.outlivesAccess)
                && Objects.equals(riskTags, that.riskTags)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                description, heldByTarget, key, outlivesAccess, riskTags, additionalProperties);
    }

    @Override
    public String toString() {
        return "ImpactKey{"
                + "description="
                + description
                + ", heldByTarget="
                + heldByTarget
                + ", key="
                + key
                + ", outlivesAccess="
                + outlivesAccess
                + ", riskTags="
                + riskTags
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ImpactKey}. */
    public static final class Builder {
        private String description;
        private Boolean heldByTarget;
        private String key;
        private Boolean outlivesAccess;
        private List<RiskTag> riskTags;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * What the permission lets its holder do; empty for a key the catalog of this release does
         * not know.
         *
         * @param description the value
         * @return this builder
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * The requester already holds the key on the scope for as long as asked.
         *
         * @param heldByTarget the value
         * @return this builder
         */
        public Builder heldByTarget(Boolean heldByTarget) {
            this.heldByTarget = heldByTarget;
            return this;
        }

        /**
         * The {@code key} property.
         *
         * @param key the value
         * @return this builder
         */
        public Builder key(String key) {
            this.key = key;
            return this;
        }

        /**
         * The key mints a credential that keeps working after the access that created it ends (so
         * an approver must hold it permanently).
         *
         * @param outlivesAccess the value
         * @return this builder
         */
        public Builder outlivesAccess(Boolean outlivesAccess) {
            this.outlivesAccess = outlivesAccess;
            return this;
        }

        /**
         * Why the key is risky. No tag on a key the release does not know reads as "unknown impact"
         * and counts as sensitive.
         *
         * @param riskTags the value
         * @return this builder
         */
        public Builder riskTags(List<RiskTag> riskTags) {
            this.riskTags = Utils.mutableList(riskTags);
            return this;
        }

        /**
         * Adds an item to {@code risk_tags}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRiskTagsItem(RiskTag item) {
            if (this.riskTags == null) {
                this.riskTags = new ArrayList<>();
            }
            this.riskTags.add(item);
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
         * The {@code ImpactKey}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ImpactKey build() {
            Utils.checkRequired(description, "description");
            Utils.checkRequired(heldByTarget, "held_by_target");
            Utils.checkRequired(key, "key");
            Utils.checkRequired(outlivesAccess, "outlives_access");
            Utils.checkRequired(riskTags, "risk_tags");
            return new ImpactKey(this);
        }
    }

    /**
     * Parse {@code json} as {@code ImpactKey}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ImpactKey fromJson(String json) {
        return Utils.parse(json, ImpactKey.class);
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
