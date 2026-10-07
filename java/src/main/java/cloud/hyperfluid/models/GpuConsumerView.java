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
 * A GPU consumer on a node. Attribution (workload name, namespace, org) is present only when the
 * caller may see it; otherwise <code>redacted</code> is <code>true</code> and the identifying
 * fields are <code>null</code> — the UI renders "in use by another tenant". The <code>gpu_count
 * </code> is always present so allocation totals balance.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class GpuConsumerView {
    @JsonProperty("gpu_count")
    private Integer gpuCount;

    @JsonProperty("namespace")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> namespace = JsonField.missing();

    @JsonProperty("organization_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> organizationId = JsonField.missing();

    @JsonProperty("owner_kind")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> ownerKind = JsonField.missing();

    @JsonProperty("owner_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> ownerName = JsonField.missing();

    @JsonProperty("redacted")
    private Boolean redacted;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private GpuConsumerView() {}

    private GpuConsumerView(Builder builder) {
        this.gpuCount = builder.gpuCount;
        this.namespace = builder.namespace;
        this.organizationId = builder.organizationId;
        this.ownerKind = builder.ownerKind;
        this.ownerName = builder.ownerName;
        this.redacted = builder.redacted;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code GpuConsumerView}.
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
        builder.gpuCount = gpuCount;
        builder.namespace = namespace;
        builder.organizationId = organizationId;
        builder.ownerKind = ownerKind;
        builder.ownerName = ownerName;
        builder.redacted = redacted;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * GPUs this consumer holds on the node.
     *
     * @return the value, never null
     */
    public Integer gpuCount() {
        return Utils.required(gpuCount, "gpu_count");
    }

    /**
     * Consumer namespace — <code>null</code> when redacted.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> namespace() {
        return namespace.asOptional();
    }

    /**
     * Owning organization id — <code>null</code> when redacted.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> organizationId() {
        return organizationId.asOptional();
    }

    /**
     * Owner kind (InferenceService | ModelServing | DevWorkstation | Deployment | Pod) — <code>null
     * </code> when redacted.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> ownerKind() {
        return ownerKind.asOptional();
    }

    /**
     * Owner workload name — <code>null</code> when redacted.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> ownerName() {
        return ownerName.asOptional();
    }

    /**
     * <code>true</code> when this consumer belongs to another tenant and its attribution has been
     * redacted.
     *
     * @return the value, never null
     */
    public Boolean redacted() {
        return Utils.required(redacted, "redacted");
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
        GpuConsumerView that = (GpuConsumerView) o;
        return Objects.equals(gpuCount, that.gpuCount)
                && Objects.equals(namespace, that.namespace)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(ownerKind, that.ownerKind)
                && Objects.equals(ownerName, that.ownerName)
                && Objects.equals(redacted, that.redacted)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                gpuCount,
                namespace,
                organizationId,
                ownerKind,
                ownerName,
                redacted,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "GpuConsumerView{"
                + "gpuCount="
                + gpuCount
                + ", namespace="
                + namespace
                + ", organizationId="
                + organizationId
                + ", ownerKind="
                + ownerKind
                + ", ownerName="
                + ownerName
                + ", redacted="
                + redacted
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link GpuConsumerView}. */
    public static final class Builder {
        private Integer gpuCount;
        private JsonField<String> namespace = JsonField.missing();
        private JsonField<String> organizationId = JsonField.missing();
        private JsonField<String> ownerKind = JsonField.missing();
        private JsonField<String> ownerName = JsonField.missing();
        private Boolean redacted;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * GPUs this consumer holds on the node.
         *
         * @param gpuCount the value
         * @return this builder
         */
        public Builder gpuCount(Integer gpuCount) {
            this.gpuCount = gpuCount;
            return this;
        }

        /**
         * Consumer namespace — <code>null</code> when redacted.
         *
         * @param namespace the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder namespace(String namespace) {
            this.namespace = JsonField.ofNullable(namespace);
            return this;
        }

        /**
         * Owning organization id — <code>null</code> when redacted.
         *
         * @param organizationId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder organizationId(String organizationId) {
            this.organizationId = JsonField.ofNullable(organizationId);
            return this;
        }

        /**
         * Owner kind (InferenceService | ModelServing | DevWorkstation | Deployment | Pod) — <code>
         * null</code> when redacted.
         *
         * @param ownerKind the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder ownerKind(String ownerKind) {
            this.ownerKind = JsonField.ofNullable(ownerKind);
            return this;
        }

        /**
         * Owner workload name — <code>null</code> when redacted.
         *
         * @param ownerName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder ownerName(String ownerName) {
            this.ownerName = JsonField.ofNullable(ownerName);
            return this;
        }

        /**
         * <code>true</code> when this consumer belongs to another tenant and its attribution has
         * been redacted.
         *
         * @param redacted the value
         * @return this builder
         */
        public Builder redacted(Boolean redacted) {
            this.redacted = redacted;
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
         * The {@code GpuConsumerView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public GpuConsumerView build() {
            Utils.checkRequired(gpuCount, "gpu_count");
            Utils.checkRequired(redacted, "redacted");
            return new GpuConsumerView(this);
        }
    }

    /**
     * Parse {@code json} as {@code GpuConsumerView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static GpuConsumerView fromJson(String json) {
        return Utils.parse(json, GpuConsumerView.class);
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
