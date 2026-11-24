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
/// Audit payload for one row of a port-forward session (ADR-0062). The actor
/// is the enclosing request's <c>oauth_id</c> (the caller's Keycloak subject).
/// </summary>
/// <remarks>
/// The bytes relayed are never captured, only counted. <c>invocation_id</c> and
/// <c>user_agent</c> come from the client and are untrusted: grouping and display
/// only.
/// </remarks>
public sealed partial record PortForwardLog
{
    /// <summary>The <c>bytes_from_guest</c> property.</summary>
    [JsonPropertyName("bytes_from_guest")]
    public long? BytesFromGuest { get; init; }

    /// <summary>The <c>bytes_to_guest</c> property.</summary>
    [JsonPropertyName("bytes_to_guest")]
    public long? BytesToGuest { get; init; }

    /// <summary>
    /// The service account's Keycloak client id, for a service account.
    /// </summary>
    [JsonPropertyName("client_id")]
    public string? ClientId { get; init; }

    /// <summary>The <c>container_port</c> property.</summary>
    [JsonPropertyName("container_port")]
    public required int ContainerPort { get; init; }

    /// <summary>
    /// <c>active</c> (so far) and <c>closed</c>.
    /// </summary>
    [JsonPropertyName("duration_seconds")]
    public long? DurationSeconds { get; init; }

    /// <summary>The <c>end_reason</c> property.</summary>
    [JsonPropertyName("end_reason")]
    public PortForwardEndReason? EndReason { get; init; }

    /// <summary>The <c>harbor_slug</c> property.</summary>
    [JsonPropertyName("harbor_slug")]
    public required string HarborSlug { get; init; }

    /// <summary>
    /// The <c>hfctl</c> invocation that opened the session (client header).
    /// </summary>
    [JsonPropertyName("invocation_id")]
    public string? InvocationId { get; init; }

    /// <summary>The <c>phase</c> property.</summary>
    [JsonPropertyName("phase")]
    public required PortForwardPhase Phase { get; init; }

    /// <summary>The <c>port_name</c> property.</summary>
    [JsonPropertyName("port_name")]
    public required string PortName { get; init; }

    /// <summary>The <c>principal_kind</c> property.</summary>
    [JsonPropertyName("principal_kind")]
    public required PortForwardPrincipalKind PrincipalKind { get; init; }

    /// <summary>
    /// One id per relay process.
    /// </summary>
    [JsonPropertyName("relay_boot_id")]
    public required Guid RelayBootId { get; init; }

    /// <summary>
    /// The relay pod's name.
    /// </summary>
    [JsonPropertyName("relay_replica")]
    public required string RelayReplica { get; init; }

    /// <summary>
    /// <c>&lt;harbor_slug&gt;/&lt;target_id&gt;</c>, the target's HRN path, named
    /// <c>resource_id</c> so the audit-log API's existing
    /// <c>event-&gt;'data'-&gt;&gt;'resource_id'</c> filter reaches this event.
    /// </summary>
    [JsonPropertyName("resource_id")]
    public required string ResourceId { get; init; }

    /// <summary>
    /// The service account's console id, for a service account.
    /// </summary>
    [JsonPropertyName("service_account_id")]
    public Guid? ServiceAccountId { get; init; }

    /// <summary>
    /// The server-side session id (UUID v7).
    /// </summary>
    [JsonPropertyName("session_id")]
    public required Guid SessionId { get; init; }

    /// <summary>The <c>target_id</c> property.</summary>
    [JsonPropertyName("target_id")]
    public required Guid TargetId { get; init; }

    /// <summary>
    /// <c>virtual_machine</c> in tranche T1.
    /// </summary>
    [JsonPropertyName("target_kind")]
    public required string TargetKind { get; init; }

    /// <summary>The <c>token_refreshes</c> property.</summary>
    [JsonPropertyName("token_refreshes")]
    public int? TokenRefreshes { get; init; }

    /// <summary>
    /// <c>opened</c> only.
    /// </summary>
    [JsonPropertyName("user_agent")]
    public string? UserAgent { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PortForwardLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BytesFromGuest, other.BytesFromGuest)
        && global::Hyperfluid.Equality.Equal(BytesToGuest, other.BytesToGuest)
        && global::Hyperfluid.Equality.Equal(ClientId, other.ClientId)
        && global::Hyperfluid.Equality.Equal(ContainerPort, other.ContainerPort)
        && global::Hyperfluid.Equality.Equal(DurationSeconds, other.DurationSeconds)
        && global::Hyperfluid.Equality.Equal(EndReason, other.EndReason)
        && global::Hyperfluid.Equality.Equal(HarborSlug, other.HarborSlug)
        && global::Hyperfluid.Equality.Equal(InvocationId, other.InvocationId)
        && global::Hyperfluid.Equality.Equal(Phase, other.Phase)
        && global::Hyperfluid.Equality.Equal(PortName, other.PortName)
        && global::Hyperfluid.Equality.Equal(PrincipalKind, other.PrincipalKind)
        && global::Hyperfluid.Equality.Equal(RelayBootId, other.RelayBootId)
        && global::Hyperfluid.Equality.Equal(RelayReplica, other.RelayReplica)
        && global::Hyperfluid.Equality.Equal(ResourceId, other.ResourceId)
        && global::Hyperfluid.Equality.Equal(ServiceAccountId, other.ServiceAccountId)
        && global::Hyperfluid.Equality.Equal(SessionId, other.SessionId)
        && global::Hyperfluid.Equality.Equal(TargetId, other.TargetId)
        && global::Hyperfluid.Equality.Equal(TargetKind, other.TargetKind)
        && global::Hyperfluid.Equality.Equal(TokenRefreshes, other.TokenRefreshes)
        && global::Hyperfluid.Equality.Equal(UserAgent, other.UserAgent)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BytesFromGuest));
        hash.Add(global::Hyperfluid.Equality.Hash(BytesToGuest));
        hash.Add(global::Hyperfluid.Equality.Hash(ClientId));
        hash.Add(global::Hyperfluid.Equality.Hash(ContainerPort));
        hash.Add(global::Hyperfluid.Equality.Hash(DurationSeconds));
        hash.Add(global::Hyperfluid.Equality.Hash(EndReason));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborSlug));
        hash.Add(global::Hyperfluid.Equality.Hash(InvocationId));
        hash.Add(global::Hyperfluid.Equality.Hash(Phase));
        hash.Add(global::Hyperfluid.Equality.Hash(PortName));
        hash.Add(global::Hyperfluid.Equality.Hash(PrincipalKind));
        hash.Add(global::Hyperfluid.Equality.Hash(RelayBootId));
        hash.Add(global::Hyperfluid.Equality.Hash(RelayReplica));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceId));
        hash.Add(global::Hyperfluid.Equality.Hash(ServiceAccountId));
        hash.Add(global::Hyperfluid.Equality.Hash(SessionId));
        hash.Add(global::Hyperfluid.Equality.Hash(TargetId));
        hash.Add(global::Hyperfluid.Equality.Hash(TargetKind));
        hash.Add(global::Hyperfluid.Equality.Hash(TokenRefreshes));
        hash.Add(global::Hyperfluid.Equality.Hash(UserAgent));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
