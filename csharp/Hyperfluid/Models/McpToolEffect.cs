// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What an admin says a tool does.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<McpToolEffect>))]
public readonly partial record struct McpToolEffect(string Value) : IStringEnum<McpToolEffect>
{
    /// <summary><c>read</c></summary>
    public static McpToolEffect Read { get; } = new("read");

    /// <summary><c>write</c></summary>
    public static McpToolEffect Write { get; } = new("write");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "read" or "write";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>read</c></summary>
        public const string Read = "read";

        /// <summary><c>write</c></summary>
        public const string Write = "write";
    }

    static McpToolEffect IStringEnum<McpToolEffect>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator McpToolEffect(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
