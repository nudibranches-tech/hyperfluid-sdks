// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * What a [<code>PlatformUplinkEventLog</code>] records. Closed: each writer accepts one subset ([
 * <code>Self::subset</code>]) and refuses the others.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class PlatformUplinkAction implements ToQueryParam {
    /** The value {@code "uplink_read"}. */
    public static final PlatformUplinkAction UPLINK_READ =
            new PlatformUplinkAction("uplink_read", Value.UPLINK_READ);

    /** The value {@code "created"}. */
    public static final PlatformUplinkAction CREATED =
            new PlatformUplinkAction("created", Value.CREATED);

    /** The value {@code "updated"}. */
    public static final PlatformUplinkAction UPDATED =
            new PlatformUplinkAction("updated", Value.UPDATED);

    /** The value {@code "paused"}. */
    public static final PlatformUplinkAction PAUSED =
            new PlatformUplinkAction("paused", Value.PAUSED);

    /** The value {@code "resumed"}. */
    public static final PlatformUplinkAction RESUMED =
            new PlatformUplinkAction("resumed", Value.RESUMED);

    /** The value {@code "deleted"}. */
    public static final PlatformUplinkAction DELETED =
            new PlatformUplinkAction("deleted", Value.DELETED);

    /** The value {@code "key_rotation_requested"}. */
    public static final PlatformUplinkAction KEY_ROTATION_REQUESTED =
            new PlatformUplinkAction("key_rotation_requested", Value.KEY_ROTATION_REQUESTED);

    /** The value {@code "key_promotion_requested"}. */
    public static final PlatformUplinkAction KEY_PROMOTION_REQUESTED =
            new PlatformUplinkAction("key_promotion_requested", Value.KEY_PROMOTION_REQUESTED);

    /** The value {@code "spec_observed"}. */
    public static final PlatformUplinkAction SPEC_OBSERVED =
            new PlatformUplinkAction("spec_observed", Value.SPEC_OBSERVED);

    /** The value {@code "key_created"}. */
    public static final PlatformUplinkAction KEY_CREATED =
            new PlatformUplinkAction("key_created", Value.KEY_CREATED);

    /** The value {@code "key_staged"}. */
    public static final PlatformUplinkAction KEY_STAGED =
            new PlatformUplinkAction("key_staged", Value.KEY_STAGED);

    /** The value {@code "key_rotation_ignored_pending"}. */
    public static final PlatformUplinkAction KEY_ROTATION_IGNORED_PENDING =
            new PlatformUplinkAction(
                    "key_rotation_ignored_pending", Value.KEY_ROTATION_IGNORED_PENDING);

    /** The value {@code "key_promoted"}. */
    public static final PlatformUplinkAction KEY_PROMOTED =
            new PlatformUplinkAction("key_promoted", Value.KEY_PROMOTED);

    /** The value {@code "key_promotion_rolled_back"}. */
    public static final PlatformUplinkAction KEY_PROMOTION_ROLLED_BACK =
            new PlatformUplinkAction("key_promotion_rolled_back", Value.KEY_PROMOTION_ROLLED_BACK);

    /** The value {@code "key_promotion_ignored"}. */
    public static final PlatformUplinkAction KEY_PROMOTION_IGNORED =
            new PlatformUplinkAction("key_promotion_ignored", Value.KEY_PROMOTION_IGNORED);

    /** The value {@code "key_deleted"}. */
    public static final PlatformUplinkAction KEY_DELETED =
            new PlatformUplinkAction("key_deleted", Value.KEY_DELETED);

    /** The value {@code "connected"}. */
    public static final PlatformUplinkAction CONNECTED =
            new PlatformUplinkAction("connected", Value.CONNECTED);

    /** The value {@code "disconnected"}. */
    public static final PlatformUplinkAction DISCONNECTED =
            new PlatformUplinkAction("disconnected", Value.DISCONNECTED);

    /** The value {@code "rejected"}. */
    public static final PlatformUplinkAction REJECTED =
            new PlatformUplinkAction("rejected", Value.REJECTED);

    /** The value {@code "paired"}. */
    public static final PlatformUplinkAction PAIRED =
            new PlatformUplinkAction("paired", Value.PAIRED);

    /** The value {@code "classes_accepted"}. */
    public static final PlatformUplinkAction CLASSES_ACCEPTED =
            new PlatformUplinkAction("classes_accepted", Value.CLASSES_ACCEPTED);

    /** The value {@code "resync_received"}. */
    public static final PlatformUplinkAction RESYNC_RECEIVED =
            new PlatformUplinkAction("resync_received", Value.RESYNC_RECEIVED);

    /** The value {@code "protocol_violation"}. */
    public static final PlatformUplinkAction PROTOCOL_VIOLATION =
            new PlatformUplinkAction("protocol_violation", Value.PROTOCOL_VIOLATION);

    /** The value {@code "day_sent"}. */
    public static final PlatformUplinkAction DAY_SENT =
            new PlatformUplinkAction("day_sent", Value.DAY_SENT);

    /** The value {@code "quotas_sent"}. */
    public static final PlatformUplinkAction QUOTAS_SENT =
            new PlatformUplinkAction("quotas_sent", Value.QUOTAS_SENT);

    /** The value {@code "organizations_sent"}. */
    public static final PlatformUplinkAction ORGANIZATIONS_SENT =
            new PlatformUplinkAction("organizations_sent", Value.ORGANIZATIONS_SENT);

    /** The value {@code "capacity_sent"}. */
    public static final PlatformUplinkAction CAPACITY_SENT =
            new PlatformUplinkAction("capacity_sent", Value.CAPACITY_SENT);

    private static final Map<String, PlatformUplinkAction> constants =
            Map.ofEntries(
                    Map.entry("uplink_read", UPLINK_READ),
                    Map.entry("created", CREATED),
                    Map.entry("updated", UPDATED),
                    Map.entry("paused", PAUSED),
                    Map.entry("resumed", RESUMED),
                    Map.entry("deleted", DELETED),
                    Map.entry("key_rotation_requested", KEY_ROTATION_REQUESTED),
                    Map.entry("key_promotion_requested", KEY_PROMOTION_REQUESTED),
                    Map.entry("spec_observed", SPEC_OBSERVED),
                    Map.entry("key_created", KEY_CREATED),
                    Map.entry("key_staged", KEY_STAGED),
                    Map.entry("key_rotation_ignored_pending", KEY_ROTATION_IGNORED_PENDING),
                    Map.entry("key_promoted", KEY_PROMOTED),
                    Map.entry("key_promotion_rolled_back", KEY_PROMOTION_ROLLED_BACK),
                    Map.entry("key_promotion_ignored", KEY_PROMOTION_IGNORED),
                    Map.entry("key_deleted", KEY_DELETED),
                    Map.entry("connected", CONNECTED),
                    Map.entry("disconnected", DISCONNECTED),
                    Map.entry("rejected", REJECTED),
                    Map.entry("paired", PAIRED),
                    Map.entry("classes_accepted", CLASSES_ACCEPTED),
                    Map.entry("resync_received", RESYNC_RECEIVED),
                    Map.entry("protocol_violation", PROTOCOL_VIOLATION),
                    Map.entry("day_sent", DAY_SENT),
                    Map.entry("quotas_sent", QUOTAS_SENT),
                    Map.entry("organizations_sent", ORGANIZATIONS_SENT),
                    Map.entry("capacity_sent", CAPACITY_SENT));

    private final String value;
    private final Value variant;

    private PlatformUplinkAction(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown PlatformUplinkAction holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static PlatformUplinkAction of(String value) {
        PlatformUplinkAction constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new PlatformUplinkAction(value, Value._UNKNOWN);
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
                    "unknown PlatformUplinkAction: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof PlatformUplinkAction
                && Objects.equals(value, ((PlatformUplinkAction) o).value);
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
        /** The {@code UPLINK_READ} constant. */
        UPLINK_READ,
        /** The {@code CREATED} constant. */
        CREATED,
        /** The {@code UPDATED} constant. */
        UPDATED,
        /** The {@code PAUSED} constant. */
        PAUSED,
        /** The {@code RESUMED} constant. */
        RESUMED,
        /** The {@code DELETED} constant. */
        DELETED,
        /** The {@code KEY_ROTATION_REQUESTED} constant. */
        KEY_ROTATION_REQUESTED,
        /** The {@code KEY_PROMOTION_REQUESTED} constant. */
        KEY_PROMOTION_REQUESTED,
        /** The {@code SPEC_OBSERVED} constant. */
        SPEC_OBSERVED,
        /** The {@code KEY_CREATED} constant. */
        KEY_CREATED,
        /** The {@code KEY_STAGED} constant. */
        KEY_STAGED,
        /** The {@code KEY_ROTATION_IGNORED_PENDING} constant. */
        KEY_ROTATION_IGNORED_PENDING,
        /** The {@code KEY_PROMOTED} constant. */
        KEY_PROMOTED,
        /** The {@code KEY_PROMOTION_ROLLED_BACK} constant. */
        KEY_PROMOTION_ROLLED_BACK,
        /** The {@code KEY_PROMOTION_IGNORED} constant. */
        KEY_PROMOTION_IGNORED,
        /** The {@code KEY_DELETED} constant. */
        KEY_DELETED,
        /** The {@code CONNECTED} constant. */
        CONNECTED,
        /** The {@code DISCONNECTED} constant. */
        DISCONNECTED,
        /** The {@code REJECTED} constant. */
        REJECTED,
        /** The {@code PAIRED} constant. */
        PAIRED,
        /** The {@code CLASSES_ACCEPTED} constant. */
        CLASSES_ACCEPTED,
        /** The {@code RESYNC_RECEIVED} constant. */
        RESYNC_RECEIVED,
        /** The {@code PROTOCOL_VIOLATION} constant. */
        PROTOCOL_VIOLATION,
        /** The {@code DAY_SENT} constant. */
        DAY_SENT,
        /** The {@code QUOTAS_SENT} constant. */
        QUOTAS_SENT,
        /** The {@code ORGANIZATIONS_SENT} constant. */
        ORGANIZATIONS_SENT,
        /** The {@code CAPACITY_SENT} constant. */
        CAPACITY_SENT
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code UPLINK_READ} constant. */
        UPLINK_READ,
        /** The {@code CREATED} constant. */
        CREATED,
        /** The {@code UPDATED} constant. */
        UPDATED,
        /** The {@code PAUSED} constant. */
        PAUSED,
        /** The {@code RESUMED} constant. */
        RESUMED,
        /** The {@code DELETED} constant. */
        DELETED,
        /** The {@code KEY_ROTATION_REQUESTED} constant. */
        KEY_ROTATION_REQUESTED,
        /** The {@code KEY_PROMOTION_REQUESTED} constant. */
        KEY_PROMOTION_REQUESTED,
        /** The {@code SPEC_OBSERVED} constant. */
        SPEC_OBSERVED,
        /** The {@code KEY_CREATED} constant. */
        KEY_CREATED,
        /** The {@code KEY_STAGED} constant. */
        KEY_STAGED,
        /** The {@code KEY_ROTATION_IGNORED_PENDING} constant. */
        KEY_ROTATION_IGNORED_PENDING,
        /** The {@code KEY_PROMOTED} constant. */
        KEY_PROMOTED,
        /** The {@code KEY_PROMOTION_ROLLED_BACK} constant. */
        KEY_PROMOTION_ROLLED_BACK,
        /** The {@code KEY_PROMOTION_IGNORED} constant. */
        KEY_PROMOTION_IGNORED,
        /** The {@code KEY_DELETED} constant. */
        KEY_DELETED,
        /** The {@code CONNECTED} constant. */
        CONNECTED,
        /** The {@code DISCONNECTED} constant. */
        DISCONNECTED,
        /** The {@code REJECTED} constant. */
        REJECTED,
        /** The {@code PAIRED} constant. */
        PAIRED,
        /** The {@code CLASSES_ACCEPTED} constant. */
        CLASSES_ACCEPTED,
        /** The {@code RESYNC_RECEIVED} constant. */
        RESYNC_RECEIVED,
        /** The {@code PROTOCOL_VIOLATION} constant. */
        PROTOCOL_VIOLATION,
        /** The {@code DAY_SENT} constant. */
        DAY_SENT,
        /** The {@code QUOTAS_SENT} constant. */
        QUOTAS_SENT,
        /** The {@code ORGANIZATIONS_SENT} constant. */
        ORGANIZATIONS_SENT,
        /** The {@code CAPACITY_SENT} constant. */
        CAPACITY_SENT,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
