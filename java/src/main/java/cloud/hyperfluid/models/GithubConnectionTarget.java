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
 * One place a stored <code>GithubConnection</code> can register a runner pool, as GitHub itself
 * reports it.
 *
 * <p>This is what makes the pool-create form self-filling: <code>login</code> is the value <code>
 * scope</code> needs, and <code>installation_id</code> is the number the user used to copy out of
 * an installation settings URL by hand.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class GithubConnectionTarget {
    @JsonProperty("can_manage_runners")
    private Boolean canManageRunners;

    @JsonProperty("installation_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> installationId = JsonField.missing();

    @JsonProperty("kind")
    private GithubConnectionTargetKind kind;

    @JsonProperty("login")
    private String login;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private GithubConnectionTarget() {}

    private GithubConnectionTarget(Builder builder) {
        this.canManageRunners = builder.canManageRunners;
        this.installationId = builder.installationId;
        this.kind = builder.kind;
        this.login = builder.login;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code GithubConnectionTarget}.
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
        builder.canManageRunners = canManageRunners;
        builder.installationId = installationId;
        builder.kind = kind;
        builder.login = login;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Whether the credential really carries runner-management rights here.
     *
     * <p>For an App, derived from the installation's permissions (<code>
     * organization_self_hosted_runners: write</code>, or the broader <code>administration: write
     * </code>) — a <code>false</code> here is why a pool would otherwise come up and then fail to
     * register. For a PAT this is <code>true</code> by assumption: GitHub does not report a token's
     * scopes on these endpoints.
     *
     * @return the value, never null
     */
    public Boolean canManageRunners() {
        return Utils.required(canManageRunners, "can_manage_runners");
    }

    /**
     * The App installation id backing this target. Always set for a <code>github_app</code>
     * connection (and always the one the connection is pinned to); always <code>null</code> for a
     * <code>pat</code> connection, which has no installation.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> installationId() {
        return installationId.asOptional();
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public GithubConnectionTargetKind kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * Organization or user login, e.g. <code>nudibranches-tech</code>. Validated against the GitHub
     * login character set before being echoed.
     *
     * @return the value, never null
     */
    public String login() {
        return Utils.required(login, "login");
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
        GithubConnectionTarget that = (GithubConnectionTarget) o;
        return Objects.equals(canManageRunners, that.canManageRunners)
                && Objects.equals(installationId, that.installationId)
                && Objects.equals(kind, that.kind)
                && Objects.equals(login, that.login)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(canManageRunners, installationId, kind, login, additionalProperties);
    }

    @Override
    public String toString() {
        return "GithubConnectionTarget{"
                + "canManageRunners="
                + canManageRunners
                + ", installationId="
                + installationId
                + ", kind="
                + kind
                + ", login="
                + login
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link GithubConnectionTarget}. */
    public static final class Builder {
        private Boolean canManageRunners;
        private JsonField<Long> installationId = JsonField.missing();
        private GithubConnectionTargetKind kind;
        private String login;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Whether the credential really carries runner-management rights here.
         *
         * <p>For an App, derived from the installation's permissions (<code>
         * organization_self_hosted_runners: write</code>, or the broader <code>
         * administration: write</code>) — a <code>false</code> here is why a pool would otherwise
         * come up and then fail to register. For a PAT this is <code>true</code> by assumption:
         * GitHub does not report a token's scopes on these endpoints.
         *
         * @param canManageRunners the value
         * @return this builder
         */
        public Builder canManageRunners(Boolean canManageRunners) {
            this.canManageRunners = canManageRunners;
            return this;
        }

        /**
         * The App installation id backing this target. Always set for a <code>github_app</code>
         * connection (and always the one the connection is pinned to); always <code>null</code> for
         * a <code>pat</code> connection, which has no installation.
         *
         * @param installationId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder installationId(Long installationId) {
            this.installationId = JsonField.ofNullable(installationId);
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(GithubConnectionTargetKind kind) {
            this.kind = kind;
            return this;
        }

        /**
         * Organization or user login, e.g. <code>nudibranches-tech</code>. Validated against the
         * GitHub login character set before being echoed.
         *
         * @param login the value
         * @return this builder
         */
        public Builder login(String login) {
            this.login = login;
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
         * The {@code GithubConnectionTarget}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public GithubConnectionTarget build() {
            Utils.checkRequired(canManageRunners, "can_manage_runners");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(login, "login");
            return new GithubConnectionTarget(this);
        }
    }

    /**
     * Parse {@code json} as {@code GithubConnectionTarget}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static GithubConnectionTarget fromJson(String json) {
        return Utils.parse(json, GithubConnectionTarget.class);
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
