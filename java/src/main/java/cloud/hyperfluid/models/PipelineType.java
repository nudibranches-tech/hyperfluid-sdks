// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Values this version of the SDK does not know are kept, and sent back unchanged: {@link #value()}
 * is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on them.
 */
public final class PipelineType implements ToQueryParam {
    /** The value {@code "Markitdown"}. */
    public static final PipelineType MARKITDOWN = new PipelineType("Markitdown", Value.MARKITDOWN);

    /** The value {@code "HephaistosPdfeed"}. */
    public static final PipelineType HEPHAISTOS_PDFEED =
            new PipelineType("HephaistosPdfeed", Value.HEPHAISTOS_PDFEED);

    /** The value {@code "Labelizer"}. */
    public static final PipelineType LABELIZER = new PipelineType("Labelizer", Value.LABELIZER);

    /** The value {@code "FileRouter"}. */
    public static final PipelineType FILE_ROUTER =
            new PipelineType("FileRouter", Value.FILE_ROUTER);

    /** The value {@code "Copy"}. */
    public static final PipelineType COPY = new PipelineType("Copy", Value.COPY);

    /** The value {@code "FileSorter"}. */
    public static final PipelineType FILE_SORTER =
            new PipelineType("FileSorter", Value.FILE_SORTER);

    /** The value {@code "PageSplitter"}. */
    public static final PipelineType PAGE_SPLITTER =
            new PipelineType("PageSplitter", Value.PAGE_SPLITTER);

    /** The value {@code "Omnifeed"}. */
    public static final PipelineType OMNIFEED = new PipelineType("Omnifeed", Value.OMNIFEED);

    /** The value {@code "ContextEnricher"}. */
    public static final PipelineType CONTEXT_ENRICHER =
            new PipelineType("ContextEnricher", Value.CONTEXT_ENRICHER);

    /** The value {@code "OpenData"}. */
    public static final PipelineType OPEN_DATA = new PipelineType("OpenData", Value.OPEN_DATA);

    /** The value {@code "GDriveConnector"}. */
    public static final PipelineType G_DRIVE_CONNECTOR =
            new PipelineType("GDriveConnector", Value.G_DRIVE_CONNECTOR);

    /** The value {@code "InboundEmail"}. */
    public static final PipelineType INBOUND_EMAIL =
            new PipelineType("InboundEmail", Value.INBOUND_EMAIL);

    /** The value {@code "SharePointConnector"}. */
    public static final PipelineType SHARE_POINT_CONNECTOR =
            new PipelineType("SharePointConnector", Value.SHARE_POINT_CONNECTOR);

    /** The value {@code "DecisionScan"}. */
    public static final PipelineType DECISION_SCAN =
            new PipelineType("DecisionScan", Value.DECISION_SCAN);

    private static final Map<String, PipelineType> constants =
            Map.ofEntries(
                    Map.entry("Markitdown", MARKITDOWN),
                    Map.entry("HephaistosPdfeed", HEPHAISTOS_PDFEED),
                    Map.entry("Labelizer", LABELIZER),
                    Map.entry("FileRouter", FILE_ROUTER),
                    Map.entry("Copy", COPY),
                    Map.entry("FileSorter", FILE_SORTER),
                    Map.entry("PageSplitter", PAGE_SPLITTER),
                    Map.entry("Omnifeed", OMNIFEED),
                    Map.entry("ContextEnricher", CONTEXT_ENRICHER),
                    Map.entry("OpenData", OPEN_DATA),
                    Map.entry("GDriveConnector", G_DRIVE_CONNECTOR),
                    Map.entry("InboundEmail", INBOUND_EMAIL),
                    Map.entry("SharePointConnector", SHARE_POINT_CONNECTOR),
                    Map.entry("DecisionScan", DECISION_SCAN));

    private final String value;
    private final Value variant;

    private PipelineType(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown PipelineType holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static PipelineType of(String value) {
        PipelineType constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new PipelineType(value, Value._UNKNOWN);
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
                    "unknown PipelineType: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof PipelineType && Objects.equals(value, ((PipelineType) o).value);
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
        /** The {@code MARKITDOWN} constant. */
        MARKITDOWN,
        /** The {@code HEPHAISTOS_PDFEED} constant. */
        HEPHAISTOS_PDFEED,
        /** The {@code LABELIZER} constant. */
        LABELIZER,
        /** The {@code FILE_ROUTER} constant. */
        FILE_ROUTER,
        /** The {@code COPY} constant. */
        COPY,
        /** The {@code FILE_SORTER} constant. */
        FILE_SORTER,
        /** The {@code PAGE_SPLITTER} constant. */
        PAGE_SPLITTER,
        /** The {@code OMNIFEED} constant. */
        OMNIFEED,
        /** The {@code CONTEXT_ENRICHER} constant. */
        CONTEXT_ENRICHER,
        /** The {@code OPEN_DATA} constant. */
        OPEN_DATA,
        /** The {@code G_DRIVE_CONNECTOR} constant. */
        G_DRIVE_CONNECTOR,
        /** The {@code INBOUND_EMAIL} constant. */
        INBOUND_EMAIL,
        /** The {@code SHARE_POINT_CONNECTOR} constant. */
        SHARE_POINT_CONNECTOR,
        /** The {@code DECISION_SCAN} constant. */
        DECISION_SCAN
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code MARKITDOWN} constant. */
        MARKITDOWN,
        /** The {@code HEPHAISTOS_PDFEED} constant. */
        HEPHAISTOS_PDFEED,
        /** The {@code LABELIZER} constant. */
        LABELIZER,
        /** The {@code FILE_ROUTER} constant. */
        FILE_ROUTER,
        /** The {@code COPY} constant. */
        COPY,
        /** The {@code FILE_SORTER} constant. */
        FILE_SORTER,
        /** The {@code PAGE_SPLITTER} constant. */
        PAGE_SPLITTER,
        /** The {@code OMNIFEED} constant. */
        OMNIFEED,
        /** The {@code CONTEXT_ENRICHER} constant. */
        CONTEXT_ENRICHER,
        /** The {@code OPEN_DATA} constant. */
        OPEN_DATA,
        /** The {@code G_DRIVE_CONNECTOR} constant. */
        G_DRIVE_CONNECTOR,
        /** The {@code INBOUND_EMAIL} constant. */
        INBOUND_EMAIL,
        /** The {@code SHARE_POINT_CONNECTOR} constant. */
        SHARE_POINT_CONNECTOR,
        /** The {@code DECISION_SCAN} constant. */
        DECISION_SCAN,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
