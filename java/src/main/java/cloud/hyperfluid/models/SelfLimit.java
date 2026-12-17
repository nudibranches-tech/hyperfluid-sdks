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
 * A stored self-limit, with the most it may be raised to.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SelfLimit {
    @JsonProperty("api_key_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> apiKeyId = JsonField.missing();

    @JsonProperty("budget_window")
    private BudgetWindow budgetWindow;

    @JsonProperty("ceiling_tokens")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> ceilingTokens = JsonField.missing();

    @JsonProperty("harbor_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> harborId = JsonField.missing();

    @JsonProperty("limit_tokens")
    private Long limitTokens;

    @JsonProperty("model")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> model = JsonField.missing();

    @JsonProperty("principal_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> principalId = JsonField.missing();

    @JsonProperty("scope")
    private String scope;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SelfLimit() {}

    private SelfLimit(Builder builder) {
        this.apiKeyId = builder.apiKeyId;
        this.budgetWindow = builder.budgetWindow;
        this.ceilingTokens = builder.ceilingTokens;
        this.harborId = builder.harborId;
        this.limitTokens = builder.limitTokens;
        this.model = builder.model;
        this.principalId = builder.principalId;
        this.scope = builder.scope;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SelfLimit}.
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
        builder.ceilingTokens = ceilingTokens;
        builder.harborId = harborId;
        builder.limitTokens = limitTokens;
        builder.model = model;
        builder.principalId = principalId;
        builder.scope = scope;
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
     * The highest value the contract (the plan, or a cap the platform set on this target) lets the
     * organization set. Absent: no ceiling.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> ceilingTokens() {
        return ceilingTokens.asOptional();
    }

    /**
     * The {@code harbor_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> harborId() {
        return harborId.asOptional();
    }

    /**
     * The {@code limit_tokens} property.
     *
     * @return the value, never null
     */
    public Long limitTokens() {
        return Utils.required(limitTokens, "limit_tokens");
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
     * The {@code principal_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> principalId() {
        return principalId.asOptional();
    }

    /**
     * The {@code scope} property.
     *
     * @return the value, never null
     */
    public String scope() {
        return Utils.required(scope, "scope");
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
        SelfLimit that = (SelfLimit) o;
        return Objects.equals(apiKeyId, that.apiKeyId)
                && Objects.equals(budgetWindow, that.budgetWindow)
                && Objects.equals(ceilingTokens, that.ceilingTokens)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(limitTokens, that.limitTokens)
                && Objects.equals(model, that.model)
                && Objects.equals(principalId, that.principalId)
                && Objects.equals(scope, that.scope)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                apiKeyId,
                budgetWindow,
                ceilingTokens,
                harborId,
                limitTokens,
                model,
                principalId,
                scope,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "SelfLimit{"
                + "apiKeyId="
                + apiKeyId
                + ", budgetWindow="
                + budgetWindow
                + ", ceilingTokens="
                + ceilingTokens
                + ", harborId="
                + harborId
                + ", limitTokens="
                + limitTokens
                + ", model="
                + model
                + ", principalId="
                + principalId
                + ", scope="
                + scope
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SelfLimit}. */
    public static final class Builder {
        private JsonField<UUID> apiKeyId = JsonField.missing();
        private BudgetWindow budgetWindow;
        private JsonField<Long> ceilingTokens = JsonField.missing();
        private JsonField<UUID> harborId = JsonField.missing();
        private Long limitTokens;
        private JsonField<String> model = JsonField.missing();
        private JsonField<UUID> principalId = JsonField.missing();
        private String scope;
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
         * The highest value the contract (the plan, or a cap the platform set on this target) lets
         * the organization set. Absent: no ceiling.
         *
         * @param ceilingTokens the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder ceilingTokens(Long ceilingTokens) {
            this.ceilingTokens = JsonField.ofNullable(ceilingTokens);
            return this;
        }

        /**
         * The {@code harbor_id} property.
         *
         * @param harborId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder harborId(UUID harborId) {
            this.harborId = JsonField.ofNullable(harborId);
            return this;
        }

        /**
         * The {@code limit_tokens} property.
         *
         * @param limitTokens the value
         * @return this builder
         */
        public Builder limitTokens(Long limitTokens) {
            this.limitTokens = limitTokens;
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
         * The {@code principal_id} property.
         *
         * @param principalId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder principalId(UUID principalId) {
            this.principalId = JsonField.ofNullable(principalId);
            return this;
        }

        /**
         * The {@code scope} property.
         *
         * @param scope the value
         * @return this builder
         */
        public Builder scope(String scope) {
            this.scope = scope;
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
         * The {@code SelfLimit}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SelfLimit build() {
            Utils.checkRequired(budgetWindow, "budget_window");
            Utils.checkRequired(limitTokens, "limit_tokens");
            Utils.checkRequired(scope, "scope");
            return new SelfLimit(this);
        }
    }

    /**
     * Parse {@code json} as {@code SelfLimit}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SelfLimit fromJson(String json) {
        return Utils.parse(json, SelfLimit.class);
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
