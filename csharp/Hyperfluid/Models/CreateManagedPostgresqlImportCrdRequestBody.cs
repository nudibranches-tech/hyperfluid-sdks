// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>CreateManagedPostgresqlImportCrdRequestBody</c> object.</summary>
public sealed partial record CreateManagedPostgresqlImportCrdRequestBody
{
    /// <summary>
    /// Bucket the file was staged in (one of the instance's harbor's).
    /// </summary>
    [JsonPropertyName("bucket_name")]
    public required string BucketName { get; init; }

    /// <summary>The <c>compression</c> property.</summary>
    [JsonPropertyName("compression")]
    public ManagedPostgresqlImportCompression? Compression { get; init; }

    /// <summary>The <c>format</c> property.</summary>
    [JsonPropertyName("format")]
    public required ManagedPostgresqlImportFormat Format { get; init; }

    /// <summary>
    /// The database user the import runs as. Must be a Ready <c>editor</c> of this
    /// instance: every object the import creates is owned by that role.
    /// </summary>
    [JsonPropertyName("managed_postgresql_user_id")]
    public required Guid ManagedPostgresqlUserId { get; init; }

    /// <summary>
    /// The <c>object_key</c> prepare-upload returned.
    /// </summary>
    [JsonPropertyName("object_key")]
    public required string ObjectKey { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreateManagedPostgresqlImportCrdRequestBody? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BucketName, other.BucketName)
        && global::Hyperfluid.Equality.Equal(Compression, other.Compression)
        && global::Hyperfluid.Equality.Equal(Format, other.Format)
        && global::Hyperfluid.Equality.Equal(ManagedPostgresqlUserId, other.ManagedPostgresqlUserId)
        && global::Hyperfluid.Equality.Equal(ObjectKey, other.ObjectKey)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BucketName));
        hash.Add(global::Hyperfluid.Equality.Hash(Compression));
        hash.Add(global::Hyperfluid.Equality.Hash(Format));
        hash.Add(global::Hyperfluid.Equality.Hash(ManagedPostgresqlUserId));
        hash.Add(global::Hyperfluid.Equality.Hash(ObjectKey));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
