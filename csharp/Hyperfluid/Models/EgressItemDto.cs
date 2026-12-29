// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>EgressItemDto</c> object.</summary>
public sealed partial record EgressItemDto
{
    /// <summary>The <c>comment</c> property.</summary>
    [JsonPropertyName("comment")]
    public string? Comment { get; init; }

    /// <summary>
    /// <c>example.com:443/TCP</c>.
    /// </summary>
    [JsonPropertyName("destination")]
    public required string Destination { get; init; }

    /// <summary>The <c>expires_at</c> property.</summary>
    [JsonPropertyName("expires_at")]
    public string? ExpiresAt { get; init; }

    /// <summary>The <c>held_by_environment</c> property.</summary>
    [JsonPropertyName("held_by_environment")]
    public required bool HeldByEnvironment { get; init; }

    /// <summary>
    /// The organization's list holds it (the environment's list must too).
    /// </summary>
    [JsonPropertyName("held_by_organization")]
    public required bool HeldByOrganization { get; init; }

    /// <summary>
    /// Stable identity of the item inside its list (destination and port entry).
    /// </summary>
    [JsonPropertyName("key")]
    public required string Key { get; init; }

    /// <summary>The <c>list</c> property.</summary>
    [JsonPropertyName("list")]
    public required string List { get; init; }

    /// <summary>
    /// The platform offers it: a reviewer of the organization may accept it alone.
    /// </summary>
    [JsonPropertyName("offered_by_platform")]
    public required bool OfferedByPlatform { get; init; }

    /// <summary>The <c>reviewed_at</c> property.</summary>
    [JsonPropertyName("reviewed_at")]
    public string? ReviewedAt { get; init; }

    /// <summary>The <c>reviewed_by</c> property.</summary>
    [JsonPropertyName("reviewed_by")]
    public string? ReviewedBy { get; init; }

    /// <summary>The <c>rule</c> property.</summary>
    [JsonPropertyName("rule")]
    public required EgressRuleDto Rule { get; init; }

    /// <summary>The <c>status</c> property.</summary>
    [JsonPropertyName("status")]
    public required EgressItemStatusDto Status { get; init; }

    /// <summary>The <c>waiting_for</c> property.</summary>
    [JsonPropertyName("waiting_for")]
    public EgressWaitingForDto? WaitingFor { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(EgressItemDto? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Comment, other.Comment)
        && global::Hyperfluid.Equality.Equal(Destination, other.Destination)
        && global::Hyperfluid.Equality.Equal(ExpiresAt, other.ExpiresAt)
        && global::Hyperfluid.Equality.Equal(HeldByEnvironment, other.HeldByEnvironment)
        && global::Hyperfluid.Equality.Equal(HeldByOrganization, other.HeldByOrganization)
        && global::Hyperfluid.Equality.Equal(Key, other.Key)
        && global::Hyperfluid.Equality.Equal(List, other.List)
        && global::Hyperfluid.Equality.Equal(OfferedByPlatform, other.OfferedByPlatform)
        && global::Hyperfluid.Equality.Equal(ReviewedAt, other.ReviewedAt)
        && global::Hyperfluid.Equality.Equal(ReviewedBy, other.ReviewedBy)
        && global::Hyperfluid.Equality.Equal(Rule, other.Rule)
        && global::Hyperfluid.Equality.Equal(Status, other.Status)
        && global::Hyperfluid.Equality.Equal(WaitingFor, other.WaitingFor)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Comment));
        hash.Add(global::Hyperfluid.Equality.Hash(Destination));
        hash.Add(global::Hyperfluid.Equality.Hash(ExpiresAt));
        hash.Add(global::Hyperfluid.Equality.Hash(HeldByEnvironment));
        hash.Add(global::Hyperfluid.Equality.Hash(HeldByOrganization));
        hash.Add(global::Hyperfluid.Equality.Hash(Key));
        hash.Add(global::Hyperfluid.Equality.Hash(List));
        hash.Add(global::Hyperfluid.Equality.Hash(OfferedByPlatform));
        hash.Add(global::Hyperfluid.Equality.Hash(ReviewedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(ReviewedBy));
        hash.Add(global::Hyperfluid.Equality.Hash(Rule));
        hash.Add(global::Hyperfluid.Equality.Hash(Status));
        hash.Add(global::Hyperfluid.Equality.Hash(WaitingFor));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
