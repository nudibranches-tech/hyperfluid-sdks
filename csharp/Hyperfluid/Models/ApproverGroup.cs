// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Who would decide the request, as a label: never a name.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ApproverGroup>))]
public readonly partial record struct ApproverGroup(string Value) : IStringEnum<ApproverGroup>
{
    /// <summary><c>environment_admins</c></summary>
    public static ApproverGroup EnvironmentAdmins { get; } = new("environment_admins");

    /// <summary><c>organization_admins</c></summary>
    public static ApproverGroup OrganizationAdmins { get; } = new("organization_admins");

    /// <summary><c>platform_team</c></summary>
    public static ApproverGroup PlatformTeam { get; } = new("platform_team");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "environment_admins" or "organization_admins" or "platform_team";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>environment_admins</c></summary>
        public const string EnvironmentAdmins = "environment_admins";

        /// <summary><c>organization_admins</c></summary>
        public const string OrganizationAdmins = "organization_admins";

        /// <summary><c>platform_team</c></summary>
        public const string PlatformTeam = "platform_team";
    }

    static ApproverGroup IStringEnum<ApproverGroup>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ApproverGroup(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
