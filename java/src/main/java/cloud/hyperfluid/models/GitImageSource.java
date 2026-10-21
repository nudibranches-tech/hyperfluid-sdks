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
 * A repository file (<code>hyperfluid.toml</code>) that declares the app's image.
 *
 * <p>Every optional field is a platform default when absent, resolved at reconcile and never
 * written into the spec.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class GitImageSource {
    @JsonProperty("baseUrl")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> baseUrl = JsonField.missing();

    @JsonProperty("container")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> container = JsonField.missing();

    @JsonProperty("credential")
    private SecretManagerRef credential;

    @JsonProperty("intervalSeconds")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> intervalSeconds = JsonField.missing();

    @JsonProperty("path")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> path = JsonField.missing();

    @JsonProperty("provider")
    private GitProvider provider;

    @JsonProperty("ref")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<GitRef> ref = JsonField.missing();

    @JsonProperty("repository")
    private String repository;

    @JsonProperty("syncPolicy")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<SyncPolicy> syncPolicy = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private GitImageSource() {}

    private GitImageSource(Builder builder) {
        this.baseUrl = builder.baseUrl;
        this.container = builder.container;
        this.credential = builder.credential;
        this.intervalSeconds = builder.intervalSeconds;
        this.path = builder.path;
        this.provider = builder.provider;
        this.ref = builder.ref;
        this.repository = builder.repository;
        this.syncPolicy = builder.syncPolicy;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code GitImageSource}.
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
        builder.baseUrl = baseUrl;
        builder.container = container;
        builder.credential = credential;
        builder.intervalSeconds = intervalSeconds;
        builder.path = path;
        builder.provider = provider;
        builder.ref = ref;
        builder.repository = repository;
        builder.syncPolicy = syncPolicy;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * API base URL of a self-hosted provider (GitHub Enterprise, self-managed GitLab, external
     * Forgejo). Absent means the provider's public host, or the organization's own Forgejo.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> baseUrl() {
        return baseUrl.asOptional();
    }

    /**
     * Key of the <code>[containers.&lt;key&gt;]</code> entry this app reads. Absent means the
     * ContainerApp's name.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> container() {
        return container.asOptional();
    }

    /**
     * The {@code credential} property.
     *
     * @return the value, never null
     */
    public SecretManagerRef credential() {
        return Utils.required(credential, "credential");
    }

    /**
     * Seconds between two checks, at least 300. Absent means 300.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> intervalSeconds() {
        return intervalSeconds.asOptional();
    }

    /**
     * Path of the file in the repository. Absent means <code>hyperfluid.toml</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> path() {
        return path.asOptional();
    }

    /**
     * The {@code provider} property.
     *
     * @return the value, never null
     */
    public GitProvider provider() {
        return Utils.required(provider, "provider");
    }

    /**
     * The {@code ref} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<GitRef> ref() {
        return ref.asOptional();
    }

    /**
     * Repository path on the provider, e.g. <code>acme/orders-api</code> (GitLab: the full group
     * path).
     *
     * @return the value, never null
     */
    public String repository() {
        return Utils.required(repository, "repository");
    }

    /**
     * The {@code syncPolicy} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<SyncPolicy> syncPolicy() {
        return syncPolicy.asOptional();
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
        GitImageSource that = (GitImageSource) o;
        return Objects.equals(baseUrl, that.baseUrl)
                && Objects.equals(container, that.container)
                && Objects.equals(credential, that.credential)
                && Objects.equals(intervalSeconds, that.intervalSeconds)
                && Objects.equals(path, that.path)
                && Objects.equals(provider, that.provider)
                && Objects.equals(ref, that.ref)
                && Objects.equals(repository, that.repository)
                && Objects.equals(syncPolicy, that.syncPolicy)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                baseUrl,
                container,
                credential,
                intervalSeconds,
                path,
                provider,
                ref,
                repository,
                syncPolicy,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "GitImageSource{"
                + "baseUrl="
                + baseUrl
                + ", container="
                + container
                + ", credential="
                + credential
                + ", intervalSeconds="
                + intervalSeconds
                + ", path="
                + path
                + ", provider="
                + provider
                + ", ref="
                + ref
                + ", repository="
                + repository
                + ", syncPolicy="
                + syncPolicy
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link GitImageSource}. */
    public static final class Builder {
        private JsonField<String> baseUrl = JsonField.missing();
        private JsonField<String> container = JsonField.missing();
        private SecretManagerRef credential;
        private JsonField<Integer> intervalSeconds = JsonField.missing();
        private JsonField<String> path = JsonField.missing();
        private GitProvider provider;
        private JsonField<GitRef> ref = JsonField.missing();
        private String repository;
        private JsonField<SyncPolicy> syncPolicy = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * API base URL of a self-hosted provider (GitHub Enterprise, self-managed GitLab, external
         * Forgejo). Absent means the provider's public host, or the organization's own Forgejo.
         *
         * @param baseUrl the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder baseUrl(String baseUrl) {
            this.baseUrl = JsonField.ofNullable(baseUrl);
            return this;
        }

        /**
         * Key of the <code>[containers.&lt;key&gt;]</code> entry this app reads. Absent means the
         * ContainerApp's name.
         *
         * @param container the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder container(String container) {
            this.container = JsonField.ofNullable(container);
            return this;
        }

        /**
         * The {@code credential} property.
         *
         * @param credential the value
         * @return this builder
         */
        public Builder credential(SecretManagerRef credential) {
            this.credential = credential;
            return this;
        }

        /**
         * Seconds between two checks, at least 300. Absent means 300.
         *
         * @param intervalSeconds the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder intervalSeconds(Integer intervalSeconds) {
            this.intervalSeconds = JsonField.ofNullable(intervalSeconds);
            return this;
        }

        /**
         * Path of the file in the repository. Absent means <code>hyperfluid.toml</code>.
         *
         * @param path the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder path(String path) {
            this.path = JsonField.ofNullable(path);
            return this;
        }

        /**
         * The {@code provider} property.
         *
         * @param provider the value
         * @return this builder
         */
        public Builder provider(GitProvider provider) {
            this.provider = provider;
            return this;
        }

        /**
         * The {@code ref} property.
         *
         * @param ref the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder ref(GitRef ref) {
            this.ref = JsonField.ofNullable(ref);
            return this;
        }

        /**
         * Repository path on the provider, e.g. <code>acme/orders-api</code> (GitLab: the full
         * group path).
         *
         * @param repository the value
         * @return this builder
         */
        public Builder repository(String repository) {
            this.repository = repository;
            return this;
        }

        /**
         * The {@code syncPolicy} property.
         *
         * @param syncPolicy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder syncPolicy(SyncPolicy syncPolicy) {
            this.syncPolicy = JsonField.ofNullable(syncPolicy);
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
         * The {@code GitImageSource}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public GitImageSource build() {
            Utils.checkRequired(credential, "credential");
            Utils.checkRequired(provider, "provider");
            Utils.checkRequired(repository, "repository");
            return new GitImageSource(this);
        }
    }

    /**
     * Parse {@code json} as {@code GitImageSource}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static GitImageSource fromJson(String json) {
        return Utils.parse(json, GitImageSource.class);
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
