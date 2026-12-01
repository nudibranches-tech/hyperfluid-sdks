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
 * One repository of a session, cloned into <code>/workspace/&lt;name&gt;</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CodeRepositoryDto {
    @JsonProperty("base_ref")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> baseRef = JsonField.missing();

    @JsonProperty("branch")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> branch = JsonField.missing();

    @JsonProperty("cloned")
    private Boolean cloned;

    @JsonProperty("credential")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<CodeSecretRefDto> credential = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("provider")
    private CodeRepositoryProviderDto provider;

    @JsonProperty("pull_request_title")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> pullRequestTitle = JsonField.missing();

    @JsonProperty("pull_request_url")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> pullRequestUrl = JsonField.missing();

    @JsonProperty("url")
    private String url;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CodeRepositoryDto() {}

    private CodeRepositoryDto(Builder builder) {
        this.baseRef = builder.baseRef;
        this.branch = builder.branch;
        this.cloned = builder.cloned;
        this.credential = builder.credential;
        this.name = builder.name;
        this.provider = builder.provider;
        this.pullRequestTitle = builder.pullRequestTitle;
        this.pullRequestUrl = builder.pullRequestUrl;
        this.url = builder.url;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CodeRepositoryDto}.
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
        builder.baseRef = baseRef;
        builder.branch = branch;
        builder.cloned = cloned;
        builder.credential = credential;
        builder.name = name;
        builder.provider = provider;
        builder.pullRequestTitle = pullRequestTitle;
        builder.pullRequestUrl = pullRequestUrl;
        builder.url = url;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code base_ref} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> baseRef() {
        return baseRef.asOptional();
    }

    /**
     * The working branch; absent until the operator generated it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> branch() {
        return branch.asOptional();
    }

    /**
     * The sandbox reported the clone on its working branch.
     *
     * @return the value, never null
     */
    public Boolean cloned() {
        return Utils.required(cloned, "cloned");
    }

    /**
     * The {@code credential} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<CodeSecretRefDto> credential() {
        return credential.asOptional();
    }

    /**
     * The clone directory and the key of the per-repository routes.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code provider} property.
     *
     * @return the value, never null
     */
    public CodeRepositoryProviderDto provider() {
        return Utils.required(provider, "provider");
    }

    /**
     * Its title, when the agent or the console recorded one.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> pullRequestTitle() {
        return pullRequestTitle.asOptional();
    }

    /**
     * The last pull request opened from its working branch.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> pullRequestUrl() {
        return pullRequestUrl.asOptional();
    }

    /**
     * The {@code url} property.
     *
     * @return the value, never null
     */
    public String url() {
        return Utils.required(url, "url");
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
        CodeRepositoryDto that = (CodeRepositoryDto) o;
        return Objects.equals(baseRef, that.baseRef)
                && Objects.equals(branch, that.branch)
                && Objects.equals(cloned, that.cloned)
                && Objects.equals(credential, that.credential)
                && Objects.equals(name, that.name)
                && Objects.equals(provider, that.provider)
                && Objects.equals(pullRequestTitle, that.pullRequestTitle)
                && Objects.equals(pullRequestUrl, that.pullRequestUrl)
                && Objects.equals(url, that.url)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                baseRef,
                branch,
                cloned,
                credential,
                name,
                provider,
                pullRequestTitle,
                pullRequestUrl,
                url,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CodeRepositoryDto{"
                + "baseRef="
                + baseRef
                + ", branch="
                + branch
                + ", cloned="
                + cloned
                + ", credential="
                + credential
                + ", name="
                + name
                + ", provider="
                + provider
                + ", pullRequestTitle="
                + pullRequestTitle
                + ", pullRequestUrl="
                + pullRequestUrl
                + ", url="
                + url
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CodeRepositoryDto}. */
    public static final class Builder {
        private JsonField<String> baseRef = JsonField.missing();
        private JsonField<String> branch = JsonField.missing();
        private Boolean cloned;
        private JsonField<CodeSecretRefDto> credential = JsonField.missing();
        private String name;
        private CodeRepositoryProviderDto provider;
        private JsonField<String> pullRequestTitle = JsonField.missing();
        private JsonField<String> pullRequestUrl = JsonField.missing();
        private String url;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code base_ref} property.
         *
         * @param baseRef the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder baseRef(String baseRef) {
            this.baseRef = JsonField.ofNullable(baseRef);
            return this;
        }

        /**
         * The working branch; absent until the operator generated it.
         *
         * @param branch the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder branch(String branch) {
            this.branch = JsonField.ofNullable(branch);
            return this;
        }

        /**
         * The sandbox reported the clone on its working branch.
         *
         * @param cloned the value
         * @return this builder
         */
        public Builder cloned(Boolean cloned) {
            this.cloned = cloned;
            return this;
        }

        /**
         * The {@code credential} property.
         *
         * @param credential the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder credential(CodeSecretRefDto credential) {
            this.credential = JsonField.ofNullable(credential);
            return this;
        }

        /**
         * The clone directory and the key of the per-repository routes.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code provider} property.
         *
         * @param provider the value
         * @return this builder
         */
        public Builder provider(CodeRepositoryProviderDto provider) {
            this.provider = provider;
            return this;
        }

        /**
         * Its title, when the agent or the console recorded one.
         *
         * @param pullRequestTitle the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder pullRequestTitle(String pullRequestTitle) {
            this.pullRequestTitle = JsonField.ofNullable(pullRequestTitle);
            return this;
        }

        /**
         * The last pull request opened from its working branch.
         *
         * @param pullRequestUrl the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder pullRequestUrl(String pullRequestUrl) {
            this.pullRequestUrl = JsonField.ofNullable(pullRequestUrl);
            return this;
        }

        /**
         * The {@code url} property.
         *
         * @param url the value
         * @return this builder
         */
        public Builder url(String url) {
            this.url = url;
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
         * The {@code CodeRepositoryDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CodeRepositoryDto build() {
            Utils.checkRequired(cloned, "cloned");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(provider, "provider");
            Utils.checkRequired(url, "url");
            return new CodeRepositoryDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code CodeRepositoryDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CodeRepositoryDto fromJson(String json) {
        return Utils.parse(json, CodeRepositoryDto.class);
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
