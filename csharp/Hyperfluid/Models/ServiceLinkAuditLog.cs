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
/// Audit payload for a service link created or deleted through the console.
/// The actor is the enclosing request's <c>oauth_id</c>; <c>actor_kind</c> says whether
/// that is a <c>user</c> or a <c>service_account</c>.
/// </summary>
public sealed partial record ServiceLinkAuditLog
{
    /// <summary>
    /// <c>user</c> or <c>service_account</c>.
    /// </summary>
    [JsonPropertyName("actor_kind")]
    public required string ActorKind { get; init; }

    /// <summary>The <c>consumer</c> property.</summary>
    [JsonPropertyName("consumer")]
    public required ServiceLinkAuditEndpoint Consumer { get; init; }

    /// <summary>The <c>harbor</c> property.</summary>
    [JsonPropertyName("harbor")]
    public required string Harbor { get; init; }

    /// <summary>The <c>harbor_id</c> property.</summary>
    [JsonPropertyName("harbor_id")]
    public required Guid HarborId { get; init; }

    /// <summary>
    /// The ServiceLink object name.
    /// </summary>
    [JsonPropertyName("link")]
    public required string Link { get; init; }

    /// <summary>
    /// The ports the link names, as the creator asked for them: port names
    /// (<c>ssh</c>) for a virtual machine target, <c>&lt;port&gt;/&lt;protocol&gt;</c> pairs
    /// otherwise. Empty when the operator resolves the default.
    /// </summary>
    [JsonPropertyName("ports")]
    public required IReadOnlyList<string> Ports { get; init; }

    /// <summary>
    /// What those ports resolved to when the event was recorded, as
    /// <c>&lt;port&gt;/&lt;protocol&gt;</c>: against the target's declaration at create, and the
    /// ports the link had opened at delete. A name can later be rebound to
    /// another number, so <c>ports</c> alone does not say which port was opened.
    /// </summary>
    [JsonPropertyName("resolved_ports")]
    public IReadOnlyList<string>? ResolvedPorts { get; init; }

    /// <summary>
    /// <c>&lt;harbor_slug&gt;/&lt;link_name&gt;</c>, named <c>resource_id</c> so the audit-log API's
    /// <c>event-&gt;'data'-&gt;&gt;'resource_id'</c> filter reaches this event.
    /// </summary>
    [JsonPropertyName("resource_id")]
    public required string ResourceId { get; init; }

    /// <summary>The <c>target</c> property.</summary>
    [JsonPropertyName("target")]
    public required ServiceLinkAuditEndpoint Target { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ServiceLinkAuditLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ActorKind, other.ActorKind)
        && global::Hyperfluid.Equality.Equal(Consumer, other.Consumer)
        && global::Hyperfluid.Equality.Equal(Harbor, other.Harbor)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(Link, other.Link)
        && global::Hyperfluid.Equality.Equal(Ports, other.Ports)
        && global::Hyperfluid.Equality.Equal(ResolvedPorts, other.ResolvedPorts)
        && global::Hyperfluid.Equality.Equal(ResourceId, other.ResourceId)
        && global::Hyperfluid.Equality.Equal(Target, other.Target)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ActorKind));
        hash.Add(global::Hyperfluid.Equality.Hash(Consumer));
        hash.Add(global::Hyperfluid.Equality.Hash(Harbor));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(Link));
        hash.Add(global::Hyperfluid.Equality.Hash(Ports));
        hash.Add(global::Hyperfluid.Equality.Hash(ResolvedPorts));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceId));
        hash.Add(global::Hyperfluid.Equality.Hash(Target));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
