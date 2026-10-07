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
/// Result of an interactive image-pull credential test.
/// </summary>
/// <remarks>
/// The endpoint always returns <c>200 OK</c> on a completed test — <c>ok</c> discriminates
/// between a successful manifest probe and a structured registry-side failure.
/// Surfacing failures as part of a single response shape (rather than a 4xx with
/// a different body) keeps the generated OpenAPI client typed and lets the UI
/// branch on <c>reason</c> without piggy-backing on HTTP status codes.
/// </remarks>
public sealed partial record TestImagePullResponse
{
    /// <summary>The <c>failure</c> property.</summary>
    [JsonPropertyName("failure")]
    public TestImagePullFailure? Failure { get; init; }

    /// <summary>
    /// <c>true</c> when the registry returned a manifest, <c>false</c> for any
    /// structured pull failure (auth, not found, tag not found, network, …).
    /// </summary>
    [JsonPropertyName("ok")]
    public required bool Ok { get; init; }

    /// <summary>
    /// Manifest digest reported by the registry, e.g. <c>sha256:…</c>. Present when
    /// <c>ok</c> is <c>true</c>.
    /// </summary>
    [JsonPropertyName("resolved_digest")]
    public string? ResolvedDigest { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(TestImagePullResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Failure, other.Failure)
        && global::Hyperfluid.Equality.Equal(Ok, other.Ok)
        && global::Hyperfluid.Equality.Equal(ResolvedDigest, other.ResolvedDigest)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Failure));
        hash.Add(global::Hyperfluid.Equality.Hash(Ok));
        hash.Add(global::Hyperfluid.Equality.Hash(ResolvedDigest));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
