// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<AlertLevel>))]
public readonly partial record struct AlertLevel(string Value) : IStringEnum<AlertLevel>
{
    /// <summary><c>warning</c></summary>
    public static AlertLevel Warning { get; } = new("warning");

    /// <summary><c>critical</c></summary>
    public static AlertLevel Critical { get; } = new("critical");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "warning" or "critical";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>warning</c></summary>
        public const string Warning = "warning";

        /// <summary><c>critical</c></summary>
        public const string Critical = "critical";
    }

    static AlertLevel IStringEnum<AlertLevel>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator AlertLevel(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
