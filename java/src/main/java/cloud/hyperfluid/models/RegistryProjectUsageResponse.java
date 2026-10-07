// This file is @generated
package cloud.hyperfluid.models;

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

/**
 * Per-project usage rollup within the registry (counts + best-effort size).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RegistryProjectUsageResponse {
    @JsonProperty("approximate_size_bytes")
    private Long approximateSizeBytes;

    @JsonProperty("project")
    private String project;

    @JsonProperty("repository_count")
    private Long repositoryCount;

    @JsonProperty("tag_count")
    private Long tagCount;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RegistryProjectUsageResponse() {}

    private RegistryProjectUsageResponse(Builder builder) {
        this.approximateSizeBytes = builder.approximateSizeBytes;
        this.project = builder.project;
        this.repositoryCount = builder.repositoryCount;
        this.tagCount = builder.tagCount;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RegistryProjectUsageResponse}.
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
        builder.project = project;
        builder.repositoryCount = repositoryCount;
        builder.tagCount = tagCount;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Best-effort sum of manifest sizes (<code>config + layers</code>) across this project's tags,
     * in bytes. **Approximate** — see [<code>byte_usage_pending</code>
     * ](RegistryUsageResponse::byte_usage_pending).
     *
     * @return the value, never null
     */
    public Long approximateSizeBytes() {
        return Utils.required(approximateSizeBytes, "approximate_size_bytes");
    }

    /**
     * The <code>&lt;project-name&gt;</code> segment.
     *
     * @return the value, never null
     */
    public String project() {
        return Utils.required(project, "project");
    }

    /**
     * Number of repositories under this project (the caller can pull from).
     *
     * @return the value, never null
     */
    public Long repositoryCount() {
        return Utils.required(repositoryCount, "repository_count");
    }

    /**
     * Total number of tags across this project's repositories.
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
        RegistryProjectUsageResponse that = (RegistryProjectUsageResponse) o;
        return Objects.equals(approximateSizeBytes, that.approximateSizeBytes)
                && Objects.equals(project, that.project)
                && Objects.equals(repositoryCount, that.repositoryCount)
                && Objects.equals(tagCount, that.tagCount)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                approximateSizeBytes, project, repositoryCount, tagCount, additionalProperties);
    }

    @Override
    public String toString() {
        return "RegistryProjectUsageResponse{"
                + "approximateSizeBytes="
                + approximateSizeBytes
                + ", project="
                + project
                + ", repositoryCount="
                + repositoryCount
                + ", tagCount="
                + tagCount
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RegistryProjectUsageResponse}. */
    public static final class Builder {
        private Long approximateSizeBytes;
        private String project;
        private Long repositoryCount;
        private Long tagCount;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Best-effort sum of manifest sizes (<code>config + layers</code>) across this project's
         * tags, in bytes. **Approximate** — see [<code>byte_usage_pending</code>
         * ](RegistryUsageResponse::byte_usage_pending).
         *
         * @param approximateSizeBytes the value
         * @return this builder
         */
        public Builder approximateSizeBytes(Long approximateSizeBytes) {
            this.approximateSizeBytes = approximateSizeBytes;
            return this;
        }

        /**
         * The <code>&lt;project-name&gt;</code> segment.
         *
         * @param project the value
         * @return this builder
         */
        public Builder project(String project) {
            this.project = project;
            return this;
        }

        /**
         * Number of repositories under this project (the caller can pull from).
         *
         * @param repositoryCount the value
         * @return this builder
         */
        public Builder repositoryCount(Long repositoryCount) {
            this.repositoryCount = repositoryCount;
            return this;
        }

        /**
         * Total number of tags across this project's repositories.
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
         * The {@code RegistryProjectUsageResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RegistryProjectUsageResponse build() {
            Utils.checkRequired(approximateSizeBytes, "approximate_size_bytes");
            Utils.checkRequired(project, "project");
            Utils.checkRequired(repositoryCount, "repository_count");
            Utils.checkRequired(tagCount, "tag_count");
            return new RegistryProjectUsageResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code RegistryProjectUsageResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RegistryProjectUsageResponse fromJson(String json) {
        return Utils.parse(json, RegistryProjectUsageResponse.class);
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
