// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ReviewStatusFilterDto>))]
public readonly partial record struct ReviewStatusFilterDto(string Value) : IStringEnum<ReviewStatusFilterDto>
{
    /// <summary><c>proposed</c></summary>
    public static ReviewStatusFilterDto Proposed { get; } = new("proposed");

    /// <summary><c>refused</c></summary>
    public static ReviewStatusFilterDto Refused { get; } = new("refused");

    /// <summary><c>escalated</c></summary>
    public static ReviewStatusFilterDto Escalated { get; } = new("escalated");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "proposed" or "refused" or "escalated";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>proposed</c></summary>
        public const string Proposed = "proposed";

        /// <summary><c>refused</c></summary>
        public const string Refused = "refused";

        /// <summary><c>escalated</c></summary>
        public const string Escalated = "escalated";
    }

    static ReviewStatusFilterDto IStringEnum<ReviewStatusFilterDto>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ReviewStatusFilterDto(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
