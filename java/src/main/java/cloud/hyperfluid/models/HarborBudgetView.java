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
 * A harbor's budget with its usage.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class HarborBudgetView {
    @JsonProperty("budget")
    private HarborStorageBudget budget;

    @JsonProperty("cells")
    private List<HarborBudgetCell> cells;

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("harbor_slug")
    private String harborSlug;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private HarborBudgetView() {}

    private HarborBudgetView(Builder builder) {
        this.budget = builder.budget;
        this.cells = Utils.copyList(builder.cells);
        this.harborId = builder.harborId;
        this.harborSlug = builder.harborSlug;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code HarborBudgetView}.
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
        builder.budget = budget;
        builder.cells = Utils.mutableList(cells);
        builder.harborId = harborId;
        builder.harborSlug = harborSlug;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code budget} property.
     *
     * @return the value, never null
     */
    public HarborStorageBudget budget() {
        return Utils.required(budget, "budget");
    }

    /**
     * The {@code cells} property.
     *
     * @return the value, never null
     */
    public List<HarborBudgetCell> cells() {
        return Utils.required(cells, "cells");
    }

    /**
     * The {@code harbor_id} property.
     *
     * @return the value, never null
     */
    public UUID harborId() {
        return Utils.required(harborId, "harbor_id");
    }

    /**
     * The {@code harbor_slug} property.
     *
     * @return the value, never null
     */
    public String harborSlug() {
        return Utils.required(harborSlug, "harbor_slug");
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
        HarborBudgetView that = (HarborBudgetView) o;
        return Objects.equals(budget, that.budget)
                && Objects.equals(cells, that.cells)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(harborSlug, that.harborSlug)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(budget, cells, harborId, harborSlug, additionalProperties);
    }

    @Override
    public String toString() {
        return "HarborBudgetView{"
                + "budget="
                + budget
                + ", cells="
                + cells
                + ", harborId="
                + harborId
                + ", harborSlug="
                + harborSlug
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link HarborBudgetView}. */
    public static final class Builder {
        private HarborStorageBudget budget;
        private List<HarborBudgetCell> cells;
        private UUID harborId;
        private String harborSlug;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code budget} property.
         *
         * @param budget the value
         * @return this builder
         */
        public Builder budget(HarborStorageBudget budget) {
            this.budget = budget;
            return this;
        }

        /**
         * The {@code cells} property.
         *
         * @param cells the value
         * @return this builder
         */
        public Builder cells(List<HarborBudgetCell> cells) {
            this.cells = Utils.mutableList(cells);
            return this;
        }

        /**
         * Adds an item to {@code cells}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addCellsItem(HarborBudgetCell item) {
            if (this.cells == null) {
                this.cells = new ArrayList<>();
            }
            this.cells.add(item);
            return this;
        }

        /**
         * The {@code harbor_id} property.
         *
         * @param harborId the value
         * @return this builder
         */
        public Builder harborId(UUID harborId) {
            this.harborId = harborId;
            return this;
        }

        /**
         * The {@code harbor_slug} property.
         *
         * @param harborSlug the value
         * @return this builder
         */
        public Builder harborSlug(String harborSlug) {
            this.harborSlug = harborSlug;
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
         * The {@code HarborBudgetView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public HarborBudgetView build() {
            Utils.checkRequired(budget, "budget");
            Utils.checkRequired(cells, "cells");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(harborSlug, "harbor_slug");
            return new HarborBudgetView(this);
        }
    }

    /**
     * Parse {@code json} as {@code HarborBudgetView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static HarborBudgetView fromJson(String json) {
        return Utils.parse(json, HarborBudgetView.class);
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
