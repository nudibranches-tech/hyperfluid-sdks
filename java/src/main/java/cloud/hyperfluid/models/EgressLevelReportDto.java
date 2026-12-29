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
 * What reading a level's own list left out.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class EgressLevelReportDto {
    @JsonProperty("invalid")
    private List<String> invalid;

    @JsonProperty("missing_platform_rules")
    private List<String> missingPlatformRules;

    @JsonProperty("not_covered")
    private List<String> notCovered;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private EgressLevelReportDto() {}

    private EgressLevelReportDto(Builder builder) {
        this.invalid = Utils.copyList(builder.invalid);
        this.missingPlatformRules = Utils.copyList(builder.missingPlatformRules);
        this.notCovered = Utils.copyList(builder.notCovered);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code EgressLevelReportDto}.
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
        builder.invalid = Utils.mutableList(invalid);
        builder.missingPlatformRules = Utils.mutableList(missingPlatformRules);
        builder.notCovered = Utils.mutableList(notCovered);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Entries that do not validate, or whose expiry cannot be read.
     *
     * @return the value, never null
     */
    public List<String> invalid() {
        return Utils.required(invalid, "invalid");
    }

    /**
     * References to a platform rule that does not exist or does not apply.
     *
     * @return the value, never null
     */
    public List<String> missingPlatformRules() {
        return Utils.required(missingPlatformRules, "missing_platform_rules");
    }

    /**
     * Entries the level above does not cover (they open nothing).
     *
     * @return the value, never null
     */
    public List<String> notCovered() {
        return Utils.required(notCovered, "not_covered");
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
        EgressLevelReportDto that = (EgressLevelReportDto) o;
        return Objects.equals(invalid, that.invalid)
                && Objects.equals(missingPlatformRules, that.missingPlatformRules)
                && Objects.equals(notCovered, that.notCovered)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(invalid, missingPlatformRules, notCovered, additionalProperties);
    }

    @Override
    public String toString() {
        return "EgressLevelReportDto{"
                + "invalid="
                + invalid
                + ", missingPlatformRules="
                + missingPlatformRules
                + ", notCovered="
                + notCovered
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link EgressLevelReportDto}. */
    public static final class Builder {
        private List<String> invalid;
        private List<String> missingPlatformRules;
        private List<String> notCovered;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Entries that do not validate, or whose expiry cannot be read.
         *
         * @param invalid the value
         * @return this builder
         */
        public Builder invalid(List<String> invalid) {
            this.invalid = Utils.mutableList(invalid);
            return this;
        }

        /**
         * Adds an item to {@code invalid}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addInvalidItem(String item) {
            if (this.invalid == null) {
                this.invalid = new ArrayList<>();
            }
            this.invalid.add(item);
            return this;
        }

        /**
         * References to a platform rule that does not exist or does not apply.
         *
         * @param missingPlatformRules the value
         * @return this builder
         */
        public Builder missingPlatformRules(List<String> missingPlatformRules) {
            this.missingPlatformRules = Utils.mutableList(missingPlatformRules);
            return this;
        }

        /**
         * Adds an item to {@code missing_platform_rules}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addMissingPlatformRulesItem(String item) {
            if (this.missingPlatformRules == null) {
                this.missingPlatformRules = new ArrayList<>();
            }
            this.missingPlatformRules.add(item);
            return this;
        }

        /**
         * Entries the level above does not cover (they open nothing).
         *
         * @param notCovered the value
         * @return this builder
         */
        public Builder notCovered(List<String> notCovered) {
            this.notCovered = Utils.mutableList(notCovered);
            return this;
        }

        /**
         * Adds an item to {@code not_covered}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addNotCoveredItem(String item) {
            if (this.notCovered == null) {
                this.notCovered = new ArrayList<>();
            }
            this.notCovered.add(item);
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
         * The {@code EgressLevelReportDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public EgressLevelReportDto build() {
            Utils.checkRequired(invalid, "invalid");
            Utils.checkRequired(missingPlatformRules, "missing_platform_rules");
            Utils.checkRequired(notCovered, "not_covered");
            return new EgressLevelReportDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code EgressLevelReportDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static EgressLevelReportDto fromJson(String json) {
        return Utils.parse(json, EgressLevelReportDto.class);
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
