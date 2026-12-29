// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * What happened to an archive transfer.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class ArchiveTransferAction implements ToQueryParam {
    /** The value {@code "export_requested"}. */
    public static final ArchiveTransferAction EXPORT_REQUESTED =
            new ArchiveTransferAction("export_requested", Value.EXPORT_REQUESTED);

    /** The value {@code "import_requested"}. */
    public static final ArchiveTransferAction IMPORT_REQUESTED =
            new ArchiveTransferAction("import_requested", Value.IMPORT_REQUESTED);

    /** The value {@code "downloaded"}. */
    public static final ArchiveTransferAction DOWNLOADED =
            new ArchiveTransferAction("downloaded", Value.DOWNLOADED);

    /** The value {@code "expired"}. */
    public static final ArchiveTransferAction EXPIRED =
            new ArchiveTransferAction("expired", Value.EXPIRED);

    private static final Map<String, ArchiveTransferAction> constants =
            Map.ofEntries(
                    Map.entry("export_requested", EXPORT_REQUESTED),
                    Map.entry("import_requested", IMPORT_REQUESTED),
                    Map.entry("downloaded", DOWNLOADED),
                    Map.entry("expired", EXPIRED));

    private final String value;
    private final Value variant;

    private ArchiveTransferAction(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ArchiveTransferAction holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ArchiveTransferAction of(String value) {
        ArchiveTransferAction constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ArchiveTransferAction(value, Value._UNKNOWN);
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
                    "unknown ArchiveTransferAction: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ArchiveTransferAction
                && Objects.equals(value, ((ArchiveTransferAction) o).value);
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
        /** The {@code EXPORT_REQUESTED} constant. */
        EXPORT_REQUESTED,
        /** The {@code IMPORT_REQUESTED} constant. */
        IMPORT_REQUESTED,
        /** The {@code DOWNLOADED} constant. */
        DOWNLOADED,
        /** The {@code EXPIRED} constant. */
        EXPIRED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code EXPORT_REQUESTED} constant. */
        EXPORT_REQUESTED,
        /** The {@code IMPORT_REQUESTED} constant. */
        IMPORT_REQUESTED,
        /** The {@code DOWNLOADED} constant. */
        DOWNLOADED,
        /** The {@code EXPIRED} constant. */
        EXPIRED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
