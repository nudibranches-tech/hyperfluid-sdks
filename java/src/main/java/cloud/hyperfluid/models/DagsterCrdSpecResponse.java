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
 * The live <code>Dagster</code> CRD spec (source of truth in K8s), including fields the DB does not
 * cache (sleep_mode).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DagsterCrdSpecResponse {
    @JsonProperty("code_location_image")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> codeLocationImage = JsonField.missing();

    @JsonProperty("compute_log_bucket")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> computeLogBucket = JsonField.missing();

    @JsonProperty("cpu_limit")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> cpuLimit = JsonField.missing();

    @JsonProperty("cpu_request")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> cpuRequest = JsonField.missing();

    @JsonProperty("memory_limit")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> memoryLimit = JsonField.missing();

    @JsonProperty("memory_request")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> memoryRequest = JsonField.missing();

    @JsonProperty("postgres_ref")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> postgresRef = JsonField.missing();

    @JsonProperty("sleep_mode")
    private Boolean sleepMode;

    @JsonProperty("webserver_replicas")
    private Integer webserverReplicas;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DagsterCrdSpecResponse() {}

    private DagsterCrdSpecResponse(Builder builder) {
        this.codeLocationImage = builder.codeLocationImage;
        this.computeLogBucket = builder.computeLogBucket;
        this.cpuLimit = builder.cpuLimit;
        this.cpuRequest = builder.cpuRequest;
        this.memoryLimit = builder.memoryLimit;
        this.memoryRequest = builder.memoryRequest;
        this.postgresRef = builder.postgresRef;
        this.sleepMode = builder.sleepMode;
        this.webserverReplicas = builder.webserverReplicas;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DagsterCrdSpecResponse}.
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
        builder.codeLocationImage = codeLocationImage;
        builder.computeLogBucket = computeLogBucket;
        builder.cpuLimit = cpuLimit;
        builder.cpuRequest = cpuRequest;
        builder.memoryLimit = memoryLimit;
        builder.memoryRequest = memoryRequest;
        builder.postgresRef = postgresRef;
        builder.sleepMode = sleepMode;
        builder.webserverReplicas = webserverReplicas;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code code_location_image} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> codeLocationImage() {
        return codeLocationImage.asOptional();
    }

    /**
     * The {@code compute_log_bucket} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> computeLogBucket() {
        return computeLogBucket.asOptional();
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
     * The {@code sleep_mode} property.
     *
     * @return the value, never null
     */
    public Boolean sleepMode() {
        return Utils.required(sleepMode, "sleep_mode");
    }

    /**
     * The {@code webserver_replicas} property.
     *
     * @return the value, never null
     */
    public Integer webserverReplicas() {
        return Utils.required(webserverReplicas, "webserver_replicas");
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
        DagsterCrdSpecResponse that = (DagsterCrdSpecResponse) o;
        return Objects.equals(codeLocationImage, that.codeLocationImage)
                && Objects.equals(computeLogBucket, that.computeLogBucket)
                && Objects.equals(cpuLimit, that.cpuLimit)
                && Objects.equals(cpuRequest, that.cpuRequest)
                && Objects.equals(memoryLimit, that.memoryLimit)
                && Objects.equals(memoryRequest, that.memoryRequest)
                && Objects.equals(postgresRef, that.postgresRef)
                && Objects.equals(sleepMode, that.sleepMode)
                && Objects.equals(webserverReplicas, that.webserverReplicas)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                codeLocationImage,
                computeLogBucket,
                cpuLimit,
                cpuRequest,
                memoryLimit,
                memoryRequest,
                postgresRef,
                sleepMode,
                webserverReplicas,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "DagsterCrdSpecResponse{"
                + "codeLocationImage="
                + codeLocationImage
                + ", computeLogBucket="
                + computeLogBucket
                + ", cpuLimit="
                + cpuLimit
                + ", cpuRequest="
                + cpuRequest
                + ", memoryLimit="
                + memoryLimit
                + ", memoryRequest="
                + memoryRequest
                + ", postgresRef="
                + postgresRef
                + ", sleepMode="
                + sleepMode
                + ", webserverReplicas="
                + webserverReplicas
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DagsterCrdSpecResponse}. */
    public static final class Builder {
        private JsonField<String> codeLocationImage = JsonField.missing();
        private JsonField<String> computeLogBucket = JsonField.missing();
        private JsonField<String> cpuLimit = JsonField.missing();
        private JsonField<String> cpuRequest = JsonField.missing();
        private JsonField<String> memoryLimit = JsonField.missing();
        private JsonField<String> memoryRequest = JsonField.missing();
        private JsonField<String> postgresRef = JsonField.missing();
        private Boolean sleepMode;
        private Integer webserverReplicas;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code code_location_image} property.
         *
         * @param codeLocationImage the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder codeLocationImage(String codeLocationImage) {
            this.codeLocationImage = JsonField.ofNullable(codeLocationImage);
            return this;
        }

        /**
         * The {@code compute_log_bucket} property.
         *
         * @param computeLogBucket the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder computeLogBucket(String computeLogBucket) {
            this.computeLogBucket = JsonField.ofNullable(computeLogBucket);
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
         * The {@code webserver_replicas} property.
         *
         * @param webserverReplicas the value
         * @return this builder
         */
        public Builder webserverReplicas(Integer webserverReplicas) {
            this.webserverReplicas = webserverReplicas;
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
         * The {@code DagsterCrdSpecResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DagsterCrdSpecResponse build() {
            Utils.checkRequired(sleepMode, "sleep_mode");
            Utils.checkRequired(webserverReplicas, "webserver_replicas");
            return new DagsterCrdSpecResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code DagsterCrdSpecResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DagsterCrdSpecResponse fromJson(String json) {
        return Utils.parse(json, DagsterCrdSpecResponse.class);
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
