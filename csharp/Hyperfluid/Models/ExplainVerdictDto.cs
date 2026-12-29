// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ExplainVerdictDto>))]
public readonly partial record struct ExplainVerdictDto(string Value) : IStringEnum<ExplainVerdictDto>
{
    /// <summary><c>allowed</c></summary>
    public static ExplainVerdictDto Allowed { get; } = new("allowed");

    /// <summary><c>not_in_environment</c></summary>
    public static ExplainVerdictDto NotInEnvironment { get; } = new("not_in_environment");

    /// <summary><c>not_allowed_by_organization</c></summary>
    public static ExplainVerdictDto NotAllowedByOrganization { get; } = new("not_allowed_by_organization");

    /// <summary><c>not_offered_by_platform</c></summary>
    public static ExplainVerdictDto NotOfferedByPlatform { get; } = new("not_offered_by_platform");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value is "allowed" or "not_in_environment" or "not_allowed_by_organization" or "not_offered_by_platform";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>allowed</c></summary>
        public const string Allowed = "allowed";

        /// <summary><c>not_in_environment</c></summary>
        public const string NotInEnvironment = "not_in_environment";

        /// <summary><c>not_allowed_by_organization</c></summary>
        public const string NotAllowedByOrganization = "not_allowed_by_organization";

        /// <summary><c>not_offered_by_platform</c></summary>
        public const string NotOfferedByPlatform = "not_offered_by_platform";
    }

    static ExplainVerdictDto IStringEnum<ExplainVerdictDto>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ExplainVerdictDto(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
