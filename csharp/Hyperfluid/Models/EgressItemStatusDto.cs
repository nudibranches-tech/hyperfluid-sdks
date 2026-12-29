// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<EgressItemStatusDto>))]
public readonly partial record struct EgressItemStatusDto(string Value) : IStringEnum<EgressItemStatusDto>
{
    /// <summary><c>accepted</c></summary>
    public static EgressItemStatusDto Accepted { get; } = new("accepted");

    /// <summary><c>proposed</c></summary>
    public static EgressItemStatusDto Proposed { get; } = new("proposed");

    /// <summary><c>refused</c></summary>
    public static EgressItemStatusDto Refused { get; } = new("refused");

    /// <summary><c>expired</c></summary>
    public static EgressItemStatusDto Expired { get; } = new("expired");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "accepted" or "proposed" or "refused" or "expired";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>accepted</c></summary>
        public const string Accepted = "accepted";

        /// <summary><c>proposed</c></summary>
        public const string Proposed = "proposed";

        /// <summary><c>refused</c></summary>
        public const string Refused = "refused";

        /// <summary><c>expired</c></summary>
        public const string Expired = "expired";
    }

    static EgressItemStatusDto IStringEnum<EgressItemStatusDto>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator EgressItemStatusDto(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
