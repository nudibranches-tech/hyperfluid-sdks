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
 * Lifecycle status of the pool.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class GithubRunnerStatusResponse {
    @JsonProperty("current_runners")
    private Integer currentRunners;

    @JsonProperty("egress")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<WorkloadEgressStatus> egress = JsonField.missing();

    @JsonProperty("failed_runners")
    private Integer failedRunners;

    @JsonProperty("message")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> message = JsonField.missing();

    @JsonProperty("pending_runners")
    private Integer pendingRunners;

    @JsonProperty("phase")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> phase = JsonField.missing();

    @JsonProperty("runner_scale_set_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> runnerScaleSetName = JsonField.missing();

    @JsonProperty("running_runners")
    private Integer runningRunners;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private GithubRunnerStatusResponse() {}

    private GithubRunnerStatusResponse(Builder builder) {
        this.currentRunners = builder.currentRunners;
        this.egress = builder.egress;
        this.failedRunners = builder.failedRunners;
        this.message = builder.message;
        this.pendingRunners = builder.pendingRunners;
        this.phase = builder.phase;
        this.runnerScaleSetName = builder.runnerScaleSetName;
        this.runningRunners = builder.runningRunners;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code GithubRunnerStatusResponse}.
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
        builder.currentRunners = currentRunners;
        builder.egress = egress;
        builder.failedRunners = failedRunners;
        builder.message = message;
        builder.pendingRunners = pendingRunners;
        builder.phase = phase;
        builder.runnerScaleSetName = runnerScaleSetName;
        builder.runningRunners = runningRunners;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Total live runner pods (idle + busy).
     *
     * @return the value, never null
     */
    public Integer currentRunners() {
        return Utils.required(currentRunners, "current_runners");
    }

    /**
     * The {@code egress} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<WorkloadEgressStatus> egress() {
        return egress.asOptional();
    }

    /**
     * Runners in a failed state.
     *
     * @return the value, never null
     */
    public Integer failedRunners() {
        return Utils.required(failedRunners, "failed_runners");
    }

    /**
     * Human-readable status message (last error or transition reason).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> message() {
        return message.asOptional();
    }

    /**
     * Runners still starting up.
     *
     * @return the value, never null
     */
    public Integer pendingRunners() {
        return Utils.required(pendingRunners, "pending_runners");
    }

    /**
     * <code>"Pending"</code>, <code>"Provisioning"</code>, <code>"Running"</code>, <code>"Failed"
     * </code>; <code>null</code> until the platform has reported it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> phase() {
        return phase.asOptional();
    }

    /**
     * The scale-set name this pool is registered under with GitHub — the exact value a workflow
     * must put in <code>runs-on:</code>. Either the pool's <code>runs_on</code> or, when that is
     * unset, the name the platform derives (it is namespace-scoped, so two harbors of one org can
     * both run a pool called <code>ci</code>). <code>null</code> until the platform has published
     * it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> runnerScaleSetName() {
        return runnerScaleSetName.asOptional();
    }

    /**
     * Runners currently executing a job.
     *
     * @return the value, never null
     */
    public Integer runningRunners() {
        return Utils.required(runningRunners, "running_runners");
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
        GithubRunnerStatusResponse that = (GithubRunnerStatusResponse) o;
        return Objects.equals(currentRunners, that.currentRunners)
                && Objects.equals(egress, that.egress)
                && Objects.equals(failedRunners, that.failedRunners)
                && Objects.equals(message, that.message)
                && Objects.equals(pendingRunners, that.pendingRunners)
                && Objects.equals(phase, that.phase)
                && Objects.equals(runnerScaleSetName, that.runnerScaleSetName)
                && Objects.equals(runningRunners, that.runningRunners)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                currentRunners,
                egress,
                failedRunners,
                message,
                pendingRunners,
                phase,
                runnerScaleSetName,
                runningRunners,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "GithubRunnerStatusResponse{"
                + "currentRunners="
                + currentRunners
                + ", egress="
                + egress
                + ", failedRunners="
                + failedRunners
                + ", message="
                + message
                + ", pendingRunners="
                + pendingRunners
                + ", phase="
                + phase
                + ", runnerScaleSetName="
                + runnerScaleSetName
                + ", runningRunners="
                + runningRunners
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link GithubRunnerStatusResponse}. */
    public static final class Builder {
        private Integer currentRunners;
        private JsonField<WorkloadEgressStatus> egress = JsonField.missing();
        private Integer failedRunners;
        private JsonField<String> message = JsonField.missing();
        private Integer pendingRunners;
        private JsonField<String> phase = JsonField.missing();
        private JsonField<String> runnerScaleSetName = JsonField.missing();
        private Integer runningRunners;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Total live runner pods (idle + busy).
         *
         * @param currentRunners the value
         * @return this builder
         */
        public Builder currentRunners(Integer currentRunners) {
            this.currentRunners = currentRunners;
            return this;
        }

        /**
         * The {@code egress} property.
         *
         * @param egress the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder egress(WorkloadEgressStatus egress) {
            this.egress = JsonField.ofNullable(egress);
            return this;
        }

        /**
         * Runners in a failed state.
         *
         * @param failedRunners the value
         * @return this builder
         */
        public Builder failedRunners(Integer failedRunners) {
            this.failedRunners = failedRunners;
            return this;
        }

        /**
         * Human-readable status message (last error or transition reason).
         *
         * @param message the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder message(String message) {
            this.message = JsonField.ofNullable(message);
            return this;
        }

        /**
         * Runners still starting up.
         *
         * @param pendingRunners the value
         * @return this builder
         */
        public Builder pendingRunners(Integer pendingRunners) {
            this.pendingRunners = pendingRunners;
            return this;
        }

        /**
         * <code>"Pending"</code>, <code>"Provisioning"</code>, <code>"Running"</code>, <code>
         * "Failed"</code>; <code>null</code> until the platform has reported it.
         *
         * @param phase the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder phase(String phase) {
            this.phase = JsonField.ofNullable(phase);
            return this;
        }

        /**
         * The scale-set name this pool is registered under with GitHub — the exact value a workflow
         * must put in <code>runs-on:</code>. Either the pool's <code>runs_on</code> or, when that
         * is unset, the name the platform derives (it is namespace-scoped, so two harbors of one
         * org can both run a pool called <code>ci</code>). <code>null</code> until the platform has
         * published it.
         *
         * @param runnerScaleSetName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder runnerScaleSetName(String runnerScaleSetName) {
            this.runnerScaleSetName = JsonField.ofNullable(runnerScaleSetName);
            return this;
        }

        /**
         * Runners currently executing a job.
         *
         * @param runningRunners the value
         * @return this builder
         */
        public Builder runningRunners(Integer runningRunners) {
            this.runningRunners = runningRunners;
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
         * The {@code GithubRunnerStatusResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public GithubRunnerStatusResponse build() {
            Utils.checkRequired(currentRunners, "current_runners");
            Utils.checkRequired(failedRunners, "failed_runners");
            Utils.checkRequired(pendingRunners, "pending_runners");
            Utils.checkRequired(runningRunners, "running_runners");
            return new GithubRunnerStatusResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code GithubRunnerStatusResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static GithubRunnerStatusResponse fromJson(String json) {
        return Utils.parse(json, GithubRunnerStatusResponse.class);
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
