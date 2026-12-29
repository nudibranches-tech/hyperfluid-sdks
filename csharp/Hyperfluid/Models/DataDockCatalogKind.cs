// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Connector kind — the non-blocking management-UI-facing catalog variants.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<DataDockCatalogKind>))]
public readonly partial record struct DataDockCatalogKind(string Value) : IStringEnum<DataDockCatalogKind>
{
    /// <summary><c>Iceberg</c></summary>
    public static DataDockCatalogKind Iceberg { get; } = new("Iceberg");

    /// <summary><c>Clickhouse</c></summary>
    public static DataDockCatalogKind Clickhouse { get; } = new("Clickhouse");

    /// <summary><c>Mariadb</c></summary>
    public static DataDockCatalogKind Mariadb { get; } = new("Mariadb");

    /// <summary><c>Mysql</c></summary>
    public static DataDockCatalogKind Mysql { get; } = new("Mysql");

    /// <summary><c>Postgresql</c></summary>
    public static DataDockCatalogKind Postgresql { get; } = new("Postgresql");

    /// <summary><c>Sqlserver</c></summary>
    public static DataDockCatalogKind Sqlserver { get; } = new("Sqlserver");

    /// <summary><c>Singlestore</c></summary>
    public static DataDockCatalogKind Singlestore { get; } = new("Singlestore");

    /// <summary><c>Opensearch</c></summary>
    public static DataDockCatalogKind Opensearch { get; } = new("Opensearch");

    /// <summary><c>Cassandra</c></summary>
    public static DataDockCatalogKind Cassandra { get; } = new("Cassandra");

    /// <summary><c>Bigquery</c></summary>
    public static DataDockCatalogKind Bigquery { get; } = new("Bigquery");

    /// <summary><c>Redshift</c></summary>
    public static DataDockCatalogKind Redshift { get; } = new("Redshift");

    /// <summary><c>Exasol</c></summary>
    public static DataDockCatalogKind Exasol { get; } = new("Exasol");

    /// <summary><c>Druid</c></summary>
    public static DataDockCatalogKind Druid { get; } = new("Druid");

    /// <summary><c>Elasticsearch</c></summary>
    public static DataDockCatalogKind Elasticsearch { get; } = new("Elasticsearch");

    /// <summary><c>Mongodb</c></summary>
    public static DataDockCatalogKind Mongodb { get; } = new("Mongodb");

    /// <summary><c>Tpch</c></summary>
    public static DataDockCatalogKind Tpch { get; } = new("Tpch");

    /// <summary><c>Tpcds</c></summary>
    public static DataDockCatalogKind Tpcds { get; } = new("Tpcds");

    /// <summary><c>Faker</c></summary>
    public static DataDockCatalogKind Faker { get; } = new("Faker");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "Iceberg"
                or "Clickhouse"
                or "Mariadb"
                or "Mysql"
                or "Postgresql"
                or "Sqlserver"
                or "Singlestore"
                or "Opensearch"
                or "Cassandra"
                or "Bigquery"
                or "Redshift"
                or "Exasol"
                or "Druid"
                or "Elasticsearch"
                or "Mongodb"
                or "Tpch"
                or "Tpcds"
                or "Faker";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>Iceberg</c></summary>
        public const string Iceberg = "Iceberg";

        /// <summary><c>Clickhouse</c></summary>
        public const string Clickhouse = "Clickhouse";

        /// <summary><c>Mariadb</c></summary>
        public const string Mariadb = "Mariadb";

        /// <summary><c>Mysql</c></summary>
        public const string Mysql = "Mysql";

        /// <summary><c>Postgresql</c></summary>
        public const string Postgresql = "Postgresql";

        /// <summary><c>Sqlserver</c></summary>
        public const string Sqlserver = "Sqlserver";

        /// <summary><c>Singlestore</c></summary>
        public const string Singlestore = "Singlestore";

        /// <summary><c>Opensearch</c></summary>
        public const string Opensearch = "Opensearch";

        /// <summary><c>Cassandra</c></summary>
        public const string Cassandra = "Cassandra";

        /// <summary><c>Bigquery</c></summary>
        public const string Bigquery = "Bigquery";

        /// <summary><c>Redshift</c></summary>
        public const string Redshift = "Redshift";

        /// <summary><c>Exasol</c></summary>
        public const string Exasol = "Exasol";

        /// <summary><c>Druid</c></summary>
        public const string Druid = "Druid";

        /// <summary><c>Elasticsearch</c></summary>
        public const string Elasticsearch = "Elasticsearch";

        /// <summary><c>Mongodb</c></summary>
        public const string Mongodb = "Mongodb";

        /// <summary><c>Tpch</c></summary>
        public const string Tpch = "Tpch";

        /// <summary><c>Tpcds</c></summary>
        public const string Tpcds = "Tpcds";

        /// <summary><c>Faker</c></summary>
        public const string Faker = "Faker";
    }

    static DataDockCatalogKind IStringEnum<DataDockCatalogKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator DataDockCatalogKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
