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
 * Audit payload for a requested Red Team run. Never a finding, a URL or a ref: the run row holds
 * those.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RedTeamRunRequestedLog {
    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("lineage")
    private String lineage;

    @JsonProperty("repository_id")
    private UUID repositoryId;

    @JsonProperty("run_id")
    private UUID runId;

    @JsonProperty("scm_secret_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> scmSecretId = JsonField.missing();

    @JsonProperty("trigger")
    private String trigger;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RedTeamRunRequestedLog() {}

    private RedTeamRunRequestedLog(Builder builder) {
        this.harborId = builder.harborId;
        this.lineage = builder.lineage;
        this.repositoryId = builder.repositoryId;
        this.runId = builder.runId;
        this.scmSecretId = builder.scmSecretId;
        this.trigger = builder.trigger;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RedTeamRunRequestedLog}.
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
        builder.harborId = harborId;
        builder.lineage = lineage;
        builder.repositoryId = repositoryId;
        builder.runId = runId;
        builder.scmSecretId = scmSecretId;
        builder.trigger = trigger;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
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
     * <code>tracked</code> or <code>ad_hoc</code>.
     *
     * @return the value, never null
     */
    public String lineage() {
        return Utils.required(lineage, "lineage");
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
     * The {@code scm_secret_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> scmSecretId() {
        return scmSecretId.asOptional();
    }

    /**
     * <code>manual</code>, <code>schedule</code>, <code>retest</code> or <code>api</code>.
     *
     * @return the value, never null
     */
    public String trigger() {
        return Utils.required(trigger, "trigger");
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
        RedTeamRunRequestedLog that = (RedTeamRunRequestedLog) o;
        return Objects.equals(harborId, that.harborId)
                && Objects.equals(lineage, that.lineage)
                && Objects.equals(repositoryId, that.repositoryId)
                && Objects.equals(runId, that.runId)
                && Objects.equals(scmSecretId, that.scmSecretId)
                && Objects.equals(trigger, that.trigger)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                harborId, lineage, repositoryId, runId, scmSecretId, trigger, additionalProperties);
    }

    @Override
    public String toString() {
        return "RedTeamRunRequestedLog{"
                + "harborId="
                + harborId
                + ", lineage="
                + lineage
                + ", repositoryId="
                + repositoryId
                + ", runId="
                + runId
                + ", scmSecretId="
                + scmSecretId
                + ", trigger="
                + trigger
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RedTeamRunRequestedLog}. */
    public static final class Builder {
        private UUID harborId;
        private String lineage;
        private UUID repositoryId;
        private UUID runId;
        private JsonField<UUID> scmSecretId = JsonField.missing();
        private String trigger;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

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
         * <code>tracked</code> or <code>ad_hoc</code>.
         *
         * @param lineage the value
         * @return this builder
         */
        public Builder lineage(String lineage) {
            this.lineage = lineage;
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
         * The {@code scm_secret_id} property.
         *
         * @param scmSecretId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder scmSecretId(UUID scmSecretId) {
            this.scmSecretId = JsonField.ofNullable(scmSecretId);
            return this;
        }

        /**
         * <code>manual</code>, <code>schedule</code>, <code>retest</code> or <code>api</code>.
         *
         * @param trigger the value
         * @return this builder
         */
        public Builder trigger(String trigger) {
            this.trigger = trigger;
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
         * The {@code RedTeamRunRequestedLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RedTeamRunRequestedLog build() {
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(lineage, "lineage");
            Utils.checkRequired(repositoryId, "repository_id");
            Utils.checkRequired(runId, "run_id");
            Utils.checkRequired(trigger, "trigger");
            return new RedTeamRunRequestedLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code RedTeamRunRequestedLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RedTeamRunRequestedLog fromJson(String json) {
        return Utils.parse(json, RedTeamRunRequestedLog.class);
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
