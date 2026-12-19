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
/// What an invitation will give, for the list and the public preview.
/// </summary>
public sealed partial record InvitationAccessSummary
{
    /// <summary>The <c>group_count</c> property.</summary>
    [JsonPropertyName("group_count")]
    public required int GroupCount { get; init; }

    /// <summary>
    /// Every group, by name: at most <c>MAX_GROUPS</c>. Empty on the public preview.
    /// </summary>
    [JsonPropertyName("group_names")]
    public IReadOnlyList<string>? GroupNames { get; init; }

    /// <summary>The <c>mode</c> property.</summary>
    [JsonPropertyName("mode")]
    public required AccessMode Mode { get; init; }

    /// <summary>The <c>roles</c> property.</summary>
    [JsonPropertyName("roles")]
    public required IReadOnlyList<SummaryRole> Roles { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(InvitationAccessSummary? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(GroupCount, other.GroupCount)
        && global::Hyperfluid.Equality.Equal(GroupNames, other.GroupNames)
        && global::Hyperfluid.Equality.Equal(Mode, other.Mode)
        && global::Hyperfluid.Equality.Equal(Roles, other.Roles)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(GroupCount));
        hash.Add(global::Hyperfluid.Equality.Hash(GroupNames));
        hash.Add(global::Hyperfluid.Equality.Hash(Mode));
        hash.Add(global::Hyperfluid.Equality.Hash(Roles));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
