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

/**
 * <code>PUT …/schedules/{schedule_id}</code>: the whole definition, replaced.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpdateRedTeamScheduleRequest {
    @JsonProperty("budget")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> budget = JsonField.missing();

    @JsonProperty("cron")
    private String cron;

    @JsonProperty("enabled")
    private Boolean enabled;

    @JsonProperty("expected_updated_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> expectedUpdatedAt = JsonField.missing();

    @JsonProperty("model")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> model = JsonField.missing();

    @JsonProperty("profile")
    private RedTeamProfile profile;

    @JsonProperty("scope_paths")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> scopePaths = JsonField.missing();

    @JsonProperty("take_ownership")
    private Boolean takeOwnership;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateRedTeamScheduleRequest() {}

    private UpdateRedTeamScheduleRequest(Builder builder) {
        this.budget = builder.budget;
        this.cron = builder.cron;
        this.enabled = builder.enabled;
        this.expectedUpdatedAt = builder.expectedUpdatedAt;
        this.model = builder.model;
        this.profile = builder.profile;
        this.scopePaths = builder.scopePaths.map(Utils::copyList);
        this.takeOwnership = builder.takeOwnership;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateRedTeamScheduleRequest}.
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
        builder.cron = cron;
        builder.enabled = enabled;
        builder.expectedUpdatedAt = expectedUpdatedAt;
        builder.model = model;
        builder.profile = profile;
        builder.scopePaths = scopePaths.map(Utils::mutableList);
        builder.takeOwnership = takeOwnership;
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
     * The {@code cron} property.
     *
     * @return the value, never null
     */
    public String cron() {
        return Utils.required(cron, "cron");
    }

    /**
     * Enabling clears the last refusal and needs the <code>red_team_scheduled_runs</code> rule.
     *
     * @return the value, never null
     */
    public Boolean enabled() {
        return Utils.required(enabled, "enabled");
    }

    /**
     * The schedule's <code>updated_at</code> as the caller read it. When given, the replace is
     * refused with 409 if the schedule changed since (a fire disabled it or recorded a refusal,
     * another manager edited it), so a replace built from an earlier read never silently undoes it.
     * Absent: replace whatever is stored.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> expectedUpdatedAt() {
        return expectedUpdatedAt.asOptional();
    }

    /**
     * Absent: the platform default (a replace, so absent clears a model).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> model() {
        return model.asOptional();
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
     * The {@code scope_paths} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> scopePaths() {
        return scopePaths.asOptional();
    }

    /**
     * Makes the caller the owner: how a manager takes over a schedule whose owner lost the
     * permission.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> takeOwnership() {
        return Optional.ofNullable(takeOwnership);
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
        UpdateRedTeamScheduleRequest that = (UpdateRedTeamScheduleRequest) o;
        return Objects.equals(budget, that.budget)
                && Objects.equals(cron, that.cron)
                && Objects.equals(enabled, that.enabled)
                && Objects.equals(expectedUpdatedAt, that.expectedUpdatedAt)
                && Objects.equals(model, that.model)
                && Objects.equals(profile, that.profile)
                && Objects.equals(scopePaths, that.scopePaths)
                && Objects.equals(takeOwnership, that.takeOwnership)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                budget,
                cron,
                enabled,
                expectedUpdatedAt,
                model,
                profile,
                scopePaths,
                takeOwnership,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateRedTeamScheduleRequest{"
                + "budget="
                + budget
                + ", cron="
                + cron
                + ", enabled="
                + enabled
                + ", expectedUpdatedAt="
                + expectedUpdatedAt
                + ", model="
                + model
                + ", profile="
                + profile
                + ", scopePaths="
                + scopePaths
                + ", takeOwnership="
                + takeOwnership
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdateRedTeamScheduleRequest}. */
    public static final class Builder {
        private JsonField<Integer> budget = JsonField.missing();
        private String cron;
        private Boolean enabled;
        private JsonField<OffsetDateTime> expectedUpdatedAt = JsonField.missing();
        private JsonField<String> model = JsonField.missing();
        private RedTeamProfile profile;
        private JsonField<List<String>> scopePaths = JsonField.missing();
        private Boolean takeOwnership;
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
         * Enabling clears the last refusal and needs the <code>red_team_scheduled_runs</code> rule.
         *
         * @param enabled the value
         * @return this builder
         */
        public Builder enabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }

        /**
         * The schedule's <code>updated_at</code> as the caller read it. When given, the replace is
         * refused with 409 if the schedule changed since (a fire disabled it or recorded a refusal,
         * another manager edited it), so a replace built from an earlier read never silently undoes
         * it. Absent: replace whatever is stored.
         *
         * @param expectedUpdatedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder expectedUpdatedAt(OffsetDateTime expectedUpdatedAt) {
            this.expectedUpdatedAt = JsonField.ofNullable(expectedUpdatedAt);
            return this;
        }

        /**
         * Absent: the platform default (a replace, so absent clears a model).
         *
         * @param model the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder model(String model) {
            this.model = JsonField.ofNullable(model);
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
         * The {@code scope_paths} property.
         *
         * @param scopePaths the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder scopePaths(List<String> scopePaths) {
            this.scopePaths = JsonField.ofNullable(Utils.mutableList(scopePaths));
            return this;
        }

        /**
         * Adds an item to {@code scope_paths}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addScopePathsItem(String item) {
            List<String> items = this.scopePaths.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.scopePaths = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * Makes the caller the owner: how a manager takes over a schedule whose owner lost the
         * permission.
         *
         * @param takeOwnership the value
         * @return this builder
         */
        public Builder takeOwnership(Boolean takeOwnership) {
            this.takeOwnership = takeOwnership;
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
         * The {@code UpdateRedTeamScheduleRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateRedTeamScheduleRequest build() {
            Utils.checkRequired(cron, "cron");
            Utils.checkRequired(enabled, "enabled");
            Utils.checkRequired(profile, "profile");
            return new UpdateRedTeamScheduleRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateRedTeamScheduleRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UpdateRedTeamScheduleRequest fromJson(String json) {
        return Utils.parse(json, UpdateRedTeamScheduleRequest.class);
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
