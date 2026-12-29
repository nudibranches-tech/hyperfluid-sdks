// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<EgressWaitingForDto>))]
public readonly partial record struct EgressWaitingForDto(string Value) : IStringEnum<EgressWaitingForDto>
{
    /// <summary><c>organization_reviewers</c></summary>
    public static EgressWaitingForDto OrganizationReviewers { get; } = new("organization_reviewers");

    /// <summary><c>cockpit</c></summary>
    public static EgressWaitingForDto Cockpit { get; } = new("cockpit");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "organization_reviewers" or "cockpit";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>organization_reviewers</c></summary>
        public const string OrganizationReviewers = "organization_reviewers";

        /// <summary><c>cockpit</c></summary>
        public const string Cockpit = "cockpit";
    }

    static EgressWaitingForDto IStringEnum<EgressWaitingForDto>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator EgressWaitingForDto(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
