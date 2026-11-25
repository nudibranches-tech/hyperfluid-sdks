// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>NetworkEdge</c> object.</summary>
public sealed partial record NetworkEdge
{
    /// <summary>The <c>cut</c> property.</summary>
    [JsonPropertyName("cut")]
    public EdgeCut? Cut { get; init; }

    /// <summary>
    /// The edge can be cut: a declaration allows it and nothing cuts it yet.
    /// Whether the caller may do it is decided when they try.
    /// </summary>
    [JsonPropertyName("cuttable")]
    public required bool Cuttable { get; init; }

    /// <summary>The <c>declared_by</c> property.</summary>
    [JsonPropertyName("declared_by")]
    public DeclaredBy? DeclaredBy { get; init; }

    /// <summary>
    /// A [<c>NetworkNode::id</c>].
    /// </summary>
    [JsonPropertyName("destination")]
    public required string Destination { get; init; }

    /// <summary>The <c>direction</c> property.</summary>
    [JsonPropertyName("direction")]
    public required NetworkDirection Direction { get; init; }

    /// <summary>
    /// For traffic entering a resource that has a public endpoint: the
    /// hostname or address it is reached at from outside.
    /// </summary>
    [JsonPropertyName("entry_point")]
    public string? EntryPoint { get; init; }

    /// <summary>The <c>first_seen</c> property.</summary>
    [JsonPropertyName("first_seen")]
    public required DateTimeOffset FirstSeen { get; init; }

    /// <summary>
    /// Flow events folded into this edge since it was first seen.
    /// </summary>
    [JsonPropertyName("flow_count")]
    public required long FlowCount { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>last_seen</c> property.</summary>
    [JsonPropertyName("last_seen")]
    public required DateTimeOffset LastSeen { get; init; }

    /// <summary>
    /// The destination port; <c>None</c> for ICMP.
    /// </summary>
    [JsonPropertyName("port")]
    public int? Port { get; init; }

    /// <summary>The <c>protocol</c> property.</summary>
    [JsonPropertyName("protocol")]
    public required NetworkProtocol Protocol { get; init; }

    /// <summary>
    /// A [<c>NetworkNode::id</c>].
    /// </summary>
    [JsonPropertyName("source")]
    public required string Source { get; init; }

    /// <summary>The <c>verdict</c> property.</summary>
    [JsonPropertyName("verdict")]
    public required NetworkVerdict Verdict { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(NetworkEdge? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Cut, other.Cut)
        && global::Hyperfluid.Equality.Equal(Cuttable, other.Cuttable)
        && global::Hyperfluid.Equality.Equal(DeclaredBy, other.DeclaredBy)
        && global::Hyperfluid.Equality.Equal(Destination, other.Destination)
        && global::Hyperfluid.Equality.Equal(Direction, other.Direction)
        && global::Hyperfluid.Equality.Equal(EntryPoint, other.EntryPoint)
        && global::Hyperfluid.Equality.Equal(FirstSeen, other.FirstSeen)
        && global::Hyperfluid.Equality.Equal(FlowCount, other.FlowCount)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(LastSeen, other.LastSeen)
        && global::Hyperfluid.Equality.Equal(Port, other.Port)
        && global::Hyperfluid.Equality.Equal(Protocol, other.Protocol)
        && global::Hyperfluid.Equality.Equal(Source, other.Source)
        && global::Hyperfluid.Equality.Equal(Verdict, other.Verdict)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Cut));
        hash.Add(global::Hyperfluid.Equality.Hash(Cuttable));
        hash.Add(global::Hyperfluid.Equality.Hash(DeclaredBy));
        hash.Add(global::Hyperfluid.Equality.Hash(Destination));
        hash.Add(global::Hyperfluid.Equality.Hash(Direction));
        hash.Add(global::Hyperfluid.Equality.Hash(EntryPoint));
        hash.Add(global::Hyperfluid.Equality.Hash(FirstSeen));
        hash.Add(global::Hyperfluid.Equality.Hash(FlowCount));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(LastSeen));
        hash.Add(global::Hyperfluid.Equality.Hash(Port));
        hash.Add(global::Hyperfluid.Equality.Hash(Protocol));
        hash.Add(global::Hyperfluid.Equality.Hash(Source));
        hash.Add(global::Hyperfluid.Equality.Hash(Verdict));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
