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
/// An organization is a collection of [Users](super::user::User) and [DataDocks](super::datadock::DataDock)
/// </summary>
public sealed partial record Org
{
    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>
    /// External HTTPS S3 endpoint for this org's shared object storage — s0's
    /// own external endpoint (<c>https://&lt;slug&gt;.s3-gateway.&lt;domain&gt;</c>), set by
    /// the operator's OrgStorage reconciler once it is published. <c>None</c>
    /// until provisioned. Never RGW's (ADR-0048 Amendment 1 / decommission
    /// PR 7, decision 7, 2026-09-30: RGW has no external endpoint at all any
    /// more).
    /// </summary>
    [JsonPropertyName("external_s3_endpoint")]
    public string? ExternalS3Endpoint { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>
    /// Per-organization logs retention, in days (ADR-0020). A query-time
    /// visibility clamp: the console never surfaces logs older than this to the
    /// org's members. <c>None</c> = no org-specific clamp (the org sees the full
    /// global window). When set, the valid range is <c>1..=30</c> (the global
    /// vlsingle disk retention, which stays global regardless of this setting).
    /// </summary>
    [JsonPropertyName("logs_retention_days")]
    public int? LogsRetentionDays { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>slug</c> property.</summary>
    [JsonPropertyName("slug")]
    public required string Slug { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(Org? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(ExternalS3Endpoint, other.ExternalS3Endpoint)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(LogsRetentionDays, other.LogsRetentionDays)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Slug, other.Slug)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(ExternalS3Endpoint));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(LogsRetentionDays));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Slug));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
