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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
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
public final class CreateCodeSessionRequest {
    @JsonProperty("agent")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> agent = JsonField.missing();

    @JsonProperty("effort")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> effort = JsonField.missing();

    @JsonProperty("handoff")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<CodeHandoffInput> handoff = JsonField.missing();

    @JsonProperty("model")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> model = JsonField.missing();

    @JsonProperty("permission_mode")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<CodePermissionModeDto> permissionMode = JsonField.missing();

    @JsonProperty("profile")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> profile = JsonField.missing();

    @JsonProperty("prompt")
    private String prompt;

    @JsonProperty("prompt_follows")
    private Boolean promptFollows;

    @JsonProperty("repositories")
    private List<CodeRepositoryInput> repositories;

    @JsonProperty("visibility")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<CodeVisibilityDto> visibility = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateCodeSessionRequest() {}

    private CreateCodeSessionRequest(Builder builder) {
        this.agent = builder.agent;
        this.effort = builder.effort;
        this.handoff = builder.handoff;
        this.model = builder.model;
        this.permissionMode = builder.permissionMode;
        this.profile = builder.profile;
        this.prompt = builder.prompt;
        this.promptFollows = builder.promptFollows;
        this.repositories = Utils.copyList(builder.repositories);
        this.visibility = builder.visibility;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateCodeSessionRequest}.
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
        builder.agent = agent;
        builder.effort = effort;
        builder.handoff = handoff;
        builder.model = model;
        builder.permissionMode = permissionMode;
        builder.profile = profile;
        builder.prompt = prompt;
        builder.promptFollows = promptFollows;
        builder.repositories = Utils.mutableList(repositories);
        builder.visibility = visibility;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * opencode agent (<code>build</code>, <code>plan</code>…).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> agent() {
        return agent.asOptional();
    }

    /**
     * One of the model's <code>efforts</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> effort() {
        return effort.asOptional();
    }

    /**
     * The {@code handoff} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<CodeHandoffInput> handoff() {
        return handoff.asOptional();
    }

    /**
     * <code>&lt;provider&gt;/&lt;model&gt;</code> from the models list.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> model() {
        return model.asOptional();
    }

    /**
     * The {@code permission_mode} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<CodePermissionModeDto> permissionMode() {
        return permissionMode.asOptional();
    }

    /**
     * Sandbox profile name; absent = the built-in Default.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> profile() {
        return profile.asOptional();
    }

    /**
     * The first prompt; it also names the session and its working branch. Empty with <code>handoff
     * </code>, which brings its own, or with <code>prompt_follows</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<String> prompt() {
        return Optional.ofNullable(prompt);
    }

    /**
     * The first prompt carries files, which can only be uploaded to a session that exists: <code>
     * prompt</code> still names the session, but is not queued or recorded here, and the caller
     * sends it (with the files' references) to the new session once they are uploaded.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> promptFollows() {
        return Optional.ofNullable(promptFollows);
    }

    /**
     * At most 10, on any hosts; empty = a scratch sandbox with an empty workspace. The first is the
     * primary one.
     *
     * @return the value, empty when unset
     */
    public Optional<List<CodeRepositoryInput>> repositories() {
        return Optional.ofNullable(repositories);
    }

    /**
     * The {@code visibility} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<CodeVisibilityDto> visibility() {
        return visibility.asOptional();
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
        CreateCodeSessionRequest that = (CreateCodeSessionRequest) o;
        return Objects.equals(agent, that.agent)
                && Objects.equals(effort, that.effort)
                && Objects.equals(handoff, that.handoff)
                && Objects.equals(model, that.model)
                && Objects.equals(permissionMode, that.permissionMode)
                && Objects.equals(profile, that.profile)
                && Objects.equals(prompt, that.prompt)
                && Objects.equals(promptFollows, that.promptFollows)
                && Objects.equals(repositories, that.repositories)
                && Objects.equals(visibility, that.visibility)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                agent,
                effort,
                handoff,
                model,
                permissionMode,
                profile,
                prompt,
                promptFollows,
                repositories,
                visibility,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateCodeSessionRequest{"
                + "agent="
                + agent
                + ", effort="
                + effort
                + ", handoff="
                + handoff
                + ", model="
                + model
                + ", permissionMode="
                + permissionMode
                + ", profile="
                + profile
                + ", prompt="
                + prompt
                + ", promptFollows="
                + promptFollows
                + ", repositories="
                + repositories
                + ", visibility="
                + visibility
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateCodeSessionRequest}. */
    public static final class Builder {
        private JsonField<String> agent = JsonField.missing();
        private JsonField<String> effort = JsonField.missing();
        private JsonField<CodeHandoffInput> handoff = JsonField.missing();
        private JsonField<String> model = JsonField.missing();
        private JsonField<CodePermissionModeDto> permissionMode = JsonField.missing();
        private JsonField<String> profile = JsonField.missing();
        private String prompt;
        private Boolean promptFollows;
        private List<CodeRepositoryInput> repositories;
        private JsonField<CodeVisibilityDto> visibility = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * opencode agent (<code>build</code>, <code>plan</code>…).
         *
         * @param agent the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder agent(String agent) {
            this.agent = JsonField.ofNullable(agent);
            return this;
        }

        /**
         * One of the model's <code>efforts</code>.
         *
         * @param effort the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder effort(String effort) {
            this.effort = JsonField.ofNullable(effort);
            return this;
        }

        /**
         * The {@code handoff} property.
         *
         * @param handoff the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder handoff(CodeHandoffInput handoff) {
            this.handoff = JsonField.ofNullable(handoff);
            return this;
        }

        /**
         * <code>&lt;provider&gt;/&lt;model&gt;</code> from the models list.
         *
         * @param model the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder model(String model) {
            this.model = JsonField.ofNullable(model);
            return this;
        }

        /**
         * The {@code permission_mode} property.
         *
         * @param permissionMode the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder permissionMode(CodePermissionModeDto permissionMode) {
            this.permissionMode = JsonField.ofNullable(permissionMode);
            return this;
        }

        /**
         * Sandbox profile name; absent = the built-in Default.
         *
         * @param profile the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder profile(String profile) {
            this.profile = JsonField.ofNullable(profile);
            return this;
        }

        /**
         * The first prompt; it also names the session and its working branch. Empty with <code>
         * handoff</code>, which brings its own, or with <code>prompt_follows</code>.
         *
         * @param prompt the value
         * @return this builder
         */
        public Builder prompt(String prompt) {
            this.prompt = prompt;
            return this;
        }

        /**
         * The first prompt carries files, which can only be uploaded to a session that exists:
         * <code>prompt</code> still names the session, but is not queued or recorded here, and the
         * caller sends it (with the files' references) to the new session once they are uploaded.
         *
         * @param promptFollows the value
         * @return this builder
         */
        public Builder promptFollows(Boolean promptFollows) {
            this.promptFollows = promptFollows;
            return this;
        }

        /**
         * At most 10, on any hosts; empty = a scratch sandbox with an empty workspace. The first is
         * the primary one.
         *
         * @param repositories the value
         * @return this builder
         */
        public Builder repositories(List<CodeRepositoryInput> repositories) {
            this.repositories = Utils.mutableList(repositories);
            return this;
        }

        /**
         * Adds an item to {@code repositories}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRepositoriesItem(CodeRepositoryInput item) {
            if (this.repositories == null) {
                this.repositories = new ArrayList<>();
            }
            this.repositories.add(item);
            return this;
        }

        /**
         * The {@code visibility} property.
         *
         * @param visibility the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder visibility(CodeVisibilityDto visibility) {
            this.visibility = JsonField.ofNullable(visibility);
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
         * The {@code CreateCodeSessionRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateCodeSessionRequest build() {
            return new CreateCodeSessionRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateCodeSessionRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateCodeSessionRequest fromJson(String json) {
        return Utils.parse(json, CreateCodeSessionRequest.class);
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
