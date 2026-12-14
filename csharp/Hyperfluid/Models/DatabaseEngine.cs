// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<DatabaseEngine>))]
public readonly partial record struct DatabaseEngine(string Value) : IStringEnum<DatabaseEngine>
{
    /// <summary><c>sqlite</c></summary>
    public static DatabaseEngine Sqlite { get; } = new("sqlite");

    /// <summary><c>postgres</c></summary>
    public static DatabaseEngine Postgres { get; } = new("postgres");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "sqlite" or "postgres";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>sqlite</c></summary>
        public const string Sqlite = "sqlite";

        /// <summary><c>postgres</c></summary>
        public const string Postgres = "postgres";
    }

    static DatabaseEngine IStringEnum<DatabaseEngine>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator DatabaseEngine(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
