// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * The protocol an object-storage gateway decision was served over: <code>sftp</code> for the SFTP
 * front, <code>s3</code> for the S3 API (whose records carry no <code>protocol</code> at all).
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class AuditLogProtocol implements ToQueryParam {
    /** The value {@code "s3"}. */
    public static final AuditLogProtocol S3 = new AuditLogProtocol("s3", Value.S3);

    /** The value {@code "sftp"}. */
    public static final AuditLogProtocol SFTP = new AuditLogProtocol("sftp", Value.SFTP);

    private static final Map<String, AuditLogProtocol> constants =
            Map.ofEntries(Map.entry("s3", S3), Map.entry("sftp", SFTP));

    private final String value;
    private final Value variant;

    private AuditLogProtocol(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown AuditLogProtocol holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static AuditLogProtocol of(String value) {
        AuditLogProtocol constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new AuditLogProtocol(value, Value._UNKNOWN);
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
                    "unknown AuditLogProtocol: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof AuditLogProtocol && Objects.equals(value, ((AuditLogProtocol) o).value);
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
        /** The {@code S3} constant. */
        S3,
        /** The {@code SFTP} constant. */
        SFTP
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code S3} constant. */
        S3,
        /** The {@code SFTP} constant. */
        SFTP,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
