// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// How a model's effort choices are best presented: a ladder of <c>levels</c>, or an
/// on/off <c>toggle</c> (every effort maps to a boolean at the reasoning key).
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ReasoningKind>))]
public readonly partial record struct ReasoningKind(string Value) : IStringEnum<ReasoningKind>
{
    /// <summary><c>levels</c></summary>
    public static ReasoningKind Levels { get; } = new("levels");

    /// <summary><c>toggle</c></summary>
    public static ReasoningKind Toggle { get; } = new("toggle");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "levels" or "toggle";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>levels</c></summary>
        public const string Levels = "levels";

        /// <summary><c>toggle</c></summary>
        public const string Toggle = "toggle";
    }

    static ReasoningKind IStringEnum<ReasoningKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ReasoningKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
