// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Security rules the platform sets for an organization.
 *
 * <p>Unlike an [<code>OrgFeature</code>](crate::domain::feature_flags::models::OrgFeature) (a
 * sellable entitlement under a Helm kill switch, with plan defaults), a security policy is posture:
 * it tightens or relaxes how a product behaves, is set by platform admins only, and resolves as
 * <code>org override ?? platform default ?? built-in default</code>.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class SecurityPolicy implements ToQueryParam {
    /** The value {@code "container_apps_git_auto_sync"}. */
    public static final SecurityPolicy CONTAINER_APPS_GIT_AUTO_SYNC =
            new SecurityPolicy("container_apps_git_auto_sync", Value.CONTAINER_APPS_GIT_AUTO_SYNC);

    /** The value {@code "container_apps_command_override"}. */
    public static final SecurityPolicy CONTAINER_APPS_COMMAND_OVERRIDE =
            new SecurityPolicy(
                    "container_apps_command_override", Value.CONTAINER_APPS_COMMAND_OVERRIDE);

    /** The value {@code "invitation_links"}. */
    public static final SecurityPolicy INVITATION_LINKS =
            new SecurityPolicy("invitation_links", Value.INVITATION_LINKS);

    /** The value {@code "dev_workstations_service_link_consumer"}. */
    public static final SecurityPolicy DEV_WORKSTATIONS_SERVICE_LINK_CONSUMER =
            new SecurityPolicy(
                    "dev_workstations_service_link_consumer",
                    Value.DEV_WORKSTATIONS_SERVICE_LINK_CONSUMER);

    private static final Map<String, SecurityPolicy> constants =
            Map.ofEntries(
                    Map.entry("container_apps_git_auto_sync", CONTAINER_APPS_GIT_AUTO_SYNC),
                    Map.entry("container_apps_command_override", CONTAINER_APPS_COMMAND_OVERRIDE),
                    Map.entry("invitation_links", INVITATION_LINKS),
                    Map.entry(
                            "dev_workstations_service_link_consumer",
                            DEV_WORKSTATIONS_SERVICE_LINK_CONSUMER));

    private final String value;
    private final Value variant;

    private SecurityPolicy(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown SecurityPolicy holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static SecurityPolicy of(String value) {
        SecurityPolicy constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new SecurityPolicy(value, Value._UNKNOWN);
    }

    /**
     * The value as sent.
     *
     * @return the value
     */
    @JsonValue
    public String asString() {
        return value;
    }

    /**
     * Whether this version of the SDK knows the value.
     *
     * @return whether it is known
     */
    public boolean isKnown() {
        return variant != Value._UNKNOWN;
    }

    /**
     * The value as an enum to switch on, unknown values included.
     *
     * @return the enum, {@code _UNKNOWN} when unknown
     */
    public Value value() {
        return variant;
    }

    /**
     * The value as an enum of the known values only.
     *
     * @return the enum
     * @throws cloud.hyperfluid.exceptions.InvalidDataException when this version of the SDK does
     *     not know the value
     */
    public Known known() {
        if (!isKnown()) {
            throw new cloud.hyperfluid.exceptions.InvalidDataException(
                    "unknown SecurityPolicy: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof SecurityPolicy && Objects.equals(value, ((SecurityPolicy) o).value);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(value);
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }

    /** The values this version of the SDK knows. */
    public enum Known {
        /** The {@code CONTAINER_APPS_GIT_AUTO_SYNC} constant. */
        CONTAINER_APPS_GIT_AUTO_SYNC,
        /** The {@code CONTAINER_APPS_COMMAND_OVERRIDE} constant. */
        CONTAINER_APPS_COMMAND_OVERRIDE,
        /** The {@code INVITATION_LINKS} constant. */
        INVITATION_LINKS,
        /** The {@code DEV_WORKSTATIONS_SERVICE_LINK_CONSUMER} constant. */
        DEV_WORKSTATIONS_SERVICE_LINK_CONSUMER
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code CONTAINER_APPS_GIT_AUTO_SYNC} constant. */
        CONTAINER_APPS_GIT_AUTO_SYNC,
        /** The {@code CONTAINER_APPS_COMMAND_OVERRIDE} constant. */
        CONTAINER_APPS_COMMAND_OVERRIDE,
        /** The {@code INVITATION_LINKS} constant. */
        INVITATION_LINKS,
        /** The {@code DEV_WORKSTATIONS_SERVICE_LINK_CONSUMER} constant. */
        DEV_WORKSTATIONS_SERVICE_LINK_CONSUMER,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
