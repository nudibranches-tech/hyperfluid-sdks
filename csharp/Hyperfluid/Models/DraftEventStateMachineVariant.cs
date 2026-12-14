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
/// The states the records of an entity go through.
/// </summary>
public sealed partial record DraftEventStateMachineVariant
{
    /// <summary>The <c>capability</c> property.</summary>
    [JsonPropertyName("capability")]
    public required string Capability { get; init; }

    /// <summary>The <c>entity</c> property.</summary>
    [JsonPropertyName("entity")]
    public required string Entity { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required string Id { get; init; }

    /// <summary>The <c>initial</c> property.</summary>
    [JsonPropertyName("initial")]
    public required string Initial { get; init; }

    /// <summary>The <c>op</c> property.</summary>
    [JsonPropertyName("op")]
    public required EditOp Op { get; init; }

    /// <summary>The <c>states</c> property.</summary>
    [JsonPropertyName("states")]
    public required IReadOnlyList<string> States { get; init; }

    /// <summary>The <c>transitions</c> property.</summary>
    [JsonPropertyName("transitions")]
    public required IReadOnlyList<Transition> Transitions { get; init; }

    /// <summary>The <c>type</c> property.</summary>
    [JsonPropertyName("type")]
    public string Type { get; init; } = "state_machine";

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DraftEventStateMachineVariant? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Capability, other.Capability)
        && global::Hyperfluid.Equality.Equal(Entity, other.Entity)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(Initial, other.Initial)
        && global::Hyperfluid.Equality.Equal(Op, other.Op)
        && global::Hyperfluid.Equality.Equal(States, other.States)
        && global::Hyperfluid.Equality.Equal(Transitions, other.Transitions)
        && global::Hyperfluid.Equality.Equal(Type, other.Type)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Capability));
        hash.Add(global::Hyperfluid.Equality.Hash(Entity));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(Initial));
        hash.Add(global::Hyperfluid.Equality.Hash(Op));
        hash.Add(global::Hyperfluid.Equality.Hash(States));
        hash.Add(global::Hyperfluid.Equality.Hash(Transitions));
        hash.Add(global::Hyperfluid.Equality.Hash(Type));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
