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
/// One tag with its manifest digest, best-effort size, and platforms.
/// </summary>
public sealed partial record TagResponse
{
    /// <summary>
    /// The manifest content digest (<c>Docker-Content-Digest</c>). Empty if the
    /// registry did not return one.
    /// </summary>
    [JsonPropertyName("digest")]
    public required string Digest { get; init; }

    /// <summary>
    /// When the image was **built** — the <c>created</c> field of its config blob.
    /// </summary>
    /// <remarks>
    /// <para>
    /// Deliberately not called a push time: distribution's v2 API exposes no push
    /// timestamp at all (the tag list returns bare strings and a manifest read
    /// carries no <c>Last-Modified</c>), so this builder-stamped instant is the only
    /// time available without persisting registry notification events. For a
    /// CI-built image it tracks the push closely; a retagged or reproducibly
    /// built image can report something much older.
    /// </para>
    /// <para>
    /// <c>None</c> when the config blob could not be read (best-effort), when the
    /// builder omitted <c>created</c>, or when it stamped a zero/epoch sentinel.
    /// </para>
    /// </remarks>
    [JsonPropertyName("image_created_at")]
    public DateTimeOffset? ImageCreatedAt { get; init; }

    /// <summary>
    /// The <c>os</c>/<c>architecture</c> platforms this tag resolves to (Docker-Hub
    /// style). For a multi-arch tag this lists every platform in the index; for
    /// a single-arch tag it is the one platform read off the config blob, or
    /// empty if that best-effort lookup failed. Never fails the tag listing.
    /// </summary>
    [JsonPropertyName("platforms")]
    public IReadOnlyList<Platform>? Platforms { get; init; }

    /// <summary>The <c>scan</c> property.</summary>
    [JsonPropertyName("scan")]
    public ScanSummary? Scan { get; init; }

    /// <summary>
    /// Best-effort stored size of the tag in bytes (<c>config.size + Σ layers[].size</c>).
    /// For a multi-arch index/manifest-list this is the **sum across platforms**,
    /// deduped by blob digest so a shared layer counts once, with buildx
    /// attestation manifests excluded. A child-manifest fetch failure degrades
    /// that child to <c>0</c> — hence best-effort, and marked approximate in the usage
    /// view's <c>byte_usage_pending</c>.
    /// </summary>
    [JsonPropertyName("size_bytes")]
    public required long SizeBytes { get; init; }

    /// <summary>The <c>tag</c> property.</summary>
    [JsonPropertyName("tag")]
    public required string Tag { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(TagResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Digest, other.Digest)
        && global::Hyperfluid.Equality.Equal(ImageCreatedAt, other.ImageCreatedAt)
        && global::Hyperfluid.Equality.Equal(Platforms, other.Platforms)
        && global::Hyperfluid.Equality.Equal(Scan, other.Scan)
        && global::Hyperfluid.Equality.Equal(SizeBytes, other.SizeBytes)
        && global::Hyperfluid.Equality.Equal(Tag, other.Tag)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Digest));
        hash.Add(global::Hyperfluid.Equality.Hash(ImageCreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Platforms));
        hash.Add(global::Hyperfluid.Equality.Hash(Scan));
        hash.Add(global::Hyperfluid.Equality.Hash(SizeBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(Tag));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
