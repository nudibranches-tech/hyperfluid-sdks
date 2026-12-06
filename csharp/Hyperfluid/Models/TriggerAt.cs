// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// When a manual run of a pipeline starts (ADR-0084 D17).
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<TriggerAt>))]
public readonly partial record struct TriggerAt(string Value) : IStringEnum<TriggerAt>
{
    /// <summary><c>now</c></summary>
    public static TriggerAt Now { get; } = new("now");

    /// <summary><c>offpeak</c></summary>
    public static TriggerAt Offpeak { get; } = new("offpeak");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "now" or "offpeak";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>now</c></summary>
        public const string Now = "now";

        /// <summary><c>offpeak</c></summary>
        public const string Offpeak = "offpeak";
    }

    static TriggerAt IStringEnum<TriggerAt>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator TriggerAt(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
