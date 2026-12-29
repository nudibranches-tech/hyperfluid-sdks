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
 * The per-harbor registry usage / quota read model.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RegistryUsageResponse {
    @JsonProperty("approximate_size_bytes")
    private Long approximateSizeBytes;

    @JsonProperty("byte_usage_pending")
    private Boolean byteUsagePending;

    @JsonProperty("effective_quota_bytes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> effectiveQuotaBytes = JsonField.missing();

    @JsonProperty("projects")
    private List<RegistryProjectUsageResponse> projects;

    @JsonProperty("quota_limit_gb")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> quotaLimitGb = JsonField.missing();

    @JsonProperty("quota_reached")
    private Boolean quotaReached;

    @JsonProperty("repository_count")
    private Long repositoryCount;

    @JsonProperty("storage_used_bytes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> storageUsedBytes = JsonField.missing();

    @JsonProperty("tag_count")
    private Long tagCount;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RegistryUsageResponse() {}

    private RegistryUsageResponse(Builder builder) {
        this.approximateSizeBytes = builder.approximateSizeBytes;
        this.byteUsagePending = builder.byteUsagePending;
        this.effectiveQuotaBytes = builder.effectiveQuotaBytes;
        this.projects = Utils.copyList(builder.projects);
        this.quotaLimitGb = builder.quotaLimitGb;
        this.quotaReached = builder.quotaReached;
        this.repositoryCount = builder.repositoryCount;
        this.storageUsedBytes = builder.storageUsedBytes;
        this.tagCount = builder.tagCount;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RegistryUsageResponse}.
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
        builder.approximateSizeBytes = approximateSizeBytes;
        builder.byteUsagePending = byteUsagePending;
        builder.effectiveQuotaBytes = effectiveQuotaBytes;
        builder.projects = Utils.mutableList(projects);
        builder.quotaLimitGb = quotaLimitGb;
        builder.quotaReached = quotaReached;
        builder.repositoryCount = repositoryCount;
        builder.storageUsedBytes = storageUsedBytes;
        builder.tagCount = tagCount;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Best-effort total size in bytes (<code>Σ config + layers</code> over visible tags).
     * **Approximate** — see <code>byte_usage_pending</code>.
     *
     * @return the value, never null
     */
    public Long approximateSizeBytes() {
        return Utils.required(approximateSizeBytes, "approximate_size_bytes");
    }

    /**
     * <code>true</code> while byte-level usage is approximate: it is summed from the manifests the
     * caller can see, and a layer shared by two projects counts twice. Show the size as approximate
     * while this is <code>true</code>.
     *
     * @return the value, never null
     */
    public Boolean byteUsagePending() {
        return Utils.required(byteUsagePending, "byte_usage_pending");
    }

    /**
     * The quota enforced on the registry's storage, in bytes, whether set on the registry or
     * inherited. <code>null</code> when none is enforced, or when it could not be read.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> effectiveQuotaBytes() {
        return effectiveQuotaBytes.asOptional();
    }

    /**
     * Per-project rollup.
     *
     * @return the value, never null
     */
    public List<RegistryProjectUsageResponse> projects() {
        return Utils.required(projects, "projects");
    }

    /**
     * The quota set on this registry, in GB. <code>null</code> means it inherits one: <code>
     * effective_quota_bytes</code> says which quota applies either way.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> quotaLimitGb() {
        return quotaLimitGb.asOptional();
    }

    /**
     * The quota is reached: pushes are refused until storage is freed or the quota is raised.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> quotaReached() {
        return Optional.ofNullable(quotaReached);
    }

    /**
     * Total repositories the caller can see (all projects of the environment).
     *
     * @return the value, never null
     */
    public Long repositoryCount() {
        return Utils.required(repositoryCount, "repository_count");
    }

    /**
     * What the registry's storage holds, in bytes, everything included (images deleted but not yet
     * garbage-collected too). This is what the quota is checked against, measured every 15 minutes.
     * <code>null</code> when there is no recent measure.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> storageUsedBytes() {
        return storageUsedBytes.asOptional();
    }

    /**
     * Total tags across those repositories.
     *
     * @return the value, never null
     */
    public Long tagCount() {
        return Utils.required(tagCount, "tag_count");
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
        RegistryUsageResponse that = (RegistryUsageResponse) o;
        return Objects.equals(approximateSizeBytes, that.approximateSizeBytes)
                && Objects.equals(byteUsagePending, that.byteUsagePending)
                && Objects.equals(effectiveQuotaBytes, that.effectiveQuotaBytes)
                && Objects.equals(projects, that.projects)
                && Objects.equals(quotaLimitGb, that.quotaLimitGb)
                && Objects.equals(quotaReached, that.quotaReached)
                && Objects.equals(repositoryCount, that.repositoryCount)
                && Objects.equals(storageUsedBytes, that.storageUsedBytes)
                && Objects.equals(tagCount, that.tagCount)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                approximateSizeBytes,
                byteUsagePending,
                effectiveQuotaBytes,
                projects,
                quotaLimitGb,
                quotaReached,
                repositoryCount,
                storageUsedBytes,
                tagCount,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "RegistryUsageResponse{"
                + "approximateSizeBytes="
                + approximateSizeBytes
                + ", byteUsagePending="
                + byteUsagePending
                + ", effectiveQuotaBytes="
                + effectiveQuotaBytes
                + ", projects="
                + projects
                + ", quotaLimitGb="
                + quotaLimitGb
                + ", quotaReached="
                + quotaReached
                + ", repositoryCount="
                + repositoryCount
                + ", storageUsedBytes="
                + storageUsedBytes
                + ", tagCount="
                + tagCount
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RegistryUsageResponse}. */
    public static final class Builder {
        private Long approximateSizeBytes;
        private Boolean byteUsagePending;
        private JsonField<Long> effectiveQuotaBytes = JsonField.missing();
        private List<RegistryProjectUsageResponse> projects;
        private JsonField<Integer> quotaLimitGb = JsonField.missing();
        private Boolean quotaReached;
        private Long repositoryCount;
        private JsonField<Long> storageUsedBytes = JsonField.missing();
        private Long tagCount;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Best-effort total size in bytes (<code>Σ config + layers</code> over visible tags).
         * **Approximate** — see <code>byte_usage_pending</code>.
         *
         * @param approximateSizeBytes the value
         * @return this builder
         */
        public Builder approximateSizeBytes(Long approximateSizeBytes) {
            this.approximateSizeBytes = approximateSizeBytes;
            return this;
        }

        /**
         * <code>true</code> while byte-level usage is approximate: it is summed from the manifests
         * the caller can see, and a layer shared by two projects counts twice. Show the size as
         * approximate while this is <code>true</code>.
         *
         * @param byteUsagePending the value
         * @return this builder
         */
        public Builder byteUsagePending(Boolean byteUsagePending) {
            this.byteUsagePending = byteUsagePending;
            return this;
        }

        /**
         * The quota enforced on the registry's storage, in bytes, whether set on the registry or
         * inherited. <code>null</code> when none is enforced, or when it could not be read.
         *
         * @param effectiveQuotaBytes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder effectiveQuotaBytes(Long effectiveQuotaBytes) {
            this.effectiveQuotaBytes = JsonField.ofNullable(effectiveQuotaBytes);
            return this;
        }

        /**
         * Per-project rollup.
         *
         * @param projects the value
         * @return this builder
         */
        public Builder projects(List<RegistryProjectUsageResponse> projects) {
            this.projects = Utils.mutableList(projects);
            return this;
        }

        /**
         * Adds an item to {@code projects}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addProjectsItem(RegistryProjectUsageResponse item) {
            if (this.projects == null) {
                this.projects = new ArrayList<>();
            }
            this.projects.add(item);
            return this;
        }

        /**
         * The quota set on this registry, in GB. <code>null</code> means it inherits one: <code>
         * effective_quota_bytes</code> says which quota applies either way.
         *
         * @param quotaLimitGb the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder quotaLimitGb(Integer quotaLimitGb) {
            this.quotaLimitGb = JsonField.ofNullable(quotaLimitGb);
            return this;
        }

        /**
         * The quota is reached: pushes are refused until storage is freed or the quota is raised.
         *
         * @param quotaReached the value
         * @return this builder
         */
        public Builder quotaReached(Boolean quotaReached) {
            this.quotaReached = quotaReached;
            return this;
        }

        /**
         * Total repositories the caller can see (all projects of the environment).
         *
         * @param repositoryCount the value
         * @return this builder
         */
        public Builder repositoryCount(Long repositoryCount) {
            this.repositoryCount = repositoryCount;
            return this;
        }

        /**
         * What the registry's storage holds, in bytes, everything included (images deleted but not
         * yet garbage-collected too). This is what the quota is checked against, measured every 15
         * minutes. <code>null</code> when there is no recent measure.
         *
         * @param storageUsedBytes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder storageUsedBytes(Long storageUsedBytes) {
            this.storageUsedBytes = JsonField.ofNullable(storageUsedBytes);
            return this;
        }

        /**
         * Total tags across those repositories.
         *
         * @param tagCount the value
         * @return this builder
         */
        public Builder tagCount(Long tagCount) {
            this.tagCount = tagCount;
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
         * The {@code RegistryUsageResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RegistryUsageResponse build() {
            Utils.checkRequired(approximateSizeBytes, "approximate_size_bytes");
            Utils.checkRequired(byteUsagePending, "byte_usage_pending");
            Utils.checkRequired(projects, "projects");
            Utils.checkRequired(repositoryCount, "repository_count");
            Utils.checkRequired(tagCount, "tag_count");
            return new RegistryUsageResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code RegistryUsageResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RegistryUsageResponse fromJson(String json) {
        return Utils.parse(json, RegistryUsageResponse.class);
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
