// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Where a rule comes from.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<RuleOrigin>))]
public readonly partial record struct RuleOrigin(string Value) : IStringEnum<RuleOrigin>
{
    /// <summary><c>preset</c></summary>
    public static RuleOrigin Preset { get; } = new("preset");

    /// <summary><c>platform</c></summary>
    public static RuleOrigin Platform { get; } = new("platform");

    /// <summary><c>organization</c></summary>
    public static RuleOrigin Organization { get; } = new("organization");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "preset" or "platform" or "organization";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>preset</c></summary>
        public const string Preset = "preset";

        /// <summary><c>platform</c></summary>
        public const string Platform = "platform";

        /// <summary><c>organization</c></summary>
        public const string Organization = "organization";
    }

    static RuleOrigin IStringEnum<RuleOrigin>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator RuleOrigin(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
