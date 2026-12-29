// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>SyncImageSourceResponse</c> object.</summary>
public sealed partial record SyncImageSourceResponse
{
    /// <summary>The <c>downgrade_available</c> property.</summary>
    [JsonPropertyName("downgrade_available")]
    public DowngradeOffer? DowngradeAvailable { get; init; }

    /// <summary>
    /// Identifies the sync request, compared with <c>lastObservedSyncRequestedAt</c> to know that it was
    /// handled.
    /// </summary>
    [JsonPropertyName("requested_at")]
    public required string RequestedAt { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(SyncImageSourceResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(DowngradeAvailable, other.DowngradeAvailable)
        && global::Hyperfluid.Equality.Equal(RequestedAt, other.RequestedAt)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(DowngradeAvailable));
        hash.Add(global::Hyperfluid.Equality.Hash(RequestedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
