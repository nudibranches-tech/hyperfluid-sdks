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
/// One record of a call with a federation peer.
/// </summary>
public sealed partial record FederationPeerCallLog
{
    /// <summary>The <c>call</c> property.</summary>
    [JsonPropertyName("call")]
    public required PeerCallReport Call { get; init; }

    /// <summary>The <c>call_id</c> property.</summary>
    [JsonPropertyName("call_id")]
    public required Guid CallId { get; init; }

    /// <summary>The <c>phase</c> property.</summary>
    [JsonPropertyName("phase")]
    public required AuditPhase Phase { get; init; }

    /// <summary>
    /// Derived from the call and the phase: writing the same moment of the same
    /// call twice leaves one record.
    /// </summary>
    [JsonPropertyName("record_id")]
    public required Guid RecordId { get; init; }

    /// <summary>
    /// How many refusals the record stands for; 1 otherwise.
    /// </summary>
    [JsonPropertyName("repeated")]
    public required int Repeated { get; init; }

    /// <summary>
    /// The peer's federation id, <c>unknown</c> when no signature vouched for it.
    /// </summary>
    [JsonPropertyName("resource_id")]
    public required string ResourceId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(FederationPeerCallLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Call, other.Call)
        && global::Hyperfluid.Equality.Equal(CallId, other.CallId)
        && global::Hyperfluid.Equality.Equal(Phase, other.Phase)
        && global::Hyperfluid.Equality.Equal(RecordId, other.RecordId)
        && global::Hyperfluid.Equality.Equal(Repeated, other.Repeated)
        && global::Hyperfluid.Equality.Equal(ResourceId, other.ResourceId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Call));
        hash.Add(global::Hyperfluid.Equality.Hash(CallId));
        hash.Add(global::Hyperfluid.Equality.Hash(Phase));
        hash.Add(global::Hyperfluid.Equality.Hash(RecordId));
        hash.Add(global::Hyperfluid.Equality.Hash(Repeated));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
