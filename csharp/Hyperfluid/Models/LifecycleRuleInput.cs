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
/// One lifecycle rule. Without an <c>id</c>, the console gives it one that
/// depends only on the rule.
/// </summary>
public sealed partial record LifecycleRuleInput
{
    /// <summary>The <c>abort_incomplete_multipart_upload</c> property.</summary>
    [JsonPropertyName("abort_incomplete_multipart_upload")]
    public AbortIncompleteMultipartUploadInput? AbortIncompleteMultipartUpload { get; init; }

    /// <summary>The <c>expiration</c> property.</summary>
    [JsonPropertyName("expiration")]
    public LifecycleExpirationInput? Expiration { get; init; }

    /// <summary>The <c>filter</c> property.</summary>
    [JsonPropertyName("filter")]
    public LifecycleFilterInput? Filter { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public string? Id { get; init; }

    /// <summary>The <c>noncurrent_version_expiration</c> property.</summary>
    [JsonPropertyName("noncurrent_version_expiration")]
    public NoncurrentVersionExpirationInput? NoncurrentVersionExpiration { get; init; }

    /// <summary>The <c>noncurrent_version_transitions</c> property.</summary>
    [JsonPropertyName("noncurrent_version_transitions")]
    public IReadOnlyList<NoncurrentVersionTransitionInput>? NoncurrentVersionTransitions { get; init; }

    /// <summary>The <c>status</c> property.</summary>
    [JsonPropertyName("status")]
    public required LifecycleRuleStatusInput Status { get; init; }

    /// <summary>The <c>transitions</c> property.</summary>
    [JsonPropertyName("transitions")]
    public IReadOnlyList<LifecycleTransitionInput>? Transitions { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(LifecycleRuleInput? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AbortIncompleteMultipartUpload, other.AbortIncompleteMultipartUpload)
        && global::Hyperfluid.Equality.Equal(Expiration, other.Expiration)
        && global::Hyperfluid.Equality.Equal(Filter, other.Filter)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(NoncurrentVersionExpiration, other.NoncurrentVersionExpiration)
        && global::Hyperfluid.Equality.Equal(NoncurrentVersionTransitions, other.NoncurrentVersionTransitions)
        && global::Hyperfluid.Equality.Equal(Status, other.Status)
        && global::Hyperfluid.Equality.Equal(Transitions, other.Transitions)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AbortIncompleteMultipartUpload));
        hash.Add(global::Hyperfluid.Equality.Hash(Expiration));
        hash.Add(global::Hyperfluid.Equality.Hash(Filter));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(NoncurrentVersionExpiration));
        hash.Add(global::Hyperfluid.Equality.Hash(NoncurrentVersionTransitions));
        hash.Add(global::Hyperfluid.Equality.Hash(Status));
        hash.Add(global::Hyperfluid.Equality.Hash(Transitions));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
