// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>SignalBindingsDto</c> object.</summary>
public sealed partial record SignalBindingsDto
{
    /// <summary>The <c>channel_ids</c> property.</summary>
    [JsonPropertyName("channel_ids")]
    public required IReadOnlyList<Guid> ChannelIds { get; init; }

    /// <summary>The <c>signal</c> property.</summary>
    [JsonPropertyName("signal")]
    public required string Signal { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(SignalBindingsDto? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ChannelIds, other.ChannelIds)
        && global::Hyperfluid.Equality.Equal(Signal, other.Signal)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ChannelIds));
        hash.Add(global::Hyperfluid.Equality.Hash(Signal));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
