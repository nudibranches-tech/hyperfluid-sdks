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
 * An organization's view: what applies to it, and its own rules.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class OrgCvePolicyView {
    @JsonProperty("organization_rules")
    private List<CveRule> organizationRules;

    @JsonProperty("platform")
    private CvePlatformPolicy platform;

    @JsonProperty("platform_rules")
    private List<CveRule> platformRules;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private OrgCvePolicyView() {}

    private OrgCvePolicyView(Builder builder) {
        this.organizationRules = Utils.copyList(builder.organizationRules);
        this.platform = builder.platform;
        this.platformRules = Utils.copyList(builder.platformRules);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code OrgCvePolicyView}.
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
        builder.organizationRules = Utils.mutableList(organizationRules);
        builder.platform = platform;
        builder.platformRules = Utils.mutableList(platformRules);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The organization's own rules (it can only add to the platform's).
     *
     * @return the value, never null
     */
    public List<CveRule> organizationRules() {
        return Utils.required(organizationRules, "organization_rules");
    }

    /**
     * The {@code platform} property.
     *
     * @return the value, never null
     */
    public CvePlatformPolicy platform() {
        return Utils.required(platform, "platform");
    }

    /**
     * Preset + platform custom rules (read-only for the organization).
     *
     * @return the value, never null
     */
    public List<CveRule> platformRules() {
        return Utils.required(platformRules, "platform_rules");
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
        OrgCvePolicyView that = (OrgCvePolicyView) o;
        return Objects.equals(organizationRules, that.organizationRules)
                && Objects.equals(platform, that.platform)
                && Objects.equals(platformRules, that.platformRules)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(organizationRules, platform, platformRules, additionalProperties);
    }

    @Override
    public String toString() {
        return "OrgCvePolicyView{"
                + "organizationRules="
                + organizationRules
                + ", platform="
                + platform
                + ", platformRules="
                + platformRules
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link OrgCvePolicyView}. */
    public static final class Builder {
        private List<CveRule> organizationRules;
        private CvePlatformPolicy platform;
        private List<CveRule> platformRules;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The organization's own rules (it can only add to the platform's).
         *
         * @param organizationRules the value
         * @return this builder
         */
        public Builder organizationRules(List<CveRule> organizationRules) {
            this.organizationRules = Utils.mutableList(organizationRules);
            return this;
        }

        /**
         * Adds an item to {@code organization_rules}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addOrganizationRulesItem(CveRule item) {
            if (this.organizationRules == null) {
                this.organizationRules = new ArrayList<>();
            }
            this.organizationRules.add(item);
            return this;
        }

        /**
         * The {@code platform} property.
         *
         * @param platform the value
         * @return this builder
         */
        public Builder platform(CvePlatformPolicy platform) {
            this.platform = platform;
            return this;
        }

        /**
         * Preset + platform custom rules (read-only for the organization).
         *
         * @param platformRules the value
         * @return this builder
         */
        public Builder platformRules(List<CveRule> platformRules) {
            this.platformRules = Utils.mutableList(platformRules);
            return this;
        }

        /**
         * Adds an item to {@code platform_rules}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPlatformRulesItem(CveRule item) {
            if (this.platformRules == null) {
                this.platformRules = new ArrayList<>();
            }
            this.platformRules.add(item);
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
         * The {@code OrgCvePolicyView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public OrgCvePolicyView build() {
            Utils.checkRequired(organizationRules, "organization_rules");
            Utils.checkRequired(platform, "platform");
            Utils.checkRequired(platformRules, "platform_rules");
            return new OrgCvePolicyView(this);
        }
    }

    /**
     * Parse {@code json} as {@code OrgCvePolicyView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static OrgCvePolicyView fromJson(String json) {
        return Utils.parse(json, OrgCvePolicyView.class);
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
