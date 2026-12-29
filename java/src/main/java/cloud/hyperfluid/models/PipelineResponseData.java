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
import java.util.Collections;
import java.util.LinkedHashMap;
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
public final class PipelineResponseData {
    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("name")
    private String name;

    @JsonProperty("org_id")
    private UUID orgId;

    @JsonProperty("schedule")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> schedule = JsonField.missing();

    @JsonProperty("status")
    private Boolean status;

    @JsonProperty("suspended")
    private Boolean suspended;

    @JsonProperty("type")
    private String type;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PipelineResponseData() {}

    private PipelineResponseData(Builder builder) {
        this.createdAt = builder.createdAt;
        this.harborId = builder.harborId;
        this.id = builder.id;
        this.name = builder.name;
        this.orgId = builder.orgId;
        this.schedule = builder.schedule;
        this.status = builder.status;
        this.suspended = builder.suspended;
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PipelineResponseData}.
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
        builder.harborId = harborId;
        builder.id = id;
        builder.name = name;
        builder.orgId = orgId;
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
     * The {@code org_id} property.
     *
     * @return the value, never null
     */
    public UUID orgId() {
        return Utils.required(orgId, "org_id");
    }

    /**
     * Cron expression, <code>one_off</code> or <code>manual</code>: a manual pipeline has no
     * schedule to suspend.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> schedule() {
        return schedule.asOptional();
    }

    /**
     * <code>true</code> while the pipeline is scheduling runs — the inverse of <code>suspended
     * </code>, kept as the field older clients read.
     *
     * @return the value, never null
     */
    public Boolean status() {
        return Utils.required(status, "status");
    }

    /**
     * Whether the underlying CronJob is suspended (no new scheduled runs).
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
        PipelineResponseData that = (PipelineResponseData) o;
        return Objects.equals(createdAt, that.createdAt)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(id, that.id)
                && Objects.equals(name, that.name)
                && Objects.equals(orgId, that.orgId)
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
                harborId,
                id,
                name,
                orgId,
                schedule,
                status,
                suspended,
                type,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "PipelineResponseData{"
                + "createdAt="
                + createdAt
                + ", harborId="
                + harborId
                + ", id="
                + id
                + ", name="
                + name
                + ", orgId="
                + orgId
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

    /** Builds {@link PipelineResponseData}. */
    public static final class Builder {
        private OffsetDateTime createdAt;
        private UUID harborId;
        private UUID id;
        private String name;
        private UUID orgId;
        private JsonField<String> schedule = JsonField.missing();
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
         * The {@code org_id} property.
         *
         * @param orgId the value
         * @return this builder
         */
        public Builder orgId(UUID orgId) {
            this.orgId = orgId;
            return this;
        }

        /**
         * Cron expression, <code>one_off</code> or <code>manual</code>: a manual pipeline has no
         * schedule to suspend.
         *
         * @param schedule the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder schedule(String schedule) {
            this.schedule = JsonField.ofNullable(schedule);
            return this;
        }

        /**
         * <code>true</code> while the pipeline is scheduling runs — the inverse of <code>suspended
         * </code>, kept as the field older clients read.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(Boolean status) {
            this.status = status;
            return this;
        }

        /**
         * Whether the underlying CronJob is suspended (no new scheduled runs).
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
         * The {@code PipelineResponseData}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PipelineResponseData build() {
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(orgId, "org_id");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(suspended, "suspended");
            Utils.checkRequired(type, "type");
            return new PipelineResponseData(this);
        }
    }

    /**
     * Parse {@code json} as {@code PipelineResponseData}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PipelineResponseData fromJson(String json) {
        return Utils.parse(json, PipelineResponseData.class);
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
