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
/// Live progress, read from the CR's status while the run is active.
/// </summary>
public sealed partial record RedTeamRunProgressResponse
{
    /// <summary>The <c>agents_spent</c> property.</summary>
    [JsonPropertyName("agents_spent")]
    public required int AgentsSpent { get; init; }

    /// <summary>
    /// 0 to 6, informational.
    /// </summary>
    [JsonPropertyName("skill_phase")]
    public required int SkillPhase { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RedTeamRunProgressResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AgentsSpent, other.AgentsSpent)
        && global::Hyperfluid.Equality.Equal(SkillPhase, other.SkillPhase)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AgentsSpent));
        hash.Add(global::Hyperfluid.Equality.Hash(SkillPhase));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
