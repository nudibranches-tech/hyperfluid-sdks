// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>RedTeamRepositoryResponse</c> object.</summary>
public sealed partial record RedTeamRepositoryResponse
{
    /// <summary>
    /// The run in flight on this repository, if any (one at a time, D7).
    /// </summary>
    [JsonPropertyName("active_run_id")]
    public Guid? ActiveRunId { get; init; }

    /// <summary>The <c>attested_at</c> property.</summary>
    [JsonPropertyName("attested_at")]
    public required DateTimeOffset AttestedAt { get; init; }

    /// <summary>The <c>attested_by</c> property.</summary>
    [JsonPropertyName("attested_by")]
    public required Guid AttestedBy { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>harbor_id</c> property.</summary>
    [JsonPropertyName("harbor_id")]
    public required Guid HarborId { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>The <c>provider</c> property.</summary>
    [JsonPropertyName("provider")]
    public required RedTeamScmProvider Provider { get; init; }

    /// <summary>The <c>scm_secret_id</c> property.</summary>
    [JsonPropertyName("scm_secret_id")]
    public Guid? ScmSecretId { get; init; }

    /// <summary>The <c>tracked_ref</c> property.</summary>
    [JsonPropertyName("tracked_ref")]
    public required string TrackedRef { get; init; }

    /// <summary>The <c>url</c> property.</summary>
    [JsonPropertyName("url")]
    public required string Url { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RedTeamRepositoryResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ActiveRunId, other.ActiveRunId)
        && global::Hyperfluid.Equality.Equal(AttestedAt, other.AttestedAt)
        && global::Hyperfluid.Equality.Equal(AttestedBy, other.AttestedBy)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(Provider, other.Provider)
        && global::Hyperfluid.Equality.Equal(ScmSecretId, other.ScmSecretId)
        && global::Hyperfluid.Equality.Equal(TrackedRef, other.TrackedRef)
        && global::Hyperfluid.Equality.Equal(Url, other.Url)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ActiveRunId));
        hash.Add(global::Hyperfluid.Equality.Hash(AttestedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(AttestedBy));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(Provider));
        hash.Add(global::Hyperfluid.Equality.Hash(ScmSecretId));
        hash.Add(global::Hyperfluid.Equality.Hash(TrackedRef));
        hash.Add(global::Hyperfluid.Equality.Hash(Url));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
