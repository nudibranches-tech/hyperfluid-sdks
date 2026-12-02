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
 * Audit payload for a Helm Conversion repository registration (ADR-0072). The actor is the
 * enclosing request's <code>oauth_id</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class HelmConversionRepositoryRegisteredLog {
    @JsonProperty("clone_secret_id")
    private UUID cloneSecretId;

    @JsonProperty("default_ref")
    private String defaultRef;

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("repository_id")
    private UUID repositoryId;

    @JsonProperty("token_scope")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> tokenScope = JsonField.missing();

    @JsonProperty("write_secret_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> writeSecretId = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private HelmConversionRepositoryRegisteredLog() {}

    private HelmConversionRepositoryRegisteredLog(Builder builder) {
        this.cloneSecretId = builder.cloneSecretId;
        this.defaultRef = builder.defaultRef;
        this.harborId = builder.harborId;
        this.repositoryId = builder.repositoryId;
        this.tokenScope = builder.tokenScope;
        this.writeSecretId = builder.writeSecretId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code HelmConversionRepositoryRegisteredLog}.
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
        builder.cloneSecretId = cloneSecretId;
        builder.defaultRef = defaultRef;
        builder.harborId = harborId;
        builder.repositoryId = repositoryId;
        builder.tokenScope = tokenScope;
        builder.writeSecretId = writeSecretId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code clone_secret_id} property.
     *
     * @return the value, never null
     */
    public UUID cloneSecretId() {
        return Utils.required(cloneSecretId, "clone_secret_id");
    }

    /**
     * The {@code default_ref} property.
     *
     * @return the value, never null
     */
    public String defaultRef() {
        return Utils.required(defaultRef, "default_ref");
    }

    /**
     * The {@code harbor_id} property.
     *
     * @return the value, never null
     */
    public UUID harborId() {
        return Utils.required(harborId, "harbor_id");
    }

    /**
     * The {@code repository_id} property.
     *
     * @return the value, never null
     */
    public UUID repositoryId() {
        return Utils.required(repositoryId, "repository_id");
    }

    /**
     * <code>verified</code> or <code>unverified</code>; absent without a write secret.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> tokenScope() {
        return tokenScope.asOptional();
    }

    /**
     * The {@code write_secret_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> writeSecretId() {
        return writeSecretId.asOptional();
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
        HelmConversionRepositoryRegisteredLog that = (HelmConversionRepositoryRegisteredLog) o;
        return Objects.equals(cloneSecretId, that.cloneSecretId)
                && Objects.equals(defaultRef, that.defaultRef)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(repositoryId, that.repositoryId)
                && Objects.equals(tokenScope, that.tokenScope)
                && Objects.equals(writeSecretId, that.writeSecretId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                cloneSecretId,
                defaultRef,
                harborId,
                repositoryId,
                tokenScope,
                writeSecretId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "HelmConversionRepositoryRegisteredLog{"
                + "cloneSecretId="
                + cloneSecretId
                + ", defaultRef="
                + defaultRef
                + ", harborId="
                + harborId
                + ", repositoryId="
                + repositoryId
                + ", tokenScope="
                + tokenScope
                + ", writeSecretId="
                + writeSecretId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link HelmConversionRepositoryRegisteredLog}. */
    public static final class Builder {
        private UUID cloneSecretId;
        private String defaultRef;
        private UUID harborId;
        private UUID repositoryId;
        private JsonField<String> tokenScope = JsonField.missing();
        private JsonField<UUID> writeSecretId = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code clone_secret_id} property.
         *
         * @param cloneSecretId the value
         * @return this builder
         */
        public Builder cloneSecretId(UUID cloneSecretId) {
            this.cloneSecretId = cloneSecretId;
            return this;
        }

        /**
         * The {@code default_ref} property.
         *
         * @param defaultRef the value
         * @return this builder
         */
        public Builder defaultRef(String defaultRef) {
            this.defaultRef = defaultRef;
            return this;
        }

        /**
         * The {@code harbor_id} property.
         *
         * @param harborId the value
         * @return this builder
         */
        public Builder harborId(UUID harborId) {
            this.harborId = harborId;
            return this;
        }

        /**
         * The {@code repository_id} property.
         *
         * @param repositoryId the value
         * @return this builder
         */
        public Builder repositoryId(UUID repositoryId) {
            this.repositoryId = repositoryId;
            return this;
        }

        /**
         * <code>verified</code> or <code>unverified</code>; absent without a write secret.
         *
         * @param tokenScope the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder tokenScope(String tokenScope) {
            this.tokenScope = JsonField.ofNullable(tokenScope);
            return this;
        }

        /**
         * The {@code write_secret_id} property.
         *
         * @param writeSecretId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder writeSecretId(UUID writeSecretId) {
            this.writeSecretId = JsonField.ofNullable(writeSecretId);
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
         * The {@code HelmConversionRepositoryRegisteredLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public HelmConversionRepositoryRegisteredLog build() {
            Utils.checkRequired(cloneSecretId, "clone_secret_id");
            Utils.checkRequired(defaultRef, "default_ref");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(repositoryId, "repository_id");
            return new HelmConversionRepositoryRegisteredLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code HelmConversionRepositoryRegisteredLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static HelmConversionRepositoryRegisteredLog fromJson(String json) {
        return Utils.parse(json, HelmConversionRepositoryRegisteredLog.class);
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
