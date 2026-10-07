// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/**
 * Optional parameters of {@code listDataDockDataContainers}, immutable: build them with {@link
 * #builder()}.
 */
public final
class CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersListDataDockDataContainersOptions {
    private final String name;

    private
    CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersListDataDockDataContainersOptions(
            Builder builder) {
        this.name = builder.name;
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
    public static
    CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersListDataDockDataContainersOptions
            none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.name = name;
        return builder;
    }

    /**
     * Filter by exact data container name (names are unique within a data dock).
     *
     * @return the value, empty when unset
     */
    public Optional<String> name() {
        return Optional.ofNullable(name);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersListDataDockDataContainersOptions
                that =
                        (CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersListDataDockDataContainersOptions)
                                o;
        return Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public String toString() {
        return "CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersListDataDockDataContainersOptions{"
                   + "name="
                + name
                + "}";
    }

    /**
     * Builds {@link
     * CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersListDataDockDataContainersOptions}.
     */
    public static final class Builder {
        private String name;

        private Builder() {}

        /**
         * Filter by exact data container name (names are unique within a data dock).
         *
         * @param name the value, null to leave it out
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public
        CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersListDataDockDataContainersOptions
                build() {
            return new CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersListDataDockDataContainersOptions(
                    this);
        }
    }
}
