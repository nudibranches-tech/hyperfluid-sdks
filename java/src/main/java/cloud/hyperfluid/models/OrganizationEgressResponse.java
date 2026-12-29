// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.JsonField;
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
import java.util.Optional;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class OrganizationEgressResponse {
    @JsonProperty("dropped_applied")
    private List<String> droppedApplied;

    @JsonProperty("follows_platform")
    private Boolean followsPlatform;

    @JsonProperty("items")
    private List<LevelItemDto> items;

    @JsonProperty("list_missing")
    private Boolean listMissing;

    @JsonProperty("list_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> listName = JsonField.missing();

    @JsonProperty("offers")
    private List<EgressOfferDto> offers;

    @JsonProperty("openings")
    private List<EgressOpeningDto> openings;

    @JsonProperty("report")
    private EgressLevelReportDto report;

    @JsonProperty("required")
    private List<EgressRequiredRuleDto> required;

    @JsonProperty("resource_version")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> resourceVersion = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private OrganizationEgressResponse() {}

    private OrganizationEgressResponse(Builder builder) {
        this.droppedApplied = Utils.copyList(builder.droppedApplied);
        this.followsPlatform = builder.followsPlatform;
        this.items = Utils.copyList(builder.items);
        this.listMissing = builder.listMissing;
        this.listName = builder.listName;
        this.offers = Utils.copyList(builder.offers);
        this.openings = Utils.copyList(builder.openings);
        this.report = builder.report;
        this.required = Utils.copyList(builder.required);
        this.resourceVersion = builder.resourceVersion;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code OrganizationEgressResponse}.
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
        builder.droppedApplied = Utils.mutableList(droppedApplied);
        builder.followsPlatform = followsPlatform;
        builder.items = Utils.mutableList(items);
        builder.listMissing = listMissing;
        builder.listName = listName;
        builder.offers = Utils.mutableList(offers);
        builder.openings = Utils.mutableList(openings);
        builder.report = report;
        builder.required = Utils.mutableList(required);
        builder.resourceVersion = resourceVersion;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Applied rules an environment with its own list dropped: <code>
     * "&lt;environment slug&gt;: &lt;destination&gt;"</code>.
     *
     * @return the value, never null
     */
    public List<String> droppedApplied() {
        return Utils.required(droppedApplied, "dropped_applied");
    }

    /**
     * The {@code follows_platform} property.
     *
     * @return the value, never null
     */
    public Boolean followsPlatform() {
        return Utils.required(followsPlatform, "follows_platform");
    }

    /**
     * The {@code items} property.
     *
     * @return the value, never null
     */
    public List<LevelItemDto> items() {
        return Utils.required(items, "items");
    }

    /**
     * The list it names does not exist: the organization holds nothing.
     *
     * @return the value, never null
     */
    public Boolean listMissing() {
        return Utils.required(listMissing, "list_missing");
    }

    /**
     * The organization's own list, when it keeps one.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> listName() {
        return listName.asOptional();
    }

    /**
     * Empty when following the platform.
     *
     * @return the value, never null
     */
    public List<EgressOfferDto> offers() {
        return Utils.required(offers, "offers");
    }

    /**
     * What the platform opened for this organization alone.
     *
     * @return the value, never null
     */
    public List<EgressOpeningDto> openings() {
        return Utils.required(openings, "openings");
    }

    /**
     * The {@code report} property.
     *
     * @return the value, never null
     */
    public EgressLevelReportDto report() {
        return Utils.required(report, "report");
    }

    /**
     * What every workload of the organization reaches, whatever the lists.
     *
     * @return the value, never null
     */
    public List<EgressRequiredRuleDto> required() {
        return Utils.required(required, "required");
    }

    /**
     * The version of the organization's own list as read, when it keeps one. Give it back as <code>
     * resource_version</code> on the level write: a list that changed since (an entry a reviewer
     * accepted) is not overwritten (409 <code>concurrent_write</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> resourceVersion() {
        return resourceVersion.asOptional();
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
        OrganizationEgressResponse that = (OrganizationEgressResponse) o;
        return Objects.equals(droppedApplied, that.droppedApplied)
                && Objects.equals(followsPlatform, that.followsPlatform)
                && Objects.equals(items, that.items)
                && Objects.equals(listMissing, that.listMissing)
                && Objects.equals(listName, that.listName)
                && Objects.equals(offers, that.offers)
                && Objects.equals(openings, that.openings)
                && Objects.equals(report, that.report)
                && Objects.equals(required, that.required)
                && Objects.equals(resourceVersion, that.resourceVersion)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                droppedApplied,
                followsPlatform,
                items,
                listMissing,
                listName,
                offers,
                openings,
                report,
                required,
                resourceVersion,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "OrganizationEgressResponse{"
                + "droppedApplied="
                + droppedApplied
                + ", followsPlatform="
                + followsPlatform
                + ", items="
                + items
                + ", listMissing="
                + listMissing
                + ", listName="
                + listName
                + ", offers="
                + offers
                + ", openings="
                + openings
                + ", report="
                + report
                + ", required="
                + required
                + ", resourceVersion="
                + resourceVersion
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link OrganizationEgressResponse}. */
    public static final class Builder {
        private List<String> droppedApplied;
        private Boolean followsPlatform;
        private List<LevelItemDto> items;
        private Boolean listMissing;
        private JsonField<String> listName = JsonField.missing();
        private List<EgressOfferDto> offers;
        private List<EgressOpeningDto> openings;
        private EgressLevelReportDto report;
        private List<EgressRequiredRuleDto> required;
        private JsonField<String> resourceVersion = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Applied rules an environment with its own list dropped: <code>
         * "&lt;environment slug&gt;: &lt;destination&gt;"</code>.
         *
         * @param droppedApplied the value
         * @return this builder
         */
        public Builder droppedApplied(List<String> droppedApplied) {
            this.droppedApplied = Utils.mutableList(droppedApplied);
            return this;
        }

        /**
         * Adds an item to {@code dropped_applied}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addDroppedAppliedItem(String item) {
            if (this.droppedApplied == null) {
                this.droppedApplied = new ArrayList<>();
            }
            this.droppedApplied.add(item);
            return this;
        }

        /**
         * The {@code follows_platform} property.
         *
         * @param followsPlatform the value
         * @return this builder
         */
        public Builder followsPlatform(Boolean followsPlatform) {
            this.followsPlatform = followsPlatform;
            return this;
        }

        /**
         * The {@code items} property.
         *
         * @param items the value
         * @return this builder
         */
        public Builder items(List<LevelItemDto> items) {
            this.items = Utils.mutableList(items);
            return this;
        }

        /**
         * Adds an item to {@code items}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addItemsItem(LevelItemDto item) {
            if (this.items == null) {
                this.items = new ArrayList<>();
            }
            this.items.add(item);
            return this;
        }

        /**
         * The list it names does not exist: the organization holds nothing.
         *
         * @param listMissing the value
         * @return this builder
         */
        public Builder listMissing(Boolean listMissing) {
            this.listMissing = listMissing;
            return this;
        }

        /**
         * The organization's own list, when it keeps one.
         *
         * @param listName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder listName(String listName) {
            this.listName = JsonField.ofNullable(listName);
            return this;
        }

        /**
         * Empty when following the platform.
         *
         * @param offers the value
         * @return this builder
         */
        public Builder offers(List<EgressOfferDto> offers) {
            this.offers = Utils.mutableList(offers);
            return this;
        }

        /**
         * Adds an item to {@code offers}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addOffersItem(EgressOfferDto item) {
            if (this.offers == null) {
                this.offers = new ArrayList<>();
            }
            this.offers.add(item);
            return this;
        }

        /**
         * What the platform opened for this organization alone.
         *
         * @param openings the value
         * @return this builder
         */
        public Builder openings(List<EgressOpeningDto> openings) {
            this.openings = Utils.mutableList(openings);
            return this;
        }

        /**
         * Adds an item to {@code openings}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addOpeningsItem(EgressOpeningDto item) {
            if (this.openings == null) {
                this.openings = new ArrayList<>();
            }
            this.openings.add(item);
            return this;
        }

        /**
         * The {@code report} property.
         *
         * @param report the value
         * @return this builder
         */
        public Builder report(EgressLevelReportDto report) {
            this.report = report;
            return this;
        }

        /**
         * What every workload of the organization reaches, whatever the lists.
         *
         * @param required the value
         * @return this builder
         */
        public Builder required(List<EgressRequiredRuleDto> required) {
            this.required = Utils.mutableList(required);
            return this;
        }

        /**
         * Adds an item to {@code required}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRequiredItem(EgressRequiredRuleDto item) {
            if (this.required == null) {
                this.required = new ArrayList<>();
            }
            this.required.add(item);
            return this;
        }

        /**
         * The version of the organization's own list as read, when it keeps one. Give it back as
         * <code>resource_version</code> on the level write: a list that changed since (an entry a
         * reviewer accepted) is not overwritten (409 <code>concurrent_write</code>).
         *
         * @param resourceVersion the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder resourceVersion(String resourceVersion) {
            this.resourceVersion = JsonField.ofNullable(resourceVersion);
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
         * The {@code OrganizationEgressResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public OrganizationEgressResponse build() {
            Utils.checkRequired(droppedApplied, "dropped_applied");
            Utils.checkRequired(followsPlatform, "follows_platform");
            Utils.checkRequired(items, "items");
            Utils.checkRequired(listMissing, "list_missing");
            Utils.checkRequired(offers, "offers");
            Utils.checkRequired(openings, "openings");
            Utils.checkRequired(report, "report");
            Utils.checkRequired(required, "required");
            return new OrganizationEgressResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code OrganizationEgressResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static OrganizationEgressResponse fromJson(String json) {
        return Utils.parse(json, OrganizationEgressResponse.class);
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
