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
 * The <code>storage</code>/<code>egress</code>/<code>scm</code>/<code>head</code>/<code>task_quota
 * </code> fields below are <code>Option&lt;Option&lt;T&gt;&gt;</code> (the <code>double_option
 * </code> deserializer distinguishes omitted / <code>null</code> / a value) and, like every other
 * <code>Option&lt;Struct&gt;</code> field in this crate, render in the generated OpenAPI as <code>
 * {"$ref": ..., "nullable": true}</code>. That shorthand is technically spec-invalid - OpenAPI 3.0
 * (via the JSON Reference rules it inherits) says a sibling key next to <code>$ref</code> is
 * IGNORED, so a strict reader treats these as non-nullable, always-required refs - but it is also
 * the only shape this crate's two client generators can BOTH consume: hey-api (the frontend) would
 * read a <code>oneOf: [$ref, {"type": "null"}]</code> correctly as <code>T | null</code>, but
 * progenitor (<code>hf_lib_console_api_external</code>, which <code>hf_bin_cli</code>/<code>hfctl
 * </code> depends on) hard-panics on it - <code>not yet implemented: invalid type: null</code> in
 * <code>progenitor-impl-0.11.2/src/to_schema.rs:560</code> - the moment a <code>oneOf</code>
 * contains a <code>{"type": "null"}</code> branch, regardless of source (utoipa's own native
 * derivation reaches the exact same shape with no <code>#[schema(...)]</code> override at all).
 * There is no existing crate precedent for a *working* clearable struct field either: the same
 * shorthand already covers ~150 other <code>Option&lt;Struct&gt;</code>/<code>Option&lt;Enum&gt;
 * </code> fields crate-wide (e.g. <code>PatchAirflowCrdRequestBody::egress</code>, <code>
 * PatchManagedPostgresqlCrdRequestBody::pitr</code>), none of which need an explicit clearing
 * <code>null</code>, so nobody has hit this conflict before. Left as the shorthand deliberately -
 * see the item-3 section of this round's handback for the two ways to actually unblock <code>null
 * </code>-clearing (upgrade/patch progenitor, or a boolean <code>clear_x</code> sibling field
 * instead of overloading <code>null</code>).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PatchNextflowCrdRequestBody {
    @JsonProperty("buckets")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> buckets = JsonField.missing();

    @JsonProperty("config")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> config = JsonField.missing();

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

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

    @JsonProperty("storage")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<NextflowStorageRequest> storage = JsonField.missing();

    @JsonProperty("tags")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> tags = JsonField.missing();

    @JsonProperty("task_quota")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<NextflowTaskQuotaRequest> taskQuota = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PatchNextflowCrdRequestBody() {}

    private PatchNextflowCrdRequestBody(Builder builder) {
        this.buckets = builder.buckets.map(Utils::copyList);
        this.config = builder.config;
        this.description = builder.description;
        this.egress = builder.egress;
        this.head = builder.head;
        this.runtimeImage = builder.runtimeImage;
        this.scm = builder.scm;
        this.storage = builder.storage;
        this.tags = builder.tags.map(Utils::copyList);
        this.taskQuota = builder.taskQuota;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PatchNextflowCrdRequestBody}.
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
        builder.buckets = buckets.map(Utils::mutableList);
        builder.config = config;
        builder.description = description;
        builder.egress = egress;
        builder.head = head;
        builder.runtimeImage = runtimeImage;
        builder.scm = scm;
        builder.storage = storage;
        builder.tags = tags.map(Utils::mutableList);
        builder.taskQuota = taskQuota;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Replace the environment's bucket list. Omitted = unchanged; an empty list clears it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> buckets() {
        return buckets.asOptional();
    }

    /**
     * Replace the environment's Nextflow config text. Omitted = unchanged; <code>null</code> (or an
     * empty string) clears it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> config() {
        return config.asOptional();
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
     * Override the platform Nextflow runtime image. Omitted = unchanged; <code>null</code> (or an
     * empty string) clears the pin back to the platform default.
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
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> tags() {
        return tags.asOptional();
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
        PatchNextflowCrdRequestBody that = (PatchNextflowCrdRequestBody) o;
        return Objects.equals(buckets, that.buckets)
                && Objects.equals(config, that.config)
                && Objects.equals(description, that.description)
                && Objects.equals(egress, that.egress)
                && Objects.equals(head, that.head)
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
                runtimeImage,
                scm,
                storage,
                tags,
                taskQuota,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "PatchNextflowCrdRequestBody{"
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

    /** Builds {@link PatchNextflowCrdRequestBody}. */
    public static final class Builder {
        private JsonField<List<String>> buckets = JsonField.missing();
        private JsonField<String> config = JsonField.missing();
        private JsonField<String> description = JsonField.missing();
        private JsonField<NextflowEgressRequest> egress = JsonField.missing();
        private JsonField<NextflowHeadRequest> head = JsonField.missing();
        private JsonField<String> runtimeImage = JsonField.missing();
        private JsonField<NextflowScmRequest> scm = JsonField.missing();
        private JsonField<NextflowStorageRequest> storage = JsonField.missing();
        private JsonField<List<String>> tags = JsonField.missing();
        private JsonField<NextflowTaskQuotaRequest> taskQuota = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Replace the environment's bucket list. Omitted = unchanged; an empty list clears it.
         *
         * @param buckets the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder buckets(List<String> buckets) {
            this.buckets = JsonField.ofNullable(Utils.mutableList(buckets));
            return this;
        }

        /**
         * Adds an item to {@code buckets}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addBucketsItem(String item) {
            List<String> items = this.buckets.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.buckets = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * Replace the environment's Nextflow config text. Omitted = unchanged; <code>null</code>
         * (or an empty string) clears it.
         *
         * @param config the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder config(String config) {
            this.config = JsonField.ofNullable(config);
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
         * Override the platform Nextflow runtime image. Omitted = unchanged; <code>null</code> (or
         * an empty string) clears the pin back to the platform default.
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
         * @param tags the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder tags(List<String> tags) {
            this.tags = JsonField.ofNullable(Utils.mutableList(tags));
            return this;
        }

        /**
         * Adds an item to {@code tags}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTagsItem(String item) {
            List<String> items = this.tags.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.tags = JsonField.ofNullable(items);
            }
            items.add(item);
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
         * The {@code PatchNextflowCrdRequestBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PatchNextflowCrdRequestBody build() {
            return new PatchNextflowCrdRequestBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code PatchNextflowCrdRequestBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PatchNextflowCrdRequestBody fromJson(String json) {
        return Utils.parse(json, PatchNextflowCrdRequestBody.class);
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
