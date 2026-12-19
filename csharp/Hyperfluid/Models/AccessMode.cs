// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// How accepting an invitation gives access.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<AccessMode>))]
public readonly partial record struct AccessMode(string Value) : IStringEnum<AccessMode>
{
    /// <summary><c>legacy</c></summary>
    public static AccessMode Legacy { get; } = new("legacy");

    /// <summary><c>explicit</c></summary>
    public static AccessMode Explicit { get; } = new("explicit");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "legacy" or "explicit";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>legacy</c></summary>
        public const string Legacy = "legacy";

        /// <summary><c>explicit</c></summary>
        public const string Explicit = "explicit";
    }

    static AccessMode IStringEnum<AccessMode>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator AccessMode(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
