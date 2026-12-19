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
/// What an invitation gives, as the client writes it.
/// </summary>
public sealed partial record InvitationAccessRequest
{
    /// <summary>
    /// Must be true to send no role and no group: an invitation that gives nothing is a
    /// member with no access.
    /// </summary>
    [JsonPropertyName("allow_empty")]
    public bool? AllowEmpty { get; init; }

    /// <summary>
    /// At most 20; a role appears at most once.
    /// </summary>
    [JsonPropertyName("assignments")]
    public IReadOnlyList<InvitationRoleAssignment>? Assignments { get; init; }

    /// <summary>
    /// At most 20 groups of the organization.
    /// </summary>
    [JsonPropertyName("group_ids")]
    public IReadOnlyList<Guid>? GroupIds { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(InvitationAccessRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AllowEmpty, other.AllowEmpty)
        && global::Hyperfluid.Equality.Equal(Assignments, other.Assignments)
        && global::Hyperfluid.Equality.Equal(GroupIds, other.GroupIds)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AllowEmpty));
        hash.Add(global::Hyperfluid.Equality.Hash(Assignments));
        hash.Add(global::Hyperfluid.Equality.Hash(GroupIds));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
