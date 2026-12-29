// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>FlinkArtifactResponse</c> object.</summary>
public sealed partial record FlinkArtifactResponse
{
    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>harbor_id</c> property.</summary>
    [JsonPropertyName("harbor_id")]
    public required Guid HarborId { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>The <c>sha256</c> property.</summary>
    [JsonPropertyName("sha256")]
    public required string Sha256 { get; init; }

    /// <summary>The <c>size_bytes</c> property.</summary>
    [JsonPropertyName("size_bytes")]
    public required long SizeBytes { get; init; }

    /// <summary>The <c>uploaded_by</c> property.</summary>
    [JsonPropertyName("uploaded_by")]
    public Guid? UploadedBy { get; init; }

    /// <summary>The <c>version</c> property.</summary>
    [JsonPropertyName("version")]
    public required string Version { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(FlinkArtifactResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(Sha256, other.Sha256)
        && global::Hyperfluid.Equality.Equal(SizeBytes, other.SizeBytes)
        && global::Hyperfluid.Equality.Equal(UploadedBy, other.UploadedBy)
        && global::Hyperfluid.Equality.Equal(Version, other.Version)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(Sha256));
        hash.Add(global::Hyperfluid.Equality.Hash(SizeBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(UploadedBy));
        hash.Add(global::Hyperfluid.Equality.Hash(Version));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
