// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>MirrorStateResponse</c> object.</summary>
public sealed partial record MirrorStateResponse
{
    /// <summary>The <c>images</c> property.</summary>
    [JsonPropertyName("images")]
    public required IReadOnlyList<MirrorImageBody> Images { get; init; }

    /// <summary>The <c>last_run</c> property.</summary>
    [JsonPropertyName("last_run")]
    public MirrorRunResponse? LastRun { get; init; }

    /// <summary>The <c>schedule</c> property.</summary>
    [JsonPropertyName("schedule")]
    public string? Schedule { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(MirrorStateResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Images, other.Images)
        && global::Hyperfluid.Equality.Equal(LastRun, other.LastRun)
        && global::Hyperfluid.Equality.Equal(Schedule, other.Schedule)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Images));
        hash.Add(global::Hyperfluid.Equality.Hash(LastRun));
        hash.Add(global::Hyperfluid.Equality.Hash(Schedule));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
