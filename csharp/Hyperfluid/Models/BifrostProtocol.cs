// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Bifrost protocol path (ADR-0022 event contract <c>protocol</c> field).
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<BifrostProtocol>))]
public readonly partial record struct BifrostProtocol(string Value) : IStringEnum<BifrostProtocol>
{
    /// <summary><c>pgwire</c></summary>
    public static BifrostProtocol Pgwire { get; } = new("pgwire");

    /// <summary><c>sql</c></summary>
    public static BifrostProtocol Sql { get; } = new("sql");

    /// <summary><c>graphql</c></summary>
    public static BifrostProtocol Graphql { get; } = new("graphql");

    /// <summary><c>openapi</c></summary>
    public static BifrostProtocol Openapi { get; } = new("openapi");

    /// <summary><c>vector</c></summary>
    public static BifrostProtocol Vector { get; } = new("vector");

    /// <summary><c>fts</c></summary>
    public static BifrostProtocol Fts { get; } = new("fts");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "pgwire" or "sql" or "graphql" or "openapi" or "vector" or "fts";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>pgwire</c></summary>
        public const string Pgwire = "pgwire";

        /// <summary><c>sql</c></summary>
        public const string Sql = "sql";

        /// <summary><c>graphql</c></summary>
        public const string Graphql = "graphql";

        /// <summary><c>openapi</c></summary>
        public const string Openapi = "openapi";

        /// <summary><c>vector</c></summary>
        public const string Vector = "vector";

        /// <summary><c>fts</c></summary>
        public const string Fts = "fts";
    }

    static BifrostProtocol IStringEnum<BifrostProtocol>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator BifrostProtocol(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
