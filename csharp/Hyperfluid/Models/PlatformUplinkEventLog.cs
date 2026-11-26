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
/// Audit payload of the platform uplink (ADR-0071). Rows carry no
/// organization and the nil <c>oauth_id</c>: the actor is here.
/// </summary>
public sealed partial record PlatformUplinkEventLog
{
    /// <summary>The <c>action</c> property.</summary>
    [JsonPropertyName("action")]
    public required PlatformUplinkAction Action { get; init; }

    /// <summary>
    /// The platform admin's validated token subject (<c>sub</c>), or the uplink's
    /// ServiceAccount username as the token review reported it.
    /// </summary>
    [JsonPropertyName("actor")]
    public required string Actor { get; init; }

    /// <summary>
    /// The platform admin's email when the token carries one: informational,
    /// the IdP lets the user change it. Never set for an uplink or the console.
    /// </summary>
    [JsonPropertyName("actor_email")]
    public string? ActorEmail { get; init; }

    /// <summary>The <c>actor_kind</c> property.</summary>
    [JsonPropertyName("actor_kind")]
    public required PlatformUplinkActorKind ActorKind { get; init; }

    /// <summary>The <c>close_code</c> property.</summary>
    [JsonPropertyName("close_code")]
    public int? CloseCode { get; init; }

    /// <summary>
    /// The class of an <c>uplink_read</c> or <c>day_sent</c> record.
    /// </summary>
    [JsonPropertyName("data_class")]
    public string? DataClass { get; init; }

    /// <summary>The <c>data_classes</c> property.</summary>
    [JsonPropertyName("data_classes")]
    public IReadOnlyList<string>? DataClasses { get; init; }

    /// <summary>The <c>day</c> property.</summary>
    [JsonPropertyName("day")]
    public DateOnly? Day { get; init; }

    /// <summary>The <c>endpoint_host</c> property.</summary>
    [JsonPropertyName("endpoint_host")]
    public string? EndpointHost { get; init; }

    /// <summary>The <c>generation</c> property.</summary>
    [JsonPropertyName("generation")]
    public long? Generation { get; init; }

    /// <summary>The <c>key_id</c> property.</summary>
    [JsonPropertyName("key_id")]
    public string? KeyId { get; init; }

    /// <summary>The <c>line_count</c> property.</summary>
    [JsonPropertyName("line_count")]
    public int? LineCount { get; init; }

    /// <summary>The <c>organization_count</c> property.</summary>
    [JsonPropertyName("organization_count")]
    public int? OrganizationCount { get; init; }

    /// <summary>The <c>organization_scope</c> property.</summary>
    [JsonPropertyName("organization_scope")]
    public string? OrganizationScope { get; init; }

    /// <summary>The <c>part_count</c> property.</summary>
    [JsonPropertyName("part_count")]
    public int? PartCount { get; init; }

    /// <summary>
    /// <c>UplinkFailure::as_str()</c>.
    /// </summary>
    [JsonPropertyName("reason")]
    public string? Reason { get; init; }

    /// <summary>The <c>revision</c> property.</summary>
    [JsonPropertyName("revision")]
    public long? Revision { get; init; }

    /// <summary>The <c>uplink</c> property.</summary>
    [JsonPropertyName("uplink")]
    public required string Uplink { get; init; }

    /// <summary>The <c>uplink_uid</c> property.</summary>
    [JsonPropertyName("uplink_uid")]
    public string? UplinkUid { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PlatformUplinkEventLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Action, other.Action)
        && global::Hyperfluid.Equality.Equal(Actor, other.Actor)
        && global::Hyperfluid.Equality.Equal(ActorEmail, other.ActorEmail)
        && global::Hyperfluid.Equality.Equal(ActorKind, other.ActorKind)
        && global::Hyperfluid.Equality.Equal(CloseCode, other.CloseCode)
        && global::Hyperfluid.Equality.Equal(DataClass, other.DataClass)
        && global::Hyperfluid.Equality.Equal(DataClasses, other.DataClasses)
        && global::Hyperfluid.Equality.Equal(Day, other.Day)
        && global::Hyperfluid.Equality.Equal(EndpointHost, other.EndpointHost)
        && global::Hyperfluid.Equality.Equal(Generation, other.Generation)
        && global::Hyperfluid.Equality.Equal(KeyId, other.KeyId)
        && global::Hyperfluid.Equality.Equal(LineCount, other.LineCount)
        && global::Hyperfluid.Equality.Equal(OrganizationCount, other.OrganizationCount)
        && global::Hyperfluid.Equality.Equal(OrganizationScope, other.OrganizationScope)
        && global::Hyperfluid.Equality.Equal(PartCount, other.PartCount)
        && global::Hyperfluid.Equality.Equal(Reason, other.Reason)
        && global::Hyperfluid.Equality.Equal(Revision, other.Revision)
        && global::Hyperfluid.Equality.Equal(Uplink, other.Uplink)
        && global::Hyperfluid.Equality.Equal(UplinkUid, other.UplinkUid)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Action));
        hash.Add(global::Hyperfluid.Equality.Hash(Actor));
        hash.Add(global::Hyperfluid.Equality.Hash(ActorEmail));
        hash.Add(global::Hyperfluid.Equality.Hash(ActorKind));
        hash.Add(global::Hyperfluid.Equality.Hash(CloseCode));
        hash.Add(global::Hyperfluid.Equality.Hash(DataClass));
        hash.Add(global::Hyperfluid.Equality.Hash(DataClasses));
        hash.Add(global::Hyperfluid.Equality.Hash(Day));
        hash.Add(global::Hyperfluid.Equality.Hash(EndpointHost));
        hash.Add(global::Hyperfluid.Equality.Hash(Generation));
        hash.Add(global::Hyperfluid.Equality.Hash(KeyId));
        hash.Add(global::Hyperfluid.Equality.Hash(LineCount));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationCount));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationScope));
        hash.Add(global::Hyperfluid.Equality.Hash(PartCount));
        hash.Add(global::Hyperfluid.Equality.Hash(Reason));
        hash.Add(global::Hyperfluid.Equality.Hash(Revision));
        hash.Add(global::Hyperfluid.Equality.Hash(Uplink));
        hash.Add(global::Hyperfluid.Equality.Hash(UplinkUid));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
