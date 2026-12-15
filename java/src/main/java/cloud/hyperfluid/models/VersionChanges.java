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
import java.util.UUID;

/**
 * What a version changes since the version in use, as an approver reads it. A <code>*_before</code>
 * field is absent on a first version (nothing in use) and present otherwise, equal or not.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class VersionChanges {
    @JsonProperty("checks")
    private Coverage checks;

    @JsonProperty("exposed")
    private List<String> exposed;

    @JsonProperty("exposed_before")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> exposedBefore = JsonField.missing();

    @JsonProperty("in_use_release_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> inUseReleaseId = JsonField.missing();

    @JsonProperty("items")
    private ItemCounts items;

    @JsonProperty("monthly_credits")
    private Long monthlyCredits;

    @JsonProperty("monthly_credits_before")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> monthlyCreditsBefore = JsonField.missing();

    @JsonProperty("resources")
    private List<ResourceChange> resources;

    @JsonProperty("screens")
    private List<ScreenChange> screens;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private VersionChanges() {}

    private VersionChanges(Builder builder) {
        this.checks = builder.checks;
        this.exposed = Utils.copyList(builder.exposed);
        this.exposedBefore = builder.exposedBefore.map(Utils::copyList);
        this.inUseReleaseId = builder.inUseReleaseId;
        this.items = builder.items;
        this.monthlyCredits = builder.monthlyCredits;
        this.monthlyCreditsBefore = builder.monthlyCreditsBefore;
        this.resources = Utils.copyList(builder.resources);
        this.screens = Utils.copyList(builder.screens);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code VersionChanges}.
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
        builder.checks = checks;
        builder.exposed = Utils.mutableList(exposed);
        builder.exposedBefore = exposedBefore.map(Utils::mutableList);
        builder.inUseReleaseId = inUseReleaseId;
        builder.items = items;
        builder.monthlyCredits = monthlyCredits;
        builder.monthlyCreditsBefore = monthlyCreditsBefore;
        builder.resources = Utils.mutableList(resources);
        builder.screens = Utils.mutableList(screens);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code checks} property.
     *
     * @return the value, never null
     */
    public Coverage checks() {
        return Utils.required(checks, "checks");
    }

    /**
     * The parts exposed on their public route, so reachable from outside the organization.
     *
     * @return the value, never null
     */
    public List<String> exposed() {
        return Utils.required(exposed, "exposed");
    }

    /**
     * The {@code exposed_before} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> exposedBefore() {
        return exposedBefore.asOptional();
    }

    /**
     * The release Production runs; absent for a first version.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> inUseReleaseId() {
        return inUseReleaseId.asOptional();
    }

    /**
     * The {@code items} property.
     *
     * @return the value, never null
     */
    public ItemCounts items() {
        return Utils.required(items, "items");
    }

    /**
     * The monthly ceiling of the app's model keys in Production, in credits.
     *
     * @return the value, never null
     */
    public Long monthlyCredits() {
        return Utils.required(monthlyCredits, "monthly_credits");
    }

    /**
     * The {@code monthly_credits_before} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> monthlyCreditsBefore() {
        return monthlyCreditsBefore.asOptional();
    }

    /**
     * The resources added, removed, or whose model changed.
     *
     * @return the value, never null
     */
    public List<ResourceChange> resources() {
        return Utils.required(resources, "resources");
    }

    /**
     * The {@code screens} property.
     *
     * @return the value, never null
     */
    public List<ScreenChange> screens() {
        return Utils.required(screens, "screens");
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
        VersionChanges that = (VersionChanges) o;
        return Objects.equals(checks, that.checks)
                && Objects.equals(exposed, that.exposed)
                && Objects.equals(exposedBefore, that.exposedBefore)
                && Objects.equals(inUseReleaseId, that.inUseReleaseId)
                && Objects.equals(items, that.items)
                && Objects.equals(monthlyCredits, that.monthlyCredits)
                && Objects.equals(monthlyCreditsBefore, that.monthlyCreditsBefore)
                && Objects.equals(resources, that.resources)
                && Objects.equals(screens, that.screens)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                checks,
                exposed,
                exposedBefore,
                inUseReleaseId,
                items,
                monthlyCredits,
                monthlyCreditsBefore,
                resources,
                screens,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "VersionChanges{"
                + "checks="
                + checks
                + ", exposed="
                + exposed
                + ", exposedBefore="
                + exposedBefore
                + ", inUseReleaseId="
                + inUseReleaseId
                + ", items="
                + items
                + ", monthlyCredits="
                + monthlyCredits
                + ", monthlyCreditsBefore="
                + monthlyCreditsBefore
                + ", resources="
                + resources
                + ", screens="
                + screens
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link VersionChanges}. */
    public static final class Builder {
        private Coverage checks;
        private List<String> exposed;
        private JsonField<List<String>> exposedBefore = JsonField.missing();
        private JsonField<UUID> inUseReleaseId = JsonField.missing();
        private ItemCounts items;
        private Long monthlyCredits;
        private JsonField<Long> monthlyCreditsBefore = JsonField.missing();
        private List<ResourceChange> resources;
        private List<ScreenChange> screens;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code checks} property.
         *
         * @param checks the value
         * @return this builder
         */
        public Builder checks(Coverage checks) {
            this.checks = checks;
            return this;
        }

        /**
         * The parts exposed on their public route, so reachable from outside the organization.
         *
         * @param exposed the value
         * @return this builder
         */
        public Builder exposed(List<String> exposed) {
            this.exposed = Utils.mutableList(exposed);
            return this;
        }

        /**
         * Adds an item to {@code exposed}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addExposedItem(String item) {
            if (this.exposed == null) {
                this.exposed = new ArrayList<>();
            }
            this.exposed.add(item);
            return this;
        }

        /**
         * The {@code exposed_before} property.
         *
         * @param exposedBefore the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder exposedBefore(List<String> exposedBefore) {
            this.exposedBefore = JsonField.ofNullable(Utils.mutableList(exposedBefore));
            return this;
        }

        /**
         * Adds an item to {@code exposed_before}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addExposedBeforeItem(String item) {
            List<String> items = this.exposedBefore.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.exposedBefore = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The release Production runs; absent for a first version.
         *
         * @param inUseReleaseId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder inUseReleaseId(UUID inUseReleaseId) {
            this.inUseReleaseId = JsonField.ofNullable(inUseReleaseId);
            return this;
        }

        /**
         * The {@code items} property.
         *
         * @param items the value
         * @return this builder
         */
        public Builder items(ItemCounts items) {
            this.items = items;
            return this;
        }

        /**
         * The monthly ceiling of the app's model keys in Production, in credits.
         *
         * @param monthlyCredits the value
         * @return this builder
         */
        public Builder monthlyCredits(Long monthlyCredits) {
            this.monthlyCredits = monthlyCredits;
            return this;
        }

        /**
         * The {@code monthly_credits_before} property.
         *
         * @param monthlyCreditsBefore the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder monthlyCreditsBefore(Long monthlyCreditsBefore) {
            this.monthlyCreditsBefore = JsonField.ofNullable(monthlyCreditsBefore);
            return this;
        }

        /**
         * The resources added, removed, or whose model changed.
         *
         * @param resources the value
         * @return this builder
         */
        public Builder resources(List<ResourceChange> resources) {
            this.resources = Utils.mutableList(resources);
            return this;
        }

        /**
         * Adds an item to {@code resources}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addResourcesItem(ResourceChange item) {
            if (this.resources == null) {
                this.resources = new ArrayList<>();
            }
            this.resources.add(item);
            return this;
        }

        /**
         * The {@code screens} property.
         *
         * @param screens the value
         * @return this builder
         */
        public Builder screens(List<ScreenChange> screens) {
            this.screens = Utils.mutableList(screens);
            return this;
        }

        /**
         * Adds an item to {@code screens}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addScreensItem(ScreenChange item) {
            if (this.screens == null) {
                this.screens = new ArrayList<>();
            }
            this.screens.add(item);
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
         * The {@code VersionChanges}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public VersionChanges build() {
            Utils.checkRequired(checks, "checks");
            Utils.checkRequired(exposed, "exposed");
            Utils.checkRequired(items, "items");
            Utils.checkRequired(monthlyCredits, "monthly_credits");
            Utils.checkRequired(resources, "resources");
            Utils.checkRequired(screens, "screens");
            return new VersionChanges(this);
        }
    }

    /**
     * Parse {@code json} as {@code VersionChanges}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static VersionChanges fromJson(String json) {
        return Utils.parse(json, VersionChanges.class);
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
