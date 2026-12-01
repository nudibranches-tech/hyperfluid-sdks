// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<CodeProfileSharingDto>))]
public readonly partial record struct CodeProfileSharingDto(string Value) : IStringEnum<CodeProfileSharingDto>
{
    /// <summary><c>team</c></summary>
    public static CodeProfileSharingDto Team { get; } = new("team");

    /// <summary><c>personal</c></summary>
    public static CodeProfileSharingDto Personal { get; } = new("personal");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "team" or "personal";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>team</c></summary>
        public const string Team = "team";

        /// <summary><c>personal</c></summary>
        public const string Personal = "personal";
    }

    static CodeProfileSharingDto IStringEnum<CodeProfileSharingDto>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator CodeProfileSharingDto(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
