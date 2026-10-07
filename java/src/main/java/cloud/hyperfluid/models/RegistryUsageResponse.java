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
 * The per-harbor registry usage / quota read model (ADR-0014 #2303).
 *
 * <p>Returns the **exact per-harbor quota limit** (from the Registry CR <code>spec.storage_quota_gb
 * </code>; <code>null</code> ⇒ inherits the org <code>OrgStorage</code> quota), plus repository /
 * tag **counts** and a **best-effort** size sum derived from the manifests the caller can pull.
 * **Byte-level per-project usage accounting is DEFERRED to #2300** (push-time blob accounting in
 * the broker); until then <code>byte_usage_pending = true</code> flags every size field as
 * approximate and not authoritative — the UI (#2307) must label it as such.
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

    @JsonProperty("projects")
    private List<RegistryProjectUsageResponse> projects;

    @JsonProperty("quota_limit_gb")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> quotaLimitGb = JsonField.missing();

    @JsonProperty("repository_count")
    private Long repositoryCount;

    @JsonProperty("tag_count")
    private Long tagCount;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RegistryUsageResponse() {}

    private RegistryUsageResponse(Builder builder) {
        this.approximateSizeBytes = builder.approximateSizeBytes;
        this.byteUsagePending = builder.byteUsagePending;
        this.projects = Utils.copyList(builder.projects);
        this.quotaLimitGb = builder.quotaLimitGb;
        this.repositoryCount = builder.repositoryCount;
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
        builder.projects = Utils.mutableList(projects);
        builder.quotaLimitGb = quotaLimitGb;
        builder.repositoryCount = repositoryCount;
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
     * <code>true</code> in v1: byte-level usage is best-effort (summed from manifests the caller
     * can see, blobs double-counted across projects à la Harbor) and **authoritative per-project
     * byte accounting is pending #2300**. The UI must surface size as approximate while this is
     * <code>true</code>.
     *
     * @return the value, never null
     */
    public Boolean byteUsagePending() {
        return Utils.required(byteUsagePending, "byte_usage_pending");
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
     * Per-org storage quota in GB (exact, via the Ceph tenant <code>max_size</code>). <code>null
     * </code> means the registry inherits the org's <code>OrgStorage</code> quota (the effective
     * limit is resolved by the operator and not on the CR spec).
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> quotaLimitGb() {
        return quotaLimitGb.asOptional();
    }

    /**
     * Total repositories the caller can see (all projects, gated by org role).
     *
     * @return the value, never null
     */
    public Long repositoryCount() {
        return Utils.required(repositoryCount, "repository_count");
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
                && Objects.equals(projects, that.projects)
                && Objects.equals(quotaLimitGb, that.quotaLimitGb)
                && Objects.equals(repositoryCount, that.repositoryCount)
                && Objects.equals(tagCount, that.tagCount)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                approximateSizeBytes,
                byteUsagePending,
                projects,
                quotaLimitGb,
                repositoryCount,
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
                + ", projects="
                + projects
                + ", quotaLimitGb="
                + quotaLimitGb
                + ", repositoryCount="
                + repositoryCount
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
        private List<RegistryProjectUsageResponse> projects;
        private JsonField<Integer> quotaLimitGb = JsonField.missing();
        private Long repositoryCount;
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
         * <code>true</code> in v1: byte-level usage is best-effort (summed from manifests the
         * caller can see, blobs double-counted across projects à la Harbor) and **authoritative
         * per-project byte accounting is pending #2300**. The UI must surface size as approximate
         * while this is <code>true</code>.
         *
         * @param byteUsagePending the value
         * @return this builder
         */
        public Builder byteUsagePending(Boolean byteUsagePending) {
            this.byteUsagePending = byteUsagePending;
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
         * Per-org storage quota in GB (exact, via the Ceph tenant <code>max_size</code>). <code>
         * null</code> means the registry inherits the org's <code>OrgStorage</code> quota (the
         * effective limit is resolved by the operator and not on the CR spec).
         *
         * @param quotaLimitGb the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder quotaLimitGb(Integer quotaLimitGb) {
            this.quotaLimitGb = JsonField.ofNullable(quotaLimitGb);
            return this;
        }

        /**
         * Total repositories the caller can see (all projects, gated by org role).
         *
         * @param repositoryCount the value
         * @return this builder
         */
        public Builder repositoryCount(Long repositoryCount) {
            this.repositoryCount = repositoryCount;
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
