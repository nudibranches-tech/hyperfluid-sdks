// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * What an SFTP account's login may do, spelled like the console's SFTP accounts API (<code>
 * upload_only</code>, <code>read_only</code>, <code>read_write</code>).
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class SftpAccessSetting implements ToQueryParam {
    /** The value {@code "upload_only"}. */
    public static final SftpAccessSetting UPLOAD_ONLY =
            new SftpAccessSetting("upload_only", Value.UPLOAD_ONLY);

    /** The value {@code "read_only"}. */
    public static final SftpAccessSetting READ_ONLY =
            new SftpAccessSetting("read_only", Value.READ_ONLY);

    /** The value {@code "read_write"}. */
    public static final SftpAccessSetting READ_WRITE =
            new SftpAccessSetting("read_write", Value.READ_WRITE);

    private static final Map<String, SftpAccessSetting> constants =
            Map.ofEntries(
                    Map.entry("upload_only", UPLOAD_ONLY),
                    Map.entry("read_only", READ_ONLY),
                    Map.entry("read_write", READ_WRITE));

    private final String value;
    private final Value variant;

    private SftpAccessSetting(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown SftpAccessSetting holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static SftpAccessSetting of(String value) {
        SftpAccessSetting constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new SftpAccessSetting(value, Value._UNKNOWN);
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
                    "unknown SftpAccessSetting: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof SftpAccessSetting
                && Objects.equals(value, ((SftpAccessSetting) o).value);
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
        /** The {@code UPLOAD_ONLY} constant. */
        UPLOAD_ONLY,
        /** The {@code READ_ONLY} constant. */
        READ_ONLY,
        /** The {@code READ_WRITE} constant. */
        READ_WRITE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code UPLOAD_ONLY} constant. */
        UPLOAD_ONLY,
        /** The {@code READ_ONLY} constant. */
        READ_ONLY,
        /** The {@code READ_WRITE} constant. */
        READ_WRITE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
