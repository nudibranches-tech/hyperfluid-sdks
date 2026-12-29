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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AiUsageBreakdownRow {
    @JsonProperty("cached_input_tokens")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> cachedInputTokens = JsonField.missing();

    @JsonProperty("client_error_count")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> clientErrorCount = JsonField.missing();

    @JsonProperty("decisions")
    private Long decisions;

    @JsonProperty("error_count")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> errorCount = JsonField.missing();

    @JsonProperty("input_tokens")
    private Long inputTokens;

    @JsonProperty("key")
    private String key;

    @JsonProperty("kind")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<AiUsageModelKind> kind = JsonField.missing();

    @JsonProperty("label")
    private String label;

    @JsonProperty("latency_p95_ms")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Double> latencyP95Ms = JsonField.missing();

    @JsonProperty("organization_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> organizationId = JsonField.missing();

    @JsonProperty("organization_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> organizationName = JsonField.missing();

    @JsonProperty("output_tokens")
    private Long outputTokens;

    @JsonProperty("principal_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> principalId = JsonField.missing();

    @JsonProperty("principal_type")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<AiUsagePrincipalType> principalType = JsonField.missing();

    @JsonProperty("request_count")
    private Long requestCount;

    @JsonProperty("server_error_count")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> serverErrorCount = JsonField.missing();

    @JsonProperty("sublabel")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> sublabel = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AiUsageBreakdownRow() {}

    private AiUsageBreakdownRow(Builder builder) {
        this.cachedInputTokens = builder.cachedInputTokens;
        this.clientErrorCount = builder.clientErrorCount;
        this.decisions = builder.decisions;
        this.errorCount = builder.errorCount;
        this.inputTokens = builder.inputTokens;
        this.key = builder.key;
        this.kind = builder.kind;
        this.label = builder.label;
        this.latencyP95Ms = builder.latencyP95Ms;
        this.organizationId = builder.organizationId;
        this.organizationName = builder.organizationName;
        this.outputTokens = builder.outputTokens;
        this.principalId = builder.principalId;
        this.principalType = builder.principalType;
        this.requestCount = builder.requestCount;
        this.serverErrorCount = builder.serverErrorCount;
        this.sublabel = builder.sublabel;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AiUsageBreakdownRow}.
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
        builder.cachedInputTokens = cachedInputTokens;
        builder.clientErrorCount = clientErrorCount;
        builder.decisions = decisions;
        builder.errorCount = errorCount;
        builder.inputTokens = inputTokens;
        builder.key = key;
        builder.kind = kind;
        builder.label = label;
        builder.latencyP95Ms = latencyP95Ms;
        builder.organizationId = organizationId;
        builder.organizationName = organizationName;
        builder.outputTokens = outputTokens;
        builder.principalId = principalId;
        builder.principalType = principalType;
        builder.requestCount = requestCount;
        builder.serverErrorCount = serverErrorCount;
        builder.sublabel = sublabel;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Prompt tokens served from cache. <code>null</code> when nothing reported in the window, and
     * on the hourly source.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> cachedInputTokens() {
        return cachedInputTokens.asOptional();
    }

    /**
     * 4xx answers, guardrail blocks included. <code>null</code> on the hourly source.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> clientErrorCount() {
        return clientErrorCount.asOptional();
    }

    /**
     * The {@code decisions} property.
     *
     * @return the value, never null
     */
    public Long decisions() {
        return Utils.required(decisions, "decisions");
    }

    /**
     * <code>null</code> on the hourly source.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> errorCount() {
        return errorCount.asOptional();
    }

    /**
     * The {@code input_tokens} property.
     *
     * @return the value, never null
     */
    public Long inputTokens() {
        return Utils.required(inputTokens, "input_tokens");
    }

    /**
     * The {@code key} property.
     *
     * @return the value, never null
     */
    public String key() {
        return Utils.required(key, "key");
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<AiUsageModelKind> kind() {
        return kind.asOptional();
    }

    /**
     * The {@code label} property.
     *
     * @return the value, never null
     */
    public String label() {
        return Utils.required(label, "label");
    }

    /**
     * <code>null</code> on the hourly source.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Double> latencyP95Ms() {
        return latencyP95Ms.asOptional();
    }

    /**
     * The {@code organization_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> organizationId() {
        return organizationId.asOptional();
    }

    /**
     * The {@code organization_name} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> organizationName() {
        return organizationName.asOptional();
    }

    /**
     * The {@code output_tokens} property.
     *
     * @return the value, never null
     */
    public Long outputTokens() {
        return Utils.required(outputTokens, "output_tokens");
    }

    /**
     * The {@code principal_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> principalId() {
        return principalId.asOptional();
    }

    /**
     * The {@code principal_type} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<AiUsagePrincipalType> principalType() {
        return principalType.asOptional();
    }

    /**
     * The {@code request_count} property.
     *
     * @return the value, never null
     */
    public Long requestCount() {
        return Utils.required(requestCount, "request_count");
    }

    /**
     * 5xx answers and upstream failures. <code>null</code> on the hourly source.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> serverErrorCount() {
        return serverErrorCount.asOptional();
    }

    /**
     * Organization slug, or the key prefix of an API key.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> sublabel() {
        return sublabel.asOptional();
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
        AiUsageBreakdownRow that = (AiUsageBreakdownRow) o;
        return Objects.equals(cachedInputTokens, that.cachedInputTokens)
                && Objects.equals(clientErrorCount, that.clientErrorCount)
                && Objects.equals(decisions, that.decisions)
                && Objects.equals(errorCount, that.errorCount)
                && Objects.equals(inputTokens, that.inputTokens)
                && Objects.equals(key, that.key)
                && Objects.equals(kind, that.kind)
                && Objects.equals(label, that.label)
                && Objects.equals(latencyP95Ms, that.latencyP95Ms)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(organizationName, that.organizationName)
                && Objects.equals(outputTokens, that.outputTokens)
                && Objects.equals(principalId, that.principalId)
                && Objects.equals(principalType, that.principalType)
                && Objects.equals(requestCount, that.requestCount)
                && Objects.equals(serverErrorCount, that.serverErrorCount)
                && Objects.equals(sublabel, that.sublabel)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                cachedInputTokens,
                clientErrorCount,
                decisions,
                errorCount,
                inputTokens,
                key,
                kind,
                label,
                latencyP95Ms,
                organizationId,
                organizationName,
                outputTokens,
                principalId,
                principalType,
                requestCount,
                serverErrorCount,
                sublabel,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AiUsageBreakdownRow{"
                + "cachedInputTokens="
                + cachedInputTokens
                + ", clientErrorCount="
                + clientErrorCount
                + ", decisions="
                + decisions
                + ", errorCount="
                + errorCount
                + ", inputTokens="
                + inputTokens
                + ", key="
                + key
                + ", kind="
                + kind
                + ", label="
                + label
                + ", latencyP95Ms="
                + latencyP95Ms
                + ", organizationId="
                + organizationId
                + ", organizationName="
                + organizationName
                + ", outputTokens="
                + outputTokens
                + ", principalId="
                + principalId
                + ", principalType="
                + principalType
                + ", requestCount="
                + requestCount
                + ", serverErrorCount="
                + serverErrorCount
                + ", sublabel="
                + sublabel
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AiUsageBreakdownRow}. */
    public static final class Builder {
        private JsonField<Long> cachedInputTokens = JsonField.missing();
        private JsonField<Long> clientErrorCount = JsonField.missing();
        private Long decisions;
        private JsonField<Long> errorCount = JsonField.missing();
        private Long inputTokens;
        private String key;
        private JsonField<AiUsageModelKind> kind = JsonField.missing();
        private String label;
        private JsonField<Double> latencyP95Ms = JsonField.missing();
        private JsonField<UUID> organizationId = JsonField.missing();
        private JsonField<String> organizationName = JsonField.missing();
        private Long outputTokens;
        private JsonField<String> principalId = JsonField.missing();
        private JsonField<AiUsagePrincipalType> principalType = JsonField.missing();
        private Long requestCount;
        private JsonField<Long> serverErrorCount = JsonField.missing();
        private JsonField<String> sublabel = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Prompt tokens served from cache. <code>null</code> when nothing reported in the window,
         * and on the hourly source.
         *
         * @param cachedInputTokens the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder cachedInputTokens(Long cachedInputTokens) {
            this.cachedInputTokens = JsonField.ofNullable(cachedInputTokens);
            return this;
        }

        /**
         * 4xx answers, guardrail blocks included. <code>null</code> on the hourly source.
         *
         * @param clientErrorCount the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder clientErrorCount(Long clientErrorCount) {
            this.clientErrorCount = JsonField.ofNullable(clientErrorCount);
            return this;
        }

        /**
         * The {@code decisions} property.
         *
         * @param decisions the value
         * @return this builder
         */
        public Builder decisions(Long decisions) {
            this.decisions = decisions;
            return this;
        }

        /**
         * <code>null</code> on the hourly source.
         *
         * @param errorCount the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder errorCount(Long errorCount) {
            this.errorCount = JsonField.ofNullable(errorCount);
            return this;
        }

        /**
         * The {@code input_tokens} property.
         *
         * @param inputTokens the value
         * @return this builder
         */
        public Builder inputTokens(Long inputTokens) {
            this.inputTokens = inputTokens;
            return this;
        }

        /**
         * The {@code key} property.
         *
         * @param key the value
         * @return this builder
         */
        public Builder key(String key) {
            this.key = key;
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder kind(AiUsageModelKind kind) {
            this.kind = JsonField.ofNullable(kind);
            return this;
        }

        /**
         * The {@code label} property.
         *
         * @param label the value
         * @return this builder
         */
        public Builder label(String label) {
            this.label = label;
            return this;
        }

        /**
         * <code>null</code> on the hourly source.
         *
         * @param latencyP95Ms the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder latencyP95Ms(Double latencyP95Ms) {
            this.latencyP95Ms = JsonField.ofNullable(latencyP95Ms);
            return this;
        }

        /**
         * The {@code organization_id} property.
         *
         * @param organizationId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder organizationId(UUID organizationId) {
            this.organizationId = JsonField.ofNullable(organizationId);
            return this;
        }

        /**
         * The {@code organization_name} property.
         *
         * @param organizationName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder organizationName(String organizationName) {
            this.organizationName = JsonField.ofNullable(organizationName);
            return this;
        }

        /**
         * The {@code output_tokens} property.
         *
         * @param outputTokens the value
         * @return this builder
         */
        public Builder outputTokens(Long outputTokens) {
            this.outputTokens = outputTokens;
            return this;
        }

        /**
         * The {@code principal_id} property.
         *
         * @param principalId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder principalId(String principalId) {
            this.principalId = JsonField.ofNullable(principalId);
            return this;
        }

        /**
         * The {@code principal_type} property.
         *
         * @param principalType the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder principalType(AiUsagePrincipalType principalType) {
            this.principalType = JsonField.ofNullable(principalType);
            return this;
        }

        /**
         * The {@code request_count} property.
         *
         * @param requestCount the value
         * @return this builder
         */
        public Builder requestCount(Long requestCount) {
            this.requestCount = requestCount;
            return this;
        }

        /**
         * 5xx answers and upstream failures. <code>null</code> on the hourly source.
         *
         * @param serverErrorCount the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder serverErrorCount(Long serverErrorCount) {
            this.serverErrorCount = JsonField.ofNullable(serverErrorCount);
            return this;
        }

        /**
         * Organization slug, or the key prefix of an API key.
         *
         * @param sublabel the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sublabel(String sublabel) {
            this.sublabel = JsonField.ofNullable(sublabel);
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
         * The {@code AiUsageBreakdownRow}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AiUsageBreakdownRow build() {
            Utils.checkRequired(decisions, "decisions");
            Utils.checkRequired(inputTokens, "input_tokens");
            Utils.checkRequired(key, "key");
            Utils.checkRequired(label, "label");
            Utils.checkRequired(outputTokens, "output_tokens");
            Utils.checkRequired(requestCount, "request_count");
            return new AiUsageBreakdownRow(this);
        }
    }

    /**
     * Parse {@code json} as {@code AiUsageBreakdownRow}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AiUsageBreakdownRow fromJson(String json) {
        return Utils.parse(json, AiUsageBreakdownRow.class);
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
