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
 * What the org home shows, for the calling member only.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class OrgHomeResponse {
    @JsonProperty("attention")
    private List<AttentionItem> attention;

    @JsonProperty("attention_total")
    private Long attentionTotal;

    @JsonProperty("counts")
    private List<KindCount> counts;

    @JsonProperty("created_this_week")
    private Long createdThisWeek;

    @JsonProperty("environments")
    private List<Environment> environments;

    @JsonProperty("organization_has_environments")
    private Boolean organizationHasEnvironments;

    @JsonProperty("recent")
    private List<RecentItem> recent;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private OrgHomeResponse() {}

    private OrgHomeResponse(Builder builder) {
        this.attention = Utils.copyList(builder.attention);
        this.attentionTotal = builder.attentionTotal;
        this.counts = Utils.copyList(builder.counts);
        this.createdThisWeek = builder.createdThisWeek;
        this.environments = Utils.copyList(builder.environments);
        this.organizationHasEnvironments = builder.organizationHasEnvironments;
        this.recent = Utils.copyList(builder.recent);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code OrgHomeResponse}.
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
        builder.attention = Utils.mutableList(attention);
        builder.attentionTotal = attentionTotal;
        builder.counts = Utils.mutableList(counts);
        builder.createdThisWeek = createdThisWeek;
        builder.environments = Utils.mutableList(environments);
        builder.organizationHasEnvironments = organizationHasEnvironments;
        builder.recent = Utils.mutableList(recent);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Failing, or in progress for over 30 minutes: counted from creation while a resource created
     * in the last 24 hours is still being created, otherwise from the phase start where the kind
     * records one; failing first, then the most recent phase, at most 20.
     *
     * @return the value, never null
     */
    public List<AttentionItem> attention() {
        return Utils.required(attention, "attention");
    }

    /**
     * Every resource that is failing or in progress too long, not capped at the 20 listed.
     *
     * @return the value, never null
     */
    public Long attentionTotal() {
        return Utils.required(attentionTotal, "attention_total");
    }

    /**
     * The {@code counts} property.
     *
     * @return the value, never null
     */
    public List<KindCount> counts() {
        return Utils.required(counts, "counts");
    }

    /**
     * Resources created in the last 7 days.
     *
     * @return the value, never null
     */
    public Long createdThisWeek() {
        return Utils.required(createdThisWeek, "created_this_week");
    }

    /**
     * The environments the caller may read.
     *
     * @return the value, never null
     */
    public List<Environment> environments() {
        return Utils.required(environments, "environments");
    }

    /**
     * Whether the organization has any environment at all, readable or not.
     *
     * @return the value, never null
     */
    public Boolean organizationHasEnvironments() {
        return Utils.required(organizationHasEnvironments, "organization_has_environments");
    }

    /**
     * Created in the last 7 days, newest first, at most 10.
     *
     * @return the value, never null
     */
    public List<RecentItem> recent() {
        return Utils.required(recent, "recent");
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
        OrgHomeResponse that = (OrgHomeResponse) o;
        return Objects.equals(attention, that.attention)
                && Objects.equals(attentionTotal, that.attentionTotal)
                && Objects.equals(counts, that.counts)
                && Objects.equals(createdThisWeek, that.createdThisWeek)
                && Objects.equals(environments, that.environments)
                && Objects.equals(organizationHasEnvironments, that.organizationHasEnvironments)
                && Objects.equals(recent, that.recent)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                attention,
                attentionTotal,
                counts,
                createdThisWeek,
                environments,
                organizationHasEnvironments,
                recent,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "OrgHomeResponse{"
                + "attention="
                + attention
                + ", attentionTotal="
                + attentionTotal
                + ", counts="
                + counts
                + ", createdThisWeek="
                + createdThisWeek
                + ", environments="
                + environments
                + ", organizationHasEnvironments="
                + organizationHasEnvironments
                + ", recent="
                + recent
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link OrgHomeResponse}. */
    public static final class Builder {
        private List<AttentionItem> attention;
        private Long attentionTotal;
        private List<KindCount> counts;
        private Long createdThisWeek;
        private List<Environment> environments;
        private Boolean organizationHasEnvironments;
        private List<RecentItem> recent;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Failing, or in progress for over 30 minutes: counted from creation while a resource
         * created in the last 24 hours is still being created, otherwise from the phase start where
         * the kind records one; failing first, then the most recent phase, at most 20.
         *
         * @param attention the value
         * @return this builder
         */
        public Builder attention(List<AttentionItem> attention) {
            this.attention = Utils.mutableList(attention);
            return this;
        }

        /**
         * Adds an item to {@code attention}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAttentionItem(AttentionItem item) {
            if (this.attention == null) {
                this.attention = new ArrayList<>();
            }
            this.attention.add(item);
            return this;
        }

        /**
         * Every resource that is failing or in progress too long, not capped at the 20 listed.
         *
         * @param attentionTotal the value
         * @return this builder
         */
        public Builder attentionTotal(Long attentionTotal) {
            this.attentionTotal = attentionTotal;
            return this;
        }

        /**
         * The {@code counts} property.
         *
         * @param counts the value
         * @return this builder
         */
        public Builder counts(List<KindCount> counts) {
            this.counts = Utils.mutableList(counts);
            return this;
        }

        /**
         * Adds an item to {@code counts}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addCountsItem(KindCount item) {
            if (this.counts == null) {
                this.counts = new ArrayList<>();
            }
            this.counts.add(item);
            return this;
        }

        /**
         * Resources created in the last 7 days.
         *
         * @param createdThisWeek the value
         * @return this builder
         */
        public Builder createdThisWeek(Long createdThisWeek) {
            this.createdThisWeek = createdThisWeek;
            return this;
        }

        /**
         * The environments the caller may read.
         *
         * @param environments the value
         * @return this builder
         */
        public Builder environments(List<Environment> environments) {
            this.environments = Utils.mutableList(environments);
            return this;
        }

        /**
         * Adds an item to {@code environments}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addEnvironmentsItem(Environment item) {
            if (this.environments == null) {
                this.environments = new ArrayList<>();
            }
            this.environments.add(item);
            return this;
        }

        /**
         * Whether the organization has any environment at all, readable or not.
         *
         * @param organizationHasEnvironments the value
         * @return this builder
         */
        public Builder organizationHasEnvironments(Boolean organizationHasEnvironments) {
            this.organizationHasEnvironments = organizationHasEnvironments;
            return this;
        }

        /**
         * Created in the last 7 days, newest first, at most 10.
         *
         * @param recent the value
         * @return this builder
         */
        public Builder recent(List<RecentItem> recent) {
            this.recent = Utils.mutableList(recent);
            return this;
        }

        /**
         * Adds an item to {@code recent}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRecentItem(RecentItem item) {
            if (this.recent == null) {
                this.recent = new ArrayList<>();
            }
            this.recent.add(item);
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
         * The {@code OrgHomeResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public OrgHomeResponse build() {
            Utils.checkRequired(attention, "attention");
            Utils.checkRequired(attentionTotal, "attention_total");
            Utils.checkRequired(counts, "counts");
            Utils.checkRequired(createdThisWeek, "created_this_week");
            Utils.checkRequired(environments, "environments");
            Utils.checkRequired(organizationHasEnvironments, "organization_has_environments");
            Utils.checkRequired(recent, "recent");
            return new OrgHomeResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code OrgHomeResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static OrgHomeResponse fromJson(String json) {
        return Utils.parse(json, OrgHomeResponse.class);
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
