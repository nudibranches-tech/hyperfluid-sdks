// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<EgressLevelSourceDto>))]
public readonly partial record struct EgressLevelSourceDto(string Value) : IStringEnum<EgressLevelSourceDto>
{
    /// <summary><c>platform</c></summary>
    public static EgressLevelSourceDto Platform { get; } = new("platform");

    /// <summary><c>platform_rule_reference</c></summary>
    public static EgressLevelSourceDto PlatformRuleReference { get; } = new("platform_rule_reference");

    /// <summary><c>organization_entry</c></summary>
    public static EgressLevelSourceDto OrganizationEntry { get; } = new("organization_entry");

    /// <summary><c>environment</c></summary>
    public static EgressLevelSourceDto Environment { get; } = new("environment");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "platform" or "platform_rule_reference" or "organization_entry" or "environment";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>platform</c></summary>
        public const string Platform = "platform";

        /// <summary><c>platform_rule_reference</c></summary>
        public const string PlatformRuleReference = "platform_rule_reference";

        /// <summary><c>organization_entry</c></summary>
        public const string OrganizationEntry = "organization_entry";

        /// <summary><c>environment</c></summary>
        public const string Environment = "environment";
    }

    static EgressLevelSourceDto IStringEnum<EgressLevelSourceDto>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator EgressLevelSourceDto(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
