// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Which kind of principal an audited <code>oauth_id</code> resolved to. <code>Platform</code> is a
 * client the operator provisioned for the platform's own components in the org's realm (Bifrost,
 * the dock's Trino OAuth client, object-storage STS — see <code>platform_identities</code>). <code>
 * Unknown</code> covers both a human with no <code>user_identities</code> row yet and a subject
 * nobody owns.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class AuditActorKind implements ToQueryParam {
    /** The value {@code "user"}. */
    public static final AuditActorKind USER = new AuditActorKind("user", Value.USER);

    /** The value {@code "service_account"}. */
    public static final AuditActorKind SERVICE_ACCOUNT =
            new AuditActorKind("service_account", Value.SERVICE_ACCOUNT);

    /** The value {@code "platform"}. */
    public static final AuditActorKind PLATFORM = new AuditActorKind("platform", Value.PLATFORM);

    /** The value {@code "unknown"}. */
    public static final AuditActorKind UNKNOWN = new AuditActorKind("unknown", Value.UNKNOWN);

    private static final Map<String, AuditActorKind> constants =
            Map.ofEntries(
                    Map.entry("user", USER),
                    Map.entry("service_account", SERVICE_ACCOUNT),
                    Map.entry("platform", PLATFORM),
                    Map.entry("unknown", UNKNOWN));

    private final String value;
    private final Value variant;

    private AuditActorKind(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown AuditActorKind holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static AuditActorKind of(String value) {
        AuditActorKind constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new AuditActorKind(value, Value._UNKNOWN);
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
                    "unknown AuditActorKind: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof AuditActorKind && Objects.equals(value, ((AuditActorKind) o).value);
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
        /** The {@code USER} constant. */
        USER,
        /** The {@code SERVICE_ACCOUNT} constant. */
        SERVICE_ACCOUNT,
        /** The {@code PLATFORM} constant. */
        PLATFORM,
        /** The {@code UNKNOWN} constant. */
        UNKNOWN
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code USER} constant. */
        USER,
        /** The {@code SERVICE_ACCOUNT} constant. */
        SERVICE_ACCOUNT,
        /** The {@code PLATFORM} constant. */
        PLATFORM,
        /** The {@code UNKNOWN} constant. */
        UNKNOWN,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
