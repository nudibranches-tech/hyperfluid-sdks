// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Connector kind — the non-blocking management-UI-facing catalog variants.
 *
 * <p>A <code>Postgresql</code> catalog takes exactly one credential source:
 *
 * <p>* <code>managed_postgresql_user_id</code> — a Hyperfluid-managed database. Only a synced,
 * read-only (<code>viewer</code>) user may back it, the same contract the legacy <code>
 * POST /data-containers/postgresql</code> endpoint enforces (see <code>resolve_viewer_backed_secret
 * </code>). * <code>connection_secret_name</code> — a database Hyperfluid does not operate, reached
 * with a credential bundle the user supplied.
 *
 * <p>Every other bundle-configured connector takes <code>connection_secret_name</code> only. In
 * every case the CR carries a secret *reference*; the operator resolves live credentials at
 * reconcile time.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class DataDockCatalogKind implements ToQueryParam {
    /** The value {@code "Iceberg"}. */
    public static final DataDockCatalogKind ICEBERG =
            new DataDockCatalogKind("Iceberg", Value.ICEBERG);

    /** The value {@code "Clickhouse"}. */
    public static final DataDockCatalogKind CLICKHOUSE =
            new DataDockCatalogKind("Clickhouse", Value.CLICKHOUSE);

    /** The value {@code "Mariadb"}. */
    public static final DataDockCatalogKind MARIADB =
            new DataDockCatalogKind("Mariadb", Value.MARIADB);

    /** The value {@code "Mysql"}. */
    public static final DataDockCatalogKind MYSQL = new DataDockCatalogKind("Mysql", Value.MYSQL);

    /** The value {@code "Postgresql"}. */
    public static final DataDockCatalogKind POSTGRESQL =
            new DataDockCatalogKind("Postgresql", Value.POSTGRESQL);

    /** The value {@code "Tpch"}. */
    public static final DataDockCatalogKind TPCH = new DataDockCatalogKind("Tpch", Value.TPCH);

    /** The value {@code "Tpcds"}. */
    public static final DataDockCatalogKind TPCDS = new DataDockCatalogKind("Tpcds", Value.TPCDS);

    /** The value {@code "Faker"}. */
    public static final DataDockCatalogKind FAKER = new DataDockCatalogKind("Faker", Value.FAKER);

    private static final Map<String, DataDockCatalogKind> constants =
            Map.ofEntries(
                    Map.entry("Iceberg", ICEBERG),
                    Map.entry("Clickhouse", CLICKHOUSE),
                    Map.entry("Mariadb", MARIADB),
                    Map.entry("Mysql", MYSQL),
                    Map.entry("Postgresql", POSTGRESQL),
                    Map.entry("Tpch", TPCH),
                    Map.entry("Tpcds", TPCDS),
                    Map.entry("Faker", FAKER));

    private final String value;
    private final Value variant;

    private DataDockCatalogKind(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown DataDockCatalogKind holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static DataDockCatalogKind of(String value) {
        DataDockCatalogKind constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new DataDockCatalogKind(value, Value._UNKNOWN);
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
                    "unknown DataDockCatalogKind: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof DataDockCatalogKind
                && Objects.equals(value, ((DataDockCatalogKind) o).value);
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
        /** The {@code ICEBERG} constant. */
        ICEBERG,
        /** The {@code CLICKHOUSE} constant. */
        CLICKHOUSE,
        /** The {@code MARIADB} constant. */
        MARIADB,
        /** The {@code MYSQL} constant. */
        MYSQL,
        /** The {@code POSTGRESQL} constant. */
        POSTGRESQL,
        /** The {@code TPCH} constant. */
        TPCH,
        /** The {@code TPCDS} constant. */
        TPCDS,
        /** The {@code FAKER} constant. */
        FAKER
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code ICEBERG} constant. */
        ICEBERG,
        /** The {@code CLICKHOUSE} constant. */
        CLICKHOUSE,
        /** The {@code MARIADB} constant. */
        MARIADB,
        /** The {@code MYSQL} constant. */
        MYSQL,
        /** The {@code POSTGRESQL} constant. */
        POSTGRESQL,
        /** The {@code TPCH} constant. */
        TPCH,
        /** The {@code TPCDS} constant. */
        TPCDS,
        /** The {@code FAKER} constant. */
        FAKER,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
