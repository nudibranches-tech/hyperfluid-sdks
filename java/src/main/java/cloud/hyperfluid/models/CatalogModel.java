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
 * A model in the catalog, in our units.
 *
 * <p>Token prices are micro-credits per million tokens; unit prices are micro-credits per image /
 * request / search. One credit is one US dollar of upstream cost — see [<code>price</code>
 * ](super::price) for why none of this is a float.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CatalogModel {
    @JsonProperty("available")
    private Boolean available;

    @JsonProperty("cache_read_micro_credits_per_mtok")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> cacheReadMicroCreditsPerMtok = JsonField.missing();

    @JsonProperty("cache_write_micro_credits_per_mtok")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> cacheWriteMicroCreditsPerMtok = JsonField.missing();

    @JsonProperty("completion_micro_credits_per_mtok")
    private Long completionMicroCreditsPerMtok;

    @JsonProperty("context_length")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> contextLength = JsonField.missing();

    @JsonProperty("description")
    private String description;

    @JsonProperty("display_name")
    private String displayName;

    @JsonProperty("first_seen_at")
    private OffsetDateTime firstSeenAt;

    @JsonProperty("has_price_tiers")
    private Boolean hasPriceTiers;

    @JsonProperty("image_micro_credits_per_unit")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> imageMicroCreditsPerUnit = JsonField.missing();

    @JsonProperty("input_modalities")
    private List<String> inputModalities;

    @JsonProperty("internal_reasoning_micro_credits_per_mtok")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> internalReasoningMicroCreditsPerMtok = JsonField.missing();

    @JsonProperty("last_seen_at")
    private OffsetDateTime lastSeenAt;

    @JsonProperty("max_completion_tokens")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> maxCompletionTokens = JsonField.missing();

    @JsonProperty("model_id")
    private String modelId;

    @JsonProperty("output_modalities")
    private List<String> outputModalities;

    @JsonProperty("pricing")
    private Map<String, Object> pricing;

    @JsonProperty("prompt_micro_credits_per_mtok")
    private Long promptMicroCreditsPerMtok;

    @JsonProperty("request_micro_credits_per_unit")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> requestMicroCreditsPerUnit = JsonField.missing();

    @JsonProperty("supported_parameters")
    private List<String> supportedParameters;

    @JsonProperty("tokenizer")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> tokenizer = JsonField.missing();

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    @JsonProperty("vendor")
    private String vendor;

    @JsonProperty("web_search_micro_credits_per_unit")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> webSearchMicroCreditsPerUnit = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CatalogModel() {}

    private CatalogModel(Builder builder) {
        this.available = builder.available;
        this.cacheReadMicroCreditsPerMtok = builder.cacheReadMicroCreditsPerMtok;
        this.cacheWriteMicroCreditsPerMtok = builder.cacheWriteMicroCreditsPerMtok;
        this.completionMicroCreditsPerMtok = builder.completionMicroCreditsPerMtok;
        this.contextLength = builder.contextLength;
        this.description = builder.description;
        this.displayName = builder.displayName;
        this.firstSeenAt = builder.firstSeenAt;
        this.hasPriceTiers = builder.hasPriceTiers;
        this.imageMicroCreditsPerUnit = builder.imageMicroCreditsPerUnit;
        this.inputModalities = Utils.copyList(builder.inputModalities);
        this.internalReasoningMicroCreditsPerMtok = builder.internalReasoningMicroCreditsPerMtok;
        this.lastSeenAt = builder.lastSeenAt;
        this.maxCompletionTokens = builder.maxCompletionTokens;
        this.modelId = builder.modelId;
        this.outputModalities = Utils.copyList(builder.outputModalities);
        this.pricing = Utils.copyMap(builder.pricing);
        this.promptMicroCreditsPerMtok = builder.promptMicroCreditsPerMtok;
        this.requestMicroCreditsPerUnit = builder.requestMicroCreditsPerUnit;
        this.supportedParameters = Utils.copyList(builder.supportedParameters);
        this.tokenizer = builder.tokenizer;
        this.updatedAt = builder.updatedAt;
        this.vendor = builder.vendor;
        this.webSearchMicroCreditsPerUnit = builder.webSearchMicroCreditsPerUnit;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CatalogModel}.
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
        builder.available = available;
        builder.cacheReadMicroCreditsPerMtok = cacheReadMicroCreditsPerMtok;
        builder.cacheWriteMicroCreditsPerMtok = cacheWriteMicroCreditsPerMtok;
        builder.completionMicroCreditsPerMtok = completionMicroCreditsPerMtok;
        builder.contextLength = contextLength;
        builder.description = description;
        builder.displayName = displayName;
        builder.firstSeenAt = firstSeenAt;
        builder.hasPriceTiers = hasPriceTiers;
        builder.imageMicroCreditsPerUnit = imageMicroCreditsPerUnit;
        builder.inputModalities = Utils.mutableList(inputModalities);
        builder.internalReasoningMicroCreditsPerMtok = internalReasoningMicroCreditsPerMtok;
        builder.lastSeenAt = lastSeenAt;
        builder.maxCompletionTokens = maxCompletionTokens;
        builder.modelId = modelId;
        builder.outputModalities = Utils.mutableList(outputModalities);
        builder.pricing = Utils.mutableMap(pricing);
        builder.promptMicroCreditsPerMtok = promptMicroCreditsPerMtok;
        builder.requestMicroCreditsPerUnit = requestMicroCreditsPerUnit;
        builder.supportedParameters = Utils.mutableList(supportedParameters);
        builder.tokenizer = tokenizer;
        builder.updatedAt = updatedAt;
        builder.vendor = vendor;
        builder.webSearchMicroCreditsPerUnit = webSearchMicroCreditsPerUnit;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code available} property.
     *
     * @return the value, never null
     */
    public Boolean available() {
        return Utils.required(available, "available");
    }

    /**
     * The {@code cache_read_micro_credits_per_mtok} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> cacheReadMicroCreditsPerMtok() {
        return cacheReadMicroCreditsPerMtok.asOptional();
    }

    /**
     * The {@code cache_write_micro_credits_per_mtok} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> cacheWriteMicroCreditsPerMtok() {
        return cacheWriteMicroCreditsPerMtok.asOptional();
    }

    /**
     * The {@code completion_micro_credits_per_mtok} property.
     *
     * @return the value, never null
     */
    public Long completionMicroCreditsPerMtok() {
        return Utils.required(completionMicroCreditsPerMtok, "completion_micro_credits_per_mtok");
    }

    /**
     * The {@code context_length} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> contextLength() {
        return contextLength.asOptional();
    }

    /**
     * The {@code description} property.
     *
     * @return the value, never null
     */
    public String description() {
        return Utils.required(description, "description");
    }

    /**
     * The {@code display_name} property.
     *
     * @return the value, never null
     */
    public String displayName() {
        return Utils.required(displayName, "display_name");
    }

    /**
     * The {@code first_seen_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime firstSeenAt() {
        return Utils.required(firstSeenAt, "first_seen_at");
    }

    /**
     * The model quotes a different price above some prompt length. The tiers are in <code>
     * pricing["overrides"]</code>.
     *
     * @return the value, never null
     */
    public Boolean hasPriceTiers() {
        return Utils.required(hasPriceTiers, "has_price_tiers");
    }

    /**
     * The {@code image_micro_credits_per_unit} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> imageMicroCreditsPerUnit() {
        return imageMicroCreditsPerUnit.asOptional();
    }

    /**
     * The {@code input_modalities} property.
     *
     * @return the value, never null
     */
    public List<String> inputModalities() {
        return Utils.required(inputModalities, "input_modalities");
    }

    /**
     * The {@code internal_reasoning_micro_credits_per_mtok} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> internalReasoningMicroCreditsPerMtok() {
        return internalReasoningMicroCreditsPerMtok.asOptional();
    }

    /**
     * The {@code last_seen_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime lastSeenAt() {
        return Utils.required(lastSeenAt, "last_seen_at");
    }

    /**
     * The {@code max_completion_tokens} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> maxCompletionTokens() {
        return maxCompletionTokens.asOptional();
    }

    /**
     * The {@code model_id} property.
     *
     * @return the value, never null
     */
    public String modelId() {
        return Utils.required(modelId, "model_id");
    }

    /**
     * The {@code output_modalities} property.
     *
     * @return the value, never null
     */
    public List<String> outputModalities() {
        return Utils.required(outputModalities, "output_modalities");
    }

    /**
     * The {@code pricing} property.
     *
     * @return the value, never null
     */
    public Map<String, Object> pricing() {
        return Utils.required(pricing, "pricing");
    }

    /**
     * The {@code prompt_micro_credits_per_mtok} property.
     *
     * @return the value, never null
     */
    public Long promptMicroCreditsPerMtok() {
        return Utils.required(promptMicroCreditsPerMtok, "prompt_micro_credits_per_mtok");
    }

    /**
     * The {@code request_micro_credits_per_unit} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> requestMicroCreditsPerUnit() {
        return requestMicroCreditsPerUnit.asOptional();
    }

    /**
     * The {@code supported_parameters} property.
     *
     * @return the value, never null
     */
    public List<String> supportedParameters() {
        return Utils.required(supportedParameters, "supported_parameters");
    }

    /**
     * The {@code tokenizer} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> tokenizer() {
        return tokenizer.asOptional();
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
     * The {@code vendor} property.
     *
     * @return the value, never null
     */
    public String vendor() {
        return Utils.required(vendor, "vendor");
    }

    /**
     * The {@code web_search_micro_credits_per_unit} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> webSearchMicroCreditsPerUnit() {
        return webSearchMicroCreditsPerUnit.asOptional();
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
        CatalogModel that = (CatalogModel) o;
        return Objects.equals(available, that.available)
                && Objects.equals(cacheReadMicroCreditsPerMtok, that.cacheReadMicroCreditsPerMtok)
                && Objects.equals(cacheWriteMicroCreditsPerMtok, that.cacheWriteMicroCreditsPerMtok)
                && Objects.equals(completionMicroCreditsPerMtok, that.completionMicroCreditsPerMtok)
                && Objects.equals(contextLength, that.contextLength)
                && Objects.equals(description, that.description)
                && Objects.equals(displayName, that.displayName)
                && Objects.equals(firstSeenAt, that.firstSeenAt)
                && Objects.equals(hasPriceTiers, that.hasPriceTiers)
                && Objects.equals(imageMicroCreditsPerUnit, that.imageMicroCreditsPerUnit)
                && Objects.equals(inputModalities, that.inputModalities)
                && Objects.equals(
                        internalReasoningMicroCreditsPerMtok,
                        that.internalReasoningMicroCreditsPerMtok)
                && Objects.equals(lastSeenAt, that.lastSeenAt)
                && Objects.equals(maxCompletionTokens, that.maxCompletionTokens)
                && Objects.equals(modelId, that.modelId)
                && Objects.equals(outputModalities, that.outputModalities)
                && Objects.equals(pricing, that.pricing)
                && Objects.equals(promptMicroCreditsPerMtok, that.promptMicroCreditsPerMtok)
                && Objects.equals(requestMicroCreditsPerUnit, that.requestMicroCreditsPerUnit)
                && Objects.equals(supportedParameters, that.supportedParameters)
                && Objects.equals(tokenizer, that.tokenizer)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(vendor, that.vendor)
                && Objects.equals(webSearchMicroCreditsPerUnit, that.webSearchMicroCreditsPerUnit)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                available,
                cacheReadMicroCreditsPerMtok,
                cacheWriteMicroCreditsPerMtok,
                completionMicroCreditsPerMtok,
                contextLength,
                description,
                displayName,
                firstSeenAt,
                hasPriceTiers,
                imageMicroCreditsPerUnit,
                inputModalities,
                internalReasoningMicroCreditsPerMtok,
                lastSeenAt,
                maxCompletionTokens,
                modelId,
                outputModalities,
                pricing,
                promptMicroCreditsPerMtok,
                requestMicroCreditsPerUnit,
                supportedParameters,
                tokenizer,
                updatedAt,
                vendor,
                webSearchMicroCreditsPerUnit,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CatalogModel{"
                + "available="
                + available
                + ", cacheReadMicroCreditsPerMtok="
                + cacheReadMicroCreditsPerMtok
                + ", cacheWriteMicroCreditsPerMtok="
                + cacheWriteMicroCreditsPerMtok
                + ", completionMicroCreditsPerMtok="
                + completionMicroCreditsPerMtok
                + ", contextLength="
                + contextLength
                + ", description="
                + description
                + ", displayName="
                + displayName
                + ", firstSeenAt="
                + firstSeenAt
                + ", hasPriceTiers="
                + hasPriceTiers
                + ", imageMicroCreditsPerUnit="
                + imageMicroCreditsPerUnit
                + ", inputModalities="
                + inputModalities
                + ", internalReasoningMicroCreditsPerMtok="
                + internalReasoningMicroCreditsPerMtok
                + ", lastSeenAt="
                + lastSeenAt
                + ", maxCompletionTokens="
                + maxCompletionTokens
                + ", modelId="
                + modelId
                + ", outputModalities="
                + outputModalities
                + ", pricing="
                + pricing
                + ", promptMicroCreditsPerMtok="
                + promptMicroCreditsPerMtok
                + ", requestMicroCreditsPerUnit="
                + requestMicroCreditsPerUnit
                + ", supportedParameters="
                + supportedParameters
                + ", tokenizer="
                + tokenizer
                + ", updatedAt="
                + updatedAt
                + ", vendor="
                + vendor
                + ", webSearchMicroCreditsPerUnit="
                + webSearchMicroCreditsPerUnit
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CatalogModel}. */
    public static final class Builder {
        private Boolean available;
        private JsonField<Long> cacheReadMicroCreditsPerMtok = JsonField.missing();
        private JsonField<Long> cacheWriteMicroCreditsPerMtok = JsonField.missing();
        private Long completionMicroCreditsPerMtok;
        private JsonField<Integer> contextLength = JsonField.missing();
        private String description;
        private String displayName;
        private OffsetDateTime firstSeenAt;
        private Boolean hasPriceTiers;
        private JsonField<Long> imageMicroCreditsPerUnit = JsonField.missing();
        private List<String> inputModalities;
        private JsonField<Long> internalReasoningMicroCreditsPerMtok = JsonField.missing();
        private OffsetDateTime lastSeenAt;
        private JsonField<Integer> maxCompletionTokens = JsonField.missing();
        private String modelId;
        private List<String> outputModalities;
        private Map<String, Object> pricing;
        private Long promptMicroCreditsPerMtok;
        private JsonField<Long> requestMicroCreditsPerUnit = JsonField.missing();
        private List<String> supportedParameters;
        private JsonField<String> tokenizer = JsonField.missing();
        private OffsetDateTime updatedAt;
        private String vendor;
        private JsonField<Long> webSearchMicroCreditsPerUnit = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code available} property.
         *
         * @param available the value
         * @return this builder
         */
        public Builder available(Boolean available) {
            this.available = available;
            return this;
        }

        /**
         * The {@code cache_read_micro_credits_per_mtok} property.
         *
         * @param cacheReadMicroCreditsPerMtok the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder cacheReadMicroCreditsPerMtok(Long cacheReadMicroCreditsPerMtok) {
            this.cacheReadMicroCreditsPerMtok = JsonField.ofNullable(cacheReadMicroCreditsPerMtok);
            return this;
        }

        /**
         * The {@code cache_write_micro_credits_per_mtok} property.
         *
         * @param cacheWriteMicroCreditsPerMtok the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder cacheWriteMicroCreditsPerMtok(Long cacheWriteMicroCreditsPerMtok) {
            this.cacheWriteMicroCreditsPerMtok =
                    JsonField.ofNullable(cacheWriteMicroCreditsPerMtok);
            return this;
        }

        /**
         * The {@code completion_micro_credits_per_mtok} property.
         *
         * @param completionMicroCreditsPerMtok the value
         * @return this builder
         */
        public Builder completionMicroCreditsPerMtok(Long completionMicroCreditsPerMtok) {
            this.completionMicroCreditsPerMtok = completionMicroCreditsPerMtok;
            return this;
        }

        /**
         * The {@code context_length} property.
         *
         * @param contextLength the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder contextLength(Integer contextLength) {
            this.contextLength = JsonField.ofNullable(contextLength);
            return this;
        }

        /**
         * The {@code description} property.
         *
         * @param description the value
         * @return this builder
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * The {@code display_name} property.
         *
         * @param displayName the value
         * @return this builder
         */
        public Builder displayName(String displayName) {
            this.displayName = displayName;
            return this;
        }

        /**
         * The {@code first_seen_at} property.
         *
         * @param firstSeenAt the value
         * @return this builder
         */
        public Builder firstSeenAt(OffsetDateTime firstSeenAt) {
            this.firstSeenAt = firstSeenAt;
            return this;
        }

        /**
         * The model quotes a different price above some prompt length. The tiers are in <code>
         * pricing["overrides"]</code>.
         *
         * @param hasPriceTiers the value
         * @return this builder
         */
        public Builder hasPriceTiers(Boolean hasPriceTiers) {
            this.hasPriceTiers = hasPriceTiers;
            return this;
        }

        /**
         * The {@code image_micro_credits_per_unit} property.
         *
         * @param imageMicroCreditsPerUnit the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder imageMicroCreditsPerUnit(Long imageMicroCreditsPerUnit) {
            this.imageMicroCreditsPerUnit = JsonField.ofNullable(imageMicroCreditsPerUnit);
            return this;
        }

        /**
         * The {@code input_modalities} property.
         *
         * @param inputModalities the value
         * @return this builder
         */
        public Builder inputModalities(List<String> inputModalities) {
            this.inputModalities = Utils.mutableList(inputModalities);
            return this;
        }

        /**
         * Adds an item to {@code input_modalities}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addInputModalitiesItem(String item) {
            if (this.inputModalities == null) {
                this.inputModalities = new ArrayList<>();
            }
            this.inputModalities.add(item);
            return this;
        }

        /**
         * The {@code internal_reasoning_micro_credits_per_mtok} property.
         *
         * @param internalReasoningMicroCreditsPerMtok the value, null to send an explicit {@code
         *     null}
         * @return this builder
         */
        public Builder internalReasoningMicroCreditsPerMtok(
                Long internalReasoningMicroCreditsPerMtok) {
            this.internalReasoningMicroCreditsPerMtok =
                    JsonField.ofNullable(internalReasoningMicroCreditsPerMtok);
            return this;
        }

        /**
         * The {@code last_seen_at} property.
         *
         * @param lastSeenAt the value
         * @return this builder
         */
        public Builder lastSeenAt(OffsetDateTime lastSeenAt) {
            this.lastSeenAt = lastSeenAt;
            return this;
        }

        /**
         * The {@code max_completion_tokens} property.
         *
         * @param maxCompletionTokens the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder maxCompletionTokens(Integer maxCompletionTokens) {
            this.maxCompletionTokens = JsonField.ofNullable(maxCompletionTokens);
            return this;
        }

        /**
         * The {@code model_id} property.
         *
         * @param modelId the value
         * @return this builder
         */
        public Builder modelId(String modelId) {
            this.modelId = modelId;
            return this;
        }

        /**
         * The {@code output_modalities} property.
         *
         * @param outputModalities the value
         * @return this builder
         */
        public Builder outputModalities(List<String> outputModalities) {
            this.outputModalities = Utils.mutableList(outputModalities);
            return this;
        }

        /**
         * Adds an item to {@code output_modalities}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addOutputModalitiesItem(String item) {
            if (this.outputModalities == null) {
                this.outputModalities = new ArrayList<>();
            }
            this.outputModalities.add(item);
            return this;
        }

        /**
         * The {@code pricing} property.
         *
         * @param pricing the value
         * @return this builder
         */
        public Builder pricing(Map<String, Object> pricing) {
            this.pricing = Utils.mutableMap(pricing);
            return this;
        }

        /**
         * Puts an entry in {@code pricing}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putPricingItem(String key, Object item) {
            if (this.pricing == null) {
                this.pricing = new LinkedHashMap<>();
            }
            this.pricing.put(key, item);
            return this;
        }

        /**
         * The {@code prompt_micro_credits_per_mtok} property.
         *
         * @param promptMicroCreditsPerMtok the value
         * @return this builder
         */
        public Builder promptMicroCreditsPerMtok(Long promptMicroCreditsPerMtok) {
            this.promptMicroCreditsPerMtok = promptMicroCreditsPerMtok;
            return this;
        }

        /**
         * The {@code request_micro_credits_per_unit} property.
         *
         * @param requestMicroCreditsPerUnit the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder requestMicroCreditsPerUnit(Long requestMicroCreditsPerUnit) {
            this.requestMicroCreditsPerUnit = JsonField.ofNullable(requestMicroCreditsPerUnit);
            return this;
        }

        /**
         * The {@code supported_parameters} property.
         *
         * @param supportedParameters the value
         * @return this builder
         */
        public Builder supportedParameters(List<String> supportedParameters) {
            this.supportedParameters = Utils.mutableList(supportedParameters);
            return this;
        }

        /**
         * Adds an item to {@code supported_parameters}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addSupportedParametersItem(String item) {
            if (this.supportedParameters == null) {
                this.supportedParameters = new ArrayList<>();
            }
            this.supportedParameters.add(item);
            return this;
        }

        /**
         * The {@code tokenizer} property.
         *
         * @param tokenizer the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder tokenizer(String tokenizer) {
            this.tokenizer = JsonField.ofNullable(tokenizer);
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
         * The {@code vendor} property.
         *
         * @param vendor the value
         * @return this builder
         */
        public Builder vendor(String vendor) {
            this.vendor = vendor;
            return this;
        }

        /**
         * The {@code web_search_micro_credits_per_unit} property.
         *
         * @param webSearchMicroCreditsPerUnit the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder webSearchMicroCreditsPerUnit(Long webSearchMicroCreditsPerUnit) {
            this.webSearchMicroCreditsPerUnit = JsonField.ofNullable(webSearchMicroCreditsPerUnit);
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
         * The {@code CatalogModel}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CatalogModel build() {
            Utils.checkRequired(available, "available");
            Utils.checkRequired(completionMicroCreditsPerMtok, "completion_micro_credits_per_mtok");
            Utils.checkRequired(description, "description");
            Utils.checkRequired(displayName, "display_name");
            Utils.checkRequired(firstSeenAt, "first_seen_at");
            Utils.checkRequired(hasPriceTiers, "has_price_tiers");
            Utils.checkRequired(inputModalities, "input_modalities");
            Utils.checkRequired(lastSeenAt, "last_seen_at");
            Utils.checkRequired(modelId, "model_id");
            Utils.checkRequired(outputModalities, "output_modalities");
            Utils.checkRequired(pricing, "pricing");
            Utils.checkRequired(promptMicroCreditsPerMtok, "prompt_micro_credits_per_mtok");
            Utils.checkRequired(supportedParameters, "supported_parameters");
            Utils.checkRequired(updatedAt, "updated_at");
            Utils.checkRequired(vendor, "vendor");
            return new CatalogModel(this);
        }
    }

    /**
     * Parse {@code json} as {@code CatalogModel}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CatalogModel fromJson(String json) {
        return Utils.parse(json, CatalogModel.class);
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
