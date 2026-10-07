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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class OrganizationWorkloadView {
    @JsonProperty("harbors")
    private List<HarborPosture> harbors;

    @JsonProperty("pipeline")
    private ScanPipelineHealth pipeline;

    @JsonProperty("posture")
    private OrgPosture posture;

    @JsonProperty("scanned_within_schedule_pct")
    private Double scannedWithinSchedulePct;

    @JsonProperty("stale")
    private List<ImagePosture> stale;

    @JsonProperty("workloads")
    private List<WorkloadRow> workloads;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private OrganizationWorkloadView() {}

    private OrganizationWorkloadView(Builder builder) {
        this.harbors = Utils.copyList(builder.harbors);
        this.pipeline = builder.pipeline;
        this.posture = builder.posture;
        this.scannedWithinSchedulePct = builder.scannedWithinSchedulePct;
        this.stale = Utils.copyList(builder.stale);
        this.workloads = Utils.copyList(builder.workloads);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code OrganizationWorkloadView}.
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
        builder.harbors = Utils.mutableList(harbors);
        builder.pipeline = pipeline;
        builder.posture = posture;
        builder.scannedWithinSchedulePct = scannedWithinSchedulePct;
        builder.stale = Utils.mutableList(stale);
        builder.workloads = Utils.mutableList(workloads);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Per-harbor rollup within this view, so a console harbor page doesn't need a second round trip
     * — computed from <code>workloads</code> above, not a separate query.
     *
     * @return the value, never null
     */
    public List<HarborPosture> harbors() {
        return Utils.required(harbors, "harbors");
    }

    /**
     * The {@code pipeline} property.
     *
     * @return the value, never null
     */
    public ScanPipelineHealth pipeline() {
        return Utils.required(pipeline, "pipeline");
    }

    /**
     * The {@code posture} property.
     *
     * @return the value, never null
     */
    public OrgPosture posture() {
        return Utils.required(posture, "posture");
    }

    /**
     * Org/bucket-scoped: <code>%</code> of THIS view's own distinct digests currently <code>Fresh
     * </code> under the org's effective interval (mirrors the platform-wide <code>
     * WorkloadSecurityTiles::scanned_within_schedule_pct</code>, narrowed to this view).
     *
     * @return the value, never null
     */
    public Double scannedWithinSchedulePct() {
        return Utils.required(scannedWithinSchedulePct, "scanned_within_schedule_pct");
    }

    /**
     * This view's own stale images (narrowed from the platform-wide <code>
     * WorkloadSecurityOverview.stale</code>), worst-first.
     *
     * @return the value, never null
     */
    public List<ImagePosture> stale() {
        return Utils.required(stale, "stale");
    }

    /**
     * The {@code workloads} property.
     *
     * @return the value, never null
     */
    public List<WorkloadRow> workloads() {
        return Utils.required(workloads, "workloads");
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
        OrganizationWorkloadView that = (OrganizationWorkloadView) o;
        return Objects.equals(harbors, that.harbors)
                && Objects.equals(pipeline, that.pipeline)
                && Objects.equals(posture, that.posture)
                && Objects.equals(scannedWithinSchedulePct, that.scannedWithinSchedulePct)
                && Objects.equals(stale, that.stale)
                && Objects.equals(workloads, that.workloads)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                harbors,
                pipeline,
                posture,
                scannedWithinSchedulePct,
                stale,
                workloads,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "OrganizationWorkloadView{"
                + "harbors="
                + harbors
                + ", pipeline="
                + pipeline
                + ", posture="
                + posture
                + ", scannedWithinSchedulePct="
                + scannedWithinSchedulePct
                + ", stale="
                + stale
                + ", workloads="
                + workloads
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link OrganizationWorkloadView}. */
    public static final class Builder {
        private List<HarborPosture> harbors;
        private ScanPipelineHealth pipeline;
        private OrgPosture posture;
        private Double scannedWithinSchedulePct;
        private List<ImagePosture> stale;
        private List<WorkloadRow> workloads;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Per-harbor rollup within this view, so a console harbor page doesn't need a second round
         * trip — computed from <code>workloads</code> above, not a separate query.
         *
         * @param harbors the value
         * @return this builder
         */
        public Builder harbors(List<HarborPosture> harbors) {
            this.harbors = Utils.mutableList(harbors);
            return this;
        }

        /**
         * Adds an item to {@code harbors}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addHarborsItem(HarborPosture item) {
            if (this.harbors == null) {
                this.harbors = new ArrayList<>();
            }
            this.harbors.add(item);
            return this;
        }

        /**
         * The {@code pipeline} property.
         *
         * @param pipeline the value
         * @return this builder
         */
        public Builder pipeline(ScanPipelineHealth pipeline) {
            this.pipeline = pipeline;
            return this;
        }

        /**
         * The {@code posture} property.
         *
         * @param posture the value
         * @return this builder
         */
        public Builder posture(OrgPosture posture) {
            this.posture = posture;
            return this;
        }

        /**
         * Org/bucket-scoped: <code>%</code> of THIS view's own distinct digests currently <code>
         * Fresh</code> under the org's effective interval (mirrors the platform-wide <code>
         * WorkloadSecurityTiles::scanned_within_schedule_pct</code>, narrowed to this view).
         *
         * @param scannedWithinSchedulePct the value
         * @return this builder
         */
        public Builder scannedWithinSchedulePct(Double scannedWithinSchedulePct) {
            this.scannedWithinSchedulePct = scannedWithinSchedulePct;
            return this;
        }

        /**
         * This view's own stale images (narrowed from the platform-wide <code>
         * WorkloadSecurityOverview.stale</code>), worst-first.
         *
         * @param stale the value
         * @return this builder
         */
        public Builder stale(List<ImagePosture> stale) {
            this.stale = Utils.mutableList(stale);
            return this;
        }

        /**
         * Adds an item to {@code stale}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addStaleItem(ImagePosture item) {
            if (this.stale == null) {
                this.stale = new ArrayList<>();
            }
            this.stale.add(item);
            return this;
        }

        /**
         * The {@code workloads} property.
         *
         * @param workloads the value
         * @return this builder
         */
        public Builder workloads(List<WorkloadRow> workloads) {
            this.workloads = Utils.mutableList(workloads);
            return this;
        }

        /**
         * Adds an item to {@code workloads}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addWorkloadsItem(WorkloadRow item) {
            if (this.workloads == null) {
                this.workloads = new ArrayList<>();
            }
            this.workloads.add(item);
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
         * The {@code OrganizationWorkloadView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public OrganizationWorkloadView build() {
            Utils.checkRequired(harbors, "harbors");
            Utils.checkRequired(pipeline, "pipeline");
            Utils.checkRequired(posture, "posture");
            Utils.checkRequired(scannedWithinSchedulePct, "scanned_within_schedule_pct");
            Utils.checkRequired(stale, "stale");
            Utils.checkRequired(workloads, "workloads");
            return new OrganizationWorkloadView(this);
        }
    }

    /**
     * Parse {@code json} as {@code OrganizationWorkloadView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static OrganizationWorkloadView fromJson(String json) {
        return Utils.parse(json, OrganizationWorkloadView.class);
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
