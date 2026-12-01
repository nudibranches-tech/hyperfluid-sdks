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
 * A fork carries the source's conversation and repository list, nothing else: its workspace is a
 * fresh one, each repository cloned on a new working branch with the forker's own credentials,
 * under the forker's own profile.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ForkCodeSessionRequest {
    @JsonProperty("agent")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> agent = JsonField.missing();

    @JsonProperty("credentials")
    private Map<String, CodeSecretRefDto> credentials;

    @JsonProperty("effort")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> effort = JsonField.missing();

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
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> prompt = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ForkCodeSessionRequest() {}

    private ForkCodeSessionRequest(Builder builder) {
        this.agent = builder.agent;
        this.credentials = Utils.copyMap(builder.credentials);
        this.effort = builder.effort;
        this.model = builder.model;
        this.permissionMode = builder.permissionMode;
        this.profile = builder.profile;
        this.prompt = builder.prompt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ForkCodeSessionRequest}.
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
        builder.credentials = Utils.mutableMap(credentials);
        builder.effort = effort;
        builder.model = model;
        builder.permissionMode = permissionMode;
        builder.profile = profile;
        builder.prompt = prompt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code agent} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> agent() {
        return agent.asOptional();
    }

    /**
     * Your own credential per repository name. Required for each credentialed repository of another
     * member's session (theirs never follows the fork) unless it is on the in-cluster forge; the
     * owner's fork keeps the source's.
     *
     * @return the value, empty when unset
     */
    public Optional<Map<String, CodeSecretRefDto>> credentials() {
        return Optional.ofNullable(credentials);
    }

    /**
     * The {@code effort} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> effort() {
        return effort.asOptional();
    }

    /**
     * The {@code model} property.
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
     * Sandbox profile name, one the caller may use; absent = the built-in Default, never the
     * source's.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> profile() {
        return profile.asOptional();
    }

    /**
     * Optional first prompt of the fork, queued until it is ready.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> prompt() {
        return prompt.asOptional();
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
        ForkCodeSessionRequest that = (ForkCodeSessionRequest) o;
        return Objects.equals(agent, that.agent)
                && Objects.equals(credentials, that.credentials)
                && Objects.equals(effort, that.effort)
                && Objects.equals(model, that.model)
                && Objects.equals(permissionMode, that.permissionMode)
                && Objects.equals(profile, that.profile)
                && Objects.equals(prompt, that.prompt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                agent,
                credentials,
                effort,
                model,
                permissionMode,
                profile,
                prompt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ForkCodeSessionRequest{"
                + "agent="
                + agent
                + ", credentials="
                + credentials
                + ", effort="
                + effort
                + ", model="
                + model
                + ", permissionMode="
                + permissionMode
                + ", profile="
                + profile
                + ", prompt="
                + prompt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ForkCodeSessionRequest}. */
    public static final class Builder {
        private JsonField<String> agent = JsonField.missing();
        private Map<String, CodeSecretRefDto> credentials;
        private JsonField<String> effort = JsonField.missing();
        private JsonField<String> model = JsonField.missing();
        private JsonField<CodePermissionModeDto> permissionMode = JsonField.missing();
        private JsonField<String> profile = JsonField.missing();
        private JsonField<String> prompt = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code agent} property.
         *
         * @param agent the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder agent(String agent) {
            this.agent = JsonField.ofNullable(agent);
            return this;
        }

        /**
         * Your own credential per repository name. Required for each credentialed repository of
         * another member's session (theirs never follows the fork) unless it is on the in-cluster
         * forge; the owner's fork keeps the source's.
         *
         * @param credentials the value
         * @return this builder
         */
        public Builder credentials(Map<String, CodeSecretRefDto> credentials) {
            this.credentials = Utils.mutableMap(credentials);
            return this;
        }

        /**
         * Puts an entry in {@code credentials}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putCredentialsItem(String key, CodeSecretRefDto item) {
            if (this.credentials == null) {
                this.credentials = new LinkedHashMap<>();
            }
            this.credentials.put(key, item);
            return this;
        }

        /**
         * The {@code effort} property.
         *
         * @param effort the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder effort(String effort) {
            this.effort = JsonField.ofNullable(effort);
            return this;
        }

        /**
         * The {@code model} property.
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
         * Sandbox profile name, one the caller may use; absent = the built-in Default, never the
         * source's.
         *
         * @param profile the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder profile(String profile) {
            this.profile = JsonField.ofNullable(profile);
            return this;
        }

        /**
         * Optional first prompt of the fork, queued until it is ready.
         *
         * @param prompt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder prompt(String prompt) {
            this.prompt = JsonField.ofNullable(prompt);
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
         * The {@code ForkCodeSessionRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ForkCodeSessionRequest build() {
            return new ForkCodeSessionRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code ForkCodeSessionRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ForkCodeSessionRequest fromJson(String json) {
        return Utils.parse(json, ForkCodeSessionRequest.class);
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
