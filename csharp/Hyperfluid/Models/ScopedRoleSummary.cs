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
/// A role a member holds on environments, for the members lists: the role, how many
/// environments it applies to and the first few by name.
/// </summary>
public sealed partial record ScopedRoleSummary
{
    /// <summary>The <c>environment_count</c> property.</summary>
    [JsonPropertyName("environment_count")]
    public required int EnvironmentCount { get; init; }

    /// <summary>
    /// The first three, by name.
    /// </summary>
    [JsonPropertyName("environment_names")]
    public required IReadOnlyList<string> EnvironmentNames { get; init; }

    /// <summary>The <c>role_id</c> property.</summary>
    [JsonPropertyName("role_id")]
    public required Guid RoleId { get; init; }

    /// <summary>The <c>role_name</c> property.</summary>
    [JsonPropertyName("role_name")]
    public required string RoleName { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ScopedRoleSummary? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(EnvironmentCount, other.EnvironmentCount)
        && global::Hyperfluid.Equality.Equal(EnvironmentNames, other.EnvironmentNames)
        && global::Hyperfluid.Equality.Equal(RoleId, other.RoleId)
        && global::Hyperfluid.Equality.Equal(RoleName, other.RoleName)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(EnvironmentCount));
        hash.Add(global::Hyperfluid.Equality.Hash(EnvironmentNames));
        hash.Add(global::Hyperfluid.Equality.Hash(RoleId));
        hash.Add(global::Hyperfluid.Equality.Hash(RoleName));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
