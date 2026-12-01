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
 * Audit payload for a Red Team finding handed to a coding agent in the caller's workstation
 * (ADR-0066 S10). Ids only: never the finding's text, never the prompt. The actor is the enclosing
 * request's <code>oauth_id</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RedTeamFindingHandedOffLog {
    @JsonProperty("code_session_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> codeSessionId = JsonField.missing();

    @JsonProperty("finding_id")
    private UUID findingId;

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("identity_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> identityId = JsonField.missing();

    @JsonProperty("repository_id")
    private UUID repositoryId;

    @JsonProperty("run_id")
    private UUID runId;

    @JsonProperty("workstation_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> workstationId = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RedTeamFindingHandedOffLog() {}

    private RedTeamFindingHandedOffLog(Builder builder) {
        this.codeSessionId = builder.codeSessionId;
        this.findingId = builder.findingId;
        this.harborId = builder.harborId;
        this.identityId = builder.identityId;
        this.repositoryId = builder.repositoryId;
        this.runId = builder.runId;
        this.workstationId = builder.workstationId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RedTeamFindingHandedOffLog}.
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
        builder.codeSessionId = codeSessionId;
        builder.findingId = findingId;
        builder.harborId = harborId;
        builder.identityId = identityId;
        builder.repositoryId = repositoryId;
        builder.runId = runId;
        builder.workstationId = workstationId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The Code session started from the finding.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> codeSessionId() {
        return codeSessionId.asOptional();
    }

    /**
     * The record (<code>red_team_findings.id</code>).
     *
     * @return the value, never null
     */
    public UUID findingId() {
        return Utils.required(findingId, "finding_id");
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
     * Its identity, absent on an ad hoc run's record.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> identityId() {
        return identityId.asOptional();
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
     * The {@code run_id} property.
     *
     * @return the value, never null
     */
    public UUID runId() {
        return Utils.required(runId, "run_id");
    }

    /**
     * The caller's workstation the prompt was placed in.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> workstationId() {
        return workstationId.asOptional();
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
        RedTeamFindingHandedOffLog that = (RedTeamFindingHandedOffLog) o;
        return Objects.equals(codeSessionId, that.codeSessionId)
                && Objects.equals(findingId, that.findingId)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(identityId, that.identityId)
                && Objects.equals(repositoryId, that.repositoryId)
                && Objects.equals(runId, that.runId)
                && Objects.equals(workstationId, that.workstationId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                codeSessionId,
                findingId,
                harborId,
                identityId,
                repositoryId,
                runId,
                workstationId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "RedTeamFindingHandedOffLog{"
                + "codeSessionId="
                + codeSessionId
                + ", findingId="
                + findingId
                + ", harborId="
                + harborId
                + ", identityId="
                + identityId
                + ", repositoryId="
                + repositoryId
                + ", runId="
                + runId
                + ", workstationId="
                + workstationId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RedTeamFindingHandedOffLog}. */
    public static final class Builder {
        private JsonField<UUID> codeSessionId = JsonField.missing();
        private UUID findingId;
        private UUID harborId;
        private JsonField<UUID> identityId = JsonField.missing();
        private UUID repositoryId;
        private UUID runId;
        private JsonField<UUID> workstationId = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The Code session started from the finding.
         *
         * @param codeSessionId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder codeSessionId(UUID codeSessionId) {
            this.codeSessionId = JsonField.ofNullable(codeSessionId);
            return this;
        }

        /**
         * The record (<code>red_team_findings.id</code>).
         *
         * @param findingId the value
         * @return this builder
         */
        public Builder findingId(UUID findingId) {
            this.findingId = findingId;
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
         * Its identity, absent on an ad hoc run's record.
         *
         * @param identityId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder identityId(UUID identityId) {
            this.identityId = JsonField.ofNullable(identityId);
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
         * The {@code run_id} property.
         *
         * @param runId the value
         * @return this builder
         */
        public Builder runId(UUID runId) {
            this.runId = runId;
            return this;
        }

        /**
         * The caller's workstation the prompt was placed in.
         *
         * @param workstationId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder workstationId(UUID workstationId) {
            this.workstationId = JsonField.ofNullable(workstationId);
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
         * The {@code RedTeamFindingHandedOffLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RedTeamFindingHandedOffLog build() {
            Utils.checkRequired(findingId, "finding_id");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(repositoryId, "repository_id");
            Utils.checkRequired(runId, "run_id");
            return new RedTeamFindingHandedOffLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code RedTeamFindingHandedOffLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RedTeamFindingHandedOffLog fromJson(String json) {
        return Utils.parse(json, RedTeamFindingHandedOffLog.class);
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
