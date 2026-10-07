// This file is @generated
package cloud.hyperfluid.models;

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

/**
 * Aggregated egress flows for one CI Farm runner pool, forwarded and blocked.
 *
 * <p>Scoped to the pool the same way the logs are — by the <code>hyperfluid.io/github-runner</code>
 * pod label — because runner pods are ephemeral (ARC replaces them after every job) and every pool
 * of a harbor shares one namespace, so neither the pod name nor the namespace identifies a pool.
 *
 * <p>Best-effort by construction: Hubble Relay keeps a bounded in-memory ring buffer, so this
 * answers "what happened in the last few minutes", never "what has this pool ever dialled". That is
 * the right shape for the job it does — a user reads it right after a workflow step failed, and the
 * destination they need is the one that was just blocked.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class GithubRunnerPoolEgressFlowsResponse {
    @JsonProperty("flows")
    private List<EgressFlowSummaryDto> flows;

    @JsonProperty("resource_id")
    private String resourceId;

    @JsonProperty("resource_type")
    private String resourceType;

    @JsonProperty("window_secs")
    private Long windowSecs;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private GithubRunnerPoolEgressFlowsResponse() {}

    private GithubRunnerPoolEgressFlowsResponse(Builder builder) {
        this.flows = Utils.copyList(builder.flows);
        this.resourceId = builder.resourceId;
        this.resourceType = builder.resourceType;
        this.windowSecs = builder.windowSecs;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code GithubRunnerPoolEgressFlowsResponse}.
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
        builder.flows = Utils.mutableList(flows);
        builder.resourceId = resourceId;
        builder.resourceType = resourceType;
        builder.windowSecs = windowSecs;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code flows} property.
     *
     * @return the value, never null
     */
    public List<EgressFlowSummaryDto> flows() {
        return Utils.required(flows, "flows");
    }

    /**
     * <code>"{harbor_id}/{pool_name}"</code> — see [<code>pool_resource_id</code>].
     *
     * @return the value, never null
     */
    public String resourceId() {
        return Utils.required(resourceId, "resource_id");
    }

    /**
     * The {@code resource_type} property.
     *
     * @return the value, never null
     */
    public String resourceType() {
        return Utils.required(resourceType, "resource_type");
    }

    /**
     * Effective lookback window this response covers, in seconds.
     *
     * @return the value, never null
     */
    public Long windowSecs() {
        return Utils.required(windowSecs, "window_secs");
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
        GithubRunnerPoolEgressFlowsResponse that = (GithubRunnerPoolEgressFlowsResponse) o;
        return Objects.equals(flows, that.flows)
                && Objects.equals(resourceId, that.resourceId)
                && Objects.equals(resourceType, that.resourceType)
                && Objects.equals(windowSecs, that.windowSecs)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(flows, resourceId, resourceType, windowSecs, additionalProperties);
    }

    @Override
    public String toString() {
        return "GithubRunnerPoolEgressFlowsResponse{"
                + "flows="
                + flows
                + ", resourceId="
                + resourceId
                + ", resourceType="
                + resourceType
                + ", windowSecs="
                + windowSecs
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link GithubRunnerPoolEgressFlowsResponse}. */
    public static final class Builder {
        private List<EgressFlowSummaryDto> flows;
        private String resourceId;
        private String resourceType;
        private Long windowSecs;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code flows} property.
         *
         * @param flows the value
         * @return this builder
         */
        public Builder flows(List<EgressFlowSummaryDto> flows) {
            this.flows = Utils.mutableList(flows);
            return this;
        }

        /**
         * Adds an item to {@code flows}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addFlowsItem(EgressFlowSummaryDto item) {
            if (this.flows == null) {
                this.flows = new ArrayList<>();
            }
            this.flows.add(item);
            return this;
        }

        /**
         * <code>"{harbor_id}/{pool_name}"</code> — see [<code>pool_resource_id</code>].
         *
         * @param resourceId the value
         * @return this builder
         */
        public Builder resourceId(String resourceId) {
            this.resourceId = resourceId;
            return this;
        }

        /**
         * The {@code resource_type} property.
         *
         * @param resourceType the value
         * @return this builder
         */
        public Builder resourceType(String resourceType) {
            this.resourceType = resourceType;
            return this;
        }

        /**
         * Effective lookback window this response covers, in seconds.
         *
         * @param windowSecs the value
         * @return this builder
         */
        public Builder windowSecs(Long windowSecs) {
            this.windowSecs = windowSecs;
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
         * The {@code GithubRunnerPoolEgressFlowsResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public GithubRunnerPoolEgressFlowsResponse build() {
            Utils.checkRequired(flows, "flows");
            Utils.checkRequired(resourceId, "resource_id");
            Utils.checkRequired(resourceType, "resource_type");
            Utils.checkRequired(windowSecs, "window_secs");
            return new GithubRunnerPoolEgressFlowsResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code GithubRunnerPoolEgressFlowsResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static GithubRunnerPoolEgressFlowsResponse fromJson(String json) {
        return Utils.parse(json, GithubRunnerPoolEgressFlowsResponse.class);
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
