// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// How much a table's layout is costing, worst finding first.
/// </summary>
/// <remarks>
/// <c>Unknown</c> is not a middle ground and not a failure — it is the honest answer
/// for a table whose metadata could not be read. It must never be collapsed
/// into <c>Healthy</c>: "we could not measure this" and "this is fine" are different
/// claims, and only one of them is safe to act on.
/// </remarks>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<TableHealthSeverity>))]
public readonly partial record struct TableHealthSeverity(string Value) : IStringEnum<TableHealthSeverity>
{
    /// <summary><c>unknown</c></summary>
    public static TableHealthSeverity Unknown { get; } = new("unknown");

    /// <summary><c>healthy</c></summary>
    public static TableHealthSeverity Healthy { get; } = new("healthy");

    /// <summary><c>warning</c></summary>
    public static TableHealthSeverity Warning { get; } = new("warning");

    /// <summary><c>critical</c></summary>
    public static TableHealthSeverity Critical { get; } = new("critical");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "unknown" or "healthy" or "warning" or "critical";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>unknown</c></summary>
        public const string Unknown = "unknown";

        /// <summary><c>healthy</c></summary>
        public const string Healthy = "healthy";

        /// <summary><c>warning</c></summary>
        public const string Warning = "warning";

        /// <summary><c>critical</c></summary>
        public const string Critical = "critical";
    }

    static TableHealthSeverity IStringEnum<TableHealthSeverity>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator TableHealthSeverity(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
