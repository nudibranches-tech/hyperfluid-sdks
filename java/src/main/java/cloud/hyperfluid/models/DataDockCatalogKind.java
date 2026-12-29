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

    /** The value {@code "Sqlserver"}. */
    public static final DataDockCatalogKind SQLSERVER =
            new DataDockCatalogKind("Sqlserver", Value.SQLSERVER);

    /** The value {@code "Singlestore"}. */
    public static final DataDockCatalogKind SINGLESTORE =
            new DataDockCatalogKind("Singlestore", Value.SINGLESTORE);

    /** The value {@code "Opensearch"}. */
    public static final DataDockCatalogKind OPENSEARCH =
            new DataDockCatalogKind("Opensearch", Value.OPENSEARCH);

    /** The value {@code "Cassandra"}. */
    public static final DataDockCatalogKind CASSANDRA =
            new DataDockCatalogKind("Cassandra", Value.CASSANDRA);

    /** The value {@code "Bigquery"}. */
    public static final DataDockCatalogKind BIGQUERY =
            new DataDockCatalogKind("Bigquery", Value.BIGQUERY);

    /** The value {@code "Redshift"}. */
    public static final DataDockCatalogKind REDSHIFT =
            new DataDockCatalogKind("Redshift", Value.REDSHIFT);

    /** The value {@code "Exasol"}. */
    public static final DataDockCatalogKind EXASOL =
            new DataDockCatalogKind("Exasol", Value.EXASOL);

    /** The value {@code "Druid"}. */
    public static final DataDockCatalogKind DRUID = new DataDockCatalogKind("Druid", Value.DRUID);

    /** The value {@code "Elasticsearch"}. */
    public static final DataDockCatalogKind ELASTICSEARCH =
            new DataDockCatalogKind("Elasticsearch", Value.ELASTICSEARCH);

    /** The value {@code "Mongodb"}. */
    public static final DataDockCatalogKind MONGODB =
            new DataDockCatalogKind("Mongodb", Value.MONGODB);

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
                    Map.entry("Sqlserver", SQLSERVER),
                    Map.entry("Singlestore", SINGLESTORE),
                    Map.entry("Opensearch", OPENSEARCH),
                    Map.entry("Cassandra", CASSANDRA),
                    Map.entry("Bigquery", BIGQUERY),
                    Map.entry("Redshift", REDSHIFT),
                    Map.entry("Exasol", EXASOL),
                    Map.entry("Druid", DRUID),
                    Map.entry("Elasticsearch", ELASTICSEARCH),
                    Map.entry("Mongodb", MONGODB),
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
        /** The {@code SQLSERVER} constant. */
        SQLSERVER,
        /** The {@code SINGLESTORE} constant. */
        SINGLESTORE,
        /** The {@code OPENSEARCH} constant. */
        OPENSEARCH,
        /** The {@code CASSANDRA} constant. */
        CASSANDRA,
        /** The {@code BIGQUERY} constant. */
        BIGQUERY,
        /** The {@code REDSHIFT} constant. */
        REDSHIFT,
        /** The {@code EXASOL} constant. */
        EXASOL,
        /** The {@code DRUID} constant. */
        DRUID,
        /** The {@code ELASTICSEARCH} constant. */
        ELASTICSEARCH,
        /** The {@code MONGODB} constant. */
        MONGODB,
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
        /** The {@code SQLSERVER} constant. */
        SQLSERVER,
        /** The {@code SINGLESTORE} constant. */
        SINGLESTORE,
        /** The {@code OPENSEARCH} constant. */
        OPENSEARCH,
        /** The {@code CASSANDRA} constant. */
        CASSANDRA,
        /** The {@code BIGQUERY} constant. */
        BIGQUERY,
        /** The {@code REDSHIFT} constant. */
        REDSHIFT,
        /** The {@code EXASOL} constant. */
        EXASOL,
        /** The {@code DRUID} constant. */
        DRUID,
        /** The {@code ELASTICSEARCH} constant. */
        ELASTICSEARCH,
        /** The {@code MONGODB} constant. */
        MONGODB,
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
