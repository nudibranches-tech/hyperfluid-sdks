// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>HelmConversionPullRequestOpenedLog</c> object.</summary>
public sealed partial record HelmConversionPullRequestOpenedLog
{
    /// <summary>The <c>base_branch</c> property.</summary>
    [JsonPropertyName("base_branch")]
    public required string BaseBranch { get; init; }

    /// <summary>The <c>base_sha</c> property.</summary>
    [JsonPropertyName("base_sha")]
    public string? BaseSha { get; init; }

    /// <summary>The <c>branch</c> property.</summary>
    [JsonPropertyName("branch")]
    public required string Branch { get; init; }

    /// <summary>The <c>commit_sha</c> property.</summary>
    [JsonPropertyName("commit_sha")]
    public required string CommitSha { get; init; }

    /// <summary>The <c>harbor_id</c> property.</summary>
    [JsonPropertyName("harbor_id")]
    public required Guid HarborId { get; init; }

    /// <summary>The <c>pull_request_url</c> property.</summary>
    [JsonPropertyName("pull_request_url")]
    public required string PullRequestUrl { get; init; }

    /// <summary>The <c>remote_url</c> property.</summary>
    [JsonPropertyName("remote_url")]
    public required string RemoteUrl { get; init; }

    /// <summary>The <c>requester</c> property.</summary>
    [JsonPropertyName("requester")]
    public required Guid Requester { get; init; }

    /// <summary>The <c>run_id</c> property.</summary>
    [JsonPropertyName("run_id")]
    public required Guid RunId { get; init; }

    /// <summary>The <c>write_secret_id</c> property.</summary>
    [JsonPropertyName("write_secret_id")]
    public Guid? WriteSecretId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(HelmConversionPullRequestOpenedLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BaseBranch, other.BaseBranch)
        && global::Hyperfluid.Equality.Equal(BaseSha, other.BaseSha)
        && global::Hyperfluid.Equality.Equal(Branch, other.Branch)
        && global::Hyperfluid.Equality.Equal(CommitSha, other.CommitSha)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(PullRequestUrl, other.PullRequestUrl)
        && global::Hyperfluid.Equality.Equal(RemoteUrl, other.RemoteUrl)
        && global::Hyperfluid.Equality.Equal(Requester, other.Requester)
        && global::Hyperfluid.Equality.Equal(RunId, other.RunId)
        && global::Hyperfluid.Equality.Equal(WriteSecretId, other.WriteSecretId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BaseBranch));
        hash.Add(global::Hyperfluid.Equality.Hash(BaseSha));
        hash.Add(global::Hyperfluid.Equality.Hash(Branch));
        hash.Add(global::Hyperfluid.Equality.Hash(CommitSha));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(PullRequestUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(RemoteUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(Requester));
        hash.Add(global::Hyperfluid.Equality.Hash(RunId));
        hash.Add(global::Hyperfluid.Equality.Hash(WriteSecretId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
