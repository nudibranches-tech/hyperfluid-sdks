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
 * What the Production pin of a release asks under the catalog's rules (<code>
 * GET .../releases/{id}/rules</code>), against what Production runs.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ReleaseRules {
    @JsonProperty("can_approve")
    private List<UUID> canApprove;

    @JsonProperty("facts")
    private VersionFacts facts;

    @JsonProperty("needed")
    private List<NeededApproval> needed;

    @JsonProperty("partial")
    private Boolean partial;

    @JsonProperty("rules")
    private List<RuleRef> rules;

    @JsonProperty("subject_hash")
    private String subjectHash;

    @JsonProperty("unmet")
    private List<NeededApproval> unmet;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ReleaseRules() {}

    private ReleaseRules(Builder builder) {
        this.canApprove = Utils.copyList(builder.canApprove);
        this.facts = builder.facts;
        this.needed = Utils.copyList(builder.needed);
        this.partial = builder.partial;
        this.rules = Utils.copyList(builder.rules);
        this.subjectHash = builder.subjectHash;
        this.unmet = Utils.copyList(builder.unmet);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ReleaseRules}.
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
        builder.canApprove = Utils.mutableList(canApprove);
        builder.facts = facts;
        builder.needed = Utils.mutableList(needed);
        builder.partial = partial;
        builder.rules = Utils.mutableList(rules);
        builder.subjectHash = subjectHash;
        builder.unmet = Utils.mutableList(unmet);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The rules of <code>unmet</code> the caller may approve on the release now.
     *
     * @return the value, never null
     */
    public List<UUID> canApprove() {
        return Utils.required(canApprove, "can_approve");
    }

    /**
     * The {@code facts} property.
     *
     * @return the value, never null
     */
    public VersionFacts facts() {
        return Utils.required(facts, "facts");
    }

    /**
     * Every approval the release needs, each approver resolved without the writers of what it
     * carries.
     *
     * @return the value, never null
     */
    public List<NeededApproval> needed() {
        return Utils.required(needed, "needed");
    }

    /**
     * The organization's models could not be read (see [<code>RulesEvaluation::partial</code>]).
     *
     * @return the value, never null
     */
    public Boolean partial() {
        return Utils.required(partial, "partial");
    }

    /**
     * The rules evaluated, at their versions.
     *
     * @return the value, never null
     */
    public List<RuleRef> rules() {
        return Utils.required(rules, "rules");
    }

    /**
     * What an approval of the release binds to: send it back with one.
     *
     * @return the value, never null
     */
    public String subjectHash() {
        return Utils.required(subjectHash, "subject_hash");
    }

    /**
     * The approvals neither its Changes nor the release itself hold: the pin is refused (<code>
     * rules_not_approved</code>) until they are given, here or on the Changes.
     *
     * @return the value, never null
     */
    public List<NeededApproval> unmet() {
        return Utils.required(unmet, "unmet");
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
        ReleaseRules that = (ReleaseRules) o;
        return Objects.equals(canApprove, that.canApprove)
                && Objects.equals(facts, that.facts)
                && Objects.equals(needed, that.needed)
                && Objects.equals(partial, that.partial)
                && Objects.equals(rules, that.rules)
                && Objects.equals(subjectHash, that.subjectHash)
                && Objects.equals(unmet, that.unmet)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                canApprove,
                facts,
                needed,
                partial,
                rules,
                subjectHash,
                unmet,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ReleaseRules{"
                + "canApprove="
                + canApprove
                + ", facts="
                + facts
                + ", needed="
                + needed
                + ", partial="
                + partial
                + ", rules="
                + rules
                + ", subjectHash="
                + subjectHash
                + ", unmet="
                + unmet
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ReleaseRules}. */
    public static final class Builder {
        private List<UUID> canApprove;
        private VersionFacts facts;
        private List<NeededApproval> needed;
        private Boolean partial;
        private List<RuleRef> rules;
        private String subjectHash;
        private List<NeededApproval> unmet;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The rules of <code>unmet</code> the caller may approve on the release now.
         *
         * @param canApprove the value
         * @return this builder
         */
        public Builder canApprove(List<UUID> canApprove) {
            this.canApprove = Utils.mutableList(canApprove);
            return this;
        }

        /**
         * Adds an item to {@code can_approve}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addCanApproveItem(UUID item) {
            if (this.canApprove == null) {
                this.canApprove = new ArrayList<>();
            }
            this.canApprove.add(item);
            return this;
        }

        /**
         * The {@code facts} property.
         *
         * @param facts the value
         * @return this builder
         */
        public Builder facts(VersionFacts facts) {
            this.facts = facts;
            return this;
        }

        /**
         * Every approval the release needs, each approver resolved without the writers of what it
         * carries.
         *
         * @param needed the value
         * @return this builder
         */
        public Builder needed(List<NeededApproval> needed) {
            this.needed = Utils.mutableList(needed);
            return this;
        }

        /**
         * Adds an item to {@code needed}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addNeededItem(NeededApproval item) {
            if (this.needed == null) {
                this.needed = new ArrayList<>();
            }
            this.needed.add(item);
            return this;
        }

        /**
         * The organization's models could not be read (see [<code>RulesEvaluation::partial</code>
         * ]).
         *
         * @param partial the value
         * @return this builder
         */
        public Builder partial(Boolean partial) {
            this.partial = partial;
            return this;
        }

        /**
         * The rules evaluated, at their versions.
         *
         * @param rules the value
         * @return this builder
         */
        public Builder rules(List<RuleRef> rules) {
            this.rules = Utils.mutableList(rules);
            return this;
        }

        /**
         * Adds an item to {@code rules}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRulesItem(RuleRef item) {
            if (this.rules == null) {
                this.rules = new ArrayList<>();
            }
            this.rules.add(item);
            return this;
        }

        /**
         * What an approval of the release binds to: send it back with one.
         *
         * @param subjectHash the value
         * @return this builder
         */
        public Builder subjectHash(String subjectHash) {
            this.subjectHash = subjectHash;
            return this;
        }

        /**
         * The approvals neither its Changes nor the release itself hold: the pin is refused (<code>
         * rules_not_approved</code>) until they are given, here or on the Changes.
         *
         * @param unmet the value
         * @return this builder
         */
        public Builder unmet(List<NeededApproval> unmet) {
            this.unmet = Utils.mutableList(unmet);
            return this;
        }

        /**
         * Adds an item to {@code unmet}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addUnmetItem(NeededApproval item) {
            if (this.unmet == null) {
                this.unmet = new ArrayList<>();
            }
            this.unmet.add(item);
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
         * The {@code ReleaseRules}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ReleaseRules build() {
            Utils.checkRequired(canApprove, "can_approve");
            Utils.checkRequired(facts, "facts");
            Utils.checkRequired(needed, "needed");
            Utils.checkRequired(partial, "partial");
            Utils.checkRequired(rules, "rules");
            Utils.checkRequired(subjectHash, "subject_hash");
            Utils.checkRequired(unmet, "unmet");
            return new ReleaseRules(this);
        }
    }

    /**
     * Parse {@code json} as {@code ReleaseRules}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ReleaseRules fromJson(String json) {
        return Utils.parse(json, ReleaseRules.class);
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
