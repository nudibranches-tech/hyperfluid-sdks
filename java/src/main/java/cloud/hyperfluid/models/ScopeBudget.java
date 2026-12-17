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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * One budget of one scope target in one window, with what has been counted.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ScopeBudget {
    @JsonProperty("api_key_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> apiKeyId = JsonField.missing();

    @JsonProperty("budget_window")
    private BudgetWindow budgetWindow;

    @JsonProperty("contract_limit_tokens")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> contractLimitTokens = JsonField.missing();

    @JsonProperty("harbor_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> harborId = JsonField.missing();

    @JsonProperty("limit_source")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<LimitSource> limitSource = JsonField.missing();

    @JsonProperty("limit_tokens")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> limitTokens = JsonField.missing();

    @JsonProperty("model")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> model = JsonField.missing();

    @JsonProperty("organization_limit_tokens")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> organizationLimitTokens = JsonField.missing();

    @JsonProperty("principal_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> principalId = JsonField.missing();

    @JsonProperty("remaining_tokens")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> remainingTokens = JsonField.missing();

    @JsonProperty("scope")
    private String scope;

    @JsonProperty("used_consumed")
    private Long usedConsumed;

    @JsonProperty("used_counted")
    private Long usedCounted;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ScopeBudget() {}

    private ScopeBudget(Builder builder) {
        this.apiKeyId = builder.apiKeyId;
        this.budgetWindow = builder.budgetWindow;
        this.contractLimitTokens = builder.contractLimitTokens;
        this.harborId = builder.harborId;
        this.limitSource = builder.limitSource;
        this.limitTokens = builder.limitTokens;
        this.model = builder.model;
        this.organizationLimitTokens = builder.organizationLimitTokens;
        this.principalId = builder.principalId;
        this.remainingTokens = builder.remainingTokens;
        this.scope = builder.scope;
        this.usedConsumed = builder.usedConsumed;
        this.usedCounted = builder.usedCounted;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ScopeBudget}.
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
        builder.apiKeyId = apiKeyId;
        builder.budgetWindow = budgetWindow;
        builder.contractLimitTokens = contractLimitTokens;
        builder.harborId = harborId;
        builder.limitSource = limitSource;
        builder.limitTokens = limitTokens;
        builder.model = model;
        builder.organizationLimitTokens = organizationLimitTokens;
        builder.principalId = principalId;
        builder.remainingTokens = remainingTokens;
        builder.scope = scope;
        builder.usedConsumed = usedConsumed;
        builder.usedCounted = usedCounted;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code api_key_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> apiKeyId() {
        return apiKeyId.asOptional();
    }

    /**
     * The {@code budget_window} property.
     *
     * @return the value, never null
     */
    public BudgetWindow budgetWindow() {
        return Utils.required(budgetWindow, "budget_window");
    }

    /**
     * What the contract allows on this target (the plan, or a cap the platform set), when it sets
     * something.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> contractLimitTokens() {
        return contractLimitTokens.asOptional();
    }

    /**
     * The environment of an <code>environment</code> or <code>environment_model</code> budget;
     * absent there it is the <code>unassigned</code> environment.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> harborId() {
        return harborId.asOptional();
    }

    /**
     * The {@code limit_source} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<LimitSource> limitSource() {
        return limitSource.asOptional();
    }

    /**
     * The effective limit: the tighter of the contract's and the organization's. Absent when this
     * scope carries no limit.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> limitTokens() {
        return limitTokens.asOptional();
    }

    /**
     * The {@code model} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> model() {
        return model.asOptional();
    }

    /**
     * What the organization set on this target, when it did.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> organizationLimitTokens() {
        return organizationLimitTokens.asOptional();
    }

    /**
     * The <code>users.id</code> or <code>service_accounts.id</code> of a principal budget.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> principalId() {
        return principalId.asOptional();
    }

    /**
     * What is left of the limit, zero at the earliest. Absent without a limit.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> remainingTokens() {
        return remainingTokens.asOptional();
    }

    /**
     * <code>api_key</code> | <code>user</code> | <code>service_account</code> | <code>
     * environment_model</code> | <code>environment</code> | <code>model</code> | <code>organization
     * </code> | <code>contract</code>.
     *
     * @return the value, never null
     */
    public String scope() {
        return Utils.required(scope, "scope");
    }

    /**
     * Tokens actually consumed in this window.
     *
     * @return the value, never null
     */
    public Long usedConsumed() {
        return Utils.required(usedConsumed, "used_consumed");
    }

    /**
     * Tokens counted against the budget in this window (after the off-peak discount).
     *
     * @return the value, never null
     */
    public Long usedCounted() {
        return Utils.required(usedCounted, "used_counted");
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
        ScopeBudget that = (ScopeBudget) o;
        return Objects.equals(apiKeyId, that.apiKeyId)
                && Objects.equals(budgetWindow, that.budgetWindow)
                && Objects.equals(contractLimitTokens, that.contractLimitTokens)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(limitSource, that.limitSource)
                && Objects.equals(limitTokens, that.limitTokens)
                && Objects.equals(model, that.model)
                && Objects.equals(organizationLimitTokens, that.organizationLimitTokens)
                && Objects.equals(principalId, that.principalId)
                && Objects.equals(remainingTokens, that.remainingTokens)
                && Objects.equals(scope, that.scope)
                && Objects.equals(usedConsumed, that.usedConsumed)
                && Objects.equals(usedCounted, that.usedCounted)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                apiKeyId,
                budgetWindow,
                contractLimitTokens,
                harborId,
                limitSource,
                limitTokens,
                model,
                organizationLimitTokens,
                principalId,
                remainingTokens,
                scope,
                usedConsumed,
                usedCounted,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ScopeBudget{"
                + "apiKeyId="
                + apiKeyId
                + ", budgetWindow="
                + budgetWindow
                + ", contractLimitTokens="
                + contractLimitTokens
                + ", harborId="
                + harborId
                + ", limitSource="
                + limitSource
                + ", limitTokens="
                + limitTokens
                + ", model="
                + model
                + ", organizationLimitTokens="
                + organizationLimitTokens
                + ", principalId="
                + principalId
                + ", remainingTokens="
                + remainingTokens
                + ", scope="
                + scope
                + ", usedConsumed="
                + usedConsumed
                + ", usedCounted="
                + usedCounted
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ScopeBudget}. */
    public static final class Builder {
        private JsonField<UUID> apiKeyId = JsonField.missing();
        private BudgetWindow budgetWindow;
        private JsonField<Long> contractLimitTokens = JsonField.missing();
        private JsonField<UUID> harborId = JsonField.missing();
        private JsonField<LimitSource> limitSource = JsonField.missing();
        private JsonField<Long> limitTokens = JsonField.missing();
        private JsonField<String> model = JsonField.missing();
        private JsonField<Long> organizationLimitTokens = JsonField.missing();
        private JsonField<UUID> principalId = JsonField.missing();
        private JsonField<Long> remainingTokens = JsonField.missing();
        private String scope;
        private Long usedConsumed;
        private Long usedCounted;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code api_key_id} property.
         *
         * @param apiKeyId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder apiKeyId(UUID apiKeyId) {
            this.apiKeyId = JsonField.ofNullable(apiKeyId);
            return this;
        }

        /**
         * The {@code budget_window} property.
         *
         * @param budgetWindow the value
         * @return this builder
         */
        public Builder budgetWindow(BudgetWindow budgetWindow) {
            this.budgetWindow = budgetWindow;
            return this;
        }

        /**
         * What the contract allows on this target (the plan, or a cap the platform set), when it
         * sets something.
         *
         * @param contractLimitTokens the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder contractLimitTokens(Long contractLimitTokens) {
            this.contractLimitTokens = JsonField.ofNullable(contractLimitTokens);
            return this;
        }

        /**
         * The environment of an <code>environment</code> or <code>environment_model</code> budget;
         * absent there it is the <code>unassigned</code> environment.
         *
         * @param harborId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder harborId(UUID harborId) {
            this.harborId = JsonField.ofNullable(harborId);
            return this;
        }

        /**
         * The {@code limit_source} property.
         *
         * @param limitSource the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder limitSource(LimitSource limitSource) {
            this.limitSource = JsonField.ofNullable(limitSource);
            return this;
        }

        /**
         * The effective limit: the tighter of the contract's and the organization's. Absent when
         * this scope carries no limit.
         *
         * @param limitTokens the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder limitTokens(Long limitTokens) {
            this.limitTokens = JsonField.ofNullable(limitTokens);
            return this;
        }

        /**
         * The {@code model} property.
         *
         * @param model the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder model(String model) {
            this.model = JsonField.ofNullable(model);
            return this;
        }

        /**
         * What the organization set on this target, when it did.
         *
         * @param organizationLimitTokens the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder organizationLimitTokens(Long organizationLimitTokens) {
            this.organizationLimitTokens = JsonField.ofNullable(organizationLimitTokens);
            return this;
        }

        /**
         * The <code>users.id</code> or <code>service_accounts.id</code> of a principal budget.
         *
         * @param principalId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder principalId(UUID principalId) {
            this.principalId = JsonField.ofNullable(principalId);
            return this;
        }

        /**
         * What is left of the limit, zero at the earliest. Absent without a limit.
         *
         * @param remainingTokens the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder remainingTokens(Long remainingTokens) {
            this.remainingTokens = JsonField.ofNullable(remainingTokens);
            return this;
        }

        /**
         * <code>api_key</code> | <code>user</code> | <code>service_account</code> | <code>
         * environment_model</code> | <code>environment</code> | <code>model</code> | <code>
         * organization</code> | <code>contract</code>.
         *
         * @param scope the value
         * @return this builder
         */
        public Builder scope(String scope) {
            this.scope = scope;
            return this;
        }

        /**
         * Tokens actually consumed in this window.
         *
         * @param usedConsumed the value
         * @return this builder
         */
        public Builder usedConsumed(Long usedConsumed) {
            this.usedConsumed = usedConsumed;
            return this;
        }

        /**
         * Tokens counted against the budget in this window (after the off-peak discount).
         *
         * @param usedCounted the value
         * @return this builder
         */
        public Builder usedCounted(Long usedCounted) {
            this.usedCounted = usedCounted;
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
         * The {@code ScopeBudget}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ScopeBudget build() {
            Utils.checkRequired(budgetWindow, "budget_window");
            Utils.checkRequired(scope, "scope");
            Utils.checkRequired(usedConsumed, "used_consumed");
            Utils.checkRequired(usedCounted, "used_counted");
            return new ScopeBudget(this);
        }
    }

    /**
     * Parse {@code json} as {@code ScopeBudget}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ScopeBudget fromJson(String json) {
        return Utils.parse(json, ScopeBudget.class);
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
