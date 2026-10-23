// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Security rules the platform sets for an organization.
/// </summary>
/// <remarks>
/// Unlike an [<c>OrgFeature</c>](crate::domain::feature_flags::models::OrgFeature)
/// (a sellable entitlement under a Helm kill switch, with plan defaults), a
/// security policy is posture: it tightens or relaxes how a product behaves,
/// is set by platform admins only, and resolves as
/// <c>org override ?? platform default ?? built-in default</c>.
/// </remarks>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<SecurityPolicy>))]
public readonly partial record struct SecurityPolicy(string Value) : IStringEnum<SecurityPolicy>
{
    /// <summary><c>container_apps_git_auto_sync</c></summary>
    public static SecurityPolicy ContainerAppsGitAutoSync { get; } = new("container_apps_git_auto_sync");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "container_apps_git_auto_sync";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>container_apps_git_auto_sync</c></summary>
        public const string ContainerAppsGitAutoSync = "container_apps_git_auto_sync";
    }

    static SecurityPolicy IStringEnum<SecurityPolicy>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator SecurityPolicy(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
