// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Which IDE file operation a [<code>WorkstationFileAccessLog</code>] records.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class WorkstationFileOp implements ToQueryParam {
    /** The value {@code "read"}. */
    public static final WorkstationFileOp READ = new WorkstationFileOp("read", Value.READ);

    /** The value {@code "write"}. */
    public static final WorkstationFileOp WRITE = new WorkstationFileOp("write", Value.WRITE);

    /** The value {@code "upload"}. */
    public static final WorkstationFileOp UPLOAD = new WorkstationFileOp("upload", Value.UPLOAD);

    /** The value {@code "download"}. */
    public static final WorkstationFileOp DOWNLOAD =
            new WorkstationFileOp("download", Value.DOWNLOAD);

    /** The value {@code "move"}. */
    public static final WorkstationFileOp MOVE = new WorkstationFileOp("move", Value.MOVE);

    /** The value {@code "delete"}. */
    public static final WorkstationFileOp DELETE = new WorkstationFileOp("delete", Value.DELETE);

    /** The value {@code "search"}. */
    public static final WorkstationFileOp SEARCH = new WorkstationFileOp("search", Value.SEARCH);

    private static final Map<String, WorkstationFileOp> constants =
            Map.ofEntries(
                    Map.entry("read", READ),
                    Map.entry("write", WRITE),
                    Map.entry("upload", UPLOAD),
                    Map.entry("download", DOWNLOAD),
                    Map.entry("move", MOVE),
                    Map.entry("delete", DELETE),
                    Map.entry("search", SEARCH));

    private final String value;
    private final Value variant;

    private WorkstationFileOp(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown WorkstationFileOp holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static WorkstationFileOp of(String value) {
        WorkstationFileOp constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new WorkstationFileOp(value, Value._UNKNOWN);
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
                    "unknown WorkstationFileOp: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof WorkstationFileOp
                && Objects.equals(value, ((WorkstationFileOp) o).value);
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
        /** The {@code READ} constant. */
        READ,
        /** The {@code WRITE} constant. */
        WRITE,
        /** The {@code UPLOAD} constant. */
        UPLOAD,
        /** The {@code DOWNLOAD} constant. */
        DOWNLOAD,
        /** The {@code MOVE} constant. */
        MOVE,
        /** The {@code DELETE} constant. */
        DELETE,
        /** The {@code SEARCH} constant. */
        SEARCH
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code READ} constant. */
        READ,
        /** The {@code WRITE} constant. */
        WRITE,
        /** The {@code UPLOAD} constant. */
        UPLOAD,
        /** The {@code DOWNLOAD} constant. */
        DOWNLOAD,
        /** The {@code MOVE} constant. */
        MOVE,
        /** The {@code DELETE} constant. */
        DELETE,
        /** The {@code SEARCH} constant. */
        SEARCH,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
