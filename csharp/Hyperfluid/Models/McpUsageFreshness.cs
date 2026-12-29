// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<McpUsageFreshness>))]
public readonly partial record struct McpUsageFreshness(string Value) : IStringEnum<McpUsageFreshness>
{
    /// <summary><c>current</c></summary>
    public static McpUsageFreshness Current { get; } = new("current");

    /// <summary><c>late</c></summary>
    public static McpUsageFreshness Late { get; } = new("late");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "current" or "late";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>current</c></summary>
        public const string Current = "current";

        /// <summary><c>late</c></summary>
        public const string Late = "late";
    }

    static McpUsageFreshness IStringEnum<McpUsageFreshness>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator McpUsageFreshness(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
