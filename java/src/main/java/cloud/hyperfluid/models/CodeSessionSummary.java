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
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * One row of the sessions rail.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CodeSessionSummary {
    @JsonProperty("access")
    private CodeSessionAccessDto access;

    @JsonProperty("activity")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<CodeSessionActivityDto> activity = JsonField.missing();

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("environment")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<CodeSessionEnvironmentDto> environment = JsonField.missing();

    @JsonProperty("expires_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> expiresAt = JsonField.missing();

    @JsonProperty("forked_from")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> forkedFrom = JsonField.missing();

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("is_owner")
    private Boolean isOwner;

    @JsonProperty("last_activity_at")
    private OffsetDateTime lastActivityAt;

    @JsonProperty("name")
    private String name;

    @JsonProperty("owner")
    private CodeOwnerDto owner;

    @JsonProperty("permission_mode")
    private CodePermissionModeDto permissionMode;

    @JsonProperty("phase")
    private CodeSessionPhaseDto phase;

    @JsonProperty("profile")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> profile = JsonField.missing();

    @JsonProperty("purpose")
    private CodeSessionPurposeDto purpose;

    @JsonProperty("repositories")
    private List<CodeRepositoryDto> repositories;

    @JsonProperty("suspended")
    private Boolean suspended;

    @JsonProperty("suspended_reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> suspendedReason = JsonField.missing();

    @JsonProperty("title")
    private String title;

    @JsonProperty("title_source")
    private CodeTitleSourceDto titleSource;

    @JsonProperty("unregistered")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<CodeUnregisteredDto> unregistered = JsonField.missing();

    @JsonProperty("visibility")
    private CodeVisibilityDto visibility;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CodeSessionSummary() {}

    private CodeSessionSummary(Builder builder) {
        this.access = builder.access;
        this.activity = builder.activity;
        this.createdAt = builder.createdAt;
        this.environment = builder.environment;
        this.expiresAt = builder.expiresAt;
        this.forkedFrom = builder.forkedFrom;
        this.id = builder.id;
        this.isOwner = builder.isOwner;
        this.lastActivityAt = builder.lastActivityAt;
        this.name = builder.name;
        this.owner = builder.owner;
        this.permissionMode = builder.permissionMode;
        this.phase = builder.phase;
        this.profile = builder.profile;
        this.purpose = builder.purpose;
        this.repositories = Utils.copyList(builder.repositories);
        this.suspended = builder.suspended;
        this.suspendedReason = builder.suspendedReason;
        this.title = builder.title;
        this.titleSource = builder.titleSource;
        this.unregistered = builder.unregistered;
        this.visibility = builder.visibility;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CodeSessionSummary}.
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
        builder.access = access;
        builder.activity = activity;
        builder.createdAt = createdAt;
        builder.environment = environment;
        builder.expiresAt = expiresAt;
        builder.forkedFrom = forkedFrom;
        builder.id = id;
        builder.isOwner = isOwner;
        builder.lastActivityAt = lastActivityAt;
        builder.name = name;
        builder.owner = owner;
        builder.permissionMode = permissionMode;
        builder.phase = phase;
        builder.profile = profile;
        builder.purpose = purpose;
        builder.repositories = Utils.mutableList(repositories);
        builder.suspended = suspended;
        builder.suspendedReason = suspendedReason;
        builder.title = title;
        builder.titleSource = titleSource;
        builder.unregistered = unregistered;
        builder.visibility = visibility;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code access} property.
     *
     * @return the value, never null
     */
    public CodeSessionAccessDto access() {
        return Utils.required(access, "access");
    }

    /**
     * The {@code activity} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<CodeSessionActivityDto> activity() {
        return activity.asOptional();
    }

    /**
     * The {@code created_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
    }

    /**
     * The {@code environment} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<CodeSessionEnvironmentDto> environment() {
        return environment.asOptional();
    }

    /**
     * When the organization's retention rule deletes the session if nothing happens in it; absent
     * when sessions are kept.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> expiresAt() {
        return expiresAt.asOptional();
    }

    /**
     * The id of the session this one forks, while it is registered.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> forkedFrom() {
        return forkedFrom.asOptional();
    }

    /**
     * The console id. For an <code>unregistered</code> session, an id that no per-session route
     * accepts.
     *
     * @return the value, never null
     */
    public UUID id() {
        return Utils.required(id, "id");
    }

    /**
     * The caller owns the session.
     *
     * @return the value, never null
     */
    public Boolean isOwner() {
        return Utils.required(isOwner, "is_owner");
    }

    /**
     * Last prompt, answer or resume; the creation time before any.
     *
     * @return the value, never null
     */
    public OffsetDateTime lastActivityAt() {
        return Utils.required(lastActivityAt, "last_activity_at");
    }

    /**
     * The session's name (<code>cs-…</code>).
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code owner} property.
     *
     * @return the value, never null
     */
    public CodeOwnerDto owner() {
        return Utils.required(owner, "owner");
    }

    /**
     * The {@code permission_mode} property.
     *
     * @return the value, never null
     */
    public CodePermissionModeDto permissionMode() {
        return Utils.required(permissionMode, "permission_mode");
    }

    /**
     * The {@code phase} property.
     *
     * @return the value, never null
     */
    public CodeSessionPhaseDto phase() {
        return Utils.required(phase, "phase");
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
     * The {@code purpose} property.
     *
     * @return the value, never null
     */
    public CodeSessionPurposeDto purpose() {
        return Utils.required(purpose, "purpose");
    }

    /**
     * In the order of the spec; the first is the primary one. Empty = a scratch sandbox.
     *
     * @return the value, never null
     */
    public List<CodeRepositoryDto> repositories() {
        return Utils.required(repositories, "repositories");
    }

    /**
     * The session was put to sleep (an idle sleep is <code>phase</code> only).
     *
     * @return the value, never null
     */
    public Boolean suspended() {
        return Utils.required(suspended, "suspended");
    }

    /**
     * Why it sleeps: <code>user</code>, <code>running_limit</code> (the owner started or woke
     * another one past their running-session cap), <code>owner_removed</code>, or <code>idle</code>
     * (its idle timer, <code>suspended</code> false).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> suspendedReason() {
        return suspendedReason.asOptional();
    }

    /**
     * The title, or the first line of the first prompt.
     *
     * @return the value, never null
     */
    public String title() {
        return Utils.required(title, "title");
    }

    /**
     * The {@code title_source} property.
     *
     * @return the value, never null
     */
    public CodeTitleSourceDto titleSource() {
        return Utils.required(titleSource, "title_source");
    }

    /**
     * The {@code unregistered} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<CodeUnregisteredDto> unregistered() {
        return unregistered.asOptional();
    }

    /**
     * The {@code visibility} property.
     *
     * @return the value, never null
     */
    public CodeVisibilityDto visibility() {
        return Utils.required(visibility, "visibility");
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
        CodeSessionSummary that = (CodeSessionSummary) o;
        return Objects.equals(access, that.access)
                && Objects.equals(activity, that.activity)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(environment, that.environment)
                && Objects.equals(expiresAt, that.expiresAt)
                && Objects.equals(forkedFrom, that.forkedFrom)
                && Objects.equals(id, that.id)
                && Objects.equals(isOwner, that.isOwner)
                && Objects.equals(lastActivityAt, that.lastActivityAt)
                && Objects.equals(name, that.name)
                && Objects.equals(owner, that.owner)
                && Objects.equals(permissionMode, that.permissionMode)
                && Objects.equals(phase, that.phase)
                && Objects.equals(profile, that.profile)
                && Objects.equals(purpose, that.purpose)
                && Objects.equals(repositories, that.repositories)
                && Objects.equals(suspended, that.suspended)
                && Objects.equals(suspendedReason, that.suspendedReason)
                && Objects.equals(title, that.title)
                && Objects.equals(titleSource, that.titleSource)
                && Objects.equals(unregistered, that.unregistered)
                && Objects.equals(visibility, that.visibility)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                access,
                activity,
                createdAt,
                environment,
                expiresAt,
                forkedFrom,
                id,
                isOwner,
                lastActivityAt,
                name,
                owner,
                permissionMode,
                phase,
                profile,
                purpose,
                repositories,
                suspended,
                suspendedReason,
                title,
                titleSource,
                unregistered,
                visibility,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CodeSessionSummary{"
                + "access="
                + access
                + ", activity="
                + activity
                + ", createdAt="
                + createdAt
                + ", environment="
                + environment
                + ", expiresAt="
                + expiresAt
                + ", forkedFrom="
                + forkedFrom
                + ", id="
                + id
                + ", isOwner="
                + isOwner
                + ", lastActivityAt="
                + lastActivityAt
                + ", name="
                + name
                + ", owner="
                + owner
                + ", permissionMode="
                + permissionMode
                + ", phase="
                + phase
                + ", profile="
                + profile
                + ", purpose="
                + purpose
                + ", repositories="
                + repositories
                + ", suspended="
                + suspended
                + ", suspendedReason="
                + suspendedReason
                + ", title="
                + title
                + ", titleSource="
                + titleSource
                + ", unregistered="
                + unregistered
                + ", visibility="
                + visibility
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CodeSessionSummary}. */
    public static final class Builder {
        private CodeSessionAccessDto access;
        private JsonField<CodeSessionActivityDto> activity = JsonField.missing();
        private OffsetDateTime createdAt;
        private JsonField<CodeSessionEnvironmentDto> environment = JsonField.missing();
        private JsonField<OffsetDateTime> expiresAt = JsonField.missing();
        private JsonField<UUID> forkedFrom = JsonField.missing();
        private UUID id;
        private Boolean isOwner;
        private OffsetDateTime lastActivityAt;
        private String name;
        private CodeOwnerDto owner;
        private CodePermissionModeDto permissionMode;
        private CodeSessionPhaseDto phase;
        private JsonField<String> profile = JsonField.missing();
        private CodeSessionPurposeDto purpose;
        private List<CodeRepositoryDto> repositories;
        private Boolean suspended;
        private JsonField<String> suspendedReason = JsonField.missing();
        private String title;
        private CodeTitleSourceDto titleSource;
        private JsonField<CodeUnregisteredDto> unregistered = JsonField.missing();
        private CodeVisibilityDto visibility;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code access} property.
         *
         * @param access the value
         * @return this builder
         */
        public Builder access(CodeSessionAccessDto access) {
            this.access = access;
            return this;
        }

        /**
         * The {@code activity} property.
         *
         * @param activity the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder activity(CodeSessionActivityDto activity) {
            this.activity = JsonField.ofNullable(activity);
            return this;
        }

        /**
         * The {@code created_at} property.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * The {@code environment} property.
         *
         * @param environment the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder environment(CodeSessionEnvironmentDto environment) {
            this.environment = JsonField.ofNullable(environment);
            return this;
        }

        /**
         * When the organization's retention rule deletes the session if nothing happens in it;
         * absent when sessions are kept.
         *
         * @param expiresAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder expiresAt(OffsetDateTime expiresAt) {
            this.expiresAt = JsonField.ofNullable(expiresAt);
            return this;
        }

        /**
         * The id of the session this one forks, while it is registered.
         *
         * @param forkedFrom the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder forkedFrom(UUID forkedFrom) {
            this.forkedFrom = JsonField.ofNullable(forkedFrom);
            return this;
        }

        /**
         * The console id. For an <code>unregistered</code> session, an id that no per-session route
         * accepts.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        /**
         * The caller owns the session.
         *
         * @param isOwner the value
         * @return this builder
         */
        public Builder isOwner(Boolean isOwner) {
            this.isOwner = isOwner;
            return this;
        }

        /**
         * Last prompt, answer or resume; the creation time before any.
         *
         * @param lastActivityAt the value
         * @return this builder
         */
        public Builder lastActivityAt(OffsetDateTime lastActivityAt) {
            this.lastActivityAt = lastActivityAt;
            return this;
        }

        /**
         * The session's name (<code>cs-…</code>).
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code owner} property.
         *
         * @param owner the value
         * @return this builder
         */
        public Builder owner(CodeOwnerDto owner) {
            this.owner = owner;
            return this;
        }

        /**
         * The {@code permission_mode} property.
         *
         * @param permissionMode the value
         * @return this builder
         */
        public Builder permissionMode(CodePermissionModeDto permissionMode) {
            this.permissionMode = permissionMode;
            return this;
        }

        /**
         * The {@code phase} property.
         *
         * @param phase the value
         * @return this builder
         */
        public Builder phase(CodeSessionPhaseDto phase) {
            this.phase = phase;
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
         * The {@code purpose} property.
         *
         * @param purpose the value
         * @return this builder
         */
        public Builder purpose(CodeSessionPurposeDto purpose) {
            this.purpose = purpose;
            return this;
        }

        /**
         * In the order of the spec; the first is the primary one. Empty = a scratch sandbox.
         *
         * @param repositories the value
         * @return this builder
         */
        public Builder repositories(List<CodeRepositoryDto> repositories) {
            this.repositories = Utils.mutableList(repositories);
            return this;
        }

        /**
         * Adds an item to {@code repositories}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRepositoriesItem(CodeRepositoryDto item) {
            if (this.repositories == null) {
                this.repositories = new ArrayList<>();
            }
            this.repositories.add(item);
            return this;
        }

        /**
         * The session was put to sleep (an idle sleep is <code>phase</code> only).
         *
         * @param suspended the value
         * @return this builder
         */
        public Builder suspended(Boolean suspended) {
            this.suspended = suspended;
            return this;
        }

        /**
         * Why it sleeps: <code>user</code>, <code>running_limit</code> (the owner started or woke
         * another one past their running-session cap), <code>owner_removed</code>, or <code>idle
         * </code> (its idle timer, <code>suspended</code> false).
         *
         * @param suspendedReason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder suspendedReason(String suspendedReason) {
            this.suspendedReason = JsonField.ofNullable(suspendedReason);
            return this;
        }

        /**
         * The title, or the first line of the first prompt.
         *
         * @param title the value
         * @return this builder
         */
        public Builder title(String title) {
            this.title = title;
            return this;
        }

        /**
         * The {@code title_source} property.
         *
         * @param titleSource the value
         * @return this builder
         */
        public Builder titleSource(CodeTitleSourceDto titleSource) {
            this.titleSource = titleSource;
            return this;
        }

        /**
         * The {@code unregistered} property.
         *
         * @param unregistered the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder unregistered(CodeUnregisteredDto unregistered) {
            this.unregistered = JsonField.ofNullable(unregistered);
            return this;
        }

        /**
         * The {@code visibility} property.
         *
         * @param visibility the value
         * @return this builder
         */
        public Builder visibility(CodeVisibilityDto visibility) {
            this.visibility = visibility;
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
         * The {@code CodeSessionSummary}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CodeSessionSummary build() {
            Utils.checkRequired(access, "access");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(isOwner, "is_owner");
            Utils.checkRequired(lastActivityAt, "last_activity_at");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(owner, "owner");
            Utils.checkRequired(permissionMode, "permission_mode");
            Utils.checkRequired(phase, "phase");
            Utils.checkRequired(purpose, "purpose");
            Utils.checkRequired(repositories, "repositories");
            Utils.checkRequired(suspended, "suspended");
            Utils.checkRequired(title, "title");
            Utils.checkRequired(titleSource, "title_source");
            Utils.checkRequired(visibility, "visibility");
            return new CodeSessionSummary(this);
        }
    }

    /**
     * Parse {@code json} as {@code CodeSessionSummary}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CodeSessionSummary fromJson(String json) {
        return Utils.parse(json, CodeSessionSummary.class);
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
