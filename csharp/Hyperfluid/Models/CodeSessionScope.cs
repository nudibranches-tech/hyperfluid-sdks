// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<CodeSessionScope>))]
public readonly partial record struct CodeSessionScope(string Value) : IStringEnum<CodeSessionScope>
{
    /// <summary><c>mine</c></summary>
    public static CodeSessionScope Mine { get; } = new("mine");

    /// <summary><c>shared</c></summary>
    public static CodeSessionScope Shared { get; } = new("shared");

    /// <summary><c>all</c></summary>
    public static CodeSessionScope All { get; } = new("all");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "mine" or "shared" or "all";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>mine</c></summary>
        public const string Mine = "mine";

        /// <summary><c>shared</c></summary>
        public const string Shared = "shared";

        /// <summary><c>all</c></summary>
        public const string All = "all";
    }

    static CodeSessionScope IStringEnum<CodeSessionScope>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator CodeSessionScope(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
