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
 * The runner claiming a run before it starts working. <code>run_id</code> is present for a manual
 * trigger (the console created the row so the UI could show it immediately) and absent for a
 * scheduled one, where the row is created here — which is why a cron run appears in the history at
 * all.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RegisterOptimizeRunRequest {
    @JsonProperty("job_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> jobName = JsonField.missing();

    @JsonProperty("namespace")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> namespace = JsonField.missing();

    @JsonProperty("pod_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> podName = JsonField.missing();

    @JsonProperty("run_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> runId = JsonField.missing();

    @JsonProperty("trigger_source")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> triggerSource = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RegisterOptimizeRunRequest() {}

    private RegisterOptimizeRunRequest(Builder builder) {
        this.jobName = builder.jobName;
        this.namespace = builder.namespace;
        this.podName = builder.podName;
        this.runId = builder.runId;
        this.triggerSource = builder.triggerSource;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RegisterOptimizeRunRequest}.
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
        builder.jobName = jobName;
        builder.namespace = namespace;
        builder.podName = podName;
        builder.runId = runId;
        builder.triggerSource = triggerSource;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code job_name} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> jobName() {
        return jobName.asOptional();
    }

    /**
     * The {@code namespace} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> namespace() {
        return namespace.asOptional();
    }

    /**
     * The {@code pod_name} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> podName() {
        return podName.asOptional();
    }

    /**
     * The {@code run_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> runId() {
        return runId.asOptional();
    }

    /**
     * The {@code trigger_source} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> triggerSource() {
        return triggerSource.asOptional();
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
        RegisterOptimizeRunRequest that = (RegisterOptimizeRunRequest) o;
        return Objects.equals(jobName, that.jobName)
                && Objects.equals(namespace, that.namespace)
                && Objects.equals(podName, that.podName)
                && Objects.equals(runId, that.runId)
                && Objects.equals(triggerSource, that.triggerSource)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                jobName, namespace, podName, runId, triggerSource, additionalProperties);
    }

    @Override
    public String toString() {
        return "RegisterOptimizeRunRequest{"
                + "jobName="
                + jobName
                + ", namespace="
                + namespace
                + ", podName="
                + podName
                + ", runId="
                + runId
                + ", triggerSource="
                + triggerSource
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RegisterOptimizeRunRequest}. */
    public static final class Builder {
        private JsonField<String> jobName = JsonField.missing();
        private JsonField<String> namespace = JsonField.missing();
        private JsonField<String> podName = JsonField.missing();
        private JsonField<UUID> runId = JsonField.missing();
        private JsonField<String> triggerSource = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code job_name} property.
         *
         * @param jobName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder jobName(String jobName) {
            this.jobName = JsonField.ofNullable(jobName);
            return this;
        }

        /**
         * The {@code namespace} property.
         *
         * @param namespace the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder namespace(String namespace) {
            this.namespace = JsonField.ofNullable(namespace);
            return this;
        }

        /**
         * The {@code pod_name} property.
         *
         * @param podName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder podName(String podName) {
            this.podName = JsonField.ofNullable(podName);
            return this;
        }

        /**
         * The {@code run_id} property.
         *
         * @param runId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder runId(UUID runId) {
            this.runId = JsonField.ofNullable(runId);
            return this;
        }

        /**
         * The {@code trigger_source} property.
         *
         * @param triggerSource the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder triggerSource(String triggerSource) {
            this.triggerSource = JsonField.ofNullable(triggerSource);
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
         * The {@code RegisterOptimizeRunRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RegisterOptimizeRunRequest build() {
            return new RegisterOptimizeRunRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code RegisterOptimizeRunRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RegisterOptimizeRunRequest fromJson(String json) {
        return Utils.parse(json, RegisterOptimizeRunRequest.class);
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
