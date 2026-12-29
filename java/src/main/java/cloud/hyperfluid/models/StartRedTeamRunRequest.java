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
 * <code>POST /runs</code>. <code>budget</code> and <code>model</code> take the platform default
 * when absent.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class StartRedTeamRunRequest {
    @JsonProperty("budget")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> budget = JsonField.missing();

    @JsonProperty("diff_base")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> diffBase = JsonField.missing();

    @JsonProperty("egress")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<WorkloadEgress> egress = JsonField.missing();

    @JsonProperty("model")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> model = JsonField.missing();

    @JsonProperty("profile")
    private RedTeamProfile profile;

    @JsonProperty("ref")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> ref = JsonField.missing();

    @JsonProperty("repository_id")
    private UUID repositoryId;

    @JsonProperty("scope_paths")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> scopePaths = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private StartRedTeamRunRequest() {}

    private StartRedTeamRunRequest(Builder builder) {
        this.budget = builder.budget;
        this.diffBase = builder.diffBase;
        this.egress = builder.egress;
        this.model = builder.model;
        this.profile = builder.profile;
        this.ref = builder.ref;
        this.repositoryId = builder.repositoryId;
        this.scopePaths = builder.scopePaths.map(Utils::copyList);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code StartRedTeamRunRequest}.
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
        builder.diffBase = diffBase;
        builder.egress = egress;
        builder.model = model;
        builder.profile = profile;
        builder.ref = ref;
        builder.repositoryId = repositoryId;
        builder.scopePaths = scopePaths.map(Utils::mutableList);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Agent invocations. Absent: the profile's default.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> budget() {
        return budget.asOptional();
    }

    /**
     * The {@code diff_base} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> diffBase() {
        return diffBase.asOptional();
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
     * The model the audit runs on. Absent: the environment's audit model, else the platform
     * default. A model the <code>red_team_allowed_models</code> rule does not list is reached only
     * while it is served in the cluster.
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
     * A branch, tag or commit other than the tracked ref; needs the <code>red_team_branch_runs
     * </code> rule. Absent: the tracked ref.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> ref() {
        return ref.asOptional();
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
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> scopePaths() {
        return scopePaths.asOptional();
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
        StartRedTeamRunRequest that = (StartRedTeamRunRequest) o;
        return Objects.equals(budget, that.budget)
                && Objects.equals(diffBase, that.diffBase)
                && Objects.equals(egress, that.egress)
                && Objects.equals(model, that.model)
                && Objects.equals(profile, that.profile)
                && Objects.equals(ref, that.ref)
                && Objects.equals(repositoryId, that.repositoryId)
                && Objects.equals(scopePaths, that.scopePaths)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                budget,
                diffBase,
                egress,
                model,
                profile,
                ref,
                repositoryId,
                scopePaths,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "StartRedTeamRunRequest{"
                + "budget="
                + budget
                + ", diffBase="
                + diffBase
                + ", egress="
                + egress
                + ", model="
                + model
                + ", profile="
                + profile
                + ", ref="
                + ref
                + ", repositoryId="
                + repositoryId
                + ", scopePaths="
                + scopePaths
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link StartRedTeamRunRequest}. */
    public static final class Builder {
        private JsonField<Integer> budget = JsonField.missing();
        private JsonField<String> diffBase = JsonField.missing();
        private JsonField<WorkloadEgress> egress = JsonField.missing();
        private JsonField<String> model = JsonField.missing();
        private RedTeamProfile profile;
        private JsonField<String> ref = JsonField.missing();
        private UUID repositoryId;
        private JsonField<List<String>> scopePaths = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Agent invocations. Absent: the profile's default.
         *
         * @param budget the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder budget(Integer budget) {
            this.budget = JsonField.ofNullable(budget);
            return this;
        }

        /**
         * The {@code diff_base} property.
         *
         * @param diffBase the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder diffBase(String diffBase) {
            this.diffBase = JsonField.ofNullable(diffBase);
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
         * The model the audit runs on. Absent: the environment's audit model, else the platform
         * default. A model the <code>red_team_allowed_models</code> rule does not list is reached
         * only while it is served in the cluster.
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
         * A branch, tag or commit other than the tracked ref; needs the <code>red_team_branch_runs
         * </code> rule. Absent: the tracked ref.
         *
         * @param ref the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder ref(String ref) {
            this.ref = JsonField.ofNullable(ref);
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
         * The {@code StartRedTeamRunRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public StartRedTeamRunRequest build() {
            Utils.checkRequired(profile, "profile");
            Utils.checkRequired(repositoryId, "repository_id");
            return new StartRedTeamRunRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code StartRedTeamRunRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static StartRedTeamRunRequest fromJson(String json) {
        return Utils.parse(json, StartRedTeamRunRequest.class);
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
