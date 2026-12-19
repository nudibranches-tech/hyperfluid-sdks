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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AssignmentView {
    @JsonProperty("added_by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> addedBy = JsonField.missing();

    @JsonProperty("by_platform")
    private Boolean byPlatform;

    @JsonProperty("from_legacy")
    private Boolean fromLegacy;

    @JsonProperty("role_id")
    private UUID roleId;

    @JsonProperty("role_name")
    private String roleName;

    @JsonProperty("scope")
    private AssignmentScopeView scope;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AssignmentView() {}

    private AssignmentView(Builder builder) {
        this.addedBy = builder.addedBy;
        this.byPlatform = builder.byPlatform;
        this.fromLegacy = builder.fromLegacy;
        this.roleId = builder.roleId;
        this.roleName = builder.roleName;
        this.scope = builder.scope;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AssignmentView}.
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
        builder.addedBy = addedBy;
        builder.byPlatform = byPlatform;
        builder.fromLegacy = fromLegacy;
        builder.roleId = roleId;
        builder.roleName = roleName;
        builder.scope = scope;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Who put the role there (the earliest author when the rows of its environments differ).
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> addedBy() {
        return addedBy.asOptional();
    }

    /**
     * A platform administrator put it there.
     *
     * @return the value, never null
     */
    public Boolean byPlatform() {
        return Utils.required(byPlatform, "by_platform");
    }

    /**
     * Converted from a legacy <code>role_id</code> by an edit.
     *
     * @return the value, never null
     */
    public Boolean fromLegacy() {
        return Utils.required(fromLegacy, "from_legacy");
    }

    /**
     * The {@code role_id} property.
     *
     * @return the value, never null
     */
    public UUID roleId() {
        return Utils.required(roleId, "role_id");
    }

    /**
     * The {@code role_name} property.
     *
     * @return the value, never null
     */
    public String roleName() {
        return Utils.required(roleName, "role_name");
    }

    /**
     * The {@code scope} property.
     *
     * @return the value, never null
     */
    public AssignmentScopeView scope() {
        return Utils.required(scope, "scope");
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
        AssignmentView that = (AssignmentView) o;
        return Objects.equals(addedBy, that.addedBy)
                && Objects.equals(byPlatform, that.byPlatform)
                && Objects.equals(fromLegacy, that.fromLegacy)
                && Objects.equals(roleId, that.roleId)
                && Objects.equals(roleName, that.roleName)
                && Objects.equals(scope, that.scope)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                addedBy, byPlatform, fromLegacy, roleId, roleName, scope, additionalProperties);
    }

    @Override
    public String toString() {
        return "AssignmentView{"
                + "addedBy="
                + addedBy
                + ", byPlatform="
                + byPlatform
                + ", fromLegacy="
                + fromLegacy
                + ", roleId="
                + roleId
                + ", roleName="
                + roleName
                + ", scope="
                + scope
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AssignmentView}. */
    public static final class Builder {
        private JsonField<UUID> addedBy = JsonField.missing();
        private Boolean byPlatform;
        private Boolean fromLegacy;
        private UUID roleId;
        private String roleName;
        private AssignmentScopeView scope;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Who put the role there (the earliest author when the rows of its environments differ).
         *
         * @param addedBy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder addedBy(UUID addedBy) {
            this.addedBy = JsonField.ofNullable(addedBy);
            return this;
        }

        /**
         * A platform administrator put it there.
         *
         * @param byPlatform the value
         * @return this builder
         */
        public Builder byPlatform(Boolean byPlatform) {
            this.byPlatform = byPlatform;
            return this;
        }

        /**
         * Converted from a legacy <code>role_id</code> by an edit.
         *
         * @param fromLegacy the value
         * @return this builder
         */
        public Builder fromLegacy(Boolean fromLegacy) {
            this.fromLegacy = fromLegacy;
            return this;
        }

        /**
         * The {@code role_id} property.
         *
         * @param roleId the value
         * @return this builder
         */
        public Builder roleId(UUID roleId) {
            this.roleId = roleId;
            return this;
        }

        /**
         * The {@code role_name} property.
         *
         * @param roleName the value
         * @return this builder
         */
        public Builder roleName(String roleName) {
            this.roleName = roleName;
            return this;
        }

        /**
         * The {@code scope} property.
         *
         * @param scope the value
         * @return this builder
         */
        public Builder scope(AssignmentScopeView scope) {
            this.scope = scope;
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
         * The {@code AssignmentView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AssignmentView build() {
            Utils.checkRequired(byPlatform, "by_platform");
            Utils.checkRequired(fromLegacy, "from_legacy");
            Utils.checkRequired(roleId, "role_id");
            Utils.checkRequired(roleName, "role_name");
            Utils.checkRequired(scope, "scope");
            return new AssignmentView(this);
        }
    }

    /**
     * Parse {@code json} as {@code AssignmentView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AssignmentView fromJson(String json) {
        return Utils.parse(json, AssignmentView.class);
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
