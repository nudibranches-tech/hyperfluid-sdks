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
/// Backup written to a bucket of this environment, on whichever storage
/// backend the bucket lives. The operator resolves the endpoint, bucket
/// name, and credentials at reconcile time, through the bucket's own
/// storage gateway. The bucket must already exist, belong to this
/// environment, and sit on a backend the organization's grant covers for
/// it (403 otherwise).
/// </summary>
public sealed partial record BackupTargetSourceRequestInternalVariant
{
    /// <summary>
    /// The bucket's object name (e.g. <c>"my-harbor-backup"</c>), as the
    /// bucket routes and <c>HFBucket</c> name it. The bucket must already exist.
    /// </summary>
    [JsonPropertyName("bucket_name")]
    public required string BucketName { get; init; }

    /// <summary>The <c>mode</c> property.</summary>
    [JsonPropertyName("mode")]
    public string Mode { get; init; } = "internal";

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(BackupTargetSourceRequestInternalVariant? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BucketName, other.BucketName)
        && global::Hyperfluid.Equality.Equal(Mode, other.Mode)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BucketName));
        hash.Add(global::Hyperfluid.Equality.Hash(Mode));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
