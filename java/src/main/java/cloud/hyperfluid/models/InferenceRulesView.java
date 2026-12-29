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
 * The organization's inference routing rules, with what a new value must respect.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class InferenceRulesView {
    @JsonProperty("available")
    private Boolean available;

    @JsonProperty("known_certifications")
    private List<String> knownCertifications;

    @JsonProperty("platform_certifications")
    private List<String> platformCertifications;

    @JsonProperty("rules")
    private List<InferenceRuleView> rules;

    @JsonProperty("tag_requirements")
    private List<TagCertificationRequirement> tagRequirements;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private InferenceRulesView() {}

    private InferenceRulesView(Builder builder) {
        this.available = builder.available;
        this.knownCertifications = Utils.copyList(builder.knownCertifications);
        this.platformCertifications = Utils.copyList(builder.platformCertifications);
        this.rules = Utils.copyList(builder.rules);
        this.tagRequirements = Utils.copyList(builder.tagRequirements);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code InferenceRulesView}.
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
        builder.available = available;
        builder.knownCertifications = Utils.mutableList(knownCertifications);
        builder.platformCertifications = Utils.mutableList(platformCertifications);
        builder.rules = Utils.mutableList(rules);
        builder.tagRequirements = Utils.mutableList(tagRequirements);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Whether federation is enabled on this installation. Off, the rules govern nothing and cannot
     * be set.
     *
     * @return the value, never null
     */
    public Boolean available() {
        return Utils.required(available, "available");
    }

    /**
     * The certifications an organization may require: those the platform asserts on a site or names
     * in a routing policy.
     *
     * @return the value, never null
     */
    public List<String> knownCertifications() {
        return Utils.required(knownCertifications, "known_certifications");
    }

    /**
     * Certifications the platform requires of every organization (the rule's platform default): the
     * organization's list keeps them.
     *
     * @return the value, never null
     */
    public List<String> platformCertifications() {
        return Utils.required(platformCertifications, "platform_certifications");
    }

    /**
     * The four rules, in dependency order.
     *
     * @return the value, never null
     */
    public List<InferenceRuleView> rules() {
        return Utils.required(rules, "rules");
    }

    /**
     * The platform tag vocabulary: which certifications each tag demands.
     *
     * @return the value, never null
     */
    public List<TagCertificationRequirement> tagRequirements() {
        return Utils.required(tagRequirements, "tag_requirements");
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
        InferenceRulesView that = (InferenceRulesView) o;
        return Objects.equals(available, that.available)
                && Objects.equals(knownCertifications, that.knownCertifications)
                && Objects.equals(platformCertifications, that.platformCertifications)
                && Objects.equals(rules, that.rules)
                && Objects.equals(tagRequirements, that.tagRequirements)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                available,
                knownCertifications,
                platformCertifications,
                rules,
                tagRequirements,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "InferenceRulesView{"
                + "available="
                + available
                + ", knownCertifications="
                + knownCertifications
                + ", platformCertifications="
                + platformCertifications
                + ", rules="
                + rules
                + ", tagRequirements="
                + tagRequirements
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link InferenceRulesView}. */
    public static final class Builder {
        private Boolean available;
        private List<String> knownCertifications;
        private List<String> platformCertifications;
        private List<InferenceRuleView> rules;
        private List<TagCertificationRequirement> tagRequirements;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Whether federation is enabled on this installation. Off, the rules govern nothing and
         * cannot be set.
         *
         * @param available the value
         * @return this builder
         */
        public Builder available(Boolean available) {
            this.available = available;
            return this;
        }

        /**
         * The certifications an organization may require: those the platform asserts on a site or
         * names in a routing policy.
         *
         * @param knownCertifications the value
         * @return this builder
         */
        public Builder knownCertifications(List<String> knownCertifications) {
            this.knownCertifications = Utils.mutableList(knownCertifications);
            return this;
        }

        /**
         * Adds an item to {@code known_certifications}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addKnownCertificationsItem(String item) {
            if (this.knownCertifications == null) {
                this.knownCertifications = new ArrayList<>();
            }
            this.knownCertifications.add(item);
            return this;
        }

        /**
         * Certifications the platform requires of every organization (the rule's platform default):
         * the organization's list keeps them.
         *
         * @param platformCertifications the value
         * @return this builder
         */
        public Builder platformCertifications(List<String> platformCertifications) {
            this.platformCertifications = Utils.mutableList(platformCertifications);
            return this;
        }

        /**
         * Adds an item to {@code platform_certifications}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPlatformCertificationsItem(String item) {
            if (this.platformCertifications == null) {
                this.platformCertifications = new ArrayList<>();
            }
            this.platformCertifications.add(item);
            return this;
        }

        /**
         * The four rules, in dependency order.
         *
         * @param rules the value
         * @return this builder
         */
        public Builder rules(List<InferenceRuleView> rules) {
            this.rules = Utils.mutableList(rules);
            return this;
        }

        /**
         * Adds an item to {@code rules}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRulesItem(InferenceRuleView item) {
            if (this.rules == null) {
                this.rules = new ArrayList<>();
            }
            this.rules.add(item);
            return this;
        }

        /**
         * The platform tag vocabulary: which certifications each tag demands.
         *
         * @param tagRequirements the value
         * @return this builder
         */
        public Builder tagRequirements(List<TagCertificationRequirement> tagRequirements) {
            this.tagRequirements = Utils.mutableList(tagRequirements);
            return this;
        }

        /**
         * Adds an item to {@code tag_requirements}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTagRequirementsItem(TagCertificationRequirement item) {
            if (this.tagRequirements == null) {
                this.tagRequirements = new ArrayList<>();
            }
            this.tagRequirements.add(item);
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
         * The {@code InferenceRulesView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public InferenceRulesView build() {
            Utils.checkRequired(available, "available");
            Utils.checkRequired(knownCertifications, "known_certifications");
            Utils.checkRequired(platformCertifications, "platform_certifications");
            Utils.checkRequired(rules, "rules");
            Utils.checkRequired(tagRequirements, "tag_requirements");
            return new InferenceRulesView(this);
        }
    }

    /**
     * Parse {@code json} as {@code InferenceRulesView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static InferenceRulesView fromJson(String json) {
        return Utils.parse(json, InferenceRulesView.class);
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
