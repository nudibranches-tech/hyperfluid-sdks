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
/// "Move previous versions" to another storage class of the zone.
/// </summary>
public sealed partial record NoncurrentVersionTransitionInput
{
    /// <summary>The <c>newer_noncurrent_versions</c> property.</summary>
    [JsonPropertyName("newer_noncurrent_versions")]
    public int? NewerNoncurrentVersions { get; init; }

    /// <summary>The <c>noncurrent_days</c> property.</summary>
    [JsonPropertyName("noncurrent_days")]
    public int? NoncurrentDays { get; init; }

    /// <summary>The <c>storage_class</c> property.</summary>
    [JsonPropertyName("storage_class")]
    public required string StorageClass { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(NoncurrentVersionTransitionInput? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(NewerNoncurrentVersions, other.NewerNoncurrentVersions)
        && global::Hyperfluid.Equality.Equal(NoncurrentDays, other.NoncurrentDays)
        && global::Hyperfluid.Equality.Equal(StorageClass, other.StorageClass)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(NewerNoncurrentVersions));
        hash.Add(global::Hyperfluid.Equality.Hash(NoncurrentDays));
        hash.Add(global::Hyperfluid.Equality.Hash(StorageClass));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
