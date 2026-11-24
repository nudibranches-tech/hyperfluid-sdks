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
public final class RedTeamScheduleResponse {
    @JsonProperty("budget")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> budget = JsonField.missing();

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("cron")
    private String cron;

    @JsonProperty("enabled")
    private Boolean enabled;

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("last_fired_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> lastFiredAt = JsonField.missing();

    @JsonProperty("last_refusal")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<RedTeamScheduleRefusal> lastRefusal = JsonField.missing();

    @JsonProperty("last_run_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> lastRunId = JsonField.missing();

    @JsonProperty("model")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> model = JsonField.missing();

    @JsonProperty("next_run_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> nextRunAt = JsonField.missing();

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("owned_by")
    private UUID ownedBy;

    @JsonProperty("profile")
    private RedTeamProfile profile;

    @JsonProperty("repository_id")
    private UUID repositoryId;

    @JsonProperty("scope_paths")
    private List<String> scopePaths;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RedTeamScheduleResponse() {}

    private RedTeamScheduleResponse(Builder builder) {
        this.budget = builder.budget;
        this.createdAt = builder.createdAt;
        this.cron = builder.cron;
        this.enabled = builder.enabled;
        this.harborId = builder.harborId;
        this.id = builder.id;
        this.lastFiredAt = builder.lastFiredAt;
        this.lastRefusal = builder.lastRefusal;
        this.lastRunId = builder.lastRunId;
        this.model = builder.model;
        this.nextRunAt = builder.nextRunAt;
        this.organizationId = builder.organizationId;
        this.ownedBy = builder.ownedBy;
        this.profile = builder.profile;
        this.repositoryId = builder.repositoryId;
        this.scopePaths = Utils.copyList(builder.scopePaths);
        this.updatedAt = builder.updatedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RedTeamScheduleResponse}.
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
        builder.budget = budget;
        builder.createdAt = createdAt;
        builder.cron = cron;
        builder.enabled = enabled;
        builder.harborId = harborId;
        builder.id = id;
        builder.lastFiredAt = lastFiredAt;
        builder.lastRefusal = lastRefusal;
        builder.lastRunId = lastRunId;
        builder.model = model;
        builder.nextRunAt = nextRunAt;
        builder.organizationId = organizationId;
        builder.ownedBy = ownedBy;
        builder.profile = profile;
        builder.repositoryId = repositoryId;
        builder.scopePaths = Utils.mutableList(scopePaths);
        builder.updatedAt = updatedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code budget} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> budget() {
        return budget.asOptional();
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
     * The {@code cron} property.
     *
     * @return the value, never null
     */
    public String cron() {
        return Utils.required(cron, "cron");
    }

    /**
     * The {@code enabled} property.
     *
     * @return the value, never null
     */
    public Boolean enabled() {
        return Utils.required(enabled, "enabled");
    }

    /**
     * The {@code harbor_id} property.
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
     * The {@code last_fired_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> lastFiredAt() {
        return lastFiredAt.asOptional();
    }

    /**
     * The {@code last_refusal} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<RedTeamScheduleRefusal> lastRefusal() {
        return lastRefusal.asOptional();
    }

    /**
     * The {@code last_run_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> lastRunId() {
        return lastRunId.asOptional();
    }

    /**
     * The model each run requests; absent: the platform default.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> model() {
        return model.asOptional();
    }

    /**
     * The {@code next_run_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> nextRunAt() {
        return nextRunAt.asOptional();
    }

    /**
     * The {@code organization_id} property.
     *
     * @return the value, never null
     */
    public UUID organizationId() {
        return Utils.required(organizationId, "organization_id");
    }

    /**
     * The member the schedule's runs are attributed to.
     *
     * @return the value, never null
     */
    public UUID ownedBy() {
        return Utils.required(ownedBy, "owned_by");
    }

    /**
     * The {@code profile} property.
     *
     * @return the value, never null
     */
    public RedTeamProfile profile() {
        return Utils.required(profile, "profile");
    }

    /**
     * The {@code repository_id} property.
     *
     * @return the value, never null
     */
    public UUID repositoryId() {
        return Utils.required(repositoryId, "repository_id");
    }

    /**
     * The {@code scope_paths} property.
     *
     * @return the value, never null
     */
    public List<String> scopePaths() {
        return Utils.required(scopePaths, "scope_paths");
    }

    /**
     * The {@code updated_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime updatedAt() {
        return Utils.required(updatedAt, "updated_at");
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
        RedTeamScheduleResponse that = (RedTeamScheduleResponse) o;
        return Objects.equals(budget, that.budget)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(cron, that.cron)
                && Objects.equals(enabled, that.enabled)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(id, that.id)
                && Objects.equals(lastFiredAt, that.lastFiredAt)
                && Objects.equals(lastRefusal, that.lastRefusal)
                && Objects.equals(lastRunId, that.lastRunId)
                && Objects.equals(model, that.model)
                && Objects.equals(nextRunAt, that.nextRunAt)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(ownedBy, that.ownedBy)
                && Objects.equals(profile, that.profile)
                && Objects.equals(repositoryId, that.repositoryId)
                && Objects.equals(scopePaths, that.scopePaths)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                budget,
                createdAt,
                cron,
                enabled,
                harborId,
                id,
                lastFiredAt,
                lastRefusal,
                lastRunId,
                model,
                nextRunAt,
                organizationId,
                ownedBy,
                profile,
                repositoryId,
                scopePaths,
                updatedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "RedTeamScheduleResponse{"
                + "budget="
                + budget
                + ", createdAt="
                + createdAt
                + ", cron="
                + cron
                + ", enabled="
                + enabled
                + ", harborId="
                + harborId
                + ", id="
                + id
                + ", lastFiredAt="
                + lastFiredAt
                + ", lastRefusal="
                + lastRefusal
                + ", lastRunId="
                + lastRunId
                + ", model="
                + model
                + ", nextRunAt="
                + nextRunAt
                + ", organizationId="
                + organizationId
                + ", ownedBy="
                + ownedBy
                + ", profile="
                + profile
                + ", repositoryId="
                + repositoryId
                + ", scopePaths="
                + scopePaths
                + ", updatedAt="
                + updatedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RedTeamScheduleResponse}. */
    public static final class Builder {
        private JsonField<Integer> budget = JsonField.missing();
        private OffsetDateTime createdAt;
        private String cron;
        private Boolean enabled;
        private UUID harborId;
        private UUID id;
        private JsonField<OffsetDateTime> lastFiredAt = JsonField.missing();
        private JsonField<RedTeamScheduleRefusal> lastRefusal = JsonField.missing();
        private JsonField<UUID> lastRunId = JsonField.missing();
        private JsonField<String> model = JsonField.missing();
        private JsonField<OffsetDateTime> nextRunAt = JsonField.missing();
        private UUID organizationId;
        private UUID ownedBy;
        private RedTeamProfile profile;
        private UUID repositoryId;
        private List<String> scopePaths;
        private OffsetDateTime updatedAt;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code budget} property.
         *
         * @param budget the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder budget(Integer budget) {
            this.budget = JsonField.ofNullable(budget);
            return this;
        }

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
         * The {@code cron} property.
         *
         * @param cron the value
         * @return this builder
         */
        public Builder cron(String cron) {
            this.cron = cron;
            return this;
        }

        /**
         * The {@code enabled} property.
         *
         * @param enabled the value
         * @return this builder
         */
        public Builder enabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }

        /**
         * The {@code harbor_id} property.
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
         * The {@code last_fired_at} property.
         *
         * @param lastFiredAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastFiredAt(OffsetDateTime lastFiredAt) {
            this.lastFiredAt = JsonField.ofNullable(lastFiredAt);
            return this;
        }

        /**
         * The {@code last_refusal} property.
         *
         * @param lastRefusal the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastRefusal(RedTeamScheduleRefusal lastRefusal) {
            this.lastRefusal = JsonField.ofNullable(lastRefusal);
            return this;
        }

        /**
         * The {@code last_run_id} property.
         *
         * @param lastRunId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastRunId(UUID lastRunId) {
            this.lastRunId = JsonField.ofNullable(lastRunId);
            return this;
        }

        /**
         * The model each run requests; absent: the platform default.
         *
         * @param model the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder model(String model) {
            this.model = JsonField.ofNullable(model);
            return this;
        }

        /**
         * The {@code next_run_at} property.
         *
         * @param nextRunAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder nextRunAt(OffsetDateTime nextRunAt) {
            this.nextRunAt = JsonField.ofNullable(nextRunAt);
            return this;
        }

        /**
         * The {@code organization_id} property.
         *
         * @param organizationId the value
         * @return this builder
         */
        public Builder organizationId(UUID organizationId) {
            this.organizationId = organizationId;
            return this;
        }

        /**
         * The member the schedule's runs are attributed to.
         *
         * @param ownedBy the value
         * @return this builder
         */
        public Builder ownedBy(UUID ownedBy) {
            this.ownedBy = ownedBy;
            return this;
        }

        /**
         * The {@code profile} property.
         *
         * @param profile the value
         * @return this builder
         */
        public Builder profile(RedTeamProfile profile) {
            this.profile = profile;
            return this;
        }

        /**
         * The {@code repository_id} property.
         *
         * @param repositoryId the value
         * @return this builder
         */
        public Builder repositoryId(UUID repositoryId) {
            this.repositoryId = repositoryId;
            return this;
        }

        /**
         * The {@code scope_paths} property.
         *
         * @param scopePaths the value
         * @return this builder
         */
        public Builder scopePaths(List<String> scopePaths) {
            this.scopePaths = Utils.mutableList(scopePaths);
            return this;
        }

        /**
         * Adds an item to {@code scope_paths}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addScopePathsItem(String item) {
            if (this.scopePaths == null) {
                this.scopePaths = new ArrayList<>();
            }
            this.scopePaths.add(item);
            return this;
        }

        /**
         * The {@code updated_at} property.
         *
         * @param updatedAt the value
         * @return this builder
         */
        public Builder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = updatedAt;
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
         * The {@code RedTeamScheduleResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RedTeamScheduleResponse build() {
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(cron, "cron");
            Utils.checkRequired(enabled, "enabled");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(ownedBy, "owned_by");
            Utils.checkRequired(profile, "profile");
            Utils.checkRequired(repositoryId, "repository_id");
            Utils.checkRequired(scopePaths, "scope_paths");
            Utils.checkRequired(updatedAt, "updated_at");
            return new RedTeamScheduleResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code RedTeamScheduleResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RedTeamScheduleResponse fromJson(String json) {
        return Utils.parse(json, RedTeamScheduleResponse.class);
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
