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
public final class UpdateCodeSessionRequest {
    @JsonProperty("add_repositories")
    private List<CodeRepositoryInput> addRepositories;

    @JsonProperty("permission_mode")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<CodePermissionModeDto> permissionMode = JsonField.missing();

    @JsonProperty("suspended")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> suspended = JsonField.missing();

    @JsonProperty("title")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> title = JsonField.missing();

    @JsonProperty("visibility")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<CodeVisibilityDto> visibility = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateCodeSessionRequest() {}

    private UpdateCodeSessionRequest(Builder builder) {
        this.addRepositories = Utils.copyList(builder.addRepositories);
        this.permissionMode = builder.permissionMode;
        this.suspended = builder.suspended;
        this.title = builder.title;
        this.visibility = builder.visibility;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateCodeSessionRequest}.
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
        builder.addRepositories = Utils.mutableList(addRepositories);
        builder.permissionMode = permissionMode;
        builder.suspended = suspended;
        builder.title = title;
        builder.visibility = visibility;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Repositories to add, validated as on create (10 in all at most, each with a credential
     * serving its host). The sandbox clones them when it next starts, between turns; <code>
     * repositories[].cloned</code> reports it.
     *
     * @return the value, empty when unset
     */
    public Optional<List<CodeRepositoryInput>> addRepositories() {
        return Optional.ofNullable(addRepositories);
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
     * <code>true</code> puts the sandbox to sleep, <code>false</code> wakes it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> suspended() {
        return suspended.asOptional();
    }

    /**
     * A rename: the title opencode generates never replaces it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> title() {
        return title.asOptional();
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
        UpdateCodeSessionRequest that = (UpdateCodeSessionRequest) o;
        return Objects.equals(addRepositories, that.addRepositories)
                && Objects.equals(permissionMode, that.permissionMode)
                && Objects.equals(suspended, that.suspended)
                && Objects.equals(title, that.title)
                && Objects.equals(visibility, that.visibility)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                addRepositories,
                permissionMode,
                suspended,
                title,
                visibility,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateCodeSessionRequest{"
                + "addRepositories="
                + addRepositories
                + ", permissionMode="
                + permissionMode
                + ", suspended="
                + suspended
                + ", title="
                + title
                + ", visibility="
                + visibility
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdateCodeSessionRequest}. */
    public static final class Builder {
        private List<CodeRepositoryInput> addRepositories;
        private JsonField<CodePermissionModeDto> permissionMode = JsonField.missing();
        private JsonField<Boolean> suspended = JsonField.missing();
        private JsonField<String> title = JsonField.missing();
        private JsonField<CodeVisibilityDto> visibility = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Repositories to add, validated as on create (10 in all at most, each with a credential
         * serving its host). The sandbox clones them when it next starts, between turns; <code>
         * repositories[].cloned</code> reports it.
         *
         * @param addRepositories the value
         * @return this builder
         */
        public Builder addRepositories(List<CodeRepositoryInput> addRepositories) {
            this.addRepositories = Utils.mutableList(addRepositories);
            return this;
        }

        /**
         * Adds an item to {@code add_repositories}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAddRepositoriesItem(CodeRepositoryInput item) {
            if (this.addRepositories == null) {
                this.addRepositories = new ArrayList<>();
            }
            this.addRepositories.add(item);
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
         * <code>true</code> puts the sandbox to sleep, <code>false</code> wakes it.
         *
         * @param suspended the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder suspended(Boolean suspended) {
            this.suspended = JsonField.ofNullable(suspended);
            return this;
        }

        /**
         * A rename: the title opencode generates never replaces it.
         *
         * @param title the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder title(String title) {
            this.title = JsonField.ofNullable(title);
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
         * The {@code UpdateCodeSessionRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateCodeSessionRequest build() {
            return new UpdateCodeSessionRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateCodeSessionRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UpdateCodeSessionRequest fromJson(String json) {
        return Utils.parse(json, UpdateCodeSessionRequest.class);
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
