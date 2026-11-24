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
 * Audit payload for a Red Team repository registration (ADR-0066). The actor is the enclosing
 * request's <code>oauth_id</code>; ids and the tracked ref only.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RedTeamRepositoryRegisteredLog {
    @JsonProperty("attested")
    private Boolean attested;

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("repository_id")
    private UUID repositoryId;

    @JsonProperty("scm_secret_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> scmSecretId = JsonField.missing();

    @JsonProperty("tracked_ref")
    private String trackedRef;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RedTeamRepositoryRegisteredLog() {}

    private RedTeamRepositoryRegisteredLog(Builder builder) {
        this.attested = builder.attested;
        this.harborId = builder.harborId;
        this.repositoryId = builder.repositoryId;
        this.scmSecretId = builder.scmSecretId;
        this.trackedRef = builder.trackedRef;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RedTeamRepositoryRegisteredLog}.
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
        builder.attested = attested;
        builder.harborId = harborId;
        builder.repositoryId = repositoryId;
        builder.scmSecretId = scmSecretId;
        builder.trackedRef = trackedRef;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The registrant attested the organization is authorised to audit it.
     *
     * @return the value, never null
     */
    public Boolean attested() {
        return Utils.required(attested, "attested");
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
     * The organization SCM secret registered with it; absent for an anonymous public clone.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> scmSecretId() {
        return scmSecretId.asOptional();
    }

    /**
     * The {@code tracked_ref} property.
     *
     * @return the value, never null
     */
    public String trackedRef() {
        return Utils.required(trackedRef, "tracked_ref");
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
        RedTeamRepositoryRegisteredLog that = (RedTeamRepositoryRegisteredLog) o;
        return Objects.equals(attested, that.attested)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(repositoryId, that.repositoryId)
                && Objects.equals(scmSecretId, that.scmSecretId)
                && Objects.equals(trackedRef, that.trackedRef)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                attested, harborId, repositoryId, scmSecretId, trackedRef, additionalProperties);
    }

    @Override
    public String toString() {
        return "RedTeamRepositoryRegisteredLog{"
                + "attested="
                + attested
                + ", harborId="
                + harborId
                + ", repositoryId="
                + repositoryId
                + ", scmSecretId="
                + scmSecretId
                + ", trackedRef="
                + trackedRef
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RedTeamRepositoryRegisteredLog}. */
    public static final class Builder {
        private Boolean attested;
        private UUID harborId;
        private UUID repositoryId;
        private JsonField<UUID> scmSecretId = JsonField.missing();
        private String trackedRef;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The registrant attested the organization is authorised to audit it.
         *
         * @param attested the value
         * @return this builder
         */
        public Builder attested(Boolean attested) {
            this.attested = attested;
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
         * The organization SCM secret registered with it; absent for an anonymous public clone.
         *
         * @param scmSecretId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder scmSecretId(UUID scmSecretId) {
            this.scmSecretId = JsonField.ofNullable(scmSecretId);
            return this;
        }

        /**
         * The {@code tracked_ref} property.
         *
         * @param trackedRef the value
         * @return this builder
         */
        public Builder trackedRef(String trackedRef) {
            this.trackedRef = trackedRef;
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
         * The {@code RedTeamRepositoryRegisteredLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RedTeamRepositoryRegisteredLog build() {
            Utils.checkRequired(attested, "attested");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(repositoryId, "repository_id");
            Utils.checkRequired(trackedRef, "tracked_ref");
            return new RedTeamRepositoryRegisteredLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code RedTeamRepositoryRegisteredLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RedTeamRepositoryRegisteredLog fromJson(String json) {
        return Utils.parse(json, RedTeamRepositoryRegisteredLog.class);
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
