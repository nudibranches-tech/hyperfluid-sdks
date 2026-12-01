// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Why a queued message is not sent yet.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<CodeQueueWait>))]
public readonly partial record struct CodeQueueWait(string Value) : IStringEnum<CodeQueueWait>
{
    /// <summary><c>environment</c></summary>
    public static CodeQueueWait Environment { get; } = new("environment");

    /// <summary><c>turn_end</c></summary>
    public static CodeQueueWait TurnEnd { get; } = new("turn_end");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "environment" or "turn_end";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>environment</c></summary>
        public const string Environment = "environment";

        /// <summary><c>turn_end</c></summary>
        public const string TurnEnd = "turn_end";
    }

    static CodeQueueWait IStringEnum<CodeQueueWait>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator CodeQueueWait(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
