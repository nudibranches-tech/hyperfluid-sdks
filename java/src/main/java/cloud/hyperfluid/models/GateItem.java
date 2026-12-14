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
 * One approval a version needs, with the approvals that answer it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class GateItem {
    @JsonProperty("approved_by")
    private List<GateApprover> approvedBy;

    @JsonProperty("met")
    private Boolean met;

    @JsonProperty("needed")
    private NeededApproval needed;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private GateItem() {}

    private GateItem(Builder builder) {
        this.approvedBy = Utils.copyList(builder.approvedBy);
        this.met = builder.met;
        this.needed = builder.needed;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code GateItem}.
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
        builder.approvedBy = Utils.mutableList(approvedBy);
        builder.met = met;
        builder.needed = needed;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The approvals that count, oldest first.
     *
     * @return the value, never null
     */
    public List<GateApprover> approvedBy() {
        return Utils.required(approvedBy, "approved_by");
    }

    /**
     * The {@code met} property.
     *
     * @return the value, never null
     */
    public Boolean met() {
        return Utils.required(met, "met");
    }

    /**
     * The {@code needed} property.
     *
     * @return the value, never null
     */
    public NeededApproval needed() {
        return Utils.required(needed, "needed");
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
        GateItem that = (GateItem) o;
        return Objects.equals(approvedBy, that.approvedBy)
                && Objects.equals(met, that.met)
                && Objects.equals(needed, that.needed)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(approvedBy, met, needed, additionalProperties);
    }

    @Override
    public String toString() {
        return "GateItem{"
                + "approvedBy="
                + approvedBy
                + ", met="
                + met
                + ", needed="
                + needed
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link GateItem}. */
    public static final class Builder {
        private List<GateApprover> approvedBy;
        private Boolean met;
        private NeededApproval needed;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The approvals that count, oldest first.
         *
         * @param approvedBy the value
         * @return this builder
         */
        public Builder approvedBy(List<GateApprover> approvedBy) {
            this.approvedBy = Utils.mutableList(approvedBy);
            return this;
        }

        /**
         * Adds an item to {@code approved_by}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addApprovedByItem(GateApprover item) {
            if (this.approvedBy == null) {
                this.approvedBy = new ArrayList<>();
            }
            this.approvedBy.add(item);
            return this;
        }

        /**
         * The {@code met} property.
         *
         * @param met the value
         * @return this builder
         */
        public Builder met(Boolean met) {
            this.met = met;
            return this;
        }

        /**
         * The {@code needed} property.
         *
         * @param needed the value
         * @return this builder
         */
        public Builder needed(NeededApproval needed) {
            this.needed = needed;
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
         * The {@code GateItem}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public GateItem build() {
            Utils.checkRequired(approvedBy, "approved_by");
            Utils.checkRequired(met, "met");
            Utils.checkRequired(needed, "needed");
            return new GateItem(this);
        }
    }

    /**
     * Parse {@code json} as {@code GateItem}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static GateItem fromJson(String json) {
        return Utils.parse(json, GateItem.class);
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
