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
 * What <code>GET portfolio</code> returns.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Portfolio {
    @JsonProperty("apps")
    private List<PortfolioApp> apps;

    @JsonProperty("counts")
    private PortfolioCounts counts;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Portfolio() {}

    private Portfolio(Builder builder) {
        this.apps = Utils.copyList(builder.apps);
        this.counts = builder.counts;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Portfolio}.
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
        builder.apps = Utils.mutableList(apps);
        builder.counts = counts;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Every app, by name.
     *
     * @return the value, never null
     */
    public List<PortfolioApp> apps() {
        return Utils.required(apps, "apps");
    }

    /**
     * The {@code counts} property.
     *
     * @return the value, never null
     */
    public PortfolioCounts counts() {
        return Utils.required(counts, "counts");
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
        Portfolio that = (Portfolio) o;
        return Objects.equals(apps, that.apps)
                && Objects.equals(counts, that.counts)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(apps, counts, additionalProperties);
    }

    @Override
    public String toString() {
        return "Portfolio{"
                + "apps="
                + apps
                + ", counts="
                + counts
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Portfolio}. */
    public static final class Builder {
        private List<PortfolioApp> apps;
        private PortfolioCounts counts;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Every app, by name.
         *
         * @param apps the value
         * @return this builder
         */
        public Builder apps(List<PortfolioApp> apps) {
            this.apps = Utils.mutableList(apps);
            return this;
        }

        /**
         * Adds an item to {@code apps}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAppsItem(PortfolioApp item) {
            if (this.apps == null) {
                this.apps = new ArrayList<>();
            }
            this.apps.add(item);
            return this;
        }

        /**
         * The {@code counts} property.
         *
         * @param counts the value
         * @return this builder
         */
        public Builder counts(PortfolioCounts counts) {
            this.counts = counts;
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
         * The {@code Portfolio}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Portfolio build() {
            Utils.checkRequired(apps, "apps");
            Utils.checkRequired(counts, "counts");
            return new Portfolio(this);
        }
    }

    /**
     * Parse {@code json} as {@code Portfolio}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static Portfolio fromJson(String json) {
        return Utils.parse(json, Portfolio.class);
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
