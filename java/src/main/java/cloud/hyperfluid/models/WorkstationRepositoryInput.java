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
 * A repository to clone into a workstation. Used both at create time (for the additional
 * repositories) and by the add-a-repository endpoint.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class WorkstationRepositoryInput {
    @JsonProperty("provider")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> provider = JsonField.missing();

    @JsonProperty("repo_ref")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> repoRef = JsonField.missing();

    @JsonProperty("url")
    private String url;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private WorkstationRepositoryInput() {}

    private WorkstationRepositoryInput(Builder builder) {
        this.provider = builder.provider;
        this.repoRef = builder.repoRef;
        this.url = builder.url;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code WorkstationRepositoryInput}.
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
        builder.provider = provider;
        builder.repoRef = repoRef;
        builder.url = url;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * SCM provider: <code>github</code>, <code>gitlab</code> or <code>forgejo</code>. Must match
     * the workstation's primary provider — the in-pod git credential helper is host-blind, so a
     * single token has to work for every repository. With <code>gitlab</code> that means the same
     * instance too, self-managed or not.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> provider() {
        return provider.asOptional();
    }

    /**
     * Branch/tag to check out. Defaults to <code>main</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> repoRef() {
        return repoRef.asOptional();
    }

    /**
     * http(s) clone URL.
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
        WorkstationRepositoryInput that = (WorkstationRepositoryInput) o;
        return Objects.equals(provider, that.provider)
                && Objects.equals(repoRef, that.repoRef)
                && Objects.equals(url, that.url)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(provider, repoRef, url, additionalProperties);
    }

    @Override
    public String toString() {
        return "WorkstationRepositoryInput{"
                + "provider="
                + provider
                + ", repoRef="
                + repoRef
                + ", url="
                + url
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link WorkstationRepositoryInput}. */
    public static final class Builder {
        private JsonField<String> provider = JsonField.missing();
        private JsonField<String> repoRef = JsonField.missing();
        private String url;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * SCM provider: <code>github</code>, <code>gitlab</code> or <code>forgejo</code>. Must
         * match the workstation's primary provider — the in-pod git credential helper is
         * host-blind, so a single token has to work for every repository. With <code>gitlab</code>
         * that means the same instance too, self-managed or not.
         *
         * @param provider the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder provider(String provider) {
            this.provider = JsonField.ofNullable(provider);
            return this;
        }

        /**
         * Branch/tag to check out. Defaults to <code>main</code>.
         *
         * @param repoRef the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder repoRef(String repoRef) {
            this.repoRef = JsonField.ofNullable(repoRef);
            return this;
        }

        /**
         * http(s) clone URL.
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
         * The {@code WorkstationRepositoryInput}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public WorkstationRepositoryInput build() {
            Utils.checkRequired(url, "url");
            return new WorkstationRepositoryInput(this);
        }
    }

    /**
     * Parse {@code json} as {@code WorkstationRepositoryInput}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static WorkstationRepositoryInput fromJson(String json) {
        return Utils.parse(json, WorkstationRepositoryInput.class);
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
