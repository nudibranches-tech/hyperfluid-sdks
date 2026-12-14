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
 * The live <code>Airflow</code> CRD spec (source of truth in K8s), including fields the DB does not
 * cache (<code>sleep_mode</code>, the raw <code>dag_source</code> reference, egress, config
 * overrides, task quota) plus the operator-owned <code>status</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AirflowCrdSpecResponse {
    @JsonProperty("config")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Map<String, String>> config = JsonField.missing();

    @JsonProperty("cpu_limit")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> cpuLimit = JsonField.missing();

    @JsonProperty("cpu_request")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> cpuRequest = JsonField.missing();

    @JsonProperty("dag_bucket_ref")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> dagBucketRef = JsonField.missing();

    @JsonProperty("egress")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<AirflowEgressRequest> egress = JsonField.missing();

    @JsonProperty("generation")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> generation = JsonField.missing();

    @JsonProperty("memory_limit")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> memoryLimit = JsonField.missing();

    @JsonProperty("memory_request")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> memoryRequest = JsonField.missing();

    @JsonProperty("postgres_ref")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> postgresRef = JsonField.missing();

    @JsonProperty("runtime_image")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> runtimeImage = JsonField.missing();

    @JsonProperty("sleep_mode")
    private Boolean sleepMode;

    @JsonProperty("status")
    private AirflowCrdStatusResponse status;

    @JsonProperty("task_quota_max_pods")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> taskQuotaMaxPods = JsonField.missing();

    @JsonProperty("triggerer_enabled")
    private Boolean triggererEnabled;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AirflowCrdSpecResponse() {}

    private AirflowCrdSpecResponse(Builder builder) {
        this.config = builder.config.map(Utils::copyMap);
        this.cpuLimit = builder.cpuLimit;
        this.cpuRequest = builder.cpuRequest;
        this.dagBucketRef = builder.dagBucketRef;
        this.egress = builder.egress;
        this.generation = builder.generation;
        this.memoryLimit = builder.memoryLimit;
        this.memoryRequest = builder.memoryRequest;
        this.postgresRef = builder.postgresRef;
        this.runtimeImage = builder.runtimeImage;
        this.sleepMode = builder.sleepMode;
        this.status = builder.status;
        this.taskQuotaMaxPods = builder.taskQuotaMaxPods;
        this.triggererEnabled = builder.triggererEnabled;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AirflowCrdSpecResponse}.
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
        builder.config = config.map(Utils::mutableMap);
        builder.cpuLimit = cpuLimit;
        builder.cpuRequest = cpuRequest;
        builder.dagBucketRef = dagBucketRef;
        builder.egress = egress;
        builder.generation = generation;
        builder.memoryLimit = memoryLimit;
        builder.memoryRequest = memoryRequest;
        builder.postgresRef = postgresRef;
        builder.runtimeImage = runtimeImage;
        builder.sleepMode = sleepMode;
        builder.status = status;
        builder.taskQuotaMaxPods = taskQuotaMaxPods;
        builder.triggererEnabled = triggererEnabled;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>airflow.cfg</code> overrides (<code>section.key</code> → value); <code>None</code> =
     * none set.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Map<String, String>> config() {
        return config.asOptional();
    }

    /**
     * The {@code cpu_limit} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> cpuLimit() {
        return cpuLimit.asOptional();
    }

    /**
     * The {@code cpu_request} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> cpuRequest() {
        return cpuRequest.asOptional();
    }

    /**
     * User-supplied bucket reference from <code>dag_source</code>, if any. <code>None</code> means
     * either "not yet resolved" or "controller-provisioned" — the resolved name is available on the
     * instance's <code>dag_bucket</code> (DB-cached status).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> dagBucketRef() {
        return dagBucketRef.asOptional();
    }

    /**
     * The {@code egress} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<AirflowEgressRequest> egress() {
        return egress.asOptional();
    }

    /**
     * The CR's <code>metadata.generation</code> this spec was read at. Send it back as <code>
     * egress_generation</code> on an egress <code>PATCH</code> to have it refused with a <code>409
     * </code> if the spec changed in between (C30).
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> generation() {
        return generation.asOptional();
    }

    /**
     * The {@code memory_limit} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> memoryLimit() {
        return memoryLimit.asOptional();
    }

    /**
     * The {@code memory_request} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> memoryRequest() {
        return memoryRequest.asOptional();
    }

    /**
     * The {@code postgres_ref} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> postgresRef() {
        return postgresRef.asOptional();
    }

    /**
     * The {@code runtime_image} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> runtimeImage() {
        return runtimeImage.asOptional();
    }

    /**
     * The {@code sleep_mode} property.
     *
     * @return the value, never null
     */
    public Boolean sleepMode() {
        return Utils.required(sleepMode, "sleep_mode");
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public AirflowCrdStatusResponse status() {
        return Utils.required(status, "status");
    }

    /**
     * <code>count/pods</code> ceiling of the task namespace; <code>None</code> = platform default.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> taskQuotaMaxPods() {
        return taskQuotaMaxPods.asOptional();
    }

    /**
     * The {@code triggerer_enabled} property.
     *
     * @return the value, never null
     */
    public Boolean triggererEnabled() {
        return Utils.required(triggererEnabled, "triggerer_enabled");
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
        AirflowCrdSpecResponse that = (AirflowCrdSpecResponse) o;
        return Objects.equals(config, that.config)
                && Objects.equals(cpuLimit, that.cpuLimit)
                && Objects.equals(cpuRequest, that.cpuRequest)
                && Objects.equals(dagBucketRef, that.dagBucketRef)
                && Objects.equals(egress, that.egress)
                && Objects.equals(generation, that.generation)
                && Objects.equals(memoryLimit, that.memoryLimit)
                && Objects.equals(memoryRequest, that.memoryRequest)
                && Objects.equals(postgresRef, that.postgresRef)
                && Objects.equals(runtimeImage, that.runtimeImage)
                && Objects.equals(sleepMode, that.sleepMode)
                && Objects.equals(status, that.status)
                && Objects.equals(taskQuotaMaxPods, that.taskQuotaMaxPods)
                && Objects.equals(triggererEnabled, that.triggererEnabled)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                config,
                cpuLimit,
                cpuRequest,
                dagBucketRef,
                egress,
                generation,
                memoryLimit,
                memoryRequest,
                postgresRef,
                runtimeImage,
                sleepMode,
                status,
                taskQuotaMaxPods,
                triggererEnabled,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AirflowCrdSpecResponse{"
                + "config="
                + config
                + ", cpuLimit="
                + cpuLimit
                + ", cpuRequest="
                + cpuRequest
                + ", dagBucketRef="
                + dagBucketRef
                + ", egress="
                + egress
                + ", generation="
                + generation
                + ", memoryLimit="
                + memoryLimit
                + ", memoryRequest="
                + memoryRequest
                + ", postgresRef="
                + postgresRef
                + ", runtimeImage="
                + runtimeImage
                + ", sleepMode="
                + sleepMode
                + ", status="
                + status
                + ", taskQuotaMaxPods="
                + taskQuotaMaxPods
                + ", triggererEnabled="
                + triggererEnabled
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AirflowCrdSpecResponse}. */
    public static final class Builder {
        private JsonField<Map<String, String>> config = JsonField.missing();
        private JsonField<String> cpuLimit = JsonField.missing();
        private JsonField<String> cpuRequest = JsonField.missing();
        private JsonField<String> dagBucketRef = JsonField.missing();
        private JsonField<AirflowEgressRequest> egress = JsonField.missing();
        private JsonField<Long> generation = JsonField.missing();
        private JsonField<String> memoryLimit = JsonField.missing();
        private JsonField<String> memoryRequest = JsonField.missing();
        private JsonField<String> postgresRef = JsonField.missing();
        private JsonField<String> runtimeImage = JsonField.missing();
        private Boolean sleepMode;
        private AirflowCrdStatusResponse status;
        private JsonField<Integer> taskQuotaMaxPods = JsonField.missing();
        private Boolean triggererEnabled;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>airflow.cfg</code> overrides (<code>section.key</code> → value); <code>None</code>
         * = none set.
         *
         * @param config the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder config(Map<String, String> config) {
            this.config = JsonField.ofNullable(Utils.mutableMap(config));
            return this;
        }

        /**
         * Puts an entry in {@code config}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putConfigItem(String key, String item) {
            Map<String, String> items = this.config.orNull();
            if (items == null) {
                items = new LinkedHashMap<>();
                this.config = JsonField.ofNullable(items);
            }
            items.put(key, item);
            return this;
        }

        /**
         * The {@code cpu_limit} property.
         *
         * @param cpuLimit the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder cpuLimit(String cpuLimit) {
            this.cpuLimit = JsonField.ofNullable(cpuLimit);
            return this;
        }

        /**
         * The {@code cpu_request} property.
         *
         * @param cpuRequest the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder cpuRequest(String cpuRequest) {
            this.cpuRequest = JsonField.ofNullable(cpuRequest);
            return this;
        }

        /**
         * User-supplied bucket reference from <code>dag_source</code>, if any. <code>None</code>
         * means either "not yet resolved" or "controller-provisioned" — the resolved name is
         * available on the instance's <code>dag_bucket</code> (DB-cached status).
         *
         * @param dagBucketRef the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder dagBucketRef(String dagBucketRef) {
            this.dagBucketRef = JsonField.ofNullable(dagBucketRef);
            return this;
        }

        /**
         * The {@code egress} property.
         *
         * @param egress the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder egress(AirflowEgressRequest egress) {
            this.egress = JsonField.ofNullable(egress);
            return this;
        }

        /**
         * The CR's <code>metadata.generation</code> this spec was read at. Send it back as <code>
         * egress_generation</code> on an egress <code>PATCH</code> to have it refused with a <code>
         * 409</code> if the spec changed in between (C30).
         *
         * @param generation the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder generation(Long generation) {
            this.generation = JsonField.ofNullable(generation);
            return this;
        }

        /**
         * The {@code memory_limit} property.
         *
         * @param memoryLimit the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder memoryLimit(String memoryLimit) {
            this.memoryLimit = JsonField.ofNullable(memoryLimit);
            return this;
        }

        /**
         * The {@code memory_request} property.
         *
         * @param memoryRequest the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder memoryRequest(String memoryRequest) {
            this.memoryRequest = JsonField.ofNullable(memoryRequest);
            return this;
        }

        /**
         * The {@code postgres_ref} property.
         *
         * @param postgresRef the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder postgresRef(String postgresRef) {
            this.postgresRef = JsonField.ofNullable(postgresRef);
            return this;
        }

        /**
         * The {@code runtime_image} property.
         *
         * @param runtimeImage the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder runtimeImage(String runtimeImage) {
            this.runtimeImage = JsonField.ofNullable(runtimeImage);
            return this;
        }

        /**
         * The {@code sleep_mode} property.
         *
         * @param sleepMode the value
         * @return this builder
         */
        public Builder sleepMode(Boolean sleepMode) {
            this.sleepMode = sleepMode;
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(AirflowCrdStatusResponse status) {
            this.status = status;
            return this;
        }

        /**
         * <code>count/pods</code> ceiling of the task namespace; <code>None</code> = platform
         * default.
         *
         * @param taskQuotaMaxPods the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder taskQuotaMaxPods(Integer taskQuotaMaxPods) {
            this.taskQuotaMaxPods = JsonField.ofNullable(taskQuotaMaxPods);
            return this;
        }

        /**
         * The {@code triggerer_enabled} property.
         *
         * @param triggererEnabled the value
         * @return this builder
         */
        public Builder triggererEnabled(Boolean triggererEnabled) {
            this.triggererEnabled = triggererEnabled;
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
         * The {@code AirflowCrdSpecResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AirflowCrdSpecResponse build() {
            Utils.checkRequired(sleepMode, "sleep_mode");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(triggererEnabled, "triggerer_enabled");
            return new AirflowCrdSpecResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code AirflowCrdSpecResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AirflowCrdSpecResponse fromJson(String json) {
        return Utils.parse(json, AirflowCrdSpecResponse.class);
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
