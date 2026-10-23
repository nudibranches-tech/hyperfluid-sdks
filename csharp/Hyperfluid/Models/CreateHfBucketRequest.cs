// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>CreateHFBucketRequest</c> object.</summary>
public sealed partial record CreateHfBucketRequest
{
    /// <summary>
    /// On an <c>s3</c>-driver zone this is the suffix only: the console prepends
    /// the organization's prefix (ADR-0048 D6) before anything is created.
    /// </summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>
    /// Per-bucket quota in GB, at least 1. Omit it to take the organization's
    /// default per-bucket quota on the zone. A quota above the ceiling of the
    /// organization's grant on the zone's backend is refused (403), never
    /// lowered (ADR-0048 D4).
    /// </summary>
    [JsonPropertyName("quota_gb")]
    public int? QuotaGb { get; init; }

    /// <summary>
    /// Data classification (ADR-0048 D3, decision 13). <c>High</c> is refused when
    /// the zone's resolved backend perimeter is <c>Outside</c> the customer's
    /// certified perimeter. <c>None</c> means "unset / low default".
    /// </summary>
    [JsonPropertyName("sensitivity")]
    public string? Sensitivity { get; init; }

    /// <summary>
    /// Storage zone the bucket lands in; omit for the primary. A non-default
    /// value must be a zone the org has enabled.
    /// </summary>
    [JsonPropertyName("zone_id")]
    public string? ZoneId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreateHfBucketRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(QuotaGb, other.QuotaGb)
        && global::Hyperfluid.Equality.Equal(Sensitivity, other.Sensitivity)
        && global::Hyperfluid.Equality.Equal(ZoneId, other.ZoneId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(QuotaGb));
        hash.Add(global::Hyperfluid.Equality.Hash(Sensitivity));
        hash.Add(global::Hyperfluid.Equality.Hash(ZoneId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
