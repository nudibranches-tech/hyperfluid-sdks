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
/// A connection-level event of the SFTP front: a login, a failed login, a ban, a
/// pre-auth refusal or a disconnect (s0 ADR-014 D13, <c>path = sftp/session</c>).
/// </summary>
/// <remarks>
/// <c>organization_id</c> is the organization whose **endpoint** received the
/// connection, read from the gateway-set label, never from <c>login</c> or <c>tenant</c>
/// (both are client claims on a failed login). <c>suppressed_since_last</c> is a
/// count of budgeted events s0 did not record: it is stored as is, never
/// multiplied into events.
/// </remarks>
public sealed partial record SftpSessionEventLog
{
    /// <summary>The <c>allow</c> property.</summary>
    [JsonPropertyName("allow")]
    public required bool Allow { get; init; }

    /// <summary>
    /// <c>publickey</c> | <c>openssh-cert</c>.
    /// </summary>
    [JsonPropertyName("auth_method")]
    public string? AuthMethod { get; init; }

    /// <summary>The <c>bytes_in</c> property.</summary>
    [JsonPropertyName("bytes_in")]
    public long? BytesIn { get; init; }

    /// <summary>The <c>bytes_out</c> property.</summary>
    [JsonPropertyName("bytes_out")]
    public long? BytesOut { get; init; }

    /// <summary>The <c>cert_key_id</c> property.</summary>
    [JsonPropertyName("cert_key_id")]
    public string? CertKeyId { get; init; }

    /// <summary>The <c>client_ip</c> property.</summary>
    [JsonPropertyName("client_ip")]
    public required string ClientIp { get; init; }

    /// <summary>
    /// <c>true</c> when the gateway cannot see the partner's address (it is the
    /// node's or a load balancer's): do not read <c>client_ip</c> as the partner's.
    /// </summary>
    [JsonPropertyName("client_ip_untrusted")]
    public required bool ClientIpUntrusted { get; init; }

    /// <summary>
    /// <c>auth_failed</c> only: the credential did not match (counts toward a ban).
    /// </summary>
    [JsonPropertyName("credential_mismatch")]
    public bool? CredentialMismatch { get; init; }

    /// <summary>The <c>decision_id</c> property.</summary>
    [JsonPropertyName("decision_id")]
    public required string DecisionId { get; init; }

    /// <summary>
    /// <c>disconnected</c> only.
    /// </summary>
    [JsonPropertyName("duration_secs")]
    public long? DurationSecs { get; init; }

    /// <summary>The <c>event</c> property.</summary>
    [JsonPropertyName("event")]
    public required SftpSessionEventKind Event { get; init; }

    /// <summary>The <c>key_fingerprint</c> property.</summary>
    [JsonPropertyName("key_fingerprint")]
    public string? KeyFingerprint { get; init; }

    /// <summary>The <c>key_type</c> property.</summary>
    [JsonPropertyName("key_type")]
    public string? KeyType { get; init; }

    /// <summary>
    /// The login the client claimed; unverified unless the event is
    /// <c>auth_succeeded</c> or <c>disconnected</c>.
    /// </summary>
    [JsonPropertyName("login")]
    public string? Login { get; init; }

    /// <summary>The <c>operations</c> property.</summary>
    [JsonPropertyName("operations")]
    public long? Operations { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>The <c>reason</c> property.</summary>
    [JsonPropertyName("reason")]
    public required string Reason { get; init; }

    /// <summary>The <c>session_id</c> property.</summary>
    [JsonPropertyName("session_id")]
    public required string SessionId { get; init; }

    /// <summary>The <c>span_id</c> property.</summary>
    [JsonPropertyName("span_id")]
    public string? SpanId { get; init; }

    /// <summary>
    /// Budgeted events the gateway did not record since the last one it did;
    /// non-zero means the stream is sampled.
    /// </summary>
    [JsonPropertyName("suppressed_since_last")]
    public required long SuppressedSinceLast { get; init; }

    /// <summary>The <c>tenant</c> property.</summary>
    [JsonPropertyName("tenant")]
    public string? Tenant { get; init; }

    /// <summary>The <c>trace_id</c> property.</summary>
    [JsonPropertyName("trace_id")]
    public string? TraceId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(SftpSessionEventLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Allow, other.Allow)
        && global::Hyperfluid.Equality.Equal(AuthMethod, other.AuthMethod)
        && global::Hyperfluid.Equality.Equal(BytesIn, other.BytesIn)
        && global::Hyperfluid.Equality.Equal(BytesOut, other.BytesOut)
        && global::Hyperfluid.Equality.Equal(CertKeyId, other.CertKeyId)
        && global::Hyperfluid.Equality.Equal(ClientIp, other.ClientIp)
        && global::Hyperfluid.Equality.Equal(ClientIpUntrusted, other.ClientIpUntrusted)
        && global::Hyperfluid.Equality.Equal(CredentialMismatch, other.CredentialMismatch)
        && global::Hyperfluid.Equality.Equal(DecisionId, other.DecisionId)
        && global::Hyperfluid.Equality.Equal(DurationSecs, other.DurationSecs)
        && global::Hyperfluid.Equality.Equal(Event, other.Event)
        && global::Hyperfluid.Equality.Equal(KeyFingerprint, other.KeyFingerprint)
        && global::Hyperfluid.Equality.Equal(KeyType, other.KeyType)
        && global::Hyperfluid.Equality.Equal(Login, other.Login)
        && global::Hyperfluid.Equality.Equal(Operations, other.Operations)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(Reason, other.Reason)
        && global::Hyperfluid.Equality.Equal(SessionId, other.SessionId)
        && global::Hyperfluid.Equality.Equal(SpanId, other.SpanId)
        && global::Hyperfluid.Equality.Equal(SuppressedSinceLast, other.SuppressedSinceLast)
        && global::Hyperfluid.Equality.Equal(Tenant, other.Tenant)
        && global::Hyperfluid.Equality.Equal(TraceId, other.TraceId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Allow));
        hash.Add(global::Hyperfluid.Equality.Hash(AuthMethod));
        hash.Add(global::Hyperfluid.Equality.Hash(BytesIn));
        hash.Add(global::Hyperfluid.Equality.Hash(BytesOut));
        hash.Add(global::Hyperfluid.Equality.Hash(CertKeyId));
        hash.Add(global::Hyperfluid.Equality.Hash(ClientIp));
        hash.Add(global::Hyperfluid.Equality.Hash(ClientIpUntrusted));
        hash.Add(global::Hyperfluid.Equality.Hash(CredentialMismatch));
        hash.Add(global::Hyperfluid.Equality.Hash(DecisionId));
        hash.Add(global::Hyperfluid.Equality.Hash(DurationSecs));
        hash.Add(global::Hyperfluid.Equality.Hash(Event));
        hash.Add(global::Hyperfluid.Equality.Hash(KeyFingerprint));
        hash.Add(global::Hyperfluid.Equality.Hash(KeyType));
        hash.Add(global::Hyperfluid.Equality.Hash(Login));
        hash.Add(global::Hyperfluid.Equality.Hash(Operations));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(Reason));
        hash.Add(global::Hyperfluid.Equality.Hash(SessionId));
        hash.Add(global::Hyperfluid.Equality.Hash(SpanId));
        hash.Add(global::Hyperfluid.Equality.Hash(SuppressedSinceLast));
        hash.Add(global::Hyperfluid.Equality.Hash(Tenant));
        hash.Add(global::Hyperfluid.Equality.Hash(TraceId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
