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

/**
 * Audit payload for a member's triage of a Red Team finding (ADR-0066 S6). Ids, states and the
 * acceptance date only: never the finding's text, and never the member's reason (the module's
 * triage trail holds it).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RedTeamFindingTriagedLog {
    @JsonProperty("accepted_until")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> acceptedUntil = JsonField.missing();

    @JsonProperty("from_state")
    private String fromState;

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("identity_id")
    private UUID identityId;

    @JsonProperty("owner_validated")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> ownerValidated = JsonField.missing();

    @JsonProperty("repository_id")
    private UUID repositoryId;

    @JsonProperty("to_state")
    private String toState;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RedTeamFindingTriagedLog() {}

    private RedTeamFindingTriagedLog(Builder builder) {
        this.acceptedUntil = builder.acceptedUntil;
        this.fromState = builder.fromState;
        this.harborId = builder.harborId;
        this.identityId = builder.identityId;
        this.ownerValidated = builder.ownerValidated;
        this.repositoryId = builder.repositoryId;
        this.toState = builder.toState;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RedTeamFindingTriagedLog}.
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
        builder.acceptedUntil = acceptedUntil;
        builder.fromState = fromState;
        builder.harborId = harborId;
        builder.identityId = identityId;
        builder.ownerValidated = ownerValidated;
        builder.repositoryId = repositoryId;
        builder.toState = toState;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code accepted_until} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> acceptedUntil() {
        return acceptedUntil.asOptional();
    }

    /**
     * <code>open</code>, <code>accepted_risk</code>, <code>fixed</code> or <code>false_positive
     * </code>.
     *
     * @return the value, never null
     */
    public String fromState() {
        return Utils.required(fromState, "from_state");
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
     * The finding identity (<code>red_team_finding_identities.id</code>).
     *
     * @return the value, never null
     */
    public UUID identityId() {
        return Utils.required(identityId, "identity_id");
    }

    /**
     * Present on an owner validation: <code>true</code> recorded, <code>false</code> withdrawn.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> ownerValidated() {
        return ownerValidated.asOptional();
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
     * The {@code to_state} property.
     *
     * @return the value, never null
     */
    public String toState() {
        return Utils.required(toState, "to_state");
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
        RedTeamFindingTriagedLog that = (RedTeamFindingTriagedLog) o;
        return Objects.equals(acceptedUntil, that.acceptedUntil)
                && Objects.equals(fromState, that.fromState)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(identityId, that.identityId)
                && Objects.equals(ownerValidated, that.ownerValidated)
                && Objects.equals(repositoryId, that.repositoryId)
                && Objects.equals(toState, that.toState)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                acceptedUntil,
                fromState,
                harborId,
                identityId,
                ownerValidated,
                repositoryId,
                toState,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "RedTeamFindingTriagedLog{"
                + "acceptedUntil="
                + acceptedUntil
                + ", fromState="
                + fromState
                + ", harborId="
                + harborId
                + ", identityId="
                + identityId
                + ", ownerValidated="
                + ownerValidated
                + ", repositoryId="
                + repositoryId
                + ", toState="
                + toState
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RedTeamFindingTriagedLog}. */
    public static final class Builder {
        private JsonField<OffsetDateTime> acceptedUntil = JsonField.missing();
        private String fromState;
        private UUID harborId;
        private UUID identityId;
        private JsonField<Boolean> ownerValidated = JsonField.missing();
        private UUID repositoryId;
        private String toState;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code accepted_until} property.
         *
         * @param acceptedUntil the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder acceptedUntil(OffsetDateTime acceptedUntil) {
            this.acceptedUntil = JsonField.ofNullable(acceptedUntil);
            return this;
        }

        /**
         * <code>open</code>, <code>accepted_risk</code>, <code>fixed</code> or <code>false_positive
         * </code>.
         *
         * @param fromState the value
         * @return this builder
         */
        public Builder fromState(String fromState) {
            this.fromState = fromState;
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
         * The finding identity (<code>red_team_finding_identities.id</code>).
         *
         * @param identityId the value
         * @return this builder
         */
        public Builder identityId(UUID identityId) {
            this.identityId = identityId;
            return this;
        }

        /**
         * Present on an owner validation: <code>true</code> recorded, <code>false</code> withdrawn.
         *
         * @param ownerValidated the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder ownerValidated(Boolean ownerValidated) {
            this.ownerValidated = JsonField.ofNullable(ownerValidated);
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
         * The {@code to_state} property.
         *
         * @param toState the value
         * @return this builder
         */
        public Builder toState(String toState) {
            this.toState = toState;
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
         * The {@code RedTeamFindingTriagedLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RedTeamFindingTriagedLog build() {
            Utils.checkRequired(fromState, "from_state");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(identityId, "identity_id");
            Utils.checkRequired(repositoryId, "repository_id");
            Utils.checkRequired(toState, "to_state");
            return new RedTeamFindingTriagedLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code RedTeamFindingTriagedLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RedTeamFindingTriagedLog fromJson(String json) {
        return Utils.parse(json, RedTeamFindingTriagedLog.class);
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
