// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// When a job's items may run: any time, or only inside the off-peak windows (ADR-0084).
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<LlmAsyncRunWindow>))]
public readonly partial record struct LlmAsyncRunWindow(string Value) : IStringEnum<LlmAsyncRunWindow>
{
    /// <summary><c>any</c></summary>
    public static LlmAsyncRunWindow Any { get; } = new("any");

    /// <summary><c>off_peak</c></summary>
    public static LlmAsyncRunWindow OffPeak { get; } = new("off_peak");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "any" or "off_peak";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>any</c></summary>
        public const string Any = "any";

        /// <summary><c>off_peak</c></summary>
        public const string OffPeak = "off_peak";
    }

    static LlmAsyncRunWindow IStringEnum<LlmAsyncRunWindow>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator LlmAsyncRunWindow(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
