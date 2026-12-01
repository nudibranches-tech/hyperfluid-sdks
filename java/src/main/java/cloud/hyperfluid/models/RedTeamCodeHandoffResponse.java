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
import java.util.UUID;

/**
 * The preview of a finding's hand-off to a new Code session: what the member reads before starting
 * it with <code>POST …/code/sessions</code> and <code>handoff: {run_id, finding_id}</code>, which
 * resolves the same fields server side into a <code>security_review</code> session. Its prompt
 * reaches the agent only if the agent asks before every write-class tool call.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RedTeamCodeHandoffResponse {
    @JsonProperty("finding_id")
    private UUID findingId;

    @JsonProperty("prompt")
    private String prompt;

    @JsonProperty("repository_provider")
    private String repositoryProvider;

    @JsonProperty("repository_url")
    private String repositoryUrl;

    @JsonProperty("run_id")
    private UUID runId;

    @JsonProperty("scm_secret_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> scmSecretId = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RedTeamCodeHandoffResponse() {}

    private RedTeamCodeHandoffResponse(Builder builder) {
        this.findingId = builder.findingId;
        this.prompt = builder.prompt;
        this.repositoryProvider = builder.repositoryProvider;
        this.repositoryUrl = builder.repositoryUrl;
        this.runId = builder.runId;
        this.scmSecretId = builder.scmSecretId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RedTeamCodeHandoffResponse}.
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
        builder.findingId = findingId;
        builder.prompt = prompt;
        builder.repositoryProvider = repositoryProvider;
        builder.repositoryUrl = repositoryUrl;
        builder.runId = runId;
        builder.scmSecretId = scmSecretId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code finding_id} property.
     *
     * @return the value, never null
     */
    public UUID findingId() {
        return Utils.required(findingId, "finding_id");
    }

    /**
     * Markdown, the audit's strings fenced as in the workstation hand-off.
     *
     * @return the value, never null
     */
    public String prompt() {
        return Utils.required(prompt, "prompt");
    }

    /**
     * <code>github</code>, <code>gitlab</code> or <code>forgejo</code>.
     *
     * @return the value, never null
     */
    public String repositoryProvider() {
        return Utils.required(repositoryProvider, "repository_provider");
    }

    /**
     * The {@code repository_url} property.
     *
     * @return the value, never null
     */
    public String repositoryUrl() {
        return Utils.required(repositoryUrl, "repository_url");
    }

    /**
     * The {@code run_id} property.
     *
     * @return the value, never null
     */
    public UUID runId() {
        return Utils.required(runId, "run_id");
    }

    /**
     * The repository's organization credential, when it has one.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> scmSecretId() {
        return scmSecretId.asOptional();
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
        RedTeamCodeHandoffResponse that = (RedTeamCodeHandoffResponse) o;
        return Objects.equals(findingId, that.findingId)
                && Objects.equals(prompt, that.prompt)
                && Objects.equals(repositoryProvider, that.repositoryProvider)
                && Objects.equals(repositoryUrl, that.repositoryUrl)
                && Objects.equals(runId, that.runId)
                && Objects.equals(scmSecretId, that.scmSecretId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                findingId,
                prompt,
                repositoryProvider,
                repositoryUrl,
                runId,
                scmSecretId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "RedTeamCodeHandoffResponse{"
                + "findingId="
                + findingId
                + ", prompt="
                + prompt
                + ", repositoryProvider="
                + repositoryProvider
                + ", repositoryUrl="
                + repositoryUrl
                + ", runId="
                + runId
                + ", scmSecretId="
                + scmSecretId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RedTeamCodeHandoffResponse}. */
    public static final class Builder {
        private UUID findingId;
        private String prompt;
        private String repositoryProvider;
        private String repositoryUrl;
        private UUID runId;
        private JsonField<UUID> scmSecretId = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code finding_id} property.
         *
         * @param findingId the value
         * @return this builder
         */
        public Builder findingId(UUID findingId) {
            this.findingId = findingId;
            return this;
        }

        /**
         * Markdown, the audit's strings fenced as in the workstation hand-off.
         *
         * @param prompt the value
         * @return this builder
         */
        public Builder prompt(String prompt) {
            this.prompt = prompt;
            return this;
        }

        /**
         * <code>github</code>, <code>gitlab</code> or <code>forgejo</code>.
         *
         * @param repositoryProvider the value
         * @return this builder
         */
        public Builder repositoryProvider(String repositoryProvider) {
            this.repositoryProvider = repositoryProvider;
            return this;
        }

        /**
         * The {@code repository_url} property.
         *
         * @param repositoryUrl the value
         * @return this builder
         */
        public Builder repositoryUrl(String repositoryUrl) {
            this.repositoryUrl = repositoryUrl;
            return this;
        }

        /**
         * The {@code run_id} property.
         *
         * @param runId the value
         * @return this builder
         */
        public Builder runId(UUID runId) {
            this.runId = runId;
            return this;
        }

        /**
         * The repository's organization credential, when it has one.
         *
         * @param scmSecretId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder scmSecretId(UUID scmSecretId) {
            this.scmSecretId = JsonField.ofNullable(scmSecretId);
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
         * The {@code RedTeamCodeHandoffResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RedTeamCodeHandoffResponse build() {
            Utils.checkRequired(findingId, "finding_id");
            Utils.checkRequired(prompt, "prompt");
            Utils.checkRequired(repositoryProvider, "repository_provider");
            Utils.checkRequired(repositoryUrl, "repository_url");
            Utils.checkRequired(runId, "run_id");
            return new RedTeamCodeHandoffResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code RedTeamCodeHandoffResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RedTeamCodeHandoffResponse fromJson(String json) {
        return Utils.parse(json, RedTeamCodeHandoffResponse.class);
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
