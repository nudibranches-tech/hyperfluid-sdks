// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>PrepareManagedPostgresqlImportUploadResponse</c> object.</summary>
public sealed partial record PrepareManagedPostgresqlImportUploadResponse
{
    /// <summary>The <c>bucket_name</c> property.</summary>
    [JsonPropertyName("bucket_name")]
    public required string BucketName { get; init; }

    /// <summary>
    /// When the upload URLs stop working.
    /// </summary>
    [JsonPropertyName("expires_at")]
    public required DateTimeOffset ExpiresAt { get; init; }

    /// <summary>
    /// The sanitised file name the key ends with.
    /// </summary>
    [JsonPropertyName("file_name")]
    public required string FileName { get; init; }

    /// <summary>
    /// Key to pass as <c>object_key</c> when creating the import.
    /// </summary>
    [JsonPropertyName("object_key")]
    public required string ObjectKey { get; init; }

    /// <summary>The <c>upload</c> property.</summary>
    [JsonPropertyName("upload")]
    public required ManagedPostgresqlImportUpload Upload { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PrepareManagedPostgresqlImportUploadResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BucketName, other.BucketName)
        && global::Hyperfluid.Equality.Equal(ExpiresAt, other.ExpiresAt)
        && global::Hyperfluid.Equality.Equal(FileName, other.FileName)
        && global::Hyperfluid.Equality.Equal(ObjectKey, other.ObjectKey)
        && global::Hyperfluid.Equality.Equal(Upload, other.Upload)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BucketName));
        hash.Add(global::Hyperfluid.Equality.Hash(ExpiresAt));
        hash.Add(global::Hyperfluid.Equality.Hash(FileName));
        hash.Add(global::Hyperfluid.Equality.Hash(ObjectKey));
        hash.Add(global::Hyperfluid.Equality.Hash(Upload));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
