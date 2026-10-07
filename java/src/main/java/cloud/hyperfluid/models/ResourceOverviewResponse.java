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
 * One line of the org overview: the total across the organization plus the slugs of the harbors
 * that hold at least one. <code>harbors</code> is empty and <code>is_org_wide</code> is <code>true
 * </code> for resources that are not harbor-scoped (pipelines, dashboards, model servings) — their
 * list pages are org-wide, so the home card links into the currently selected harbor.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ResourceOverviewResponse {
    @JsonProperty("count")
    private Long count;

    @JsonProperty("harbors")
    private List<String> harbors;

    @JsonProperty("is_org_wide")
    private Boolean isOrgWide;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ResourceOverviewResponse() {}

    private ResourceOverviewResponse(Builder builder) {
        this.count = builder.count;
        this.harbors = Utils.copyList(builder.harbors);
        this.isOrgWide = builder.isOrgWide;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ResourceOverviewResponse}.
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
        builder.count = count;
        builder.harbors = Utils.mutableList(harbors);
        builder.isOrgWide = isOrgWide;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Total across the organization.
     *
     * @return the value, never null
     */
    public Long count() {
        return Utils.required(count, "count");
    }

    /**
     * Distinct slugs of the harbors holding at least one (empty when org-wide).
     *
     * @return the value, never null
     */
    public List<String> harbors() {
        return Utils.required(harbors, "harbors");
    }

    /**
     * <code>true</code> for org-wide resources with no harbor association.
     *
     * @return the value, never null
     */
    public Boolean isOrgWide() {
        return Utils.required(isOrgWide, "is_org_wide");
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
        ResourceOverviewResponse that = (ResourceOverviewResponse) o;
        return Objects.equals(count, that.count)
                && Objects.equals(harbors, that.harbors)
                && Objects.equals(isOrgWide, that.isOrgWide)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(count, harbors, isOrgWide, additionalProperties);
    }

    @Override
    public String toString() {
        return "ResourceOverviewResponse{"
                + "count="
                + count
                + ", harbors="
                + harbors
                + ", isOrgWide="
                + isOrgWide
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ResourceOverviewResponse}. */
    public static final class Builder {
        private Long count;
        private List<String> harbors;
        private Boolean isOrgWide;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Total across the organization.
         *
         * @param count the value
         * @return this builder
         */
        public Builder count(Long count) {
            this.count = count;
            return this;
        }

        /**
         * Distinct slugs of the harbors holding at least one (empty when org-wide).
         *
         * @param harbors the value
         * @return this builder
         */
        public Builder harbors(List<String> harbors) {
            this.harbors = Utils.mutableList(harbors);
            return this;
        }

        /**
         * Adds an item to {@code harbors}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addHarborsItem(String item) {
            if (this.harbors == null) {
                this.harbors = new ArrayList<>();
            }
            this.harbors.add(item);
            return this;
        }

        /**
         * <code>true</code> for org-wide resources with no harbor association.
         *
         * @param isOrgWide the value
         * @return this builder
         */
        public Builder isOrgWide(Boolean isOrgWide) {
            this.isOrgWide = isOrgWide;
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
         * The {@code ResourceOverviewResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ResourceOverviewResponse build() {
            Utils.checkRequired(count, "count");
            Utils.checkRequired(harbors, "harbors");
            Utils.checkRequired(isOrgWide, "is_org_wide");
            return new ResourceOverviewResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code ResourceOverviewResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ResourceOverviewResponse fromJson(String json) {
        return Utils.parse(json, ResourceOverviewResponse.class);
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
