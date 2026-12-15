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
/// One change of one rule: who, when, from what to what.
/// </summary>
public sealed partial record RuleHistoryEntry
{
    /// <summary>The <c>action</c> property.</summary>
    [JsonPropertyName("action")]
    public required RuleAction Action { get; init; }

    /// <summary>The <c>after</c> property.</summary>
    [JsonPropertyName("after")]
    public RuleSnapshot? After { get; init; }

    /// <summary>The <c>at</c> property.</summary>
    [JsonPropertyName("at")]
    public required DateTimeOffset At { get; init; }

    /// <summary>The <c>before</c> property.</summary>
    [JsonPropertyName("before")]
    public RuleSnapshot? Before { get; init; }

    /// <summary>
    /// Absent on a seeded rule.
    /// </summary>
    [JsonPropertyName("by")]
    public Guid? By { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>rule_id</c> property.</summary>
    [JsonPropertyName("rule_id")]
    public required Guid RuleId { get; init; }

    /// <summary>
    /// The rule's version after the change; its last version on a delete.
    /// </summary>
    [JsonPropertyName("version")]
    public required int Version { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RuleHistoryEntry? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Action, other.Action)
        && global::Hyperfluid.Equality.Equal(After, other.After)
        && global::Hyperfluid.Equality.Equal(At, other.At)
        && global::Hyperfluid.Equality.Equal(Before, other.Before)
        && global::Hyperfluid.Equality.Equal(By, other.By)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(RuleId, other.RuleId)
        && global::Hyperfluid.Equality.Equal(Version, other.Version)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Action));
        hash.Add(global::Hyperfluid.Equality.Hash(After));
        hash.Add(global::Hyperfluid.Equality.Hash(At));
        hash.Add(global::Hyperfluid.Equality.Hash(Before));
        hash.Add(global::Hyperfluid.Equality.Hash(By));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(RuleId));
        hash.Add(global::Hyperfluid.Equality.Hash(Version));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
