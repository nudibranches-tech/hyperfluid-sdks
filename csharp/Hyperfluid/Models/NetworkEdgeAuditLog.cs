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
/// Audit payload for an edge of the network map that was cut or restored
/// (#5723), by an organization member from the console or a platform
/// administrator from the cockpit.
/// </summary>
public sealed partial record NetworkEdgeAuditLog
{
    /// <summary>
    /// The principal: <c>user:&lt;uuid&gt;</c>, <c>service_account:&lt;uuid&gt;</c> or
    /// <c>platform_admin:&lt;subject&gt;</c>.
    /// </summary>
    [JsonPropertyName("actor")]
    public required string Actor { get; init; }

    /// <summary>
    /// The declaration the cut was written to: <c>service_link</c>,
    /// <c>public_ingress</c> or <c>internet_egress</c>.
    /// </summary>
    [JsonPropertyName("declaration_kind")]
    public required string DeclarationKind { get; init; }

    /// <summary>
    /// The object that carries it: the service link, or the <c>ContainerApp</c>.
    /// </summary>
    [JsonPropertyName("declaration_name")]
    public required string DeclarationName { get; init; }

    /// <summary>The <c>destination</c> property.</summary>
    [JsonPropertyName("destination")]
    public required string Destination { get; init; }

    /// <summary>
    /// The stored edge the caller acted on.
    /// </summary>
    [JsonPropertyName("edge_id")]
    public required Guid EdgeId { get; init; }

    /// <summary>The <c>harbor</c> property.</summary>
    [JsonPropertyName("harbor")]
    public required string Harbor { get; init; }

    /// <summary>The <c>harbor_id</c> property.</summary>
    [JsonPropertyName("harbor_id")]
    public required Guid HarborId { get; init; }

    /// <summary>
    /// <c>organization</c> or <c>platform</c>: whose lock the cut is.
    /// </summary>
    [JsonPropertyName("owner")]
    public required string Owner { get; init; }

    /// <summary>
    /// The destination port, <c>None</c> for a protocol without one.
    /// </summary>
    [JsonPropertyName("port")]
    public int? Port { get; init; }

    /// <summary>The <c>protocol</c> property.</summary>
    [JsonPropertyName("protocol")]
    public required string Protocol { get; init; }

    /// <summary>
    /// Why, as the caller wrote it.
    /// </summary>
    [JsonPropertyName("reason")]
    public required string Reason { get; init; }

    /// <summary>
    /// <c>&lt;harbor_slug&gt;/&lt;declaring object name&gt;</c>, named <c>resource_id</c> so the
    /// audit-log API's <c>event-&gt;'data'-&gt;&gt;'resource_id'</c> filter reaches this event.
    /// </summary>
    [JsonPropertyName("resource_id")]
    public required string ResourceId { get; init; }

    /// <summary>
    /// The edge's peers, as the map keys them.
    /// </summary>
    [JsonPropertyName("source")]
    public required string Source { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(NetworkEdgeAuditLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Actor, other.Actor)
        && global::Hyperfluid.Equality.Equal(DeclarationKind, other.DeclarationKind)
        && global::Hyperfluid.Equality.Equal(DeclarationName, other.DeclarationName)
        && global::Hyperfluid.Equality.Equal(Destination, other.Destination)
        && global::Hyperfluid.Equality.Equal(EdgeId, other.EdgeId)
        && global::Hyperfluid.Equality.Equal(Harbor, other.Harbor)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(Owner, other.Owner)
        && global::Hyperfluid.Equality.Equal(Port, other.Port)
        && global::Hyperfluid.Equality.Equal(Protocol, other.Protocol)
        && global::Hyperfluid.Equality.Equal(Reason, other.Reason)
        && global::Hyperfluid.Equality.Equal(ResourceId, other.ResourceId)
        && global::Hyperfluid.Equality.Equal(Source, other.Source)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Actor));
        hash.Add(global::Hyperfluid.Equality.Hash(DeclarationKind));
        hash.Add(global::Hyperfluid.Equality.Hash(DeclarationName));
        hash.Add(global::Hyperfluid.Equality.Hash(Destination));
        hash.Add(global::Hyperfluid.Equality.Hash(EdgeId));
        hash.Add(global::Hyperfluid.Equality.Hash(Harbor));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(Owner));
        hash.Add(global::Hyperfluid.Equality.Hash(Port));
        hash.Add(global::Hyperfluid.Equality.Hash(Protocol));
        hash.Add(global::Hyperfluid.Equality.Hash(Reason));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceId));
        hash.Add(global::Hyperfluid.Equality.Hash(Source));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
