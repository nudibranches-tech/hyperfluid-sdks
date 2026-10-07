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
/// Replace a workstation's attached registries.
/// </summary>
public sealed partial record UpdateWorkstationSkillRegistriesRequest
{
    /// <summary>
    /// The complete new list — this is a replace, not a merge, so an empty list
    /// detaches everything. Capped at
    /// <c>MAX_SKILL_REGISTRIES_PER_WORKSTATION</c>.
    /// </summary>
    [JsonPropertyName("skill_registries")]
    public required IReadOnlyList<SkillRegistryRefDto> SkillRegistries { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(UpdateWorkstationSkillRegistriesRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(SkillRegistries, other.SkillRegistries)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(SkillRegistries));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
