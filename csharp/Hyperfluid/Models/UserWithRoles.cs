// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>UserWithRoles</c> object.</summary>
public sealed partial record UserWithRoles
{
    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>email</c> property.</summary>
    [JsonPropertyName("email")]
    public required string Email { get; init; }

    /// <summary>The <c>first_name</c> property.</summary>
    [JsonPropertyName("first_name")]
    public required string FirstName { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>last_name</c> property.</summary>
    [JsonPropertyName("last_name")]
    public required string LastName { get; init; }

    /// <summary>
    /// Groups of the organization the member belongs to. A member with no role, no scoped
    /// role and no group has no access.
    /// </summary>
    [JsonPropertyName("group_count")]
    public required int GroupCount { get; init; }

    /// <summary>
    /// The names of those groups, sorted.
    /// </summary>
    [JsonPropertyName("group_names")]
    public required IReadOnlyList<string> GroupNames { get; init; }

    /// <summary>
    /// The member's organization-wide roles.
    /// </summary>
    [JsonPropertyName("roles")]
    public required IReadOnlyList<Role> Roles { get; init; }

    /// <summary>
    /// The roles the member holds on environments only: each with how many environments it
    /// applies to and the first three by name.
    /// </summary>
    [JsonPropertyName("scoped_roles")]
    public required IReadOnlyList<ScopedRoleSummary> ScopedRoles { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(UserWithRoles? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(Email, other.Email)
        && global::Hyperfluid.Equality.Equal(FirstName, other.FirstName)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(LastName, other.LastName)
        && global::Hyperfluid.Equality.Equal(GroupCount, other.GroupCount)
        && global::Hyperfluid.Equality.Equal(GroupNames, other.GroupNames)
        && global::Hyperfluid.Equality.Equal(Roles, other.Roles)
        && global::Hyperfluid.Equality.Equal(ScopedRoles, other.ScopedRoles)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Email));
        hash.Add(global::Hyperfluid.Equality.Hash(FirstName));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(LastName));
        hash.Add(global::Hyperfluid.Equality.Hash(GroupCount));
        hash.Add(global::Hyperfluid.Equality.Hash(GroupNames));
        hash.Add(global::Hyperfluid.Equality.Hash(Roles));
        hash.Add(global::Hyperfluid.Equality.Hash(ScopedRoles));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
