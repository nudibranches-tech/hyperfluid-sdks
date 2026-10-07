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
/// Audit payload for an import started into a managed PostgreSQL instance.
/// The actor is the enclosing request's <c>oauth_id</c>.
/// </summary>
/// <remarks>
/// Identifies what was loaded and as whom; never the object's contents or a
/// presigned URL.
/// </remarks>
public sealed partial record ManagedPostgresqlImportCreatedLog
{
    /// <summary>The <c>bucket_name</c> property.</summary>
    [JsonPropertyName("bucket_name")]
    public required string BucketName { get; init; }

    /// <summary>
    /// <c>none</c> or <c>gzip</c>.
    /// </summary>
    [JsonPropertyName("compression")]
    public required string Compression { get; init; }

    /// <summary>
    /// PostgreSQL role the import runs as.
    /// </summary>
    [JsonPropertyName("db_username")]
    public required string DbUsername { get; init; }

    /// <summary>
    /// <c>plain</c>, <c>custom</c> or <c>tar</c>.
    /// </summary>
    [JsonPropertyName("format")]
    public required string Format { get; init; }

    /// <summary>The <c>import_id</c> property.</summary>
    [JsonPropertyName("import_id")]
    public required Guid ImportId { get; init; }

    /// <summary>The <c>managed_postgresql_id</c> property.</summary>
    [JsonPropertyName("managed_postgresql_id")]
    public required Guid ManagedPostgresqlId { get; init; }

    /// <summary>The <c>object_key</c> property.</summary>
    [JsonPropertyName("object_key")]
    public required string ObjectKey { get; init; }

    /// <summary>
    /// <c>&lt;harbor_slug&gt;/&lt;managed_postgresql_id&gt;/&lt;import_id&gt;</c>, the import's HRN
    /// path, named <c>resource_id</c> so the audit-log API's existing
    /// <c>event-&gt;'data'-&gt;&gt;'resource_id'</c> filter reaches this event.
    /// </summary>
    [JsonPropertyName("resource_id")]
    public required string ResourceId { get; init; }

    /// <summary>The <c>size_bytes</c> property.</summary>
    [JsonPropertyName("size_bytes")]
    public required long SizeBytes { get; init; }

    /// <summary>
    /// Database the import writes into.
    /// </summary>
    [JsonPropertyName("target_database")]
    public required string TargetDatabase { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ManagedPostgresqlImportCreatedLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BucketName, other.BucketName)
        && global::Hyperfluid.Equality.Equal(Compression, other.Compression)
        && global::Hyperfluid.Equality.Equal(DbUsername, other.DbUsername)
        && global::Hyperfluid.Equality.Equal(Format, other.Format)
        && global::Hyperfluid.Equality.Equal(ImportId, other.ImportId)
        && global::Hyperfluid.Equality.Equal(ManagedPostgresqlId, other.ManagedPostgresqlId)
        && global::Hyperfluid.Equality.Equal(ObjectKey, other.ObjectKey)
        && global::Hyperfluid.Equality.Equal(ResourceId, other.ResourceId)
        && global::Hyperfluid.Equality.Equal(SizeBytes, other.SizeBytes)
        && global::Hyperfluid.Equality.Equal(TargetDatabase, other.TargetDatabase)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BucketName));
        hash.Add(global::Hyperfluid.Equality.Hash(Compression));
        hash.Add(global::Hyperfluid.Equality.Hash(DbUsername));
        hash.Add(global::Hyperfluid.Equality.Hash(Format));
        hash.Add(global::Hyperfluid.Equality.Hash(ImportId));
        hash.Add(global::Hyperfluid.Equality.Hash(ManagedPostgresqlId));
        hash.Add(global::Hyperfluid.Equality.Hash(ObjectKey));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceId));
        hash.Add(global::Hyperfluid.Equality.Hash(SizeBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(TargetDatabase));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
