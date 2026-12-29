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
/// Whether this agent has its conversation memory, as the POD reports it.
/// </summary>
public sealed partial record AiAgentMemoryResponse
{
    /// <summary>
    /// Whether a conversation database was configured for this agent at all.
    /// </summary>
    [JsonPropertyName("configured")]
    public bool? Configured { get; init; }

    /// <summary>
    /// Whether it is connected right now. <c>true</c> means this agent remembers the
    /// conversation it is in.
    /// </summary>
    [JsonPropertyName("connected")]
    public bool? Connected { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AiAgentMemoryResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Configured, other.Configured)
        && global::Hyperfluid.Equality.Equal(Connected, other.Connected)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Configured));
        hash.Add(global::Hyperfluid.Equality.Hash(Connected));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
