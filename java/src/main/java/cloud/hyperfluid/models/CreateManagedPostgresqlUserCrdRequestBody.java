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
public final class CreateManagedPostgresqlUserCrdRequestBody {
    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("permission_level")
    private PermissionLevel permissionLevel;

    @JsonProperty("tags")
    private List<String> tags;

    @JsonProperty("username")
    private String username;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateManagedPostgresqlUserCrdRequestBody() {}

    private CreateManagedPostgresqlUserCrdRequestBody(Builder builder) {
        this.description = builder.description;
        this.permissionLevel = builder.permissionLevel;
        this.tags = Utils.copyList(builder.tags);
        this.username = builder.username;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateManagedPostgresqlUserCrdRequestBody}.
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
        builder.description = description;
        builder.permissionLevel = permissionLevel;
        builder.tags = Utils.mutableList(tags);
        builder.username = username;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Optional description (DB-only).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
    }

    /**
     * The {@code permission_level} property.
     *
     * @return the value, empty when unset
     */
    public Optional<PermissionLevel> permissionLevel() {
        return Optional.ofNullable(permissionLevel);
    }

    /**
     * User-defined tags (DB-only).
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> tags() {
        return Optional.ofNullable(tags);
    }

    /**
     * Postgres role name. Lowercase letters, digits and underscores; must start with a letter or
     * underscore. The CRD <code>metadata.name</code> is derived by replacing <code>_</code> with
     * <code>-</code>, so the same identifier shows up in the UI, the Postgres cluster, and
     * Kubernetes.
     *
     * @return the value, never null
     */
    public String username() {
        return Utils.required(username, "username");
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
        CreateManagedPostgresqlUserCrdRequestBody that =
                (CreateManagedPostgresqlUserCrdRequestBody) o;
        return Objects.equals(description, that.description)
                && Objects.equals(permissionLevel, that.permissionLevel)
                && Objects.equals(tags, that.tags)
                && Objects.equals(username, that.username)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(description, permissionLevel, tags, username, additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateManagedPostgresqlUserCrdRequestBody{"
                + "description="
                + description
                + ", permissionLevel="
                + permissionLevel
                + ", tags="
                + tags
                + ", username="
                + username
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateManagedPostgresqlUserCrdRequestBody}. */
    public static final class Builder {
        private JsonField<String> description = JsonField.missing();
        private PermissionLevel permissionLevel;
        private List<String> tags;
        private String username;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Optional description (DB-only).
         *
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
            return this;
        }

        /**
         * The {@code permission_level} property.
         *
         * @param permissionLevel the value
         * @return this builder
         */
        public Builder permissionLevel(PermissionLevel permissionLevel) {
            this.permissionLevel = permissionLevel;
            return this;
        }

        /**
         * User-defined tags (DB-only).
         *
         * @param tags the value
         * @return this builder
         */
        public Builder tags(List<String> tags) {
            this.tags = Utils.mutableList(tags);
            return this;
        }

        /**
         * Adds an item to {@code tags}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTagsItem(String item) {
            if (this.tags == null) {
                this.tags = new ArrayList<>();
            }
            this.tags.add(item);
            return this;
        }

        /**
         * Postgres role name. Lowercase letters, digits and underscores; must start with a letter
         * or underscore. The CRD <code>metadata.name</code> is derived by replacing <code>_</code>
         * with <code>-</code>, so the same identifier shows up in the UI, the Postgres cluster, and
         * Kubernetes.
         *
         * @param username the value
         * @return this builder
         */
        public Builder username(String username) {
            this.username = username;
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
         * The {@code CreateManagedPostgresqlUserCrdRequestBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateManagedPostgresqlUserCrdRequestBody build() {
            Utils.checkRequired(username, "username");
            return new CreateManagedPostgresqlUserCrdRequestBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateManagedPostgresqlUserCrdRequestBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateManagedPostgresqlUserCrdRequestBody fromJson(String json) {
        return Utils.parse(json, CreateManagedPostgresqlUserCrdRequestBody.class);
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
