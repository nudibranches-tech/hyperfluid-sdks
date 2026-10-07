// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>IssueScopedS3KeyRequest</c> object.</summary>
public sealed partial record IssueScopedS3KeyRequest
{
    /// <summary>The <c>label</c> property.</summary>
    [JsonPropertyName("label")]
    public string? Label { get; init; }

    /// <summary>
    /// The S3 verbs to grant, shared across every bucket in <c>scopes</c>, as
    /// permission keys (e.g. <c>bucket:read_objects</c>). Must be a non-empty subset
    /// of the data-plane verbs; control-plane verbs are refused.
    /// </summary>
    [JsonPropertyName("permissions")]
    public required IReadOnlyList<string> Permissions { get; init; }

    /// <summary>
    /// The buckets (and, per bucket, optional prefixes within it) the key is
    /// confined to. At least one is required. Every bucket here is resolved
    /// under the SAME gateway target (see <c>issue_scoped_s3_key</c>'s doc comment)
    /// -- one zone, one Ceph tenant -- so they must all live in that one zone;
    /// the frontend enforces this by only offering same-zone buckets.
    /// </summary>
    [JsonPropertyName("scopes")]
    public required IReadOnlyList<ScopedBucketRequest> Scopes { get; init; }

    /// <summary>The <c>zone_id</c> property.</summary>
    [JsonPropertyName("zone_id")]
    public string? ZoneId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(IssueScopedS3KeyRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Label, other.Label)
        && global::Hyperfluid.Equality.Equal(Permissions, other.Permissions)
        && global::Hyperfluid.Equality.Equal(Scopes, other.Scopes)
        && global::Hyperfluid.Equality.Equal(ZoneId, other.ZoneId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Label));
        hash.Add(global::Hyperfluid.Equality.Hash(Permissions));
        hash.Add(global::Hyperfluid.Equality.Hash(Scopes));
        hash.Add(global::Hyperfluid.Equality.Hash(ZoneId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
