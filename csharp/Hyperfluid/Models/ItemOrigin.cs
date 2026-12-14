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
/// Where one item of the Spec comes from: every version that changed it up to the version read,
/// oldest first, and the first release that ran it as it reads there in Production.
/// </summary>
public sealed partial record ItemOrigin
{
    /// <summary>The <c>history</c> property.</summary>
    [JsonPropertyName("history")]
    public required IReadOnlyList<ItemStep> History { get; init; }

    /// <summary>
    /// <c>&lt;node&gt;/&lt;kind&gt;/&lt;id&gt;</c>, as the items of the Spec are keyed.
    /// </summary>
    [JsonPropertyName("key")]
    public required string Key { get; init; }

    /// <summary>The <c>live_since</c> property.</summary>
    [JsonPropertyName("live_since")]
    public ReleaseRef? LiveSince { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ItemOrigin? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(History, other.History)
        && global::Hyperfluid.Equality.Equal(Key, other.Key)
        && global::Hyperfluid.Equality.Equal(LiveSince, other.LiveSince)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(History));
        hash.Add(global::Hyperfluid.Equality.Hash(Key));
        hash.Add(global::Hyperfluid.Equality.Hash(LiveSince));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
