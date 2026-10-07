// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>ArchiveDownloadResponse</c> object.</summary>
public sealed partial record ArchiveDownloadResponse
{
    /// <summary>The <c>expires_in_seconds</c> property.</summary>
    [JsonPropertyName("expires_in_seconds")]
    public required long ExpiresInSeconds { get; init; }

    /// <summary>The <c>url</c> property.</summary>
    [JsonPropertyName("url")]
    public required string Url { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ArchiveDownloadResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ExpiresInSeconds, other.ExpiresInSeconds)
        && global::Hyperfluid.Equality.Equal(Url, other.Url)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ExpiresInSeconds));
        hash.Add(global::Hyperfluid.Equality.Hash(Url));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
