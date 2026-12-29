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

/**
 * Totals of one window.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AiUsageTotals {
    @JsonProperty("active_organizations")
    private Long activeOrganizations;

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

    @JsonProperty("latency_p50_ms")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Double> latencyP50Ms = JsonField.missing();

    @JsonProperty("latency_p95_ms")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Double> latencyP95Ms = JsonField.missing();

    @JsonProperty("output_tokens")
    private Long outputTokens;

    @JsonProperty("request_count")
    private Long requestCount;

    @JsonProperty("server_error_count")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> serverErrorCount = JsonField.missing();

    @JsonProperty("total_tokens")
    private Long totalTokens;

    @JsonProperty("ttft_p95_ms")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Double> ttftP95Ms = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AiUsageTotals() {}

    private AiUsageTotals(Builder builder) {
        this.activeOrganizations = builder.activeOrganizations;
        this.cachedInputTokens = builder.cachedInputTokens;
        this.clientErrorCount = builder.clientErrorCount;
        this.decisions = builder.decisions;
        this.errorCount = builder.errorCount;
        this.inputTokens = builder.inputTokens;
        this.latencyP50Ms = builder.latencyP50Ms;
        this.latencyP95Ms = builder.latencyP95Ms;
        this.outputTokens = builder.outputTokens;
        this.requestCount = builder.requestCount;
        this.serverErrorCount = builder.serverErrorCount;
        this.totalTokens = builder.totalTokens;
        this.ttftP95Ms = builder.ttftP95Ms;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AiUsageTotals}.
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
        builder.activeOrganizations = activeOrganizations;
        builder.cachedInputTokens = cachedInputTokens;
        builder.clientErrorCount = clientErrorCount;
        builder.decisions = decisions;
        builder.errorCount = errorCount;
        builder.inputTokens = inputTokens;
        builder.latencyP50Ms = latencyP50Ms;
        builder.latencyP95Ms = latencyP95Ms;
        builder.outputTokens = outputTokens;
        builder.requestCount = requestCount;
        builder.serverErrorCount = serverErrorCount;
        builder.totalTokens = totalTokens;
        builder.ttftP95Ms = ttftP95Ms;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Organizations with at least one request in the window.
     *
     * @return the value, never null
     */
    public Long activeOrganizations() {
        return Utils.required(activeOrganizations, "active_organizations");
    }

    /**
     * Prompt tokens the engines served from their prefix cache, from <code>
     * llm_gateway_cached_prompt_tokens</code>. <code>null</code> when the window has no such series
     * (no engine reported), never <code>0</code>; <code>null</code> on the hourly source. Billing
     * does not read it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> cachedInputTokens() {
        return cachedInputTokens.asOptional();
    }

    /**
     * The part of <code>error_count</code> the caller caused: a 4xx, a guardrail block included.
     * <code>null</code> on the hourly source.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> clientErrorCount() {
        return clientErrorCount.asOptional();
    }

    /**
     * Decisions answered on the public decision route.
     *
     * @return the value, never null
     */
    public Long decisions() {
        return Utils.required(decisions, "decisions");
    }

    /**
     * Requests that did not succeed: any <code>status</code> other than 2xx and <code>
     * client_disconnect</code>. <code>null</code> on the hourly source, which keeps no status.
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
     * <code>null</code> on the hourly source.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Double> latencyP50Ms() {
        return latencyP50Ms.asOptional();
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
     * The {@code output_tokens} property.
     *
     * @return the value, never null
     */
    public Long outputTokens() {
        return Utils.required(outputTokens, "output_tokens");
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
     * The part of <code>error_count</code> the platform or the model caused: a 5xx, an upstream
     * timeout or failure. <code>null</code> on the hourly source.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> serverErrorCount() {
        return serverErrorCount.asOptional();
    }

    /**
     * The {@code total_tokens} property.
     *
     * @return the value, never null
     */
    public Long totalTokens() {
        return Utils.required(totalTokens, "total_tokens");
    }

    /**
     * Time to first token. <code>null</code> on the hourly source.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Double> ttftP95Ms() {
        return ttftP95Ms.asOptional();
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
        AiUsageTotals that = (AiUsageTotals) o;
        return Objects.equals(activeOrganizations, that.activeOrganizations)
                && Objects.equals(cachedInputTokens, that.cachedInputTokens)
                && Objects.equals(clientErrorCount, that.clientErrorCount)
                && Objects.equals(decisions, that.decisions)
                && Objects.equals(errorCount, that.errorCount)
                && Objects.equals(inputTokens, that.inputTokens)
                && Objects.equals(latencyP50Ms, that.latencyP50Ms)
                && Objects.equals(latencyP95Ms, that.latencyP95Ms)
                && Objects.equals(outputTokens, that.outputTokens)
                && Objects.equals(requestCount, that.requestCount)
                && Objects.equals(serverErrorCount, that.serverErrorCount)
                && Objects.equals(totalTokens, that.totalTokens)
                && Objects.equals(ttftP95Ms, that.ttftP95Ms)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                activeOrganizations,
                cachedInputTokens,
                clientErrorCount,
                decisions,
                errorCount,
                inputTokens,
                latencyP50Ms,
                latencyP95Ms,
                outputTokens,
                requestCount,
                serverErrorCount,
                totalTokens,
                ttftP95Ms,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AiUsageTotals{"
                + "activeOrganizations="
                + activeOrganizations
                + ", cachedInputTokens="
                + cachedInputTokens
                + ", clientErrorCount="
                + clientErrorCount
                + ", decisions="
                + decisions
                + ", errorCount="
                + errorCount
                + ", inputTokens="
                + inputTokens
                + ", latencyP50Ms="
                + latencyP50Ms
                + ", latencyP95Ms="
                + latencyP95Ms
                + ", outputTokens="
                + outputTokens
                + ", requestCount="
                + requestCount
                + ", serverErrorCount="
                + serverErrorCount
                + ", totalTokens="
                + totalTokens
                + ", ttftP95Ms="
                + ttftP95Ms
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AiUsageTotals}. */
    public static final class Builder {
        private Long activeOrganizations;
        private JsonField<Long> cachedInputTokens = JsonField.missing();
        private JsonField<Long> clientErrorCount = JsonField.missing();
        private Long decisions;
        private JsonField<Long> errorCount = JsonField.missing();
        private Long inputTokens;
        private JsonField<Double> latencyP50Ms = JsonField.missing();
        private JsonField<Double> latencyP95Ms = JsonField.missing();
        private Long outputTokens;
        private Long requestCount;
        private JsonField<Long> serverErrorCount = JsonField.missing();
        private Long totalTokens;
        private JsonField<Double> ttftP95Ms = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Organizations with at least one request in the window.
         *
         * @param activeOrganizations the value
         * @return this builder
         */
        public Builder activeOrganizations(Long activeOrganizations) {
            this.activeOrganizations = activeOrganizations;
            return this;
        }

        /**
         * Prompt tokens the engines served from their prefix cache, from <code>
         * llm_gateway_cached_prompt_tokens</code>. <code>null</code> when the window has no such
         * series (no engine reported), never <code>0</code>; <code>null</code> on the hourly
         * source. Billing does not read it.
         *
         * @param cachedInputTokens the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder cachedInputTokens(Long cachedInputTokens) {
            this.cachedInputTokens = JsonField.ofNullable(cachedInputTokens);
            return this;
        }

        /**
         * The part of <code>error_count</code> the caller caused: a 4xx, a guardrail block
         * included. <code>null</code> on the hourly source.
         *
         * @param clientErrorCount the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder clientErrorCount(Long clientErrorCount) {
            this.clientErrorCount = JsonField.ofNullable(clientErrorCount);
            return this;
        }

        /**
         * Decisions answered on the public decision route.
         *
         * @param decisions the value
         * @return this builder
         */
        public Builder decisions(Long decisions) {
            this.decisions = decisions;
            return this;
        }

        /**
         * Requests that did not succeed: any <code>status</code> other than 2xx and <code>
         * client_disconnect</code>. <code>null</code> on the hourly source, which keeps no status.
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
         * <code>null</code> on the hourly source.
         *
         * @param latencyP50Ms the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder latencyP50Ms(Double latencyP50Ms) {
            this.latencyP50Ms = JsonField.ofNullable(latencyP50Ms);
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
         * The part of <code>error_count</code> the platform or the model caused: a 5xx, an upstream
         * timeout or failure. <code>null</code> on the hourly source.
         *
         * @param serverErrorCount the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder serverErrorCount(Long serverErrorCount) {
            this.serverErrorCount = JsonField.ofNullable(serverErrorCount);
            return this;
        }

        /**
         * The {@code total_tokens} property.
         *
         * @param totalTokens the value
         * @return this builder
         */
        public Builder totalTokens(Long totalTokens) {
            this.totalTokens = totalTokens;
            return this;
        }

        /**
         * Time to first token. <code>null</code> on the hourly source.
         *
         * @param ttftP95Ms the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder ttftP95Ms(Double ttftP95Ms) {
            this.ttftP95Ms = JsonField.ofNullable(ttftP95Ms);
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
         * The {@code AiUsageTotals}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AiUsageTotals build() {
            Utils.checkRequired(activeOrganizations, "active_organizations");
            Utils.checkRequired(decisions, "decisions");
            Utils.checkRequired(inputTokens, "input_tokens");
            Utils.checkRequired(outputTokens, "output_tokens");
            Utils.checkRequired(requestCount, "request_count");
            Utils.checkRequired(totalTokens, "total_tokens");
            return new AiUsageTotals(this);
        }
    }

    /**
     * Parse {@code json} as {@code AiUsageTotals}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AiUsageTotals fromJson(String json) {
        return Utils.parse(json, AiUsageTotals.class);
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
