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
 * One pod of an Airflow environment — a platform component in the Harbor namespace, or a
 * KubernetesExecutor task pod in the environment's task namespace.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AirflowPodResponse {
    @JsonProperty("component")
    private String component;

    @JsonProperty("name")
    private String name;

    @JsonProperty("namespace")
    private String namespace;

    @JsonProperty("phase")
    private String phase;

    @JsonProperty("ready")
    private Boolean ready;

    @JsonProperty("restarts")
    private Integer restarts;

    @JsonProperty("started_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> startedAt = JsonField.missing();

    @JsonProperty("status_detail")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> statusDetail = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AirflowPodResponse() {}

    private AirflowPodResponse(Builder builder) {
        this.component = builder.component;
        this.name = builder.name;
        this.namespace = builder.namespace;
        this.phase = builder.phase;
        this.ready = builder.ready;
        this.restarts = builder.restarts;
        this.startedAt = builder.startedAt;
        this.statusDetail = builder.statusDetail;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AirflowPodResponse}.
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
        builder.component = component;
        builder.name = name;
        builder.namespace = namespace;
        builder.phase = phase;
        builder.ready = ready;
        builder.restarts = restarts;
        builder.startedAt = startedAt;
        builder.statusDetail = statusDetail;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>api-server</code> | <code>scheduler</code> | <code>dag-processor</code> | <code>
     * triggerer</code> | <code>db-migrate</code> | <code>task</code>.
     *
     * @return the value, never null
     */
    public String component() {
        return Utils.required(component, "component");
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
     * Namespace the pod runs in (components: the Harbor workload namespace; tasks: the
     * environment's task namespace).
     *
     * @return the value, never null
     */
    public String namespace() {
        return Utils.required(namespace, "namespace");
    }

    /**
     * Pod phase, or <code>Terminating</code> while a deletion is pending.
     *
     * @return the value, never null
     */
    public String phase() {
        return Utils.required(phase, "phase");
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
     * The {@code restarts} property.
     *
     * @return the value, never null
     */
    public Integer restarts() {
        return Utils.required(restarts, "restarts");
    }

    /**
     * The {@code started_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> startedAt() {
        return startedAt.asOptional();
    }

    /**
     * Why a non-ready pod is unhealthy — <code>"&lt;reason&gt;: &lt;message&gt;"</code> (e.g.
     * <code>CrashLoopBackOff: back-off 5m0s restarting failed container…</code>). <code>None</code>
     * when ready.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> statusDetail() {
        return statusDetail.asOptional();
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
        AirflowPodResponse that = (AirflowPodResponse) o;
        return Objects.equals(component, that.component)
                && Objects.equals(name, that.name)
                && Objects.equals(namespace, that.namespace)
                && Objects.equals(phase, that.phase)
                && Objects.equals(ready, that.ready)
                && Objects.equals(restarts, that.restarts)
                && Objects.equals(startedAt, that.startedAt)
                && Objects.equals(statusDetail, that.statusDetail)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                component,
                name,
                namespace,
                phase,
                ready,
                restarts,
                startedAt,
                statusDetail,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AirflowPodResponse{"
                + "component="
                + component
                + ", name="
                + name
                + ", namespace="
                + namespace
                + ", phase="
                + phase
                + ", ready="
                + ready
                + ", restarts="
                + restarts
                + ", startedAt="
                + startedAt
                + ", statusDetail="
                + statusDetail
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AirflowPodResponse}. */
    public static final class Builder {
        private String component;
        private String name;
        private String namespace;
        private String phase;
        private Boolean ready;
        private Integer restarts;
        private JsonField<String> startedAt = JsonField.missing();
        private JsonField<String> statusDetail = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>api-server</code> | <code>scheduler</code> | <code>dag-processor</code> | <code>
         * triggerer</code> | <code>db-migrate</code> | <code>task</code>.
         *
         * @param component the value
         * @return this builder
         */
        public Builder component(String component) {
            this.component = component;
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
         * Namespace the pod runs in (components: the Harbor workload namespace; tasks: the
         * environment's task namespace).
         *
         * @param namespace the value
         * @return this builder
         */
        public Builder namespace(String namespace) {
            this.namespace = namespace;
            return this;
        }

        /**
         * Pod phase, or <code>Terminating</code> while a deletion is pending.
         *
         * @param phase the value
         * @return this builder
         */
        public Builder phase(String phase) {
            this.phase = phase;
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
         * The {@code restarts} property.
         *
         * @param restarts the value
         * @return this builder
         */
        public Builder restarts(Integer restarts) {
            this.restarts = restarts;
            return this;
        }

        /**
         * The {@code started_at} property.
         *
         * @param startedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder startedAt(String startedAt) {
            this.startedAt = JsonField.ofNullable(startedAt);
            return this;
        }

        /**
         * Why a non-ready pod is unhealthy — <code>"&lt;reason&gt;: &lt;message&gt;"</code> (e.g.
         * <code>CrashLoopBackOff: back-off 5m0s restarting failed container…</code>). <code>None
         * </code> when ready.
         *
         * @param statusDetail the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder statusDetail(String statusDetail) {
            this.statusDetail = JsonField.ofNullable(statusDetail);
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
         * The {@code AirflowPodResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AirflowPodResponse build() {
            Utils.checkRequired(component, "component");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(namespace, "namespace");
            Utils.checkRequired(phase, "phase");
            Utils.checkRequired(ready, "ready");
            Utils.checkRequired(restarts, "restarts");
            return new AirflowPodResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code AirflowPodResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AirflowPodResponse fromJson(String json) {
        return Utils.parse(json, AirflowPodResponse.class);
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
