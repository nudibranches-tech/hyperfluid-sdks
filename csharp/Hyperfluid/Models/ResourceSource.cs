// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Whether a schema / table was declared via a Hyperfluid CRD
/// (<c>TrinoSchema</c>, <c>TrinoTable</c>) or materialized ad-hoc through Trino DDL.
/// </summary>
/// <remarks>
/// Lives here (domain layer) rather than in the HTTP DTO layer because
/// both domain models and HTTP responses carry this label.
/// </remarks>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ResourceSource>))]
public readonly partial record struct ResourceSource(string Value) : IStringEnum<ResourceSource>
{
    /// <summary><c>crd</c></summary>
    public static ResourceSource Crd { get; } = new("crd");

    /// <summary><c>adhoc</c></summary>
    public static ResourceSource Adhoc { get; } = new("adhoc");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "crd" or "adhoc";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>crd</c></summary>
        public const string Crd = "crd";

        /// <summary><c>adhoc</c></summary>
        public const string Adhoc = "adhoc";
    }

    static ResourceSource IStringEnum<ResourceSource>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ResourceSource(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
