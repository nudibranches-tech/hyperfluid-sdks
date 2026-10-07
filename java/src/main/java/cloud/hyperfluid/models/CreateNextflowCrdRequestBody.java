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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateNextflowCrdRequestBody {
    @JsonProperty("buckets")
    private List<String> buckets;

    @JsonProperty("config")
    private String config;

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("egress")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<NextflowEgressRequest> egress = JsonField.missing();

    @JsonProperty("head")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<NextflowHeadRequest> head = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("runtime_image")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> runtimeImage = JsonField.missing();

    @JsonProperty("scm")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<NextflowScmRequest> scm = JsonField.missing();

    @JsonProperty("storage")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<NextflowStorageRequest> storage = JsonField.missing();

    @JsonProperty("tags")
    private List<String> tags;

    @JsonProperty("task_quota")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<NextflowTaskQuotaRequest> taskQuota = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateNextflowCrdRequestBody() {}

    private CreateNextflowCrdRequestBody(Builder builder) {
        this.buckets = Utils.copyList(builder.buckets);
        this.config = builder.config;
        this.description = builder.description;
        this.egress = builder.egress;
        this.head = builder.head;
        this.name = builder.name;
        this.runtimeImage = builder.runtimeImage;
        this.scm = builder.scm;
        this.storage = builder.storage;
        this.tags = Utils.copyList(builder.tags);
        this.taskQuota = builder.taskQuota;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateNextflowCrdRequestBody}.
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
        builder.description = description;
        builder.egress = egress;
        builder.head = head;
        builder.name = name;
        builder.runtimeImage = runtimeImage;
        builder.scm = scm;
        builder.storage = storage;
        builder.tags = Utils.mutableList(tags);
        builder.taskQuota = taskQuota;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Harbor buckets the head may read and write (ADR-0050 §6).
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> buckets() {
        return Optional.ofNullable(buckets);
    }

    /**
     * Nextflow configuration applied to every run of the environment. Capped at <code>
     * validation::MAX_CONFIG_BYTES</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<String> config() {
        return Optional.ofNullable(config);
    }

    /**
     * Optional description (DB-only, not stored in the CRD).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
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
     * Must be a valid slug: lowercase letters, digits, and hyphens only; cannot start or end with a
     * hyphen. Also the environment's CR name, so it must compose into a task namespace under 63
     * characters.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * Override the platform Nextflow runtime image. When omitted, the operator-default image is
     * used. Replaces the platform image wholesale, including its launch wrapper and plugin
     * allowlist.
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
     * The {@code storage} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<NextflowStorageRequest> storage() {
        return storage.asOptional();
    }

    /**
     * User-defined tags (DB-only, not stored in the CRD). At most 20, each at most 64 characters.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> tags() {
        return Optional.ofNullable(tags);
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
        CreateNextflowCrdRequestBody that = (CreateNextflowCrdRequestBody) o;
        return Objects.equals(buckets, that.buckets)
                && Objects.equals(config, that.config)
                && Objects.equals(description, that.description)
                && Objects.equals(egress, that.egress)
                && Objects.equals(head, that.head)
                && Objects.equals(name, that.name)
                && Objects.equals(runtimeImage, that.runtimeImage)
                && Objects.equals(scm, that.scm)
                && Objects.equals(storage, that.storage)
                && Objects.equals(tags, that.tags)
                && Objects.equals(taskQuota, that.taskQuota)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                buckets,
                config,
                description,
                egress,
                head,
                name,
                runtimeImage,
                scm,
                storage,
                tags,
                taskQuota,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateNextflowCrdRequestBody{"
                + "buckets="
                + buckets
                + ", config="
                + config
                + ", description="
                + description
                + ", egress="
                + egress
                + ", head="
                + head
                + ", name="
                + name
                + ", runtimeImage="
                + runtimeImage
                + ", scm="
                + scm
                + ", storage="
                + storage
                + ", tags="
                + tags
                + ", taskQuota="
                + taskQuota
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateNextflowCrdRequestBody}. */
    public static final class Builder {
        private List<String> buckets;
        private String config;
        private JsonField<String> description = JsonField.missing();
        private JsonField<NextflowEgressRequest> egress = JsonField.missing();
        private JsonField<NextflowHeadRequest> head = JsonField.missing();
        private String name;
        private JsonField<String> runtimeImage = JsonField.missing();
        private JsonField<NextflowScmRequest> scm = JsonField.missing();
        private JsonField<NextflowStorageRequest> storage = JsonField.missing();
        private List<String> tags;
        private JsonField<NextflowTaskQuotaRequest> taskQuota = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Harbor buckets the head may read and write (ADR-0050 §6).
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
         * Nextflow configuration applied to every run of the environment. Capped at <code>
         * validation::MAX_CONFIG_BYTES</code>.
         *
         * @param config the value
         * @return this builder
         */
        public Builder config(String config) {
            this.config = config;
            return this;
        }

        /**
         * Optional description (DB-only, not stored in the CRD).
         *
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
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
         * Must be a valid slug: lowercase letters, digits, and hyphens only; cannot start or end
         * with a hyphen. Also the environment's CR name, so it must compose into a task namespace
         * under 63 characters.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * Override the platform Nextflow runtime image. When omitted, the operator-default image is
         * used. Replaces the platform image wholesale, including its launch wrapper and plugin
         * allowlist.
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
         * User-defined tags (DB-only, not stored in the CRD). At most 20, each at most 64
         * characters.
         *
         * @param tags the value
         * @return this builder
         */
        public Builder tags(List<String> tags) {
            this.tags = Utils.mutableList(tags);
            return this;
        }

        /**
         * Adds an item to {@code tags}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTagsItem(String item) {
            if (this.tags == null) {
                this.tags = new ArrayList<>();
            }
            this.tags.add(item);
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
         * The {@code CreateNextflowCrdRequestBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateNextflowCrdRequestBody build() {
            Utils.checkRequired(name, "name");
            return new CreateNextflowCrdRequestBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateNextflowCrdRequestBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateNextflowCrdRequestBody fromJson(String json) {
        return Utils.parse(json, CreateNextflowCrdRequestBody.class);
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
