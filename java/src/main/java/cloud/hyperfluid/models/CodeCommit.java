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

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * One commit, with who wrote it and for whom.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CodeCommit {
    @JsonProperty("additions")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> additions = JsonField.missing();

    @JsonProperty("author_email")
    private String authorEmail;

    @JsonProperty("author_name")
    private String authorName;

    @JsonProperty("authored_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> authoredAt = JsonField.missing();

    @JsonProperty("console_write")
    private Boolean consoleWrite;

    @JsonProperty("deletions")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> deletions = JsonField.missing();

    @JsonProperty("message")
    private String message;

    @JsonProperty("on_behalf_of")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> onBehalfOf = JsonField.missing();

    @JsonProperty("run_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> runId = JsonField.missing();

    @JsonProperty("sha")
    private String sha;

    @JsonProperty("subject")
    private String subject;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CodeCommit() {}

    private CodeCommit(Builder builder) {
        this.additions = builder.additions;
        this.authorEmail = builder.authorEmail;
        this.authorName = builder.authorName;
        this.authoredAt = builder.authoredAt;
        this.consoleWrite = builder.consoleWrite;
        this.deletions = builder.deletions;
        this.message = builder.message;
        this.onBehalfOf = builder.onBehalfOf;
        this.runId = builder.runId;
        this.sha = builder.sha;
        this.subject = builder.subject;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CodeCommit}.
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
        builder.additions = additions;
        builder.authorEmail = authorEmail;
        builder.authorName = authorName;
        builder.authoredAt = authoredAt;
        builder.consoleWrite = consoleWrite;
        builder.deletions = deletions;
        builder.message = message;
        builder.onBehalfOf = onBehalfOf;
        builder.runId = runId;
        builder.sha = sha;
        builder.subject = subject;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Lines it added and removed; <code>None</code> when the forge does not count them.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> additions() {
        return additions.asOptional();
    }

    /**
     * The {@code author_email} property.
     *
     * @return the value, never null
     */
    public String authorEmail() {
        return Utils.required(authorEmail, "author_email");
    }

    /**
     * Empty when the forge does not say.
     *
     * @return the value, never null
     */
    public String authorName() {
        return Utils.required(authorName, "author_name");
    }

    /**
     * The {@code authored_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> authoredAt() {
        return authoredAt.asOptional();
    }

    /**
     * The console wrote it for the person who is its author (a Spec edit, a merge of <code>main
     * </code>).
     *
     * @return the value, never null
     */
    public Boolean consoleWrite() {
        return Utils.required(consoleWrite, "console_write");
    }

    /**
     * The {@code deletions} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> deletions() {
        return deletions.asOptional();
    }

    /**
     * The {@code message} property.
     *
     * @return the value, never null
     */
    public String message() {
        return Utils.required(message, "message");
    }

    /**
     * The person a Builder run wrote it for, from its <code>On-Behalf-Of</code> trailer.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> onBehalfOf() {
        return onBehalfOf.asOptional();
    }

    /**
     * The Builder run that wrote it, from its <code>Yggdrasil-Run</code> trailer.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> runId() {
        return runId.asOptional();
    }

    /**
     * The {@code sha} property.
     *
     * @return the value, never null
     */
    public String sha() {
        return Utils.required(sha, "sha");
    }

    /**
     * The first line of the message.
     *
     * @return the value, never null
     */
    public String subject() {
        return Utils.required(subject, "subject");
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
        CodeCommit that = (CodeCommit) o;
        return Objects.equals(additions, that.additions)
                && Objects.equals(authorEmail, that.authorEmail)
                && Objects.equals(authorName, that.authorName)
                && Objects.equals(authoredAt, that.authoredAt)
                && Objects.equals(consoleWrite, that.consoleWrite)
                && Objects.equals(deletions, that.deletions)
                && Objects.equals(message, that.message)
                && Objects.equals(onBehalfOf, that.onBehalfOf)
                && Objects.equals(runId, that.runId)
                && Objects.equals(sha, that.sha)
                && Objects.equals(subject, that.subject)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                additions,
                authorEmail,
                authorName,
                authoredAt,
                consoleWrite,
                deletions,
                message,
                onBehalfOf,
                runId,
                sha,
                subject,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CodeCommit{"
                + "additions="
                + additions
                + ", authorEmail="
                + authorEmail
                + ", authorName="
                + authorName
                + ", authoredAt="
                + authoredAt
                + ", consoleWrite="
                + consoleWrite
                + ", deletions="
                + deletions
                + ", message="
                + message
                + ", onBehalfOf="
                + onBehalfOf
                + ", runId="
                + runId
                + ", sha="
                + sha
                + ", subject="
                + subject
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CodeCommit}. */
    public static final class Builder {
        private JsonField<Integer> additions = JsonField.missing();
        private String authorEmail;
        private String authorName;
        private JsonField<OffsetDateTime> authoredAt = JsonField.missing();
        private Boolean consoleWrite;
        private JsonField<Integer> deletions = JsonField.missing();
        private String message;
        private JsonField<String> onBehalfOf = JsonField.missing();
        private JsonField<UUID> runId = JsonField.missing();
        private String sha;
        private String subject;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Lines it added and removed; <code>None</code> when the forge does not count them.
         *
         * @param additions the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder additions(Integer additions) {
            this.additions = JsonField.ofNullable(additions);
            return this;
        }

        /**
         * The {@code author_email} property.
         *
         * @param authorEmail the value
         * @return this builder
         */
        public Builder authorEmail(String authorEmail) {
            this.authorEmail = authorEmail;
            return this;
        }

        /**
         * Empty when the forge does not say.
         *
         * @param authorName the value
         * @return this builder
         */
        public Builder authorName(String authorName) {
            this.authorName = authorName;
            return this;
        }

        /**
         * The {@code authored_at} property.
         *
         * @param authoredAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder authoredAt(OffsetDateTime authoredAt) {
            this.authoredAt = JsonField.ofNullable(authoredAt);
            return this;
        }

        /**
         * The console wrote it for the person who is its author (a Spec edit, a merge of <code>main
         * </code>).
         *
         * @param consoleWrite the value
         * @return this builder
         */
        public Builder consoleWrite(Boolean consoleWrite) {
            this.consoleWrite = consoleWrite;
            return this;
        }

        /**
         * The {@code deletions} property.
         *
         * @param deletions the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder deletions(Integer deletions) {
            this.deletions = JsonField.ofNullable(deletions);
            return this;
        }

        /**
         * The {@code message} property.
         *
         * @param message the value
         * @return this builder
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * The person a Builder run wrote it for, from its <code>On-Behalf-Of</code> trailer.
         *
         * @param onBehalfOf the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder onBehalfOf(String onBehalfOf) {
            this.onBehalfOf = JsonField.ofNullable(onBehalfOf);
            return this;
        }

        /**
         * The Builder run that wrote it, from its <code>Yggdrasil-Run</code> trailer.
         *
         * @param runId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder runId(UUID runId) {
            this.runId = JsonField.ofNullable(runId);
            return this;
        }

        /**
         * The {@code sha} property.
         *
         * @param sha the value
         * @return this builder
         */
        public Builder sha(String sha) {
            this.sha = sha;
            return this;
        }

        /**
         * The first line of the message.
         *
         * @param subject the value
         * @return this builder
         */
        public Builder subject(String subject) {
            this.subject = subject;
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
         * The {@code CodeCommit}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CodeCommit build() {
            Utils.checkRequired(authorEmail, "author_email");
            Utils.checkRequired(authorName, "author_name");
            Utils.checkRequired(consoleWrite, "console_write");
            Utils.checkRequired(message, "message");
            Utils.checkRequired(sha, "sha");
            Utils.checkRequired(subject, "subject");
            return new CodeCommit(this);
        }
    }

    /**
     * Parse {@code json} as {@code CodeCommit}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CodeCommit fromJson(String json) {
        return Utils.parse(json, CodeCommit.class);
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
