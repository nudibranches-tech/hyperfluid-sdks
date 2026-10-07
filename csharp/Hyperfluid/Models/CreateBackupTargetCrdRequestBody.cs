// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>CreateBackupTargetCrdRequestBody</c> object.</summary>
public sealed partial record CreateBackupTargetCrdRequestBody
{
    /// <summary>
    /// Optional description (DB-only, not stored in CRD)
    /// </summary>
    [JsonPropertyName("description")]
    public string? Description { get; init; }

    /// <summary>
    /// Skip TLS certificate verification when probing the S3 endpoint.
    /// Intended for development (self-signed certs). Defaults to false.
    /// Ignored for <c>internal</c> source — credentials resolved from OrgStorage
    /// go to a cluster-local plaintext RGW endpoint.
    /// </summary>
    [JsonPropertyName("insecure")]
    public bool? Insecure { get; init; }

    /// <summary>
    /// Must be a valid slug: lowercase letters, digits, and hyphens only; cannot start or end with a hyphen.
    /// </summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>
    /// Days of backups and WAL archives to keep before expiring them, 1..=35.
    /// Omitted means the platform default (7 days).
    /// </summary>
    [JsonPropertyName("retention_days")]
    public int? RetentionDays { get; init; }

    /// <summary>The <c>source</c> property.</summary>
    [JsonPropertyName("source")]
    public required BackupTargetSourceRequest Source { get; init; }

    /// <summary>
    /// User-defined tags (DB-only, not stored in CRD)
    /// </summary>
    [JsonPropertyName("tags")]
    public IReadOnlyList<string>? Tags { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreateBackupTargetCrdRequestBody? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(Insecure, other.Insecure)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(RetentionDays, other.RetentionDays)
        && global::Hyperfluid.Equality.Equal(Source, other.Source)
        && global::Hyperfluid.Equality.Equal(Tags, other.Tags)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(Insecure));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(RetentionDays));
        hash.Add(global::Hyperfluid.Equality.Hash(Source));
        hash.Add(global::Hyperfluid.Equality.Hash(Tags));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
