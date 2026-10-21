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
 * A single scanned container in a <code>WorkloadDetail</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ContainerRow {
    @JsonProperty("container")
    private String container;

    @JsonProperty("image_digest")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> imageDigest = JsonField.missing();

    @JsonProperty("image_ref")
    private String imageRef;

    @JsonProperty("init_container")
    private Boolean initContainer;

    @JsonProperty("internal")
    private Boolean internal;

    @JsonProperty("last_termination_exit_code")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> lastTerminationExitCode = JsonField.missing();

    @JsonProperty("last_termination_reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> lastTerminationReason = JsonField.missing();

    @JsonProperty("node")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> node = JsonField.missing();

    @JsonProperty("pod")
    private String pod;

    @JsonProperty("pod_phase")
    private String podPhase;

    @JsonProperty("pod_reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> podReason = JsonField.missing();

    @JsonProperty("ready")
    private Boolean ready;

    @JsonProperty("restart_count")
    private Integer restartCount;

    @JsonProperty("runtime_class")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> runtimeClass = JsonField.missing();

    @JsonProperty("waiting_reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> waitingReason = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ContainerRow() {}

    private ContainerRow(Builder builder) {
        this.container = builder.container;
        this.imageDigest = builder.imageDigest;
        this.imageRef = builder.imageRef;
        this.initContainer = builder.initContainer;
        this.internal = builder.internal;
        this.lastTerminationExitCode = builder.lastTerminationExitCode;
        this.lastTerminationReason = builder.lastTerminationReason;
        this.node = builder.node;
        this.pod = builder.pod;
        this.podPhase = builder.podPhase;
        this.podReason = builder.podReason;
        this.ready = builder.ready;
        this.restartCount = builder.restartCount;
        this.runtimeClass = builder.runtimeClass;
        this.waitingReason = builder.waitingReason;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ContainerRow}.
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
        builder.imageDigest = imageDigest;
        builder.imageRef = imageRef;
        builder.initContainer = initContainer;
        builder.internal = internal;
        builder.lastTerminationExitCode = lastTerminationExitCode;
        builder.lastTerminationReason = lastTerminationReason;
        builder.node = node;
        builder.pod = pod;
        builder.podPhase = podPhase;
        builder.podReason = podReason;
        builder.ready = ready;
        builder.restartCount = restartCount;
        builder.runtimeClass = runtimeClass;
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
     * The {@code image_digest} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> imageDigest() {
        return imageDigest.asOptional();
    }

    /**
     * The {@code image_ref} property.
     *
     * @return the value, never null
     */
    public String imageRef() {
        return Utils.required(imageRef, "image_ref");
    }

    /**
     * The {@code init_container} property.
     *
     * @return the value, never null
     */
    public Boolean initContainer() {
        return Utils.required(initContainer, "init_container");
    }

    /**
     * Platform machinery rather than the organization's own container. Always <code>false</code> in
     * an organization-facing response (those rows are filtered out, see [<code>Audience</code>]);
     * the cockpit renders it as a badge.
     *
     * @return the value, never null
     */
    public Boolean internal() {
        return Utils.required(internal, "internal");
    }

    /**
     * The {@code last_termination_exit_code} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> lastTerminationExitCode() {
        return lastTerminationExitCode.asOptional();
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
     * The {@code node} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> node() {
        return node.asOptional();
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
     * The {@code pod_phase} property.
     *
     * @return the value, never null
     */
    public String podPhase() {
        return Utils.required(podPhase, "pod_phase");
    }

    /**
     * The {@code pod_reason} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> podReason() {
        return podReason.asOptional();
    }

    /**
     * The {@code ready} property.
     *
     * @return the value, never null
     */
    public Boolean ready() {
        return Utils.required(ready, "ready");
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
     * The {@code runtime_class} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> runtimeClass() {
        return runtimeClass.asOptional();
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
        ContainerRow that = (ContainerRow) o;
        return Objects.equals(container, that.container)
                && Objects.equals(imageDigest, that.imageDigest)
                && Objects.equals(imageRef, that.imageRef)
                && Objects.equals(initContainer, that.initContainer)
                && Objects.equals(internal, that.internal)
                && Objects.equals(lastTerminationExitCode, that.lastTerminationExitCode)
                && Objects.equals(lastTerminationReason, that.lastTerminationReason)
                && Objects.equals(node, that.node)
                && Objects.equals(pod, that.pod)
                && Objects.equals(podPhase, that.podPhase)
                && Objects.equals(podReason, that.podReason)
                && Objects.equals(ready, that.ready)
                && Objects.equals(restartCount, that.restartCount)
                && Objects.equals(runtimeClass, that.runtimeClass)
                && Objects.equals(waitingReason, that.waitingReason)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                container,
                imageDigest,
                imageRef,
                initContainer,
                internal,
                lastTerminationExitCode,
                lastTerminationReason,
                node,
                pod,
                podPhase,
                podReason,
                ready,
                restartCount,
                runtimeClass,
                waitingReason,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ContainerRow{"
                + "container="
                + container
                + ", imageDigest="
                + imageDigest
                + ", imageRef="
                + imageRef
                + ", initContainer="
                + initContainer
                + ", internal="
                + internal
                + ", lastTerminationExitCode="
                + lastTerminationExitCode
                + ", lastTerminationReason="
                + lastTerminationReason
                + ", node="
                + node
                + ", pod="
                + pod
                + ", podPhase="
                + podPhase
                + ", podReason="
                + podReason
                + ", ready="
                + ready
                + ", restartCount="
                + restartCount
                + ", runtimeClass="
                + runtimeClass
                + ", waitingReason="
                + waitingReason
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ContainerRow}. */
    public static final class Builder {
        private String container;
        private JsonField<String> imageDigest = JsonField.missing();
        private String imageRef;
        private Boolean initContainer;
        private Boolean internal;
        private JsonField<Integer> lastTerminationExitCode = JsonField.missing();
        private JsonField<String> lastTerminationReason = JsonField.missing();
        private JsonField<String> node = JsonField.missing();
        private String pod;
        private String podPhase;
        private JsonField<String> podReason = JsonField.missing();
        private Boolean ready;
        private Integer restartCount;
        private JsonField<String> runtimeClass = JsonField.missing();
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
         * The {@code image_digest} property.
         *
         * @param imageDigest the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder imageDigest(String imageDigest) {
            this.imageDigest = JsonField.ofNullable(imageDigest);
            return this;
        }

        /**
         * The {@code image_ref} property.
         *
         * @param imageRef the value
         * @return this builder
         */
        public Builder imageRef(String imageRef) {
            this.imageRef = imageRef;
            return this;
        }

        /**
         * The {@code init_container} property.
         *
         * @param initContainer the value
         * @return this builder
         */
        public Builder initContainer(Boolean initContainer) {
            this.initContainer = initContainer;
            return this;
        }

        /**
         * Platform machinery rather than the organization's own container. Always <code>false
         * </code> in an organization-facing response (those rows are filtered out, see [<code>
         * Audience</code>]); the cockpit renders it as a badge.
         *
         * @param internal the value
         * @return this builder
         */
        public Builder internal(Boolean internal) {
            this.internal = internal;
            return this;
        }

        /**
         * The {@code last_termination_exit_code} property.
         *
         * @param lastTerminationExitCode the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastTerminationExitCode(Integer lastTerminationExitCode) {
            this.lastTerminationExitCode = JsonField.ofNullable(lastTerminationExitCode);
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
         * The {@code node} property.
         *
         * @param node the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder node(String node) {
            this.node = JsonField.ofNullable(node);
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
         * The {@code pod_phase} property.
         *
         * @param podPhase the value
         * @return this builder
         */
        public Builder podPhase(String podPhase) {
            this.podPhase = podPhase;
            return this;
        }

        /**
         * The {@code pod_reason} property.
         *
         * @param podReason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder podReason(String podReason) {
            this.podReason = JsonField.ofNullable(podReason);
            return this;
        }

        /**
         * The {@code ready} property.
         *
         * @param ready the value
         * @return this builder
         */
        public Builder ready(Boolean ready) {
            this.ready = ready;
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
         * The {@code runtime_class} property.
         *
         * @param runtimeClass the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder runtimeClass(String runtimeClass) {
            this.runtimeClass = JsonField.ofNullable(runtimeClass);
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
         * The {@code ContainerRow}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ContainerRow build() {
            Utils.checkRequired(container, "container");
            Utils.checkRequired(imageRef, "image_ref");
            Utils.checkRequired(initContainer, "init_container");
            Utils.checkRequired(internal, "internal");
            Utils.checkRequired(pod, "pod");
            Utils.checkRequired(podPhase, "pod_phase");
            Utils.checkRequired(ready, "ready");
            Utils.checkRequired(restartCount, "restart_count");
            return new ContainerRow(this);
        }
    }

    /**
     * Parse {@code json} as {@code ContainerRow}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ContainerRow fromJson(String json) {
        return Utils.parse(json, ContainerRow.class);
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
