// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>HelmConversionRepositoryResponse</c> object.</summary>
public sealed partial record HelmConversionRepositoryResponse
{
    /// <summary>
    /// A run in flight on this repository, if any.
    /// </summary>
    [JsonPropertyName("active_run_id")]
    public Guid? ActiveRunId { get; init; }

    /// <summary>
    /// The customer's consent to pull requests, on top of the organization's
    /// <c>helm_conversion_pull_requests</c> rule.
    /// </summary>
    [JsonPropertyName("allow_pull_requests")]
    public required bool AllowPullRequests { get; init; }

    /// <summary>The <c>attested_at</c> property.</summary>
    [JsonPropertyName("attested_at")]
    public required DateTimeOffset AttestedAt { get; init; }

    /// <summary>The <c>attested_by</c> property.</summary>
    [JsonPropertyName("attested_by")]
    public required Guid AttestedBy { get; init; }

    /// <summary>The <c>clone_secret_id</c> property.</summary>
    [JsonPropertyName("clone_secret_id")]
    public required Guid CloneSecretId { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>default_ref</c> property.</summary>
    [JsonPropertyName("default_ref")]
    public required string DefaultRef { get; init; }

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

    /// <summary>The <c>pull_requests_consented_at</c> property.</summary>
    [JsonPropertyName("pull_requests_consented_at")]
    public DateTimeOffset? PullRequestsConsentedAt { get; init; }

    /// <summary>The <c>pull_requests_consented_by</c> property.</summary>
    [JsonPropertyName("pull_requests_consented_by")]
    public Guid? PullRequestsConsentedBy { get; init; }

    /// <summary>
    /// <c>verified</c>: the forge said the write token reaches this repository
    /// only. <c>unverified</c>: the forge could not say.
    /// </summary>
    [JsonPropertyName("token_scope")]
    public string? TokenScope { get; init; }

    /// <summary>The <c>url</c> property.</summary>
    [JsonPropertyName("url")]
    public required string Url { get; init; }

    /// <summary>The <c>write_secret_id</c> property.</summary>
    [JsonPropertyName("write_secret_id")]
    public Guid? WriteSecretId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(HelmConversionRepositoryResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ActiveRunId, other.ActiveRunId)
        && global::Hyperfluid.Equality.Equal(AllowPullRequests, other.AllowPullRequests)
        && global::Hyperfluid.Equality.Equal(AttestedAt, other.AttestedAt)
        && global::Hyperfluid.Equality.Equal(AttestedBy, other.AttestedBy)
        && global::Hyperfluid.Equality.Equal(CloneSecretId, other.CloneSecretId)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(DefaultRef, other.DefaultRef)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(Provider, other.Provider)
        && global::Hyperfluid.Equality.Equal(PullRequestsConsentedAt, other.PullRequestsConsentedAt)
        && global::Hyperfluid.Equality.Equal(PullRequestsConsentedBy, other.PullRequestsConsentedBy)
        && global::Hyperfluid.Equality.Equal(TokenScope, other.TokenScope)
        && global::Hyperfluid.Equality.Equal(Url, other.Url)
        && global::Hyperfluid.Equality.Equal(WriteSecretId, other.WriteSecretId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ActiveRunId));
        hash.Add(global::Hyperfluid.Equality.Hash(AllowPullRequests));
        hash.Add(global::Hyperfluid.Equality.Hash(AttestedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(AttestedBy));
        hash.Add(global::Hyperfluid.Equality.Hash(CloneSecretId));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(DefaultRef));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(Provider));
        hash.Add(global::Hyperfluid.Equality.Hash(PullRequestsConsentedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(PullRequestsConsentedBy));
        hash.Add(global::Hyperfluid.Equality.Hash(TokenScope));
        hash.Add(global::Hyperfluid.Equality.Hash(Url));
        hash.Add(global::Hyperfluid.Equality.Hash(WriteSecretId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
