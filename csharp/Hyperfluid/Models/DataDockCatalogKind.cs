// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Connector kind — the non-blocking management-UI-facing catalog variants.
/// </summary>
/// <remarks>
/// <para>
/// A <c>Postgresql</c> catalog takes exactly one credential source:
/// </para>
/// <para>
/// * <c>managed_postgresql_user_id</c> — a Hyperfluid-managed database. Only a
///   synced, read-only (<c>viewer</c>) user may back it, the same contract the
///   legacy <c>POST /data-containers/postgresql</c> endpoint enforces (see
///   <c>resolve_viewer_backed_secret</c>).
/// * <c>connection_secret_name</c> — a database Hyperfluid does not operate,
///   reached with a credential bundle the user supplied.
/// </para>
/// <para>
/// Every other bundle-configured connector takes <c>connection_secret_name</c>
/// only. In every case the CR carries a secret *reference*; the operator
/// resolves live credentials at reconcile time.
/// </para>
/// </remarks>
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

    /// <summary><c>Tpch</c></summary>
    public static DataDockCatalogKind Tpch { get; } = new("Tpch");

    /// <summary><c>Tpcds</c></summary>
    public static DataDockCatalogKind Tpcds { get; } = new("Tpcds");

    /// <summary><c>Faker</c></summary>
    public static DataDockCatalogKind Faker { get; } = new("Faker");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value is "Iceberg" or "Clickhouse" or "Mariadb" or "Mysql" or "Postgresql" or "Tpch" or "Tpcds" or "Faker";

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
