// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>BackupTargetResponse</c> object.</summary>
public sealed partial record BackupTargetResponse
{
    /// <summary>The <c>access_key_secret_name</c> property.</summary>
    [JsonPropertyName("access_key_secret_name")]
    public string? AccessKeySecretName { get; init; }

    /// <summary>
    /// The bucket an <c>internal</c> target was created with (<c>source.bucket_name</c>).
    /// <c>null</c> for any other source, or when <c>source_type</c> is.
    /// </summary>
    [JsonPropertyName("bucket_name")]
    public string? BucketName { get; init; }

    /// <summary>The <c>conditions</c> property.</summary>
    [JsonPropertyName("conditions")]
    public JsonNode? Conditions { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>description</c> property.</summary>
    [JsonPropertyName("description")]
    public string? Description { get; init; }

    /// <summary>The <c>destination_path</c> property.</summary>
    [JsonPropertyName("destination_path")]
    public required string DestinationPath { get; init; }

    /// <summary>The <c>endpoint_url</c> property.</summary>
    [JsonPropertyName("endpoint_url")]
    public required string EndpointUrl { get; init; }

    /// <summary>The <c>harbor_id</c> property.</summary>
    [JsonPropertyName("harbor_id")]
    public required Guid HarborId { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>insecure</c> property.</summary>
    [JsonPropertyName("insecure")]
    public required bool Insecure { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>The <c>phase</c> property.</summary>
    [JsonPropertyName("phase")]
    public required string Phase { get; init; }

    /// <summary>
    /// Set only on the platform's external target: the retention its operating
    /// party must configure there (Object Lock). Required, not verified.
    /// </summary>
    [JsonPropertyName("required_retention_days")]
    public int? RequiredRetentionDays { get; init; }

    /// <summary>
    /// Days of backups and WAL archives this target keeps before expiring them.
    /// </summary>
    [JsonPropertyName("retention_days")]
    public required int RetentionDays { get; init; }

    /// <summary>The <c>secret_access_key_secret_name</c> property.</summary>
    [JsonPropertyName("secret_access_key_secret_name")]
    public string? SecretAccessKeySecretName { get; init; }

    /// <summary>The <c>slug</c> property.</summary>
    [JsonPropertyName("slug")]
    public required string Slug { get; init; }

    /// <summary>The <c>source_type</c> property.</summary>
    [JsonPropertyName("source_type")]
    public BackupTargetSourceType? SourceType { get; init; }

    /// <summary>The <c>tags</c> property.</summary>
    [JsonPropertyName("tags")]
    public required IReadOnlyList<string> Tags { get; init; }

    /// <summary>The <c>updated_at</c> property.</summary>
    [JsonPropertyName("updated_at")]
    public required DateTimeOffset UpdatedAt { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(BackupTargetResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AccessKeySecretName, other.AccessKeySecretName)
        && global::Hyperfluid.Equality.Equal(BucketName, other.BucketName)
        && global::Hyperfluid.Equality.Equal(Conditions, other.Conditions)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(DestinationPath, other.DestinationPath)
        && global::Hyperfluid.Equality.Equal(EndpointUrl, other.EndpointUrl)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(Insecure, other.Insecure)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(Phase, other.Phase)
        && global::Hyperfluid.Equality.Equal(RequiredRetentionDays, other.RequiredRetentionDays)
        && global::Hyperfluid.Equality.Equal(RetentionDays, other.RetentionDays)
        && global::Hyperfluid.Equality.Equal(SecretAccessKeySecretName, other.SecretAccessKeySecretName)
        && global::Hyperfluid.Equality.Equal(Slug, other.Slug)
        && global::Hyperfluid.Equality.Equal(SourceType, other.SourceType)
        && global::Hyperfluid.Equality.Equal(Tags, other.Tags)
        && global::Hyperfluid.Equality.Equal(UpdatedAt, other.UpdatedAt)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AccessKeySecretName));
        hash.Add(global::Hyperfluid.Equality.Hash(BucketName));
        hash.Add(global::Hyperfluid.Equality.Hash(Conditions));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(DestinationPath));
        hash.Add(global::Hyperfluid.Equality.Hash(EndpointUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(Insecure));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(Phase));
        hash.Add(global::Hyperfluid.Equality.Hash(RequiredRetentionDays));
        hash.Add(global::Hyperfluid.Equality.Hash(RetentionDays));
        hash.Add(global::Hyperfluid.Equality.Hash(SecretAccessKeySecretName));
        hash.Add(global::Hyperfluid.Equality.Hash(Slug));
        hash.Add(global::Hyperfluid.Equality.Hash(SourceType));
        hash.Add(global::Hyperfluid.Equality.Hash(Tags));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
