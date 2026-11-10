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
 * The live <code>Nextflow</code> CRD spec (source of truth in K8s) plus the operator-owned <code>
 * status</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class NextflowCrdResponse {
    @JsonProperty("buckets")
    private List<String> buckets;

    @JsonProperty("config")
    private String config;

    @JsonProperty("effective_volume_backend")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<EffectiveVolumeBackend> effectiveVolumeBackend = JsonField.missing();

    @JsonProperty("egress")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<NextflowEgressRequest> egress = JsonField.missing();

    @JsonProperty("head")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<NextflowHeadRequest> head = JsonField.missing();

    @JsonProperty("runtime_image")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> runtimeImage = JsonField.missing();

    @JsonProperty("scm")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<NextflowScmRequest> scm = JsonField.missing();

    @JsonProperty("status")
    private NextflowCrdStatusResponse status;

    @JsonProperty("storage")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<NextflowStorageRequest> storage = JsonField.missing();

    @JsonProperty("task_quota")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<NextflowTaskQuotaRequest> taskQuota = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private NextflowCrdResponse() {}

    private NextflowCrdResponse(Builder builder) {
        this.buckets = Utils.copyList(builder.buckets);
        this.config = builder.config;
        this.effectiveVolumeBackend = builder.effectiveVolumeBackend;
        this.egress = builder.egress;
        this.head = builder.head;
        this.runtimeImage = builder.runtimeImage;
        this.scm = builder.scm;
        this.status = builder.status;
        this.storage = builder.storage;
        this.taskQuota = builder.taskQuota;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code NextflowCrdResponse}.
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
        builder.buckets = Utils.mutableList(buckets);
        builder.config = config;
        builder.effectiveVolumeBackend = effectiveVolumeBackend;
        builder.egress = egress;
        builder.head = head;
        builder.runtimeImage = runtimeImage;
        builder.scm = scm;
        builder.status = status;
        builder.storage = storage;
        builder.taskQuota = taskQuota;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code buckets} property.
     *
     * @return the value, never null
     */
    public List<String> buckets() {
        return Utils.required(buckets, "buckets");
    }

    /**
     * Nextflow config text applied to every run; empty = none set.
     *
     * @return the value, never null
     */
    public String config() {
        return Utils.required(config, "config");
    }

    /**
     * The {@code effective_volume_backend} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<EffectiveVolumeBackend> effectiveVolumeBackend() {
        return effectiveVolumeBackend.asOptional();
    }

    /**
     * The {@code egress} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<NextflowEgressRequest> egress() {
        return egress.asOptional();
    }

    /**
     * The {@code head} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<NextflowHeadRequest> head() {
        return head.asOptional();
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
     * The {@code scm} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<NextflowScmRequest> scm() {
        return scm.asOptional();
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public NextflowCrdStatusResponse status() {
        return Utils.required(status, "status");
    }

    /**
     * The {@code storage} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<NextflowStorageRequest> storage() {
        return storage.asOptional();
    }

    /**
     * The {@code task_quota} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<NextflowTaskQuotaRequest> taskQuota() {
        return taskQuota.asOptional();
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
        NextflowCrdResponse that = (NextflowCrdResponse) o;
        return Objects.equals(buckets, that.buckets)
                && Objects.equals(config, that.config)
                && Objects.equals(effectiveVolumeBackend, that.effectiveVolumeBackend)
                && Objects.equals(egress, that.egress)
                && Objects.equals(head, that.head)
                && Objects.equals(runtimeImage, that.runtimeImage)
                && Objects.equals(scm, that.scm)
                && Objects.equals(status, that.status)
                && Objects.equals(storage, that.storage)
                && Objects.equals(taskQuota, that.taskQuota)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                buckets,
                config,
                effectiveVolumeBackend,
                egress,
                head,
                runtimeImage,
                scm,
                status,
                storage,
                taskQuota,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "NextflowCrdResponse{"
                + "buckets="
                + buckets
                + ", config="
                + config
                + ", effectiveVolumeBackend="
                + effectiveVolumeBackend
                + ", egress="
                + egress
                + ", head="
                + head
                + ", runtimeImage="
                + runtimeImage
                + ", scm="
                + scm
                + ", status="
                + status
                + ", storage="
                + storage
                + ", taskQuota="
                + taskQuota
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link NextflowCrdResponse}. */
    public static final class Builder {
        private List<String> buckets;
        private String config;
        private JsonField<EffectiveVolumeBackend> effectiveVolumeBackend = JsonField.missing();
        private JsonField<NextflowEgressRequest> egress = JsonField.missing();
        private JsonField<NextflowHeadRequest> head = JsonField.missing();
        private JsonField<String> runtimeImage = JsonField.missing();
        private JsonField<NextflowScmRequest> scm = JsonField.missing();
        private NextflowCrdStatusResponse status;
        private JsonField<NextflowStorageRequest> storage = JsonField.missing();
        private JsonField<NextflowTaskQuotaRequest> taskQuota = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code buckets} property.
         *
         * @param buckets the value
         * @return this builder
         */
        public Builder buckets(List<String> buckets) {
            this.buckets = Utils.mutableList(buckets);
            return this;
        }

        /**
         * Adds an item to {@code buckets}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addBucketsItem(String item) {
            if (this.buckets == null) {
                this.buckets = new ArrayList<>();
            }
            this.buckets.add(item);
            return this;
        }

        /**
         * Nextflow config text applied to every run; empty = none set.
         *
         * @param config the value
         * @return this builder
         */
        public Builder config(String config) {
            this.config = config;
            return this;
        }

        /**
         * The {@code effective_volume_backend} property.
         *
         * @param effectiveVolumeBackend the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder effectiveVolumeBackend(EffectiveVolumeBackend effectiveVolumeBackend) {
            this.effectiveVolumeBackend = JsonField.ofNullable(effectiveVolumeBackend);
            return this;
        }

        /**
         * The {@code egress} property.
         *
         * @param egress the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder egress(NextflowEgressRequest egress) {
            this.egress = JsonField.ofNullable(egress);
            return this;
        }

        /**
         * The {@code head} property.
         *
         * @param head the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder head(NextflowHeadRequest head) {
            this.head = JsonField.ofNullable(head);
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
         * The {@code scm} property.
         *
         * @param scm the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder scm(NextflowScmRequest scm) {
            this.scm = JsonField.ofNullable(scm);
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(NextflowCrdStatusResponse status) {
            this.status = status;
            return this;
        }

        /**
         * The {@code storage} property.
         *
         * @param storage the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder storage(NextflowStorageRequest storage) {
            this.storage = JsonField.ofNullable(storage);
            return this;
        }

        /**
         * The {@code task_quota} property.
         *
         * @param taskQuota the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder taskQuota(NextflowTaskQuotaRequest taskQuota) {
            this.taskQuota = JsonField.ofNullable(taskQuota);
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
         * The {@code NextflowCrdResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public NextflowCrdResponse build() {
            Utils.checkRequired(buckets, "buckets");
            Utils.checkRequired(config, "config");
            Utils.checkRequired(status, "status");
            return new NextflowCrdResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code NextflowCrdResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static NextflowCrdResponse fromJson(String json) {
        return Utils.parse(json, NextflowCrdResponse.class);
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
