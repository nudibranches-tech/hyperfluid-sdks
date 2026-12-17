// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Why a pipeline can only be rescheduled.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class PipelineEditLimit implements ToQueryParam {
    /** The value {@code "file_router"}. */
    public static final PipelineEditLimit FILE_ROUTER =
            new PipelineEditLimit("file_router", Value.FILE_ROUTER);

    /** The value {@code "import_api_copy"}. */
    public static final PipelineEditLimit IMPORT_API_COPY =
            new PipelineEditLimit("import_api_copy", Value.IMPORT_API_COPY);

    /** The value {@code "unrecognized_definition"}. */
    public static final PipelineEditLimit UNRECOGNIZED_DEFINITION =
            new PipelineEditLimit("unrecognized_definition", Value.UNRECOGNIZED_DEFINITION);

    private static final Map<String, PipelineEditLimit> constants =
            Map.ofEntries(
                    Map.entry("file_router", FILE_ROUTER),
                    Map.entry("import_api_copy", IMPORT_API_COPY),
                    Map.entry("unrecognized_definition", UNRECOGNIZED_DEFINITION));

    private final String value;
    private final Value variant;

    private PipelineEditLimit(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown PipelineEditLimit holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static PipelineEditLimit of(String value) {
        PipelineEditLimit constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new PipelineEditLimit(value, Value._UNKNOWN);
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
                    "unknown PipelineEditLimit: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof PipelineEditLimit
                && Objects.equals(value, ((PipelineEditLimit) o).value);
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
        /** The {@code FILE_ROUTER} constant. */
        FILE_ROUTER,
        /** The {@code IMPORT_API_COPY} constant. */
        IMPORT_API_COPY,
        /** The {@code UNRECOGNIZED_DEFINITION} constant. */
        UNRECOGNIZED_DEFINITION
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code FILE_ROUTER} constant. */
        FILE_ROUTER,
        /** The {@code IMPORT_API_COPY} constant. */
        IMPORT_API_COPY,
        /** The {@code UNRECOGNIZED_DEFINITION} constant. */
        UNRECOGNIZED_DEFINITION,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
