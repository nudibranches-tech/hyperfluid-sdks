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
public final class CodePullRequestRequest {
    @JsonProperty("body")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> body = JsonField.missing();

    @JsonProperty("draft")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> draft = JsonField.missing();

    @JsonProperty("repository")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> repository = JsonField.missing();

    @JsonProperty("title")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> title = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CodePullRequestRequest() {}

    private CodePullRequestRequest(Builder builder) {
        this.body = builder.body;
        this.draft = builder.draft;
        this.repository = builder.repository;
        this.title = builder.title;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CodePullRequestRequest}.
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
        builder.body = body;
        builder.draft = draft;
        builder.repository = repository;
        builder.title = title;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code body} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> body() {
        return body.asOptional();
    }

    /**
     * Open it as a draft (GitHub draft; <code>Draft:</code> title on GitLab, <code>WIP:</code> on
     * Forgejo).
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> draft() {
        return draft.asOptional();
    }

    /**
     * The repository name; absent = the primary (first) one.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> repository() {
        return repository.asOptional();
    }

    /**
     * Defaults to the session title. Also the message of the commit that takes the uncommitted
     * work.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> title() {
        return title.asOptional();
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
        CodePullRequestRequest that = (CodePullRequestRequest) o;
        return Objects.equals(body, that.body)
                && Objects.equals(draft, that.draft)
                && Objects.equals(repository, that.repository)
                && Objects.equals(title, that.title)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(body, draft, repository, title, additionalProperties);
    }

    @Override
    public String toString() {
        return "CodePullRequestRequest{"
                + "body="
                + body
                + ", draft="
                + draft
                + ", repository="
                + repository
                + ", title="
                + title
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CodePullRequestRequest}. */
    public static final class Builder {
        private JsonField<String> body = JsonField.missing();
        private JsonField<Boolean> draft = JsonField.missing();
        private JsonField<String> repository = JsonField.missing();
        private JsonField<String> title = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code body} property.
         *
         * @param body the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder body(String body) {
            this.body = JsonField.ofNullable(body);
            return this;
        }

        /**
         * Open it as a draft (GitHub draft; <code>Draft:</code> title on GitLab, <code>WIP:</code>
         * on Forgejo).
         *
         * @param draft the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder draft(Boolean draft) {
            this.draft = JsonField.ofNullable(draft);
            return this;
        }

        /**
         * The repository name; absent = the primary (first) one.
         *
         * @param repository the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder repository(String repository) {
            this.repository = JsonField.ofNullable(repository);
            return this;
        }

        /**
         * Defaults to the session title. Also the message of the commit that takes the uncommitted
         * work.
         *
         * @param title the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder title(String title) {
            this.title = JsonField.ofNullable(title);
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
         * The {@code CodePullRequestRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CodePullRequestRequest build() {
            return new CodePullRequestRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code CodePullRequestRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CodePullRequestRequest fromJson(String json) {
        return Utils.parse(json, CodePullRequestRequest.class);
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
