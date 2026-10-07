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
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RestartRow {
    @JsonProperty("container")
    private String container;

    @JsonProperty("exit_code")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> exitCode = JsonField.missing();

    @JsonProperty("finished_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> finishedAt = JsonField.missing();

    @JsonProperty("kind")
    private WorkloadKind kind;

    @JsonProperty("last_termination_reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> lastTerminationReason = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("namespace")
    private String namespace;

    @JsonProperty("pod")
    private String pod;

    @JsonProperty("restart_count")
    private Integer restartCount;

    @JsonProperty("restarts_1h")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> restarts1h = JsonField.missing();

    @JsonProperty("restarts_24h")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> restarts24h = JsonField.missing();

    @JsonProperty("waiting_reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> waitingReason = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RestartRow() {}

    private RestartRow(Builder builder) {
        this.container = builder.container;
        this.exitCode = builder.exitCode;
        this.finishedAt = builder.finishedAt;
        this.kind = builder.kind;
        this.lastTerminationReason = builder.lastTerminationReason;
        this.name = builder.name;
        this.namespace = builder.namespace;
        this.pod = builder.pod;
        this.restartCount = builder.restartCount;
        this.restarts1h = builder.restarts1h;
        this.restarts24h = builder.restarts24h;
        this.waitingReason = builder.waitingReason;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RestartRow}.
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
        builder.container = container;
        builder.exitCode = exitCode;
        builder.finishedAt = finishedAt;
        builder.kind = kind;
        builder.lastTerminationReason = lastTerminationReason;
        builder.name = name;
        builder.namespace = namespace;
        builder.pod = pod;
        builder.restartCount = restartCount;
        builder.restarts1h = restarts1h;
        builder.restarts24h = restarts24h;
        builder.waitingReason = waitingReason;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code container} property.
     *
     * @return the value, never null
     */
    public String container() {
        return Utils.required(container, "container");
    }

    /**
     * The {@code exit_code} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> exitCode() {
        return exitCode.asOptional();
    }

    /**
     * The {@code finished_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> finishedAt() {
        return finishedAt.asOptional();
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public WorkloadKind kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The {@code last_termination_reason} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> lastTerminationReason() {
        return lastTerminationReason.asOptional();
    }

    /**
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code namespace} property.
     *
     * @return the value, never null
     */
    public String namespace() {
        return Utils.required(namespace, "namespace");
    }

    /**
     * The {@code pod} property.
     *
     * @return the value, never null
     */
    public String pod() {
        return Utils.required(pod, "pod");
    }

    /**
     * The {@code restart_count} property.
     *
     * @return the value, never null
     */
    public Integer restartCount() {
        return Utils.required(restartCount, "restart_count");
    }

    /**
     * The {@code restarts_1h} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> restarts1h() {
        return restarts1h.asOptional();
    }

    /**
     * The {@code restarts_24h} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> restarts24h() {
        return restarts24h.asOptional();
    }

    /**
     * The {@code waiting_reason} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> waitingReason() {
        return waitingReason.asOptional();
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
        RestartRow that = (RestartRow) o;
        return Objects.equals(container, that.container)
                && Objects.equals(exitCode, that.exitCode)
                && Objects.equals(finishedAt, that.finishedAt)
                && Objects.equals(kind, that.kind)
                && Objects.equals(lastTerminationReason, that.lastTerminationReason)
                && Objects.equals(name, that.name)
                && Objects.equals(namespace, that.namespace)
                && Objects.equals(pod, that.pod)
                && Objects.equals(restartCount, that.restartCount)
                && Objects.equals(restarts1h, that.restarts1h)
                && Objects.equals(restarts24h, that.restarts24h)
                && Objects.equals(waitingReason, that.waitingReason)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                container,
                exitCode,
                finishedAt,
                kind,
                lastTerminationReason,
                name,
                namespace,
                pod,
                restartCount,
                restarts1h,
                restarts24h,
                waitingReason,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "RestartRow{"
                + "container="
                + container
                + ", exitCode="
                + exitCode
                + ", finishedAt="
                + finishedAt
                + ", kind="
                + kind
                + ", lastTerminationReason="
                + lastTerminationReason
                + ", name="
                + name
                + ", namespace="
                + namespace
                + ", pod="
                + pod
                + ", restartCount="
                + restartCount
                + ", restarts1h="
                + restarts1h
                + ", restarts24h="
                + restarts24h
                + ", waitingReason="
                + waitingReason
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RestartRow}. */
    public static final class Builder {
        private String container;
        private JsonField<Integer> exitCode = JsonField.missing();
        private JsonField<OffsetDateTime> finishedAt = JsonField.missing();
        private WorkloadKind kind;
        private JsonField<String> lastTerminationReason = JsonField.missing();
        private String name;
        private String namespace;
        private String pod;
        private Integer restartCount;
        private JsonField<Long> restarts1h = JsonField.missing();
        private JsonField<Long> restarts24h = JsonField.missing();
        private JsonField<String> waitingReason = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code container} property.
         *
         * @param container the value
         * @return this builder
         */
        public Builder container(String container) {
            this.container = container;
            return this;
        }

        /**
         * The {@code exit_code} property.
         *
         * @param exitCode the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder exitCode(Integer exitCode) {
            this.exitCode = JsonField.ofNullable(exitCode);
            return this;
        }

        /**
         * The {@code finished_at} property.
         *
         * @param finishedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder finishedAt(OffsetDateTime finishedAt) {
            this.finishedAt = JsonField.ofNullable(finishedAt);
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(WorkloadKind kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The {@code last_termination_reason} property.
         *
         * @param lastTerminationReason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastTerminationReason(String lastTerminationReason) {
            this.lastTerminationReason = JsonField.ofNullable(lastTerminationReason);
            return this;
        }

        /**
         * The {@code name} property.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code namespace} property.
         *
         * @param namespace the value
         * @return this builder
         */
        public Builder namespace(String namespace) {
            this.namespace = namespace;
            return this;
        }

        /**
         * The {@code pod} property.
         *
         * @param pod the value
         * @return this builder
         */
        public Builder pod(String pod) {
            this.pod = pod;
            return this;
        }

        /**
         * The {@code restart_count} property.
         *
         * @param restartCount the value
         * @return this builder
         */
        public Builder restartCount(Integer restartCount) {
            this.restartCount = restartCount;
            return this;
        }

        /**
         * The {@code restarts_1h} property.
         *
         * @param restarts1h the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder restarts1h(Long restarts1h) {
            this.restarts1h = JsonField.ofNullable(restarts1h);
            return this;
        }

        /**
         * The {@code restarts_24h} property.
         *
         * @param restarts24h the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder restarts24h(Long restarts24h) {
            this.restarts24h = JsonField.ofNullable(restarts24h);
            return this;
        }

        /**
         * The {@code waiting_reason} property.
         *
         * @param waitingReason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder waitingReason(String waitingReason) {
            this.waitingReason = JsonField.ofNullable(waitingReason);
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
         * The {@code RestartRow}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RestartRow build() {
            Utils.checkRequired(container, "container");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(namespace, "namespace");
            Utils.checkRequired(pod, "pod");
            Utils.checkRequired(restartCount, "restart_count");
            return new RestartRow(this);
        }
    }

    /**
     * Parse {@code json} as {@code RestartRow}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RestartRow fromJson(String json) {
        return Utils.parse(json, RestartRow.class);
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
