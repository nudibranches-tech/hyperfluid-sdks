// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Whether a console session record marks its start or its end.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ConsoleSessionPhase>))]
public readonly partial record struct ConsoleSessionPhase(string Value) : IStringEnum<ConsoleSessionPhase>
{
    /// <summary><c>opened</c></summary>
    public static ConsoleSessionPhase Opened { get; } = new("opened");

    /// <summary><c>closed</c></summary>
    public static ConsoleSessionPhase Closed { get; } = new("closed");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "opened" or "closed";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>opened</c></summary>
        public const string Opened = "opened";

        /// <summary><c>closed</c></summary>
        public const string Closed = "closed";
    }

    static ConsoleSessionPhase IStringEnum<ConsoleSessionPhase>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ConsoleSessionPhase(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
