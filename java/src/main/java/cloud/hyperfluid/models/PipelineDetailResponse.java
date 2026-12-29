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
public final class PipelineDetailResponse {
    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("destination_prefix")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> destinationPrefix = JsonField.missing();

    @JsonProperty("egress")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<WorkloadEgress> egress = JsonField.missing();

    @JsonProperty("egress_status")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<WorkloadEgressStatus> egressStatus = JsonField.missing();

    @JsonProperty("groups")
    private List<PipelineDetailGroup> groups;

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("name")
    private String name;

    @JsonProperty("off_peak")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffPeakMode> offPeak = JsonField.missing();

    @JsonProperty("schedule")
    private String schedule;

    @JsonProperty("status")
    private Boolean status;

    @JsonProperty("suspended")
    private Boolean suspended;

    @JsonProperty("type")
    private String type;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PipelineDetailResponse() {}

    private PipelineDetailResponse(Builder builder) {
        this.createdAt = builder.createdAt;
        this.destinationPrefix = builder.destinationPrefix;
        this.egress = builder.egress;
        this.egressStatus = builder.egressStatus;
        this.groups = Utils.copyList(builder.groups);
        this.harborId = builder.harborId;
        this.id = builder.id;
        this.name = builder.name;
        this.offPeak = builder.offPeak;
        this.schedule = builder.schedule;
        this.status = builder.status;
        this.suspended = builder.suspended;
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PipelineDetailResponse}.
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
        builder.createdAt = createdAt;
        builder.destinationPrefix = destinationPrefix;
        builder.egress = egress;
        builder.egressStatus = egressStatus;
        builder.groups = Utils.mutableList(groups);
        builder.harborId = harborId;
        builder.id = id;
        builder.name = name;
        builder.offPeak = offPeak;
        builder.schedule = schedule;
        builder.status = status;
        builder.suspended = suspended;
        builder.type = type;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code created_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
    }

    /**
     * The destination prefix applied to all files written to the destination bucket. Used to
     * construct the correct S3 browser path from a source-relative ref key.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> destinationPrefix() {
        return destinationPrefix.asOptional();
    }

    /**
     * The {@code egress} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<WorkloadEgress> egress() {
        return egress.asOptional();
    }

    /**
     * The {@code egress_status} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<WorkloadEgressStatus> egressStatus() {
        return egressStatus.asOptional();
    }

    /**
     * The {@code groups} property.
     *
     * @return the value, never null
     */
    public List<PipelineDetailGroup> groups() {
        return Utils.required(groups, "groups");
    }

    /**
     * The harbor the pipeline belongs to; the pipeline runs in that harbor's namespace.
     *
     * @return the value, never null
     */
    public UUID harborId() {
        return Utils.required(harborId, "harbor_id");
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public UUID id() {
        return Utils.required(id, "id");
    }

    /**
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code off_peak} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffPeakMode> offPeak() {
        return offPeak.asOptional();
    }

    /**
     * Cron expression for scheduled pipelines, or "one_off" for one-time runs.
     *
     * @return the value, never null
     */
    public String schedule() {
        return Utils.required(schedule, "schedule");
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public Boolean status() {
        return Utils.required(status, "status");
    }

    /**
     * The {@code suspended} property.
     *
     * @return the value, never null
     */
    public Boolean suspended() {
        return Utils.required(suspended, "suspended");
    }

    /**
     * The {@code type} property.
     *
     * @return the value, never null
     */
    public String type() {
        return Utils.required(type, "type");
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
        PipelineDetailResponse that = (PipelineDetailResponse) o;
        return Objects.equals(createdAt, that.createdAt)
                && Objects.equals(destinationPrefix, that.destinationPrefix)
                && Objects.equals(egress, that.egress)
                && Objects.equals(egressStatus, that.egressStatus)
                && Objects.equals(groups, that.groups)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(id, that.id)
                && Objects.equals(name, that.name)
                && Objects.equals(offPeak, that.offPeak)
                && Objects.equals(schedule, that.schedule)
                && Objects.equals(status, that.status)
                && Objects.equals(suspended, that.suspended)
                && Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                createdAt,
                destinationPrefix,
                egress,
                egressStatus,
                groups,
                harborId,
                id,
                name,
                offPeak,
                schedule,
                status,
                suspended,
                type,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "PipelineDetailResponse{"
                + "createdAt="
                + createdAt
                + ", destinationPrefix="
                + destinationPrefix
                + ", egress="
                + egress
                + ", egressStatus="
                + egressStatus
                + ", groups="
                + groups
                + ", harborId="
                + harborId
                + ", id="
                + id
                + ", name="
                + name
                + ", offPeak="
                + offPeak
                + ", schedule="
                + schedule
                + ", status="
                + status
                + ", suspended="
                + suspended
                + ", type="
                + type
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PipelineDetailResponse}. */
    public static final class Builder {
        private OffsetDateTime createdAt;
        private JsonField<String> destinationPrefix = JsonField.missing();
        private JsonField<WorkloadEgress> egress = JsonField.missing();
        private JsonField<WorkloadEgressStatus> egressStatus = JsonField.missing();
        private List<PipelineDetailGroup> groups;
        private UUID harborId;
        private UUID id;
        private String name;
        private JsonField<OffPeakMode> offPeak = JsonField.missing();
        private String schedule;
        private Boolean status;
        private Boolean suspended;
        private String type;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code created_at} property.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * The destination prefix applied to all files written to the destination bucket. Used to
         * construct the correct S3 browser path from a source-relative ref key.
         *
         * @param destinationPrefix the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder destinationPrefix(String destinationPrefix) {
            this.destinationPrefix = JsonField.ofNullable(destinationPrefix);
            return this;
        }

        /**
         * The {@code egress} property.
         *
         * @param egress the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder egress(WorkloadEgress egress) {
            this.egress = JsonField.ofNullable(egress);
            return this;
        }

        /**
         * The {@code egress_status} property.
         *
         * @param egressStatus the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder egressStatus(WorkloadEgressStatus egressStatus) {
            this.egressStatus = JsonField.ofNullable(egressStatus);
            return this;
        }

        /**
         * The {@code groups} property.
         *
         * @param groups the value
         * @return this builder
         */
        public Builder groups(List<PipelineDetailGroup> groups) {
            this.groups = Utils.mutableList(groups);
            return this;
        }

        /**
         * Adds an item to {@code groups}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addGroupsItem(PipelineDetailGroup item) {
            if (this.groups == null) {
                this.groups = new ArrayList<>();
            }
            this.groups.add(item);
            return this;
        }

        /**
         * The harbor the pipeline belongs to; the pipeline runs in that harbor's namespace.
         *
         * @param harborId the value
         * @return this builder
         */
        public Builder harborId(UUID harborId) {
            this.harborId = harborId;
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        /**
         * The {@code name} property.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code off_peak} property.
         *
         * @param offPeak the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder offPeak(OffPeakMode offPeak) {
            this.offPeak = JsonField.ofNullable(offPeak);
            return this;
        }

        /**
         * Cron expression for scheduled pipelines, or "one_off" for one-time runs.
         *
         * @param schedule the value
         * @return this builder
         */
        public Builder schedule(String schedule) {
            this.schedule = schedule;
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(Boolean status) {
            this.status = status;
            return this;
        }

        /**
         * The {@code suspended} property.
         *
         * @param suspended the value
         * @return this builder
         */
        public Builder suspended(Boolean suspended) {
            this.suspended = suspended;
            return this;
        }

        /**
         * The {@code type} property.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(String type) {
            this.type = type;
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
         * The {@code PipelineDetailResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PipelineDetailResponse build() {
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(groups, "groups");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(schedule, "schedule");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(suspended, "suspended");
            Utils.checkRequired(type, "type");
            return new PipelineDetailResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code PipelineDetailResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PipelineDetailResponse fromJson(String json) {
        return Utils.parse(json, PipelineDetailResponse.class);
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
