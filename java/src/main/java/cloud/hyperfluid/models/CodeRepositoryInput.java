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
public final class CodeRepositoryInput {
    @JsonProperty("base_ref")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> baseRef = JsonField.missing();

    @JsonProperty("branch")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> branch = JsonField.missing();

    @JsonProperty("credential")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<CodeSecretRefDto> credential = JsonField.missing();

    @JsonProperty("name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> name = JsonField.missing();

    @JsonProperty("provider")
    private CodeRepositoryProviderDto provider;

    @JsonProperty("url")
    private String url;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CodeRepositoryInput() {}

    private CodeRepositoryInput(Builder builder) {
        this.baseRef = builder.baseRef;
        this.branch = builder.branch;
        this.credential = builder.credential;
        this.name = builder.name;
        this.provider = builder.provider;
        this.url = builder.url;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CodeRepositoryInput}.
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
        builder.credential = credential;
        builder.name = name;
        builder.provider = provider;
        builder.url = url;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Branch to start from; absent = the remote default.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> baseRef() {
        return baseRef.asOptional();
    }

    /**
     * The working branch, created from <code>base_ref</code> when it does not exist yet; absent = a
     * branch the operator generates. A git ref: letters, digits, <code>.</code>, <code>_</code>,
     * <code>-</code> and <code>/</code>, at most 255 characters, not starting with <code>-</code>,
     * not holding <code>..</code>, not ending in <code>.lock</code> or <code>/</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> branch() {
        return branch.asOptional();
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
     * The clone directory, a DNS label unique in the session; absent = derived from the URL's last
     * segment.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> name() {
        return name.asOptional();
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
        CodeRepositoryInput that = (CodeRepositoryInput) o;
        return Objects.equals(baseRef, that.baseRef)
                && Objects.equals(branch, that.branch)
                && Objects.equals(credential, that.credential)
                && Objects.equals(name, that.name)
                && Objects.equals(provider, that.provider)
                && Objects.equals(url, that.url)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(baseRef, branch, credential, name, provider, url, additionalProperties);
    }

    @Override
    public String toString() {
        return "CodeRepositoryInput{"
                + "baseRef="
                + baseRef
                + ", branch="
                + branch
                + ", credential="
                + credential
                + ", name="
                + name
                + ", provider="
                + provider
                + ", url="
                + url
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CodeRepositoryInput}. */
    public static final class Builder {
        private JsonField<String> baseRef = JsonField.missing();
        private JsonField<String> branch = JsonField.missing();
        private JsonField<CodeSecretRefDto> credential = JsonField.missing();
        private JsonField<String> name = JsonField.missing();
        private CodeRepositoryProviderDto provider;
        private String url;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Branch to start from; absent = the remote default.
         *
         * @param baseRef the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder baseRef(String baseRef) {
            this.baseRef = JsonField.ofNullable(baseRef);
            return this;
        }

        /**
         * The working branch, created from <code>base_ref</code> when it does not exist yet; absent
         * = a branch the operator generates. A git ref: letters, digits, <code>.</code>, <code>_
         * </code>, <code>-</code> and <code>/</code>, at most 255 characters, not starting with
         * <code>-</code>, not holding <code>..</code>, not ending in <code>.lock</code> or <code>/
         * </code>.
         *
         * @param branch the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder branch(String branch) {
            this.branch = JsonField.ofNullable(branch);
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
         * The clone directory, a DNS label unique in the session; absent = derived from the URL's
         * last segment.
         *
         * @param name the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder name(String name) {
            this.name = JsonField.ofNullable(name);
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
         * The {@code CodeRepositoryInput}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CodeRepositoryInput build() {
            Utils.checkRequired(provider, "provider");
            Utils.checkRequired(url, "url");
            return new CodeRepositoryInput(this);
        }
    }

    /**
     * Parse {@code json} as {@code CodeRepositoryInput}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CodeRepositoryInput fromJson(String json) {
        return Utils.parse(json, CodeRepositoryInput.class);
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
