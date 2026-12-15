// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>TechnicalSpec</c> object.</summary>
public sealed partial record TechnicalSpec
{
    /// <summary>The <c>decisions</c> property.</summary>
    [JsonPropertyName("decisions")]
    public IReadOnlyList<Decision>? Decisions { get; init; }

    /// <summary>The <c>entities</c> property.</summary>
    [JsonPropertyName("entities")]
    public IReadOnlyList<Entity>? Entities { get; init; }

    /// <summary>The <c>hooks</c> property.</summary>
    [JsonPropertyName("hooks")]
    public IReadOnlyList<Hook>? Hooks { get; init; }

    /// <summary>The <c>interfaces</c> property.</summary>
    [JsonPropertyName("interfaces")]
    public IReadOnlyList<Interface>? Interfaces { get; init; }

    /// <summary>The <c>state_machines</c> property.</summary>
    [JsonPropertyName("state_machines")]
    public IReadOnlyList<StateMachine>? StateMachines { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(TechnicalSpec? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Decisions, other.Decisions)
        && global::Hyperfluid.Equality.Equal(Entities, other.Entities)
        && global::Hyperfluid.Equality.Equal(Hooks, other.Hooks)
        && global::Hyperfluid.Equality.Equal(Interfaces, other.Interfaces)
        && global::Hyperfluid.Equality.Equal(StateMachines, other.StateMachines)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Decisions));
        hash.Add(global::Hyperfluid.Equality.Hash(Entities));
        hash.Add(global::Hyperfluid.Equality.Hash(Hooks));
        hash.Add(global::Hyperfluid.Equality.Hash(Interfaces));
        hash.Add(global::Hyperfluid.Equality.Hash(StateMachines));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
