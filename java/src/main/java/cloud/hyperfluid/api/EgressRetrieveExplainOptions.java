// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.models.EgressProtocolDto;

import java.util.Objects;
import java.util.Optional;

/**
 * Optional parameters of {@code retrieveExplain}, immutable: build them with {@link #builder()}.
 */
public final class EgressRetrieveExplainOptions {
    private final String host;
    private final String cidr;
    private final Integer port;
    private final EgressProtocolDto protocol;
    private final String harborId;

    private EgressRetrieveExplainOptions(Builder builder) {
        this.host = builder.host;
        this.cidr = builder.cidr;
        this.port = builder.port;
        this.protocol = builder.protocol;
        this.harborId = builder.harborId;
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
    public static EgressRetrieveExplainOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.host = host;
        builder.cidr = cidr;
        builder.port = port;
        builder.protocol = protocol;
        builder.harborId = harborId;
        return builder;
    }

    /**
     * The {@code host} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<String> host() {
        return Optional.ofNullable(host);
    }

    /**
     * The {@code cidr} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<String> cidr() {
        return Optional.ofNullable(cidr);
    }

    /**
     * The {@code port} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> port() {
        return Optional.ofNullable(port);
    }

    /**
     * The {@code protocol} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<EgressProtocolDto> protocol() {
        return Optional.ofNullable(protocol);
    }

    /**
     * The {@code harbor_id} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<String> harborId() {
        return Optional.ofNullable(harborId);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        EgressRetrieveExplainOptions that = (EgressRetrieveExplainOptions) o;
        return Objects.equals(host, that.host)
                && Objects.equals(cidr, that.cidr)
                && Objects.equals(port, that.port)
                && Objects.equals(protocol, that.protocol)
                && Objects.equals(harborId, that.harborId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(host, cidr, port, protocol, harborId);
    }

    @Override
    public String toString() {
        return "EgressRetrieveExplainOptions{"
                + "host="
                + host
                + ", cidr="
                + cidr
                + ", port="
                + port
                + ", protocol="
                + protocol
                + ", harborId="
                + harborId
                + "}";
    }

    /** Builds {@link EgressRetrieveExplainOptions}. */
    public static final class Builder {
        private String host;
        private String cidr;
        private Integer port;
        private EgressProtocolDto protocol;
        private String harborId;

        private Builder() {}

        /**
         * The {@code host} parameter.
         *
         * @param host the value, null to leave it out
         * @return this builder
         */
        public Builder host(String host) {
            this.host = host;
            return this;
        }

        /**
         * The {@code cidr} parameter.
         *
         * @param cidr the value, null to leave it out
         * @return this builder
         */
        public Builder cidr(String cidr) {
            this.cidr = cidr;
            return this;
        }

        /**
         * The {@code port} parameter.
         *
         * @param port the value, null to leave it out
         * @return this builder
         */
        public Builder port(Integer port) {
            this.port = port;
            return this;
        }

        /**
         * The {@code protocol} parameter.
         *
         * @param protocol the value, null to leave it out
         * @return this builder
         */
        public Builder protocol(EgressProtocolDto protocol) {
            this.protocol = protocol;
            return this;
        }

        /**
         * The {@code harbor_id} parameter.
         *
         * @param harborId the value, null to leave it out
         * @return this builder
         */
        public Builder harborId(String harborId) {
            this.harborId = harborId;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public EgressRetrieveExplainOptions build() {
            return new EgressRetrieveExplainOptions(this);
        }
    }
}
