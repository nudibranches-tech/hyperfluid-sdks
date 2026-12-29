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
 * Runtime state of an Airflow environment: its task namespace, its network mode, its public host.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AirflowCrdStatusResponse {
    @JsonProperty("dag_bucket")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> dagBucket = JsonField.missing();

    @JsonProperty("dags_refresh")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<DagsRefreshResponse> dagsRefresh = JsonField.missing();

    @JsonProperty("egress")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<WorkloadEgressStatus> egress = JsonField.missing();

    @JsonProperty("message")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> message = JsonField.missing();

    @JsonProperty("network_mode")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> networkMode = JsonField.missing();

    @JsonProperty("phase")
    private String phase;

    @JsonProperty("public_host")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> publicHost = JsonField.missing();

    @JsonProperty("service_account")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> serviceAccount = JsonField.missing();

    @JsonProperty("spec_observed")
    private Boolean specObserved;

    @JsonProperty("task_namespace")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> taskNamespace = JsonField.missing();

    @JsonProperty("ui_permissions")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<AirflowUiPermissionsResponse> uiPermissions = JsonField.missing();

    @JsonProperty("web_url")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> webUrl = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AirflowCrdStatusResponse() {}

    private AirflowCrdStatusResponse(Builder builder) {
        this.dagBucket = builder.dagBucket;
        this.dagsRefresh = builder.dagsRefresh;
        this.egress = builder.egress;
        this.message = builder.message;
        this.networkMode = builder.networkMode;
        this.phase = builder.phase;
        this.publicHost = builder.publicHost;
        this.serviceAccount = builder.serviceAccount;
        this.specObserved = builder.specObserved;
        this.taskNamespace = builder.taskNamespace;
        this.uiPermissions = builder.uiPermissions;
        this.webUrl = builder.webUrl;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AirflowCrdStatusResponse}.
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
        builder.dagBucket = dagBucket;
        builder.dagsRefresh = dagsRefresh;
        builder.egress = egress;
        builder.message = message;
        builder.networkMode = networkMode;
        builder.phase = phase;
        builder.publicHost = publicHost;
        builder.serviceAccount = serviceAccount;
        builder.specObserved = specObserved;
        builder.taskNamespace = taskNamespace;
        builder.uiPermissions = uiPermissions;
        builder.webUrl = webUrl;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code dag_bucket} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> dagBucket() {
        return dagBucket.asOptional();
    }

    /**
     * The {@code dags_refresh} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<DagsRefreshResponse> dagsRefresh() {
        return dagsRefresh.asOptional();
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
     * The {@code message} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> message() {
        return message.asOptional();
    }

    /**
     * <code>ingress</code> or <code>httproute</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> networkMode() {
        return networkMode.asOptional();
    }

    /**
     * <code>Pending</code> | <code>Provisioning</code> | <code>Running</code> | <code>Sleeping
     * </code> | <code>Error</code> | <code>Unknown</code>.
     *
     * @return the value, never null
     */
    public String phase() {
        return Utils.required(phase, "phase");
    }

    /**
     * Composed public hostname (<code>&lt;label&gt;.af.&lt;base&gt;</code>), identical in both
     * network modes.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> publicHost() {
        return publicHost.asOptional();
    }

    /**
     * The {@code service_account} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> serviceAccount() {
        return serviceAccount.asOptional();
    }

    /**
     * <code>status.observedGeneration == metadata.generation</code>.
     *
     * @return the value, never null
     */
    public Boolean specObserved() {
        return Utils.required(specObserved, "spec_observed");
    }

    /**
     * Dedicated namespace the environment's task pods run in.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> taskNamespace() {
        return taskNamespace.asOptional();
    }

    /**
     * The {@code ui_permissions} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<AirflowUiPermissionsResponse> uiPermissions() {
        return uiPermissions.asOptional();
    }

    /**
     * Public https URL of the UI; absent until the route is actually serving.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> webUrl() {
        return webUrl.asOptional();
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
        AirflowCrdStatusResponse that = (AirflowCrdStatusResponse) o;
        return Objects.equals(dagBucket, that.dagBucket)
                && Objects.equals(dagsRefresh, that.dagsRefresh)
                && Objects.equals(egress, that.egress)
                && Objects.equals(message, that.message)
                && Objects.equals(networkMode, that.networkMode)
                && Objects.equals(phase, that.phase)
                && Objects.equals(publicHost, that.publicHost)
                && Objects.equals(serviceAccount, that.serviceAccount)
                && Objects.equals(specObserved, that.specObserved)
                && Objects.equals(taskNamespace, that.taskNamespace)
                && Objects.equals(uiPermissions, that.uiPermissions)
                && Objects.equals(webUrl, that.webUrl)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                dagBucket,
                dagsRefresh,
                egress,
                message,
                networkMode,
                phase,
                publicHost,
                serviceAccount,
                specObserved,
                taskNamespace,
                uiPermissions,
                webUrl,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AirflowCrdStatusResponse{"
                + "dagBucket="
                + dagBucket
                + ", dagsRefresh="
                + dagsRefresh
                + ", egress="
                + egress
                + ", message="
                + message
                + ", networkMode="
                + networkMode
                + ", phase="
                + phase
                + ", publicHost="
                + publicHost
                + ", serviceAccount="
                + serviceAccount
                + ", specObserved="
                + specObserved
                + ", taskNamespace="
                + taskNamespace
                + ", uiPermissions="
                + uiPermissions
                + ", webUrl="
                + webUrl
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AirflowCrdStatusResponse}. */
    public static final class Builder {
        private JsonField<String> dagBucket = JsonField.missing();
        private JsonField<DagsRefreshResponse> dagsRefresh = JsonField.missing();
        private JsonField<WorkloadEgressStatus> egress = JsonField.missing();
        private JsonField<String> message = JsonField.missing();
        private JsonField<String> networkMode = JsonField.missing();
        private String phase;
        private JsonField<String> publicHost = JsonField.missing();
        private JsonField<String> serviceAccount = JsonField.missing();
        private Boolean specObserved;
        private JsonField<String> taskNamespace = JsonField.missing();
        private JsonField<AirflowUiPermissionsResponse> uiPermissions = JsonField.missing();
        private JsonField<String> webUrl = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code dag_bucket} property.
         *
         * @param dagBucket the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder dagBucket(String dagBucket) {
            this.dagBucket = JsonField.ofNullable(dagBucket);
            return this;
        }

        /**
         * The {@code dags_refresh} property.
         *
         * @param dagsRefresh the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder dagsRefresh(DagsRefreshResponse dagsRefresh) {
            this.dagsRefresh = JsonField.ofNullable(dagsRefresh);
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
         * The {@code message} property.
         *
         * @param message the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder message(String message) {
            this.message = JsonField.ofNullable(message);
            return this;
        }

        /**
         * <code>ingress</code> or <code>httproute</code>.
         *
         * @param networkMode the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder networkMode(String networkMode) {
            this.networkMode = JsonField.ofNullable(networkMode);
            return this;
        }

        /**
         * <code>Pending</code> | <code>Provisioning</code> | <code>Running</code> | <code>Sleeping
         * </code> | <code>Error</code> | <code>Unknown</code>.
         *
         * @param phase the value
         * @return this builder
         */
        public Builder phase(String phase) {
            this.phase = phase;
            return this;
        }

        /**
         * Composed public hostname (<code>&lt;label&gt;.af.&lt;base&gt;</code>), identical in both
         * network modes.
         *
         * @param publicHost the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder publicHost(String publicHost) {
            this.publicHost = JsonField.ofNullable(publicHost);
            return this;
        }

        /**
         * The {@code service_account} property.
         *
         * @param serviceAccount the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder serviceAccount(String serviceAccount) {
            this.serviceAccount = JsonField.ofNullable(serviceAccount);
            return this;
        }

        /**
         * <code>status.observedGeneration == metadata.generation</code>.
         *
         * @param specObserved the value
         * @return this builder
         */
        public Builder specObserved(Boolean specObserved) {
            this.specObserved = specObserved;
            return this;
        }

        /**
         * Dedicated namespace the environment's task pods run in.
         *
         * @param taskNamespace the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder taskNamespace(String taskNamespace) {
            this.taskNamespace = JsonField.ofNullable(taskNamespace);
            return this;
        }

        /**
         * The {@code ui_permissions} property.
         *
         * @param uiPermissions the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder uiPermissions(AirflowUiPermissionsResponse uiPermissions) {
            this.uiPermissions = JsonField.ofNullable(uiPermissions);
            return this;
        }

        /**
         * Public https URL of the UI; absent until the route is actually serving.
         *
         * @param webUrl the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder webUrl(String webUrl) {
            this.webUrl = JsonField.ofNullable(webUrl);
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
         * The {@code AirflowCrdStatusResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AirflowCrdStatusResponse build() {
            Utils.checkRequired(phase, "phase");
            Utils.checkRequired(specObserved, "spec_observed");
            return new AirflowCrdStatusResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code AirflowCrdStatusResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AirflowCrdStatusResponse fromJson(String json) {
        return Utils.parse(json, AirflowCrdStatusResponse.class);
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
