// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<CodeSessionPurposeDto>))]
public readonly partial record struct CodeSessionPurposeDto(string Value) : IStringEnum<CodeSessionPurposeDto>
{
    /// <summary><c>general</c></summary>
    public static CodeSessionPurposeDto General { get; } = new("general");

    /// <summary><c>security_review</c></summary>
    public static CodeSessionPurposeDto SecurityReview { get; } = new("security_review");

    /// <summary><c>automated</c></summary>
    public static CodeSessionPurposeDto Automated { get; } = new("automated");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "general" or "security_review" or "automated";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>general</c></summary>
        public const string General = "general";

        /// <summary><c>security_review</c></summary>
        public const string SecurityReview = "security_review";

        /// <summary><c>automated</c></summary>
        public const string Automated = "automated";
    }

    static CodeSessionPurposeDto IStringEnum<CodeSessionPurposeDto>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator CodeSessionPurposeDto(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
