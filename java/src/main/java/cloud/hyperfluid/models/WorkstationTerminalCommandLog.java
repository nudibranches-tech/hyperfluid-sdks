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
 * Audit payload for one command line submitted in a workstation terminal.
 *
 * <p>METADATA ONLY, and that is a deliberate contract rather than a limitation to be lifted
 * quietly. There is no field for the command text, so no defect in the capture path can put a
 * password into an audit record. See <code>domain::workstation_audit::terminal_capture</code> for
 * why the previous, content-carrying design was withdrawn, and ADR-0045 D2 for the shell-hook
 * mechanism that is the supported route to content.
 *
 * <p>What a reviewer gets: who was at a terminal, when, in which session, and at what volume. What
 * they do not get: what was run. Do not describe this event as a command history.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class WorkstationTerminalCommandLog {
    @JsonProperty("agent_cli")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> agentCli = JsonField.missing();

    @JsonProperty("approximate")
    private Boolean approximate;

    @JsonProperty("connection_id")
    private UUID connectionId;

    @JsonProperty("resource_id")
    private String resourceId;

    @JsonProperty("sequence")
    private Long sequence;

    @JsonProperty("tmux_session")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> tmuxSession = JsonField.missing();

    @JsonProperty("visible_len")
    private Integer visibleLen;

    @JsonProperty("workstation_id")
    private UUID workstationId;

    @JsonProperty("workstation_name")
    private String workstationName;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private WorkstationTerminalCommandLog() {}

    private WorkstationTerminalCommandLog(Builder builder) {
        this.agentCli = builder.agentCli;
        this.approximate = builder.approximate;
        this.connectionId = builder.connectionId;
        this.resourceId = builder.resourceId;
        this.sequence = builder.sequence;
        this.tmuxSession = builder.tmuxSession;
        this.visibleLen = builder.visibleLen;
        this.workstationId = builder.workstationId;
        this.workstationName = builder.workstationName;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code WorkstationTerminalCommandLog}.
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
        builder.agentCli = agentCli;
        builder.approximate = approximate;
        builder.connectionId = connectionId;
        builder.resourceId = resourceId;
        builder.sequence = sequence;
        builder.tmuxSession = tmuxSession;
        builder.visibleLen = visibleLen;
        builder.workstationId = workstationId;
        builder.workstationName = workstationName;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Agent CLI the terminal was launched with (<code>claude</code>), when it is an agent terminal
     * rather than a shell.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> agentCli() {
        return agentCli.asOptional();
    }

    /**
     * The counter met something it does not model (history recall, tab completion, an unmodelled
     * control sequence), so <code>visible_len</code> may not describe what the shell actually ran.
     *
     * @return the value, never null
     */
    public Boolean approximate() {
        return Utils.required(approximate, "approximate");
    }

    /**
     * The terminal WebSocket this line arrived on. See [<code>Self::sequence</code>].
     *
     * @return the value, never null
     */
    public UUID connectionId() {
        return Utils.required(connectionId, "connection_id");
    }

    /**
     * See [<code>WorkstationAgentRequestLog::resource_id</code>].
     *
     * @return the value, never null
     */
    public String resourceId() {
        return Utils.required(resourceId, "resource_id");
    }

    /**
     * Position of this line within one WebSocket connection, from 1.
     *
     * <p>Scoped to <code>connection_id</code>, not to the tmux session: a tmux session outlives its
     * sockets, so a sequence restarting at 1 is a reconnect and not a gap. Without the pair, a
     * reviewer cannot tell those apart.
     *
     * @return the value, never null
     */
    public Long sequence() {
        return Utils.required(sequence, "sequence");
    }

    /**
     * tmux session the line was typed into; <code>None</code> for a plain login shell.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> tmuxSession() {
        return tmuxSession.asOptional();
    }

    /**
     * Characters submitted on the line.
     *
     * @return the value, never null
     */
    public Integer visibleLen() {
        return Utils.required(visibleLen, "visible_len");
    }

    /**
     * The {@code workstation_id} property.
     *
     * @return the value, never null
     */
    public UUID workstationId() {
        return Utils.required(workstationId, "workstation_id");
    }

    /**
     * The {@code workstation_name} property.
     *
     * @return the value, never null
     */
    public String workstationName() {
        return Utils.required(workstationName, "workstation_name");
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
        WorkstationTerminalCommandLog that = (WorkstationTerminalCommandLog) o;
        return Objects.equals(agentCli, that.agentCli)
                && Objects.equals(approximate, that.approximate)
                && Objects.equals(connectionId, that.connectionId)
                && Objects.equals(resourceId, that.resourceId)
                && Objects.equals(sequence, that.sequence)
                && Objects.equals(tmuxSession, that.tmuxSession)
                && Objects.equals(visibleLen, that.visibleLen)
                && Objects.equals(workstationId, that.workstationId)
                && Objects.equals(workstationName, that.workstationName)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                agentCli,
                approximate,
                connectionId,
                resourceId,
                sequence,
                tmuxSession,
                visibleLen,
                workstationId,
                workstationName,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "WorkstationTerminalCommandLog{"
                + "agentCli="
                + agentCli
                + ", approximate="
                + approximate
                + ", connectionId="
                + connectionId
                + ", resourceId="
                + resourceId
                + ", sequence="
                + sequence
                + ", tmuxSession="
                + tmuxSession
                + ", visibleLen="
                + visibleLen
                + ", workstationId="
                + workstationId
                + ", workstationName="
                + workstationName
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link WorkstationTerminalCommandLog}. */
    public static final class Builder {
        private JsonField<String> agentCli = JsonField.missing();
        private Boolean approximate;
        private UUID connectionId;
        private String resourceId;
        private Long sequence;
        private JsonField<String> tmuxSession = JsonField.missing();
        private Integer visibleLen;
        private UUID workstationId;
        private String workstationName;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Agent CLI the terminal was launched with (<code>claude</code>), when it is an agent
         * terminal rather than a shell.
         *
         * @param agentCli the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder agentCli(String agentCli) {
            this.agentCli = JsonField.ofNullable(agentCli);
            return this;
        }

        /**
         * The counter met something it does not model (history recall, tab completion, an
         * unmodelled control sequence), so <code>visible_len</code> may not describe what the shell
         * actually ran.
         *
         * @param approximate the value
         * @return this builder
         */
        public Builder approximate(Boolean approximate) {
            this.approximate = approximate;
            return this;
        }

        /**
         * The terminal WebSocket this line arrived on. See [<code>Self::sequence</code>].
         *
         * @param connectionId the value
         * @return this builder
         */
        public Builder connectionId(UUID connectionId) {
            this.connectionId = connectionId;
            return this;
        }

        /**
         * See [<code>WorkstationAgentRequestLog::resource_id</code>].
         *
         * @param resourceId the value
         * @return this builder
         */
        public Builder resourceId(String resourceId) {
            this.resourceId = resourceId;
            return this;
        }

        /**
         * Position of this line within one WebSocket connection, from 1.
         *
         * <p>Scoped to <code>connection_id</code>, not to the tmux session: a tmux session outlives
         * its sockets, so a sequence restarting at 1 is a reconnect and not a gap. Without the
         * pair, a reviewer cannot tell those apart.
         *
         * @param sequence the value
         * @return this builder
         */
        public Builder sequence(Long sequence) {
            this.sequence = sequence;
            return this;
        }

        /**
         * tmux session the line was typed into; <code>None</code> for a plain login shell.
         *
         * @param tmuxSession the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder tmuxSession(String tmuxSession) {
            this.tmuxSession = JsonField.ofNullable(tmuxSession);
            return this;
        }

        /**
         * Characters submitted on the line.
         *
         * @param visibleLen the value
         * @return this builder
         */
        public Builder visibleLen(Integer visibleLen) {
            this.visibleLen = visibleLen;
            return this;
        }

        /**
         * The {@code workstation_id} property.
         *
         * @param workstationId the value
         * @return this builder
         */
        public Builder workstationId(UUID workstationId) {
            this.workstationId = workstationId;
            return this;
        }

        /**
         * The {@code workstation_name} property.
         *
         * @param workstationName the value
         * @return this builder
         */
        public Builder workstationName(String workstationName) {
            this.workstationName = workstationName;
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
         * The {@code WorkstationTerminalCommandLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public WorkstationTerminalCommandLog build() {
            Utils.checkRequired(approximate, "approximate");
            Utils.checkRequired(connectionId, "connection_id");
            Utils.checkRequired(resourceId, "resource_id");
            Utils.checkRequired(sequence, "sequence");
            Utils.checkRequired(visibleLen, "visible_len");
            Utils.checkRequired(workstationId, "workstation_id");
            Utils.checkRequired(workstationName, "workstation_name");
            return new WorkstationTerminalCommandLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code WorkstationTerminalCommandLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static WorkstationTerminalCommandLog fromJson(String json) {
        return Utils.parse(json, WorkstationTerminalCommandLog.class);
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
