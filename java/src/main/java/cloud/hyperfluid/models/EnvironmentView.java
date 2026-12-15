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

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class EnvironmentView {
    @JsonProperty("access")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<AccessFacts> access = JsonField.missing();

    @JsonProperty("apps")
    private List<PlaceAppView> apps;

    @JsonProperty("checks")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<CheckRun> checks = JsonField.missing();

    @JsonProperty("container_app_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> containerAppId = JsonField.missing();

    @JsonProperty("decommission")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<DecommissionView> decommission = JsonField.missing();

    @JsonProperty("examples")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> examples = JsonField.missing();

    @JsonProperty("harbor")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<EnvironmentHarbor> harbor = JsonField.missing();

    @JsonProperty("kind")
    private EnvironmentKind kind;

    @JsonProperty("observation")
    private Observation observation;

    @JsonProperty("pinned")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ReleaseSummary> pinned = JsonField.missing();

    @JsonProperty("pinned_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> pinnedAt = JsonField.missing();

    @JsonProperty("pinned_by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> pinnedBy = JsonField.missing();

    @JsonProperty("plan")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<PinPlan> plan = JsonField.missing();

    @JsonProperty("resources")
    private List<PlaceResourceView> resources;

    @JsonProperty("reviewed_hash")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> reviewedHash = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private EnvironmentView() {}

    private EnvironmentView(Builder builder) {
        this.access = builder.access;
        this.apps = Utils.copyList(builder.apps);
        this.checks = builder.checks;
        this.containerAppId = builder.containerAppId;
        this.decommission = builder.decommission;
        this.examples = builder.examples;
        this.harbor = builder.harbor;
        this.kind = builder.kind;
        this.observation = builder.observation;
        this.pinned = builder.pinned;
        this.pinnedAt = builder.pinnedAt;
        this.pinnedBy = builder.pinnedBy;
        this.plan = builder.plan;
        this.resources = Utils.copyList(builder.resources);
        this.reviewedHash = builder.reviewedHash;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code EnvironmentView}.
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
        builder.access = access;
        builder.apps = Utils.mutableList(apps);
        builder.checks = checks;
        builder.containerAppId = containerAppId;
        builder.decommission = decommission;
        builder.examples = examples;
        builder.harbor = harbor;
        builder.kind = kind;
        builder.observation = observation;
        builder.pinned = pinned;
        builder.pinnedAt = pinnedAt;
        builder.pinnedBy = pinnedBy;
        builder.plan = plan;
        builder.resources = Utils.mutableList(resources);
        builder.reviewedHash = reviewedHash;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code access} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<AccessFacts> access() {
        return access.asOptional();
    }

    /**
     * Every app it runs, one per part; empty before a pin of a multi-part release, where <code>
     * container_app_id</code> is its only app.
     *
     * @return the value, empty when unset
     */
    public Optional<List<PlaceAppView>> apps() {
        return Optional.ofNullable(apps);
    }

    /**
     * The {@code checks} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<CheckRun> checks() {
        return checks.asOptional();
    }

    /**
     * The {@code container_app_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> containerAppId() {
        return containerAppId.asOptional();
    }

    /**
     * The {@code decommission} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<DecommissionView> decommission() {
        return decommission.asOptional();
    }

    /**
     * The Examples of the Spec version the pinned release is made of: a check run reads as "N of M
     * checked" against it. Absent when nothing is pinned.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> examples() {
        return examples.asOptional();
    }

    /**
     * The {@code harbor} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<EnvironmentHarbor> harbor() {
        return harbor.asOptional();
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public EnvironmentKind kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The {@code observation} property.
     *
     * @return the value, never null
     */
    public Observation observation() {
        return Utils.required(observation, "observation");
    }

    /**
     * The {@code pinned} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ReleaseSummary> pinned() {
        return pinned.asOptional();
    }

    /**
     * The {@code pinned_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> pinnedAt() {
        return pinnedAt.asOptional();
    }

    /**
     * The {@code pinned_by} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> pinnedBy() {
        return pinnedBy.asOptional();
    }

    /**
     * The {@code plan} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<PinPlan> plan() {
        return plan.asOptional();
    }

    /**
     * Its infrastructure (Postgres, buckets), from the ledger.
     *
     * @return the value, empty when unset
     */
    public Optional<List<PlaceResourceView>> resources() {
        return Optional.ofNullable(resources);
    }

    /**
     * The release hash the reviewer saw when this release went to Production.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> reviewedHash() {
        return reviewedHash.asOptional();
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
        EnvironmentView that = (EnvironmentView) o;
        return Objects.equals(access, that.access)
                && Objects.equals(apps, that.apps)
                && Objects.equals(checks, that.checks)
                && Objects.equals(containerAppId, that.containerAppId)
                && Objects.equals(decommission, that.decommission)
                && Objects.equals(examples, that.examples)
                && Objects.equals(harbor, that.harbor)
                && Objects.equals(kind, that.kind)
                && Objects.equals(observation, that.observation)
                && Objects.equals(pinned, that.pinned)
                && Objects.equals(pinnedAt, that.pinnedAt)
                && Objects.equals(pinnedBy, that.pinnedBy)
                && Objects.equals(plan, that.plan)
                && Objects.equals(resources, that.resources)
                && Objects.equals(reviewedHash, that.reviewedHash)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                access,
                apps,
                checks,
                containerAppId,
                decommission,
                examples,
                harbor,
                kind,
                observation,
                pinned,
                pinnedAt,
                pinnedBy,
                plan,
                resources,
                reviewedHash,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "EnvironmentView{"
                + "access="
                + access
                + ", apps="
                + apps
                + ", checks="
                + checks
                + ", containerAppId="
                + containerAppId
                + ", decommission="
                + decommission
                + ", examples="
                + examples
                + ", harbor="
                + harbor
                + ", kind="
                + kind
                + ", observation="
                + observation
                + ", pinned="
                + pinned
                + ", pinnedAt="
                + pinnedAt
                + ", pinnedBy="
                + pinnedBy
                + ", plan="
                + plan
                + ", resources="
                + resources
                + ", reviewedHash="
                + reviewedHash
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link EnvironmentView}. */
    public static final class Builder {
        private JsonField<AccessFacts> access = JsonField.missing();
        private List<PlaceAppView> apps;
        private JsonField<CheckRun> checks = JsonField.missing();
        private JsonField<UUID> containerAppId = JsonField.missing();
        private JsonField<DecommissionView> decommission = JsonField.missing();
        private JsonField<Integer> examples = JsonField.missing();
        private JsonField<EnvironmentHarbor> harbor = JsonField.missing();
        private EnvironmentKind kind;
        private Observation observation;
        private JsonField<ReleaseSummary> pinned = JsonField.missing();
        private JsonField<OffsetDateTime> pinnedAt = JsonField.missing();
        private JsonField<UUID> pinnedBy = JsonField.missing();
        private JsonField<PinPlan> plan = JsonField.missing();
        private List<PlaceResourceView> resources;
        private JsonField<String> reviewedHash = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code access} property.
         *
         * @param access the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder access(AccessFacts access) {
            this.access = JsonField.ofNullable(access);
            return this;
        }

        /**
         * Every app it runs, one per part; empty before a pin of a multi-part release, where <code>
         * container_app_id</code> is its only app.
         *
         * @param apps the value
         * @return this builder
         */
        public Builder apps(List<PlaceAppView> apps) {
            this.apps = Utils.mutableList(apps);
            return this;
        }

        /**
         * Adds an item to {@code apps}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAppsItem(PlaceAppView item) {
            if (this.apps == null) {
                this.apps = new ArrayList<>();
            }
            this.apps.add(item);
            return this;
        }

        /**
         * The {@code checks} property.
         *
         * @param checks the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder checks(CheckRun checks) {
            this.checks = JsonField.ofNullable(checks);
            return this;
        }

        /**
         * The {@code container_app_id} property.
         *
         * @param containerAppId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder containerAppId(UUID containerAppId) {
            this.containerAppId = JsonField.ofNullable(containerAppId);
            return this;
        }

        /**
         * The {@code decommission} property.
         *
         * @param decommission the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder decommission(DecommissionView decommission) {
            this.decommission = JsonField.ofNullable(decommission);
            return this;
        }

        /**
         * The Examples of the Spec version the pinned release is made of: a check run reads as "N
         * of M checked" against it. Absent when nothing is pinned.
         *
         * @param examples the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder examples(Integer examples) {
            this.examples = JsonField.ofNullable(examples);
            return this;
        }

        /**
         * The {@code harbor} property.
         *
         * @param harbor the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder harbor(EnvironmentHarbor harbor) {
            this.harbor = JsonField.ofNullable(harbor);
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(EnvironmentKind kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The {@code observation} property.
         *
         * @param observation the value
         * @return this builder
         */
        public Builder observation(Observation observation) {
            this.observation = observation;
            return this;
        }

        /**
         * The {@code pinned} property.
         *
         * @param pinned the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder pinned(ReleaseSummary pinned) {
            this.pinned = JsonField.ofNullable(pinned);
            return this;
        }

        /**
         * The {@code pinned_at} property.
         *
         * @param pinnedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder pinnedAt(OffsetDateTime pinnedAt) {
            this.pinnedAt = JsonField.ofNullable(pinnedAt);
            return this;
        }

        /**
         * The {@code pinned_by} property.
         *
         * @param pinnedBy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder pinnedBy(UUID pinnedBy) {
            this.pinnedBy = JsonField.ofNullable(pinnedBy);
            return this;
        }

        /**
         * The {@code plan} property.
         *
         * @param plan the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder plan(PinPlan plan) {
            this.plan = JsonField.ofNullable(plan);
            return this;
        }

        /**
         * Its infrastructure (Postgres, buckets), from the ledger.
         *
         * @param resources the value
         * @return this builder
         */
        public Builder resources(List<PlaceResourceView> resources) {
            this.resources = Utils.mutableList(resources);
            return this;
        }

        /**
         * Adds an item to {@code resources}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addResourcesItem(PlaceResourceView item) {
            if (this.resources == null) {
                this.resources = new ArrayList<>();
            }
            this.resources.add(item);
            return this;
        }

        /**
         * The release hash the reviewer saw when this release went to Production.
         *
         * @param reviewedHash the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder reviewedHash(String reviewedHash) {
            this.reviewedHash = JsonField.ofNullable(reviewedHash);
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
         * The {@code EnvironmentView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public EnvironmentView build() {
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(observation, "observation");
            return new EnvironmentView(this);
        }
    }

    /**
     * Parse {@code json} as {@code EnvironmentView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static EnvironmentView fromJson(String json) {
        return Utils.parse(json, EnvironmentView.class);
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
