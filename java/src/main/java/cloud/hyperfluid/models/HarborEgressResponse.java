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
public final class HarborEgressResponse {
    @JsonProperty("follows_organization")
    private Boolean followsOrganization;

    @JsonProperty("items")
    private List<LevelItemDto> items;

    @JsonProperty("list_missing")
    private Boolean listMissing;

    @JsonProperty("list_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> listName = JsonField.missing();

    @JsonProperty("lists")
    private List<EgressListDto> lists;

    @JsonProperty("not_covered")
    private List<HarborEgressEntryDto> notCovered;

    @JsonProperty("report")
    private EgressLevelReportDto report;

    @JsonProperty("resource_version")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> resourceVersion = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private HarborEgressResponse() {}

    private HarborEgressResponse(Builder builder) {
        this.followsOrganization = builder.followsOrganization;
        this.items = Utils.copyList(builder.items);
        this.listMissing = builder.listMissing;
        this.listName = builder.listName;
        this.lists = Utils.copyList(builder.lists);
        this.notCovered = Utils.copyList(builder.notCovered);
        this.report = builder.report;
        this.resourceVersion = builder.resourceVersion;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code HarborEgressResponse}.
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
        builder.followsOrganization = followsOrganization;
        builder.items = Utils.mutableList(items);
        builder.listMissing = listMissing;
        builder.listName = listName;
        builder.lists = Utils.mutableList(lists);
        builder.notCovered = Utils.mutableList(notCovered);
        builder.report = report;
        builder.resourceVersion = resourceVersion;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code follows_organization} property.
     *
     * @return the value, never null
     */
    public Boolean followsOrganization() {
        return Utils.required(followsOrganization, "follows_organization");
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
     * The list it names does not exist: the environment holds nothing.
     *
     * @return the value, never null
     */
    public Boolean listMissing() {
        return Utils.required(listMissing, "list_missing");
    }

    /**
     * The environment's own list, when it keeps one.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> listName() {
        return listName.asOptional();
    }

    /**
     * The attachable lists (never the environment's own list).
     *
     * @return the value, never null
     */
    public List<EgressListDto> lists() {
        return Utils.required(lists, "lists");
    }

    /**
     * Entries of the environment's own list the organization does not hold.
     *
     * @return the value, never null
     */
    public List<HarborEgressEntryDto> notCovered() {
        return Utils.required(notCovered, "not_covered");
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
     * The version of the environment's own list as read, when it keeps one. Give it back as <code>
     * resource_version</code> on the level write (409 <code>concurrent_write</code> when the list
     * changed since).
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
        HarborEgressResponse that = (HarborEgressResponse) o;
        return Objects.equals(followsOrganization, that.followsOrganization)
                && Objects.equals(items, that.items)
                && Objects.equals(listMissing, that.listMissing)
                && Objects.equals(listName, that.listName)
                && Objects.equals(lists, that.lists)
                && Objects.equals(notCovered, that.notCovered)
                && Objects.equals(report, that.report)
                && Objects.equals(resourceVersion, that.resourceVersion)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                followsOrganization,
                items,
                listMissing,
                listName,
                lists,
                notCovered,
                report,
                resourceVersion,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "HarborEgressResponse{"
                + "followsOrganization="
                + followsOrganization
                + ", items="
                + items
                + ", listMissing="
                + listMissing
                + ", listName="
                + listName
                + ", lists="
                + lists
                + ", notCovered="
                + notCovered
                + ", report="
                + report
                + ", resourceVersion="
                + resourceVersion
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link HarborEgressResponse}. */
    public static final class Builder {
        private Boolean followsOrganization;
        private List<LevelItemDto> items;
        private Boolean listMissing;
        private JsonField<String> listName = JsonField.missing();
        private List<EgressListDto> lists;
        private List<HarborEgressEntryDto> notCovered;
        private EgressLevelReportDto report;
        private JsonField<String> resourceVersion = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code follows_organization} property.
         *
         * @param followsOrganization the value
         * @return this builder
         */
        public Builder followsOrganization(Boolean followsOrganization) {
            this.followsOrganization = followsOrganization;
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
         * The list it names does not exist: the environment holds nothing.
         *
         * @param listMissing the value
         * @return this builder
         */
        public Builder listMissing(Boolean listMissing) {
            this.listMissing = listMissing;
            return this;
        }

        /**
         * The environment's own list, when it keeps one.
         *
         * @param listName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder listName(String listName) {
            this.listName = JsonField.ofNullable(listName);
            return this;
        }

        /**
         * The attachable lists (never the environment's own list).
         *
         * @param lists the value
         * @return this builder
         */
        public Builder lists(List<EgressListDto> lists) {
            this.lists = Utils.mutableList(lists);
            return this;
        }

        /**
         * Adds an item to {@code lists}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addListsItem(EgressListDto item) {
            if (this.lists == null) {
                this.lists = new ArrayList<>();
            }
            this.lists.add(item);
            return this;
        }

        /**
         * Entries of the environment's own list the organization does not hold.
         *
         * @param notCovered the value
         * @return this builder
         */
        public Builder notCovered(List<HarborEgressEntryDto> notCovered) {
            this.notCovered = Utils.mutableList(notCovered);
            return this;
        }

        /**
         * Adds an item to {@code not_covered}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addNotCoveredItem(HarborEgressEntryDto item) {
            if (this.notCovered == null) {
                this.notCovered = new ArrayList<>();
            }
            this.notCovered.add(item);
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
         * The version of the environment's own list as read, when it keeps one. Give it back as
         * <code>resource_version</code> on the level write (409 <code>concurrent_write</code> when
         * the list changed since).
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
         * The {@code HarborEgressResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public HarborEgressResponse build() {
            Utils.checkRequired(followsOrganization, "follows_organization");
            Utils.checkRequired(items, "items");
            Utils.checkRequired(listMissing, "list_missing");
            Utils.checkRequired(lists, "lists");
            Utils.checkRequired(notCovered, "not_covered");
            Utils.checkRequired(report, "report");
            return new HarborEgressResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code HarborEgressResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static HarborEgressResponse fromJson(String json) {
        return Utils.parse(json, HarborEgressResponse.class);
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
