// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<PanelKind>))]
public readonly partial record struct PanelKind(string Value) : IStringEnum<PanelKind>
{
    /// <summary><c>timeseries</c></summary>
    public static PanelKind Timeseries { get; } = new("timeseries");

    /// <summary><c>stat</c></summary>
    public static PanelKind Stat { get; } = new("stat");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "timeseries" or "stat";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>timeseries</c></summary>
        public const string Timeseries = "timeseries";

        /// <summary><c>stat</c></summary>
        public const string Stat = "stat";
    }

    static PanelKind IStringEnum<PanelKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator PanelKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
