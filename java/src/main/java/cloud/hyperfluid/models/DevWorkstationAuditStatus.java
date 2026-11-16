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

/**
 * What this workstation's user is told. Carries no transcript content: a notice is not a read of
 * the record.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DevWorkstationAuditStatus {
    @JsonProperty("agent_requests_recorded")
    private Boolean agentRequestsRecorded;

    @JsonProperty("file_access_recorded")
    private Boolean fileAccessRecorded;

    @JsonProperty("preview_posture")
    private PreviewPosture previewPosture;

    @JsonProperty("recording")
    private Boolean recording;

    @JsonProperty("retention_days")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> retentionDays = JsonField.missing();

    @JsonProperty("terminal_commands_recorded")
    private Boolean terminalCommandsRecorded;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DevWorkstationAuditStatus() {}

    private DevWorkstationAuditStatus(Builder builder) {
        this.agentRequestsRecorded = builder.agentRequestsRecorded;
        this.fileAccessRecorded = builder.fileAccessRecorded;
        this.previewPosture = builder.previewPosture;
        this.recording = builder.recording;
        this.retentionDays = builder.retentionDays;
        this.terminalCommandsRecorded = builder.terminalCommandsRecorded;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DevWorkstationAuditStatus}.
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
        builder.agentRequestsRecorded = agentRequestsRecorded;
        builder.fileAccessRecorded = fileAccessRecorded;
        builder.previewPosture = previewPosture;
        builder.recording = recording;
        builder.retentionDays = retentionDays;
        builder.terminalCommandsRecorded = terminalCommandsRecorded;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Requests sent to the agent are recorded.
     *
     * @return the value, never null
     */
    public Boolean agentRequestsRecorded() {
        return Utils.required(agentRequestsRecorded, "agent_requests_recorded");
    }

    /**
     * The IDE's file operations (read, write, upload, download, move, delete, search) are recorded
     * as metadata: who touched which path, how many bytes, never the content.
     *
     * @return the value, never null
     */
    public Boolean fileAccessRecorded() {
        return Utils.required(fileAccessRecorded, "file_access_recorded");
    }

    /**
     * The {@code preview_posture} property.
     *
     * @return the value, never null
     */
    public PreviewPosture previewPosture() {
        return Utils.required(previewPosture, "preview_posture");
    }

    /**
     * Is anything at all being recorded on this workstation?
     *
     * @return the value, never null
     */
    public Boolean recording() {
        return Utils.required(recording, "recording");
    }

    /**
     * Days a record is kept. <code>None</code> when nothing is being recorded.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> retentionDays() {
        return retentionDays.asOptional();
    }

    /**
     * Command lines submitted in a terminal are recorded.
     *
     * @return the value, never null
     */
    public Boolean terminalCommandsRecorded() {
        return Utils.required(terminalCommandsRecorded, "terminal_commands_recorded");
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
        DevWorkstationAuditStatus that = (DevWorkstationAuditStatus) o;
        return Objects.equals(agentRequestsRecorded, that.agentRequestsRecorded)
                && Objects.equals(fileAccessRecorded, that.fileAccessRecorded)
                && Objects.equals(previewPosture, that.previewPosture)
                && Objects.equals(recording, that.recording)
                && Objects.equals(retentionDays, that.retentionDays)
                && Objects.equals(terminalCommandsRecorded, that.terminalCommandsRecorded)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                agentRequestsRecorded,
                fileAccessRecorded,
                previewPosture,
                recording,
                retentionDays,
                terminalCommandsRecorded,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "DevWorkstationAuditStatus{"
                + "agentRequestsRecorded="
                + agentRequestsRecorded
                + ", fileAccessRecorded="
                + fileAccessRecorded
                + ", previewPosture="
                + previewPosture
                + ", recording="
                + recording
                + ", retentionDays="
                + retentionDays
                + ", terminalCommandsRecorded="
                + terminalCommandsRecorded
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DevWorkstationAuditStatus}. */
    public static final class Builder {
        private Boolean agentRequestsRecorded;
        private Boolean fileAccessRecorded;
        private PreviewPosture previewPosture;
        private Boolean recording;
        private JsonField<Integer> retentionDays = JsonField.missing();
        private Boolean terminalCommandsRecorded;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Requests sent to the agent are recorded.
         *
         * @param agentRequestsRecorded the value
         * @return this builder
         */
        public Builder agentRequestsRecorded(Boolean agentRequestsRecorded) {
            this.agentRequestsRecorded = agentRequestsRecorded;
            return this;
        }

        /**
         * The IDE's file operations (read, write, upload, download, move, delete, search) are
         * recorded as metadata: who touched which path, how many bytes, never the content.
         *
         * @param fileAccessRecorded the value
         * @return this builder
         */
        public Builder fileAccessRecorded(Boolean fileAccessRecorded) {
            this.fileAccessRecorded = fileAccessRecorded;
            return this;
        }

        /**
         * The {@code preview_posture} property.
         *
         * @param previewPosture the value
         * @return this builder
         */
        public Builder previewPosture(PreviewPosture previewPosture) {
            this.previewPosture = previewPosture;
            return this;
        }

        /**
         * Is anything at all being recorded on this workstation?
         *
         * @param recording the value
         * @return this builder
         */
        public Builder recording(Boolean recording) {
            this.recording = recording;
            return this;
        }

        /**
         * Days a record is kept. <code>None</code> when nothing is being recorded.
         *
         * @param retentionDays the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder retentionDays(Integer retentionDays) {
            this.retentionDays = JsonField.ofNullable(retentionDays);
            return this;
        }

        /**
         * Command lines submitted in a terminal are recorded.
         *
         * @param terminalCommandsRecorded the value
         * @return this builder
         */
        public Builder terminalCommandsRecorded(Boolean terminalCommandsRecorded) {
            this.terminalCommandsRecorded = terminalCommandsRecorded;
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
         * The {@code DevWorkstationAuditStatus}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DevWorkstationAuditStatus build() {
            Utils.checkRequired(agentRequestsRecorded, "agent_requests_recorded");
            Utils.checkRequired(fileAccessRecorded, "file_access_recorded");
            Utils.checkRequired(previewPosture, "preview_posture");
            Utils.checkRequired(recording, "recording");
            Utils.checkRequired(terminalCommandsRecorded, "terminal_commands_recorded");
            return new DevWorkstationAuditStatus(this);
        }
    }

    /**
     * Parse {@code json} as {@code DevWorkstationAuditStatus}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DevWorkstationAuditStatus fromJson(String json) {
        return Utils.parse(json, DevWorkstationAuditStatus.class);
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
