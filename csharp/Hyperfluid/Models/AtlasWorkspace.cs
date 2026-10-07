// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>AtlasWorkspace</c> object.</summary>
public sealed partial record AtlasWorkspace
{
    /// <summary>
    /// Database user id, distinct from the authentication provider's subject.
    /// </summary>
    [JsonPropertyName("caller_id")]
    public required Guid CallerId { get; init; }

    /// <summary>The <c>can_publish</c> property.</summary>
    [JsonPropertyName("can_publish")]
    public required bool CanPublish { get; init; }

    /// <summary>The <c>entries</c> property.</summary>
    [JsonPropertyName("entries")]
    public required IReadOnlyList<AtlasEntry> Entries { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AtlasWorkspace? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CallerId, other.CallerId)
        && global::Hyperfluid.Equality.Equal(CanPublish, other.CanPublish)
        && global::Hyperfluid.Equality.Equal(Entries, other.Entries)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CallerId));
        hash.Add(global::Hyperfluid.Equality.Hash(CanPublish));
        hash.Add(global::Hyperfluid.Equality.Hash(Entries));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
