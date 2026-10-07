// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<DomainVerificationStateDto>))]
public readonly partial record struct DomainVerificationStateDto(string Value) : IStringEnum<DomainVerificationStateDto>
{
    /// <summary><c>pending</c></summary>
    public static DomainVerificationStateDto Pending { get; } = new("pending");

    /// <summary><c>verified</c></summary>
    public static DomainVerificationStateDto Verified { get; } = new("verified");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "pending" or "verified";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>pending</c></summary>
        public const string Pending = "pending";

        /// <summary><c>verified</c></summary>
        public const string Verified = "verified";
    }

    static DomainVerificationStateDto IStringEnum<DomainVerificationStateDto>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator DomainVerificationStateDto(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
