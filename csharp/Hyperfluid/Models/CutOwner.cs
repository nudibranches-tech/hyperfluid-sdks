// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Who cut the path, and so who may restore it.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<CutOwner>))]
public readonly partial record struct CutOwner(string Value) : IStringEnum<CutOwner>
{
    /// <summary><c>organization</c></summary>
    public static CutOwner Organization { get; } = new("organization");

    /// <summary><c>platform</c></summary>
    public static CutOwner Platform { get; } = new("platform");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "organization" or "platform";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>organization</c></summary>
        public const string Organization = "organization";

        /// <summary><c>platform</c></summary>
        public const string Platform = "platform";
    }

    static CutOwner IStringEnum<CutOwner>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator CutOwner(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
