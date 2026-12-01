// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<CodeVisibilityDto>))]
public readonly partial record struct CodeVisibilityDto(string Value) : IStringEnum<CodeVisibilityDto>
{
    /// <summary><c>private</c></summary>
    public static CodeVisibilityDto Private { get; } = new("private");

    /// <summary><c>team_view</c></summary>
    public static CodeVisibilityDto TeamView { get; } = new("team_view");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "private" or "team_view";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>private</c></summary>
        public const string Private = "private";

        /// <summary><c>team_view</c></summary>
        public const string TeamView = "team_view";
    }

    static CodeVisibilityDto IStringEnum<CodeVisibilityDto>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator CodeVisibilityDto(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
