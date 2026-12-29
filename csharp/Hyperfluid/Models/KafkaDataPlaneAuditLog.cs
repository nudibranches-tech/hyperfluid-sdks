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
/// Audit payload for an action through the Kafka data plane. The caller is the enclosing request's
/// <c>oauth_id</c>.
/// </summary>
public sealed partial record KafkaDataPlaneAuditLog
{
    /// <summary>
    /// The caller as <c>&lt;kind&gt;:&lt;console id&gt;</c> (<c>user:&lt;uuid&gt;</c>, <c>service_account:&lt;uuid&gt;</c>).
    /// </summary>
    [JsonPropertyName("actor")]
    public required string Actor { get; init; }

    /// <summary>The <c>details</c> property.</summary>
    [JsonPropertyName("details")]
    public required IReadOnlyDictionary<string, JsonNode> Details { get; init; }

    /// <summary>
    /// The stable event name, e.g. <c>kafka.messages.read</c>.
    /// </summary>
    [JsonPropertyName("event")]
    public required string Event { get; init; }

    /// <summary>The <c>harbor_id</c> property.</summary>
    [JsonPropertyName("harbor_id")]
    public required Guid HarborId { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>
    /// What was touched: the topic, the consumer group or the schema subject.
    /// </summary>
    [JsonPropertyName("resource")]
    public required string Resource { get; init; }

    /// <summary>
    /// The Kafka service the action went through.
    /// </summary>
    [JsonPropertyName("service_id")]
    public required Guid ServiceId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(KafkaDataPlaneAuditLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Actor, other.Actor)
        && global::Hyperfluid.Equality.Equal(Details, other.Details)
        && global::Hyperfluid.Equality.Equal(Event, other.Event)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(Resource, other.Resource)
        && global::Hyperfluid.Equality.Equal(ServiceId, other.ServiceId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Actor));
        hash.Add(global::Hyperfluid.Equality.Hash(Details));
        hash.Add(global::Hyperfluid.Equality.Hash(Event));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(Resource));
        hash.Add(global::Hyperfluid.Equality.Hash(ServiceId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
