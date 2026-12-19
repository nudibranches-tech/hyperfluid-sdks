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
/// Everything the editor needs to show and change the access of a pending invitation.
/// </summary>
public sealed partial record InvitationAccessView
{
    /// <summary>The <c>assignments</c> property.</summary>
    [JsonPropertyName("assignments")]
    public required IReadOnlyList<AssignmentView> Assignments { get; init; }

    /// <summary>The <c>groups</c> property.</summary>
    [JsonPropertyName("groups")]
    public required IReadOnlyList<GroupView> Groups { get; init; }

    /// <summary>
    /// The <c>role_id</c> of a legacy invitation.
    /// </summary>
    [JsonPropertyName("legacy_role_id")]
    public Guid? LegacyRoleId { get; init; }

    /// <summary>The <c>mode</c> property.</summary>
    [JsonPropertyName("mode")]
    public required AccessMode Mode { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(InvitationAccessView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Assignments, other.Assignments)
        && global::Hyperfluid.Equality.Equal(Groups, other.Groups)
        && global::Hyperfluid.Equality.Equal(LegacyRoleId, other.LegacyRoleId)
        && global::Hyperfluid.Equality.Equal(Mode, other.Mode)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Assignments));
        hash.Add(global::Hyperfluid.Equality.Hash(Groups));
        hash.Add(global::Hyperfluid.Equality.Hash(LegacyRoleId));
        hash.Add(global::Hyperfluid.Equality.Hash(Mode));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
