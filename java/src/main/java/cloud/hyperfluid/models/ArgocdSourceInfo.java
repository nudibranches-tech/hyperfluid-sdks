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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ArgocdSourceInfo {
    @JsonProperty("chart")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> chart = JsonField.missing();

    @JsonProperty("kind")
    private ArgocdSourceKind kind;

    @JsonProperty("multi_source")
    private Boolean multiSource;

    @JsonProperty("original_revision")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> originalRevision = JsonField.missing();

    @JsonProperty("path")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> path = JsonField.missing();

    @JsonProperty("repo_url")
    private String repoUrl;

    @JsonProperty("synced_revision")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> syncedRevision = JsonField.missing();

    @JsonProperty("target_revision")
    private String targetRevision;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ArgocdSourceInfo() {}

    private ArgocdSourceInfo(Builder builder) {
        this.chart = builder.chart;
        this.kind = builder.kind;
        this.multiSource = builder.multiSource;
        this.originalRevision = builder.originalRevision;
        this.path = builder.path;
        this.repoUrl = builder.repoUrl;
        this.syncedRevision = builder.syncedRevision;
        this.targetRevision = builder.targetRevision;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ArgocdSourceInfo}.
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
        builder.chart = chart;
        builder.kind = kind;
        builder.multiSource = multiSource;
        builder.originalRevision = originalRevision;
        builder.path = path;
        builder.repoUrl = repoUrl;
        builder.syncedRevision = syncedRevision;
        builder.targetRevision = targetRevision;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code chart} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> chart() {
        return chart.asOptional();
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public ArgocdSourceKind kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The {@code multi_source} property.
     *
     * @return the value, never null
     */
    public Boolean multiSource() {
        return Utils.required(multiSource, "multi_source");
    }

    /**
     * The {@code original_revision} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> originalRevision() {
        return originalRevision.asOptional();
    }

    /**
     * The {@code path} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> path() {
        return path.asOptional();
    }

    /**
     * Without userinfo, query or fragment.
     *
     * @return the value, never null
     */
    public String repoUrl() {
        return Utils.required(repoUrl, "repo_url");
    }

    /**
     * The {@code synced_revision} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> syncedRevision() {
        return syncedRevision.asOptional();
    }

    /**
     * The {@code target_revision} property.
     *
     * @return the value, never null
     */
    public String targetRevision() {
        return Utils.required(targetRevision, "target_revision");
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
        ArgocdSourceInfo that = (ArgocdSourceInfo) o;
        return Objects.equals(chart, that.chart)
                && Objects.equals(kind, that.kind)
                && Objects.equals(multiSource, that.multiSource)
                && Objects.equals(originalRevision, that.originalRevision)
                && Objects.equals(path, that.path)
                && Objects.equals(repoUrl, that.repoUrl)
                && Objects.equals(syncedRevision, that.syncedRevision)
                && Objects.equals(targetRevision, that.targetRevision)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                chart,
                kind,
                multiSource,
                originalRevision,
                path,
                repoUrl,
                syncedRevision,
                targetRevision,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ArgocdSourceInfo{"
                + "chart="
                + chart
                + ", kind="
                + kind
                + ", multiSource="
                + multiSource
                + ", originalRevision="
                + originalRevision
                + ", path="
                + path
                + ", repoUrl="
                + repoUrl
                + ", syncedRevision="
                + syncedRevision
                + ", targetRevision="
                + targetRevision
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ArgocdSourceInfo}. */
    public static final class Builder {
        private JsonField<String> chart = JsonField.missing();
        private ArgocdSourceKind kind;
        private Boolean multiSource;
        private JsonField<String> originalRevision = JsonField.missing();
        private JsonField<String> path = JsonField.missing();
        private String repoUrl;
        private JsonField<String> syncedRevision = JsonField.missing();
        private String targetRevision;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code chart} property.
         *
         * @param chart the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder chart(String chart) {
            this.chart = JsonField.ofNullable(chart);
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(ArgocdSourceKind kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The {@code multi_source} property.
         *
         * @param multiSource the value
         * @return this builder
         */
        public Builder multiSource(Boolean multiSource) {
            this.multiSource = multiSource;
            return this;
        }

        /**
         * The {@code original_revision} property.
         *
         * @param originalRevision the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder originalRevision(String originalRevision) {
            this.originalRevision = JsonField.ofNullable(originalRevision);
            return this;
        }

        /**
         * The {@code path} property.
         *
         * @param path the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder path(String path) {
            this.path = JsonField.ofNullable(path);
            return this;
        }

        /**
         * Without userinfo, query or fragment.
         *
         * @param repoUrl the value
         * @return this builder
         */
        public Builder repoUrl(String repoUrl) {
            this.repoUrl = repoUrl;
            return this;
        }

        /**
         * The {@code synced_revision} property.
         *
         * @param syncedRevision the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder syncedRevision(String syncedRevision) {
            this.syncedRevision = JsonField.ofNullable(syncedRevision);
            return this;
        }

        /**
         * The {@code target_revision} property.
         *
         * @param targetRevision the value
         * @return this builder
         */
        public Builder targetRevision(String targetRevision) {
            this.targetRevision = targetRevision;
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
         * The {@code ArgocdSourceInfo}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ArgocdSourceInfo build() {
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(multiSource, "multi_source");
            Utils.checkRequired(repoUrl, "repo_url");
            Utils.checkRequired(targetRevision, "target_revision");
            return new ArgocdSourceInfo(this);
        }
    }

    /**
     * Parse {@code json} as {@code ArgocdSourceInfo}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ArgocdSourceInfo fromJson(String json) {
        return Utils.parse(json, ArgocdSourceInfo.class);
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
