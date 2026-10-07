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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * Operator-owned runtime state read straight off the <code>Nextflow</code> CR status - the fields
 * the console DB does not cache (granted buckets, unresolved allowlists) travel through here.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class NextflowCrdStatusResponse {
    @JsonProperty("granted_buckets")
    private List<String> grantedBuckets;

    @JsonProperty("message")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> message = JsonField.missing();

    @JsonProperty("phase")
    private String phase;

    @JsonProperty("runtime_image")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> runtimeImage = JsonField.missing();

    @JsonProperty("spec_observed")
    private Boolean specObserved;

    @JsonProperty("task_namespace")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> taskNamespace = JsonField.missing();

    @JsonProperty("unresolved_allowlists")
    private List<String> unresolvedAllowlists;

    @JsonProperty("work_volume_capacity")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> workVolumeCapacity = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private NextflowCrdStatusResponse() {}

    private NextflowCrdStatusResponse(Builder builder) {
        this.grantedBuckets = Utils.copyList(builder.grantedBuckets);
        this.message = builder.message;
        this.phase = builder.phase;
        this.runtimeImage = builder.runtimeImage;
        this.specObserved = builder.specObserved;
        this.taskNamespace = builder.taskNamespace;
        this.unresolvedAllowlists = Utils.copyList(builder.unresolvedAllowlists);
        this.workVolumeCapacity = builder.workVolumeCapacity;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code NextflowCrdStatusResponse}.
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
        builder.grantedBuckets = Utils.mutableList(grantedBuckets);
        builder.message = message;
        builder.phase = phase;
        builder.runtimeImage = runtimeImage;
        builder.specObserved = specObserved;
        builder.taskNamespace = taskNamespace;
        builder.unresolvedAllowlists = Utils.mutableList(unresolvedAllowlists);
        builder.workVolumeCapacity = workVolumeCapacity;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code granted_buckets} property.
     *
     * @return the value, never null
     */
    public List<String> grantedBuckets() {
        return Utils.required(grantedBuckets, "granted_buckets");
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
     * <code>Pending</code> | <code>Provisioning</code> | <code>Ready</code> | <code>Error</code> |
     * <code>Unknown</code>.
     *
     * @return the value, never null
     */
    public String phase() {
        return Utils.required(phase, "phase");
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
     * <code>status.observedGeneration == metadata.generation</code>. Without it a spec the operator
     * has not looked at yet and one it has looked at and cannot satisfy render identically -
     * mirrors <code>AirflowCrdStatusResponse</code>.
     *
     * @return the value, never null
     */
    public Boolean specObserved() {
        return Utils.required(specObserved, "spec_observed");
    }

    /**
     * The {@code task_namespace} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> taskNamespace() {
        return taskNamespace.asOptional();
    }

    /**
     * The {@code unresolved_allowlists} property.
     *
     * @return the value, never null
     */
    public List<String> unresolvedAllowlists() {
        return Utils.required(unresolvedAllowlists, "unresolved_allowlists");
    }

    /**
     * The {@code work_volume_capacity} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> workVolumeCapacity() {
        return workVolumeCapacity.asOptional();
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
        NextflowCrdStatusResponse that = (NextflowCrdStatusResponse) o;
        return Objects.equals(grantedBuckets, that.grantedBuckets)
                && Objects.equals(message, that.message)
                && Objects.equals(phase, that.phase)
                && Objects.equals(runtimeImage, that.runtimeImage)
                && Objects.equals(specObserved, that.specObserved)
                && Objects.equals(taskNamespace, that.taskNamespace)
                && Objects.equals(unresolvedAllowlists, that.unresolvedAllowlists)
                && Objects.equals(workVolumeCapacity, that.workVolumeCapacity)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                grantedBuckets,
                message,
                phase,
                runtimeImage,
                specObserved,
                taskNamespace,
                unresolvedAllowlists,
                workVolumeCapacity,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "NextflowCrdStatusResponse{"
                + "grantedBuckets="
                + grantedBuckets
                + ", message="
                + message
                + ", phase="
                + phase
                + ", runtimeImage="
                + runtimeImage
                + ", specObserved="
                + specObserved
                + ", taskNamespace="
                + taskNamespace
                + ", unresolvedAllowlists="
                + unresolvedAllowlists
                + ", workVolumeCapacity="
                + workVolumeCapacity
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link NextflowCrdStatusResponse}. */
    public static final class Builder {
        private List<String> grantedBuckets;
        private JsonField<String> message = JsonField.missing();
        private String phase;
        private JsonField<String> runtimeImage = JsonField.missing();
        private Boolean specObserved;
        private JsonField<String> taskNamespace = JsonField.missing();
        private List<String> unresolvedAllowlists;
        private JsonField<String> workVolumeCapacity = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code granted_buckets} property.
         *
         * @param grantedBuckets the value
         * @return this builder
         */
        public Builder grantedBuckets(List<String> grantedBuckets) {
            this.grantedBuckets = Utils.mutableList(grantedBuckets);
            return this;
        }

        /**
         * Adds an item to {@code granted_buckets}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addGrantedBucketsItem(String item) {
            if (this.grantedBuckets == null) {
                this.grantedBuckets = new ArrayList<>();
            }
            this.grantedBuckets.add(item);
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
         * <code>Pending</code> | <code>Provisioning</code> | <code>Ready</code> | <code>Error
         * </code> | <code>Unknown</code>.
         *
         * @param phase the value
         * @return this builder
         */
        public Builder phase(String phase) {
            this.phase = phase;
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
         * <code>status.observedGeneration == metadata.generation</code>. Without it a spec the
         * operator has not looked at yet and one it has looked at and cannot satisfy render
         * identically - mirrors <code>AirflowCrdStatusResponse</code>.
         *
         * @param specObserved the value
         * @return this builder
         */
        public Builder specObserved(Boolean specObserved) {
            this.specObserved = specObserved;
            return this;
        }

        /**
         * The {@code task_namespace} property.
         *
         * @param taskNamespace the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder taskNamespace(String taskNamespace) {
            this.taskNamespace = JsonField.ofNullable(taskNamespace);
            return this;
        }

        /**
         * The {@code unresolved_allowlists} property.
         *
         * @param unresolvedAllowlists the value
         * @return this builder
         */
        public Builder unresolvedAllowlists(List<String> unresolvedAllowlists) {
            this.unresolvedAllowlists = Utils.mutableList(unresolvedAllowlists);
            return this;
        }

        /**
         * Adds an item to {@code unresolved_allowlists}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addUnresolvedAllowlistsItem(String item) {
            if (this.unresolvedAllowlists == null) {
                this.unresolvedAllowlists = new ArrayList<>();
            }
            this.unresolvedAllowlists.add(item);
            return this;
        }

        /**
         * The {@code work_volume_capacity} property.
         *
         * @param workVolumeCapacity the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder workVolumeCapacity(String workVolumeCapacity) {
            this.workVolumeCapacity = JsonField.ofNullable(workVolumeCapacity);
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
         * The {@code NextflowCrdStatusResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public NextflowCrdStatusResponse build() {
            Utils.checkRequired(grantedBuckets, "granted_buckets");
            Utils.checkRequired(phase, "phase");
            Utils.checkRequired(specObserved, "spec_observed");
            Utils.checkRequired(unresolvedAllowlists, "unresolved_allowlists");
            return new NextflowCrdStatusResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code NextflowCrdStatusResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static NextflowCrdStatusResponse fromJson(String json) {
        return Utils.parse(json, NextflowCrdStatusResponse.class);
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
