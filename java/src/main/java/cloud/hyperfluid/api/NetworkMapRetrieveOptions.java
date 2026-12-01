// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.models.NetworkDirection;
import cloud.hyperfluid.models.NetworkVerdict;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code retrieve}, immutable: build them with {@link #builder()}. */
public final class NetworkMapRetrieveOptions {
    private final Long sinceSecs;
    private final NetworkDirection direction;
    private final NetworkVerdict verdict;
    private final Boolean externalOnly;
    private final String resourceKind;
    private final String resourceName;
    private final Boolean includeDeclared;

    private NetworkMapRetrieveOptions(Builder builder) {
        this.sinceSecs = builder.sinceSecs;
        this.direction = builder.direction;
        this.verdict = builder.verdict;
        this.externalOnly = builder.externalOnly;
        this.resourceKind = builder.resourceKind;
        this.resourceName = builder.resourceName;
        this.includeDeclared = builder.includeDeclared;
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
    public static NetworkMapRetrieveOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.sinceSecs = sinceSecs;
        builder.direction = direction;
        builder.verdict = verdict;
        builder.externalOnly = externalOnly;
        builder.resourceKind = resourceKind;
        builder.resourceName = resourceName;
        builder.includeDeclared = includeDeclared;
        return builder;
    }

    /**
     * Edges seen within this many seconds. Default 30 days; from 60 seconds to the retention (90
     * days), anything else is a 400.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> sinceSecs() {
        return Optional.ofNullable(sinceSecs);
    }

    /**
     * The {@code direction} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<NetworkDirection> direction() {
        return Optional.ofNullable(direction);
    }

    /**
     * The {@code verdict} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<NetworkVerdict> verdict() {
        return Optional.ofNullable(verdict);
    }

    /**
     * Only the edges with an external peer at one end.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> externalOnly() {
        return Optional.ofNullable(externalOnly);
    }

    /**
     * Only the edges of this resource (with <code>resource_name</code>): its kind, as the nodes
     * name it (<code>ContainerApp</code>, <code>ManagedPostgreSQL</code>, <code>HfVirtualMachine
     * </code>…).
     *
     * @return the value, empty when unset
     */
    public Optional<String> resourceKind() {
        return Optional.ofNullable(resourceKind);
    }

    /**
     * The {@code resource_name} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<String> resourceName() {
        return Optional.ofNullable(resourceName);
    }

    /**
     * Adds the declared links that no observed edge matches, as edges with <code>observed: false
     * </code>. Default <code>false</code>. Honoured only for a caller who holds <code>
     * ServiceLinkRead</code> on the environment, and only without <code>verdict</code> or <code>
     * external_only</code>, and with <code>direction</code> unset or <code>internal</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> includeDeclared() {
        return Optional.ofNullable(includeDeclared);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        NetworkMapRetrieveOptions that = (NetworkMapRetrieveOptions) o;
        return Objects.equals(sinceSecs, that.sinceSecs)
                && Objects.equals(direction, that.direction)
                && Objects.equals(verdict, that.verdict)
                && Objects.equals(externalOnly, that.externalOnly)
                && Objects.equals(resourceKind, that.resourceKind)
                && Objects.equals(resourceName, that.resourceName)
                && Objects.equals(includeDeclared, that.includeDeclared);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                sinceSecs,
                direction,
                verdict,
                externalOnly,
                resourceKind,
                resourceName,
                includeDeclared);
    }

    @Override
    public String toString() {
        return "NetworkMapRetrieveOptions{"
                + "sinceSecs="
                + sinceSecs
                + ", direction="
                + direction
                + ", verdict="
                + verdict
                + ", externalOnly="
                + externalOnly
                + ", resourceKind="
                + resourceKind
                + ", resourceName="
                + resourceName
                + ", includeDeclared="
                + includeDeclared
                + "}";
    }

    /** Builds {@link NetworkMapRetrieveOptions}. */
    public static final class Builder {
        private Long sinceSecs;
        private NetworkDirection direction;
        private NetworkVerdict verdict;
        private Boolean externalOnly;
        private String resourceKind;
        private String resourceName;
        private Boolean includeDeclared;

        private Builder() {}

        /**
         * Edges seen within this many seconds. Default 30 days; from 60 seconds to the retention
         * (90 days), anything else is a 400.
         *
         * @param sinceSecs the value, null to leave it out
         * @return this builder
         */
        public Builder sinceSecs(Long sinceSecs) {
            this.sinceSecs = sinceSecs;
            return this;
        }

        /**
         * The {@code direction} parameter.
         *
         * @param direction the value, null to leave it out
         * @return this builder
         */
        public Builder direction(NetworkDirection direction) {
            this.direction = direction;
            return this;
        }

        /**
         * The {@code verdict} parameter.
         *
         * @param verdict the value, null to leave it out
         * @return this builder
         */
        public Builder verdict(NetworkVerdict verdict) {
            this.verdict = verdict;
            return this;
        }

        /**
         * Only the edges with an external peer at one end.
         *
         * @param externalOnly the value, null to leave it out
         * @return this builder
         */
        public Builder externalOnly(Boolean externalOnly) {
            this.externalOnly = externalOnly;
            return this;
        }

        /**
         * Only the edges of this resource (with <code>resource_name</code>): its kind, as the nodes
         * name it (<code>ContainerApp</code>, <code>ManagedPostgreSQL</code>, <code>
         * HfVirtualMachine</code>…).
         *
         * @param resourceKind the value, null to leave it out
         * @return this builder
         */
        public Builder resourceKind(String resourceKind) {
            this.resourceKind = resourceKind;
            return this;
        }

        /**
         * The {@code resource_name} parameter.
         *
         * @param resourceName the value, null to leave it out
         * @return this builder
         */
        public Builder resourceName(String resourceName) {
            this.resourceName = resourceName;
            return this;
        }

        /**
         * Adds the declared links that no observed edge matches, as edges with <code>
         * observed: false</code>. Default <code>false</code>. Honoured only for a caller who holds
         * <code>ServiceLinkRead</code> on the environment, and only without <code>verdict</code> or
         * <code>external_only</code>, and with <code>direction</code> unset or <code>internal
         * </code>.
         *
         * @param includeDeclared the value, null to leave it out
         * @return this builder
         */
        public Builder includeDeclared(Boolean includeDeclared) {
            this.includeDeclared = includeDeclared;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public NetworkMapRetrieveOptions build() {
            return new NetworkMapRetrieveOptions(this);
        }
    }
}
