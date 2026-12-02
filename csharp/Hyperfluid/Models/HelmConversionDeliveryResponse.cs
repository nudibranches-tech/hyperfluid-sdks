// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>HelmConversionDeliveryResponse</c> object.</summary>
public sealed partial record HelmConversionDeliveryResponse
{
    /// <summary>The <c>base_sha</c> property.</summary>
    [JsonPropertyName("base_sha")]
    public string? BaseSha { get; init; }

    /// <summary>The <c>branch</c> property.</summary>
    [JsonPropertyName("branch")]
    public string? Branch { get; init; }

    /// <summary>The <c>commit_sha</c> property.</summary>
    [JsonPropertyName("commit_sha")]
    public string? CommitSha { get; init; }

    /// <summary>The <c>outcome</c> property.</summary>
    [JsonPropertyName("outcome")]
    public required HelmConversionDeliveryOutcome Outcome { get; init; }

    /// <summary>The <c>pull_request_url</c> property.</summary>
    [JsonPropertyName("pull_request_url")]
    public string? PullRequestUrl { get; init; }

    /// <summary>
    /// The closed delivery error code, or the gate's reason for a skip.
    /// </summary>
    [JsonPropertyName("reason")]
    public string? Reason { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(HelmConversionDeliveryResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BaseSha, other.BaseSha)
        && global::Hyperfluid.Equality.Equal(Branch, other.Branch)
        && global::Hyperfluid.Equality.Equal(CommitSha, other.CommitSha)
        && global::Hyperfluid.Equality.Equal(Outcome, other.Outcome)
        && global::Hyperfluid.Equality.Equal(PullRequestUrl, other.PullRequestUrl)
        && global::Hyperfluid.Equality.Equal(Reason, other.Reason)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BaseSha));
        hash.Add(global::Hyperfluid.Equality.Hash(Branch));
        hash.Add(global::Hyperfluid.Equality.Hash(CommitSha));
        hash.Add(global::Hyperfluid.Equality.Hash(Outcome));
        hash.Add(global::Hyperfluid.Equality.Hash(PullRequestUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(Reason));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
