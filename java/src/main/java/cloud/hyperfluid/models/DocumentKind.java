// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * <code>red_team_run_documents.kind</code>.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class DocumentKind implements ToQueryParam {
    /** The value {@code "report"}. */
    public static final DocumentKind REPORT = new DocumentKind("report", Value.REPORT);

    /** The value {@code "findings_detail"}. */
    public static final DocumentKind FINDINGS_DETAIL =
            new DocumentKind("findings_detail", Value.FINDINGS_DETAIL);

    /** The value {@code "needs_validation"}. */
    public static final DocumentKind NEEDS_VALIDATION =
            new DocumentKind("needs_validation", Value.NEEDS_VALIDATION);

    /** The value {@code "architecture"}. */
    public static final DocumentKind ARCHITECTURE =
            new DocumentKind("architecture", Value.ARCHITECTURE);

    /** The value {@code "findings_raw"}. */
    public static final DocumentKind FINDINGS_RAW =
            new DocumentKind("findings_raw", Value.FINDINGS_RAW);

    /** The value {@code "coverage_ledger_raw"}. */
    public static final DocumentKind COVERAGE_LEDGER_RAW =
            new DocumentKind("coverage_ledger_raw", Value.COVERAGE_LEDGER_RAW);

    /** The value {@code "run_metadata_raw"}. */
    public static final DocumentKind RUN_METADATA_RAW =
            new DocumentKind("run_metadata_raw", Value.RUN_METADATA_RAW);

    private static final Map<String, DocumentKind> constants =
            Map.ofEntries(
                    Map.entry("report", REPORT),
                    Map.entry("findings_detail", FINDINGS_DETAIL),
                    Map.entry("needs_validation", NEEDS_VALIDATION),
                    Map.entry("architecture", ARCHITECTURE),
                    Map.entry("findings_raw", FINDINGS_RAW),
                    Map.entry("coverage_ledger_raw", COVERAGE_LEDGER_RAW),
                    Map.entry("run_metadata_raw", RUN_METADATA_RAW));

    private final String value;
    private final Value variant;

    private DocumentKind(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown DocumentKind holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static DocumentKind of(String value) {
        DocumentKind constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new DocumentKind(value, Value._UNKNOWN);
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
                    "unknown DocumentKind: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof DocumentKind && Objects.equals(value, ((DocumentKind) o).value);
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
        /** The {@code REPORT} constant. */
        REPORT,
        /** The {@code FINDINGS_DETAIL} constant. */
        FINDINGS_DETAIL,
        /** The {@code NEEDS_VALIDATION} constant. */
        NEEDS_VALIDATION,
        /** The {@code ARCHITECTURE} constant. */
        ARCHITECTURE,
        /** The {@code FINDINGS_RAW} constant. */
        FINDINGS_RAW,
        /** The {@code COVERAGE_LEDGER_RAW} constant. */
        COVERAGE_LEDGER_RAW,
        /** The {@code RUN_METADATA_RAW} constant. */
        RUN_METADATA_RAW
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code REPORT} constant. */
        REPORT,
        /** The {@code FINDINGS_DETAIL} constant. */
        FINDINGS_DETAIL,
        /** The {@code NEEDS_VALIDATION} constant. */
        NEEDS_VALIDATION,
        /** The {@code ARCHITECTURE} constant. */
        ARCHITECTURE,
        /** The {@code FINDINGS_RAW} constant. */
        FINDINGS_RAW,
        /** The {@code COVERAGE_LEDGER_RAW} constant. */
        COVERAGE_LEDGER_RAW,
        /** The {@code RUN_METADATA_RAW} constant. */
        RUN_METADATA_RAW,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
