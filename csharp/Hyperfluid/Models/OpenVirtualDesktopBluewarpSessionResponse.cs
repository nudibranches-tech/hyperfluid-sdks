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
/// What a browser needs to open a Bluewarp session (build contract 1.9). No
/// username, no password: the token is bound to the client's key and verified
/// by the host. Sent with <c>Cache-Control: no-store</c>; its <c>Debug</c> never prints
/// the token, the ticket or the relay URL (which carries the ticket).
/// </summary>
public sealed partial record OpenVirtualDesktopBluewarpSessionResponse
{
    /// <summary>The <c>channels</c> property.</summary>
    [JsonPropertyName("channels")]
    public required ChannelsSummary Channels { get; init; }

    /// <summary>The <c>expires_at</c> property.</summary>
    [JsonPropertyName("expires_at")]
    public required DateTimeOffset ExpiresAt { get; init; }

    /// <summary>The <c>grants</c> property.</summary>
    [JsonPropertyName("grants")]
    public required IReadOnlyList<BluewarpGrant> Grants { get; init; }

    /// <summary>
    /// The certificate hashes the browser pins (lowercase hex).
    /// </summary>
    [JsonPropertyName("host_certificate_hashes")]
    public required IReadOnlyList<string> HostCertificateHashes { get; init; }

    /// <summary>
    /// Lowercase hex SHA-256 of the host identity certificate (the token's
    /// <c>hid</c>).
    /// </summary>
    [JsonPropertyName("host_identity_sha256")]
    public required string HostIdentitySha256 { get; init; }

    /// <summary>
    /// Renew before this many seconds pass, or the host ends the session.
    /// </summary>
    [JsonPropertyName("lease_seconds")]
    public required long LeaseSeconds { get; init; }

    /// <summary>The <c>output</c> property.</summary>
    [JsonPropertyName("output")]
    public required BluewarpOutput Output { get; init; }

    /// <summary>
    /// <c>https://&lt;ticket&gt;.&lt;relay public host&gt;:&lt;port&gt;/bw</c>.
    /// </summary>
    [JsonPropertyName("relay_url")]
    public required string RelayUrl { get; init; }

    /// <summary>
    /// The session's hard end (the token's <c>send</c>).
    /// </summary>
    [JsonPropertyName("session_expires_at")]
    public required DateTimeOffset SessionExpiresAt { get; init; }

    /// <summary>The <c>session_id</c> property.</summary>
    [JsonPropertyName("session_id")]
    public required Guid SessionId { get; init; }

    /// <summary>
    /// The single-use relay ticket (26 characters).
    /// </summary>
    [JsonPropertyName("ticket")]
    public required string Ticket { get; init; }

    /// <summary>
    /// The <c>use: open</c> session token (compact JWS), valid until <c>expires_at</c>.
    /// </summary>
    [JsonPropertyName("token")]
    public required string Token { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(OpenVirtualDesktopBluewarpSessionResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Channels, other.Channels)
        && global::Hyperfluid.Equality.Equal(ExpiresAt, other.ExpiresAt)
        && global::Hyperfluid.Equality.Equal(Grants, other.Grants)
        && global::Hyperfluid.Equality.Equal(HostCertificateHashes, other.HostCertificateHashes)
        && global::Hyperfluid.Equality.Equal(HostIdentitySha256, other.HostIdentitySha256)
        && global::Hyperfluid.Equality.Equal(LeaseSeconds, other.LeaseSeconds)
        && global::Hyperfluid.Equality.Equal(Output, other.Output)
        && global::Hyperfluid.Equality.Equal(RelayUrl, other.RelayUrl)
        && global::Hyperfluid.Equality.Equal(SessionExpiresAt, other.SessionExpiresAt)
        && global::Hyperfluid.Equality.Equal(SessionId, other.SessionId)
        && global::Hyperfluid.Equality.Equal(Ticket, other.Ticket)
        && global::Hyperfluid.Equality.Equal(Token, other.Token)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Channels));
        hash.Add(global::Hyperfluid.Equality.Hash(ExpiresAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Grants));
        hash.Add(global::Hyperfluid.Equality.Hash(HostCertificateHashes));
        hash.Add(global::Hyperfluid.Equality.Hash(HostIdentitySha256));
        hash.Add(global::Hyperfluid.Equality.Hash(LeaseSeconds));
        hash.Add(global::Hyperfluid.Equality.Hash(Output));
        hash.Add(global::Hyperfluid.Equality.Hash(RelayUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(SessionExpiresAt));
        hash.Add(global::Hyperfluid.Equality.Hash(SessionId));
        hash.Add(global::Hyperfluid.Equality.Hash(Ticket));
        hash.Add(global::Hyperfluid.Equality.Hash(Token));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
