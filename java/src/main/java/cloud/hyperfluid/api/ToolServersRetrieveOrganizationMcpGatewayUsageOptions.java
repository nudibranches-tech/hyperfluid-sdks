// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.models.CallOutcome;

import java.time.OffsetDateTime;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * Optional parameters of {@code retrieveOrganizationMcpGatewayUsage}, immutable: build them with
 * {@link #builder()}.
 */
public final class ToolServersRetrieveOrganizationMcpGatewayUsageOptions {
    private final OffsetDateTime from;
    private final OffsetDateTime to;
    private final String server;
    private final String tool;
    private final UUID caller;
    private final CallOutcome outcome;

    private ToolServersRetrieveOrganizationMcpGatewayUsageOptions(Builder builder) {
        this.from = builder.from;
        this.to = builder.to;
        this.server = builder.server;
        this.tool = builder.tool;
        this.caller = builder.caller;
        this.outcome = builder.outcome;
    }

    /**
     * A builder of parameters.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * No parameters.
     *
     * @return empty parameters
     */
    public static ToolServersRetrieveOrganizationMcpGatewayUsageOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.from = from;
        builder.to = to;
        builder.server = server;
        builder.tool = tool;
        builder.caller = caller;
        builder.outcome = outcome;
        return builder;
    }

    /**
     * RFC 3339. Seven days before <code>to</code> when left out. A period is at most 92 days.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> from() {
        return Optional.ofNullable(from);
    }

    /**
     * RFC 3339, exclusive. Now when left out.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> to() {
        return Optional.ofNullable(to);
    }

    /**
     * Name of a server.
     *
     * @return the value, empty when unset
     */
    public Optional<String> server() {
        return Optional.ofNullable(server);
    }

    /**
     * Name of a tool.
     *
     * @return the value, empty when unset
     */
    public Optional<String> tool() {
        return Optional.ofNullable(tool);
    }

    /**
     * Id of a caller, as answered.
     *
     * @return the value, empty when unset
     */
    public Optional<UUID> caller() {
        return Optional.ofNullable(caller);
    }

    /**
     * The {@code outcome} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<CallOutcome> outcome() {
        return Optional.ofNullable(outcome);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        ToolServersRetrieveOrganizationMcpGatewayUsageOptions that =
                (ToolServersRetrieveOrganizationMcpGatewayUsageOptions) o;
        return Objects.equals(from, that.from)
                && Objects.equals(to, that.to)
                && Objects.equals(server, that.server)
                && Objects.equals(tool, that.tool)
                && Objects.equals(caller, that.caller)
                && Objects.equals(outcome, that.outcome);
    }

    @Override
    public int hashCode() {
        return Objects.hash(from, to, server, tool, caller, outcome);
    }

    @Override
    public String toString() {
        return "ToolServersRetrieveOrganizationMcpGatewayUsageOptions{"
                + "from="
                + from
                + ", to="
                + to
                + ", server="
                + server
                + ", tool="
                + tool
                + ", caller="
                + caller
                + ", outcome="
                + outcome
                + "}";
    }

    /** Builds {@link ToolServersRetrieveOrganizationMcpGatewayUsageOptions}. */
    public static final class Builder {
        private OffsetDateTime from;
        private OffsetDateTime to;
        private String server;
        private String tool;
        private UUID caller;
        private CallOutcome outcome;

        private Builder() {}

        /**
         * RFC 3339. Seven days before <code>to</code> when left out. A period is at most 92 days.
         *
         * @param from the value, null to leave it out
         * @return this builder
         */
        public Builder from(OffsetDateTime from) {
            this.from = from;
            return this;
        }

        /**
         * RFC 3339, exclusive. Now when left out.
         *
         * @param to the value, null to leave it out
         * @return this builder
         */
        public Builder to(OffsetDateTime to) {
            this.to = to;
            return this;
        }

        /**
         * Name of a server.
         *
         * @param server the value, null to leave it out
         * @return this builder
         */
        public Builder server(String server) {
            this.server = server;
            return this;
        }

        /**
         * Name of a tool.
         *
         * @param tool the value, null to leave it out
         * @return this builder
         */
        public Builder tool(String tool) {
            this.tool = tool;
            return this;
        }

        /**
         * Id of a caller, as answered.
         *
         * @param caller the value, null to leave it out
         * @return this builder
         */
        public Builder caller(UUID caller) {
            this.caller = caller;
            return this;
        }

        /**
         * The {@code outcome} parameter.
         *
         * @param outcome the value, null to leave it out
         * @return this builder
         */
        public Builder outcome(CallOutcome outcome) {
            this.outcome = outcome;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public ToolServersRetrieveOrganizationMcpGatewayUsageOptions build() {
            return new ToolServersRetrieveOrganizationMcpGatewayUsageOptions(this);
        }
    }
}
