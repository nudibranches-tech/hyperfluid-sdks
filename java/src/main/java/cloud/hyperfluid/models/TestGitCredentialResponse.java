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
public final class TestGitCredentialResponse {
    @JsonProperty("error")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ImageSourceError> error = JsonField.missing();

    @JsonProperty("ok")
    private Boolean ok;

    @JsonProperty("repository_count")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> repositoryCount = JsonField.missing();

    @JsonProperty("truncated")
    private Boolean truncated;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private TestGitCredentialResponse() {}

    private TestGitCredentialResponse(Builder builder) {
        this.error = builder.error;
        this.ok = builder.ok;
        this.repositoryCount = builder.repositoryCount;
        this.truncated = builder.truncated;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code TestGitCredentialResponse}.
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
        builder.error = error;
        builder.ok = ok;
        builder.repositoryCount = repositoryCount;
        builder.truncated = truncated;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code error} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ImageSourceError> error() {
        return error.asOptional();
    }

    /**
     * The {@code ok} property.
     *
     * @return the value, never null
     */
    public Boolean ok() {
        return Utils.required(ok, "ok");
    }

    /**
     * Repositories the token can read.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> repositoryCount() {
        return repositoryCount.asOptional();
    }

    /**
     * More repositories exist than were counted.
     *
     * @return the value, never null
     */
    public Boolean truncated() {
        return Utils.required(truncated, "truncated");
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
        TestGitCredentialResponse that = (TestGitCredentialResponse) o;
        return Objects.equals(error, that.error)
                && Objects.equals(ok, that.ok)
                && Objects.equals(repositoryCount, that.repositoryCount)
                && Objects.equals(truncated, that.truncated)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(error, ok, repositoryCount, truncated, additionalProperties);
    }

    @Override
    public String toString() {
        return "TestGitCredentialResponse{"
                + "error="
                + error
                + ", ok="
                + ok
                + ", repositoryCount="
                + repositoryCount
                + ", truncated="
                + truncated
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link TestGitCredentialResponse}. */
    public static final class Builder {
        private JsonField<ImageSourceError> error = JsonField.missing();
        private Boolean ok;
        private JsonField<Long> repositoryCount = JsonField.missing();
        private Boolean truncated;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code error} property.
         *
         * @param error the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder error(ImageSourceError error) {
            this.error = JsonField.ofNullable(error);
            return this;
        }

        /**
         * The {@code ok} property.
         *
         * @param ok the value
         * @return this builder
         */
        public Builder ok(Boolean ok) {
            this.ok = ok;
            return this;
        }

        /**
         * Repositories the token can read.
         *
         * @param repositoryCount the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder repositoryCount(Long repositoryCount) {
            this.repositoryCount = JsonField.ofNullable(repositoryCount);
            return this;
        }

        /**
         * More repositories exist than were counted.
         *
         * @param truncated the value
         * @return this builder
         */
        public Builder truncated(Boolean truncated) {
            this.truncated = truncated;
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
         * The {@code TestGitCredentialResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public TestGitCredentialResponse build() {
            Utils.checkRequired(ok, "ok");
            Utils.checkRequired(truncated, "truncated");
            return new TestGitCredentialResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code TestGitCredentialResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static TestGitCredentialResponse fromJson(String json) {
        return Utils.parse(json, TestGitCredentialResponse.class);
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
