// This file is @generated
package cloud.hyperfluid.models;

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
import java.util.UUID;

/**
 * Audit payload for an export of a Red Team run's findings. The actor is the enclosing request's
 * <code>oauth_id</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RedTeamFindingsExportedLog {
    @JsonProperty("findings")
    private Integer findings;

    @JsonProperty("format")
    private String format;

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("repository_id")
    private UUID repositoryId;

    @JsonProperty("run_id")
    private UUID runId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RedTeamFindingsExportedLog() {}

    private RedTeamFindingsExportedLog(Builder builder) {
        this.findings = builder.findings;
        this.format = builder.format;
        this.harborId = builder.harborId;
        this.repositoryId = builder.repositoryId;
        this.runId = builder.runId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RedTeamFindingsExportedLog}.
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
        builder.findings = findings;
        builder.format = format;
        builder.harborId = harborId;
        builder.repositoryId = repositoryId;
        builder.runId = runId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * How many records the export carried.
     *
     * @return the value, never null
     */
    public Integer findings() {
        return Utils.required(findings, "findings");
    }

    /**
     * <code>sarif</code> or <code>json</code>.
     *
     * @return the value, never null
     */
    public String format() {
        return Utils.required(format, "format");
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
     * The {@code run_id} property.
     *
     * @return the value, never null
     */
    public UUID runId() {
        return Utils.required(runId, "run_id");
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
        RedTeamFindingsExportedLog that = (RedTeamFindingsExportedLog) o;
        return Objects.equals(findings, that.findings)
                && Objects.equals(format, that.format)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(repositoryId, that.repositoryId)
                && Objects.equals(runId, that.runId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(findings, format, harborId, repositoryId, runId, additionalProperties);
    }

    @Override
    public String toString() {
        return "RedTeamFindingsExportedLog{"
                + "findings="
                + findings
                + ", format="
                + format
                + ", harborId="
                + harborId
                + ", repositoryId="
                + repositoryId
                + ", runId="
                + runId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RedTeamFindingsExportedLog}. */
    public static final class Builder {
        private Integer findings;
        private String format;
        private UUID harborId;
        private UUID repositoryId;
        private UUID runId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * How many records the export carried.
         *
         * @param findings the value
         * @return this builder
         */
        public Builder findings(Integer findings) {
            this.findings = findings;
            return this;
        }

        /**
         * <code>sarif</code> or <code>json</code>.
         *
         * @param format the value
         * @return this builder
         */
        public Builder format(String format) {
            this.format = format;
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
         * The {@code RedTeamFindingsExportedLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RedTeamFindingsExportedLog build() {
            Utils.checkRequired(findings, "findings");
            Utils.checkRequired(format, "format");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(repositoryId, "repository_id");
            Utils.checkRequired(runId, "run_id");
            return new RedTeamFindingsExportedLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code RedTeamFindingsExportedLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RedTeamFindingsExportedLog fromJson(String json) {
        return Utils.parse(json, RedTeamFindingsExportedLog.class);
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
