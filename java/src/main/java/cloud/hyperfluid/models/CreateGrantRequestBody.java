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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateGrantRequestBody {
    @JsonProperty("effect")
    private Effect effect;

    @JsonProperty("expires_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> expiresAt = JsonField.missing();

    @JsonProperty("permission_id")
    private UUID permissionId;

    @JsonProperty("reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> reason = JsonField.missing();

    @JsonProperty("resource_uuid")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> resourceUuid = JsonField.missing();

    @JsonProperty("scope_path")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> scopePath = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateGrantRequestBody() {}

    private CreateGrantRequestBody(Builder builder) {
        this.effect = builder.effect;
        this.expiresAt = builder.expiresAt;
        this.permissionId = builder.permissionId;
        this.reason = builder.reason;
        this.resourceUuid = builder.resourceUuid;
        this.scopePath = builder.scopePath;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateGrantRequestBody}.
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
        builder.effect = effect;
        builder.expiresAt = expiresAt;
        builder.permissionId = permissionId;
        builder.reason = reason;
        builder.resourceUuid = resourceUuid;
        builder.scopePath = scopePath;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code effect} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Effect> effect() {
        return Optional.ofNullable(effect);
    }

    /**
     * When an <code>allow</code> ends. Omit for a grant that lasts until it is revoked. At most 365
     * days ahead; a <code>deny</code> cannot expire (<code>GRANT_EXPIRY_INVALID</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> expiresAt() {
        return expiresAt.asOptional();
    }

    /**
     * The {@code permission_id} property.
     *
     * @return the value, never null
     */
    public UUID permissionId() {
        return Utils.required(permissionId, "permission_id");
    }

    /**
     * Why access is given, recorded with the change (at most 2000 characters).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> reason() {
        return reason.asOptional();
    }

    /**
     * Optional exact-resource anchor: the immutable DB id of the one resource this grant targets.
     * Set it (with <code>scope_path</code> = that resource's exact path, no wildcard) for a grant
     * managed from the resource itself — it then survives a slug rename and is cascade-removed when
     * the resource is deleted. Omit for a path/pattern grant.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> resourceUuid() {
        return resourceUuid.asOptional();
    }

    /**
     * Optional scope: a path in the org resource tree (exact, an ancestor folder, or a <code>*
     * </code>-suffixed wildcard), interpreted within the permission's own resource family. Omit (or
     * empty) for an org-wide grant. The resource *type* is derived from <code>permission_id</code>
     * — never sent — so a grant's type can't drift from the permission it gates.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> scopePath() {
        return scopePath.asOptional();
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
        CreateGrantRequestBody that = (CreateGrantRequestBody) o;
        return Objects.equals(effect, that.effect)
                && Objects.equals(expiresAt, that.expiresAt)
                && Objects.equals(permissionId, that.permissionId)
                && Objects.equals(reason, that.reason)
                && Objects.equals(resourceUuid, that.resourceUuid)
                && Objects.equals(scopePath, that.scopePath)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                effect,
                expiresAt,
                permissionId,
                reason,
                resourceUuid,
                scopePath,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateGrantRequestBody{"
                + "effect="
                + effect
                + ", expiresAt="
                + expiresAt
                + ", permissionId="
                + permissionId
                + ", reason="
                + reason
                + ", resourceUuid="
                + resourceUuid
                + ", scopePath="
                + scopePath
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateGrantRequestBody}. */
    public static final class Builder {
        private Effect effect;
        private JsonField<OffsetDateTime> expiresAt = JsonField.missing();
        private UUID permissionId;
        private JsonField<String> reason = JsonField.missing();
        private JsonField<UUID> resourceUuid = JsonField.missing();
        private JsonField<String> scopePath = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code effect} property.
         *
         * @param effect the value
         * @return this builder
         */
        public Builder effect(Effect effect) {
            this.effect = effect;
            return this;
        }

        /**
         * When an <code>allow</code> ends. Omit for a grant that lasts until it is revoked. At most
         * 365 days ahead; a <code>deny</code> cannot expire (<code>GRANT_EXPIRY_INVALID</code>).
         *
         * @param expiresAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder expiresAt(OffsetDateTime expiresAt) {
            this.expiresAt = JsonField.ofNullable(expiresAt);
            return this;
        }

        /**
         * The {@code permission_id} property.
         *
         * @param permissionId the value
         * @return this builder
         */
        public Builder permissionId(UUID permissionId) {
            this.permissionId = permissionId;
            return this;
        }

        /**
         * Why access is given, recorded with the change (at most 2000 characters).
         *
         * @param reason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = JsonField.ofNullable(reason);
            return this;
        }

        /**
         * Optional exact-resource anchor: the immutable DB id of the one resource this grant
         * targets. Set it (with <code>scope_path</code> = that resource's exact path, no wildcard)
         * for a grant managed from the resource itself — it then survives a slug rename and is
         * cascade-removed when the resource is deleted. Omit for a path/pattern grant.
         *
         * @param resourceUuid the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder resourceUuid(UUID resourceUuid) {
            this.resourceUuid = JsonField.ofNullable(resourceUuid);
            return this;
        }

        /**
         * Optional scope: a path in the org resource tree (exact, an ancestor folder, or a <code>*
         * </code>-suffixed wildcard), interpreted within the permission's own resource family. Omit
         * (or empty) for an org-wide grant. The resource *type* is derived from <code>permission_id
         * </code> — never sent — so a grant's type can't drift from the permission it gates.
         *
         * @param scopePath the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder scopePath(String scopePath) {
            this.scopePath = JsonField.ofNullable(scopePath);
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
         * The {@code CreateGrantRequestBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateGrantRequestBody build() {
            Utils.checkRequired(permissionId, "permission_id");
            return new CreateGrantRequestBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateGrantRequestBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateGrantRequestBody fromJson(String json) {
        return Utils.parse(json, CreateGrantRequestBody.class);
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
