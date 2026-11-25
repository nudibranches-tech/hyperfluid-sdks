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
/// One manifest a proxy cached, with where it came from.
/// </summary>
public sealed partial record RegistryProxyImageResponse
{
    /// <summary>The <c>digest</c> property.</summary>
    [JsonPropertyName("digest")]
    public required string Digest { get; init; }

    /// <summary>The <c>first_synced_at</c> property.</summary>
    [JsonPropertyName("first_synced_at")]
    public required DateTimeOffset FirstSyncedAt { get; init; }

    /// <summary>The <c>last_synced_at</c> property.</summary>
    [JsonPropertyName("last_synced_at")]
    public required DateTimeOffset LastSyncedAt { get; init; }

    /// <summary>
    /// The reference that pulls it through the platform registry.
    /// </summary>
    [JsonPropertyName("pull_reference")]
    public required string PullReference { get; init; }

    /// <summary>
    /// Repository path on the upstream (<c>library/nginx</c>).
    /// </summary>
    [JsonPropertyName("repository")]
    public required string Repository { get; init; }

    /// <summary>The <c>scan</c> property.</summary>
    [JsonPropertyName("scan")]
    public ScanSummary? Scan { get; init; }

    /// <summary>
    /// <c>pull</c> (a client pulled it) or <c>mirror</c> (the warm-up fetched it).
    /// </summary>
    [JsonPropertyName("source")]
    public required string Source { get; init; }

    /// <summary>
    /// Last tag it was reached by; absent when only ever pulled by digest.
    /// </summary>
    [JsonPropertyName("tag")]
    public string? Tag { get; init; }

    /// <summary>
    /// Where it comes from: <c>docker.io/library/nginx:1.27</c>.
    /// </summary>
    [JsonPropertyName("upstream_reference")]
    public required string UpstreamReference { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RegistryProxyImageResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Digest, other.Digest)
        && global::Hyperfluid.Equality.Equal(FirstSyncedAt, other.FirstSyncedAt)
        && global::Hyperfluid.Equality.Equal(LastSyncedAt, other.LastSyncedAt)
        && global::Hyperfluid.Equality.Equal(PullReference, other.PullReference)
        && global::Hyperfluid.Equality.Equal(Repository, other.Repository)
        && global::Hyperfluid.Equality.Equal(Scan, other.Scan)
        && global::Hyperfluid.Equality.Equal(Source, other.Source)
        && global::Hyperfluid.Equality.Equal(Tag, other.Tag)
        && global::Hyperfluid.Equality.Equal(UpstreamReference, other.UpstreamReference)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Digest));
        hash.Add(global::Hyperfluid.Equality.Hash(FirstSyncedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(LastSyncedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(PullReference));
        hash.Add(global::Hyperfluid.Equality.Hash(Repository));
        hash.Add(global::Hyperfluid.Equality.Hash(Scan));
        hash.Add(global::Hyperfluid.Equality.Hash(Source));
        hash.Add(global::Hyperfluid.Equality.Hash(Tag));
        hash.Add(global::Hyperfluid.Equality.Hash(UpstreamReference));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
