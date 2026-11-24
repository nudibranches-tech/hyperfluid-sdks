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
/// Audit payload of a lifecycle change: the rules before and after.
/// </summary>
public sealed partial record BucketLifecycleUpdatedLog
{
    /// <summary>
    /// <c>user:&lt;user id&gt;</c> or <c>sa:&lt;client id&gt;</c>.
    /// </summary>
    [JsonPropertyName("actor")]
    public required string Actor { get; init; }

    /// <summary>The <c>current</c> property.</summary>
    [JsonPropertyName("current")]
    public IReadOnlyList<LifecycleRuleAudit>? Current { get; init; }

    /// <summary>
    /// <c>console</c> (REST) or <c>s3</c> (delegated).
    /// </summary>
    [JsonPropertyName("origin")]
    public required string Origin { get; init; }

    /// <summary>The <c>previous</c> property.</summary>
    [JsonPropertyName("previous")]
    public IReadOnlyList<LifecycleRuleAudit>? Previous { get; init; }

    /// <summary>
    /// <c>&lt;environment slug&gt;/&lt;object name&gt;</c>.
    /// </summary>
    [JsonPropertyName("resource_id")]
    public required string ResourceId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(BucketLifecycleUpdatedLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Actor, other.Actor)
        && global::Hyperfluid.Equality.Equal(Current, other.Current)
        && global::Hyperfluid.Equality.Equal(Origin, other.Origin)
        && global::Hyperfluid.Equality.Equal(Previous, other.Previous)
        && global::Hyperfluid.Equality.Equal(ResourceId, other.ResourceId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Actor));
        hash.Add(global::Hyperfluid.Equality.Hash(Current));
        hash.Add(global::Hyperfluid.Equality.Hash(Origin));
        hash.Add(global::Hyperfluid.Equality.Hash(Previous));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
