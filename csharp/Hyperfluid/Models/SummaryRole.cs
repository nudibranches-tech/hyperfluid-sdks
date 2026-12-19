// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One line of an invitation's summary: small, no ids.
/// </summary>
public sealed partial record SummaryRole
{
    /// <summary>
    /// Environments the role applies to; 0 for the whole organization.
    /// </summary>
    [JsonPropertyName("environment_count")]
    public required int EnvironmentCount { get; init; }

    /// <summary>
    /// The first three, by name. Empty on the public preview.
    /// </summary>
    [JsonPropertyName("environment_names")]
    public required IReadOnlyList<string> EnvironmentNames { get; init; }

    /// <summary>
    /// The role is the default one of a legacy invitation that named none.
    /// </summary>
    [JsonPropertyName("implicit_default")]
    public bool? ImplicitDefault { get; init; }

    /// <summary>The <c>role_name</c> property.</summary>
    [JsonPropertyName("role_name")]
    public required string RoleName { get; init; }

    /// <summary>The <c>scope</c> property.</summary>
    [JsonPropertyName("scope")]
    public required ScopeKind Scope { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(SummaryRole? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(EnvironmentCount, other.EnvironmentCount)
        && global::Hyperfluid.Equality.Equal(EnvironmentNames, other.EnvironmentNames)
        && global::Hyperfluid.Equality.Equal(ImplicitDefault, other.ImplicitDefault)
        && global::Hyperfluid.Equality.Equal(RoleName, other.RoleName)
        && global::Hyperfluid.Equality.Equal(Scope, other.Scope)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(EnvironmentCount));
        hash.Add(global::Hyperfluid.Equality.Hash(EnvironmentNames));
        hash.Add(global::Hyperfluid.Equality.Hash(ImplicitDefault));
        hash.Add(global::Hyperfluid.Equality.Hash(RoleName));
        hash.Add(global::Hyperfluid.Equality.Hash(Scope));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
