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
/// What a browser needs to open a desktop: the one-session credential and a
/// 60-second token. Sent with <c>Cache-Control: no-store</c>; its <c>Debug</c> never
/// prints the token or the password.
/// </summary>
public sealed partial record OpenVirtualDesktopSessionResponse
{
    /// <summary>The <c>clipboard</c> property.</summary>
    [JsonPropertyName("clipboard")]
    public required bool Clipboard { get; init; }

    /// <summary>
    /// <c>&lt;ClusterIP&gt;:3389</c>: informational, the gateway takes the destination
    /// from the token.
    /// </summary>
    [JsonPropertyName("destination")]
    public required string Destination { get; init; }

    /// <summary>The <c>expires_at</c> property.</summary>
    [JsonPropertyName("expires_at")]
    public required DateTimeOffset ExpiresAt { get; init; }

    /// <summary>The <c>file_transfer</c> property.</summary>
    [JsonPropertyName("file_transfer")]
    public required bool FileTransfer { get; init; }

    /// <summary>
    /// <c>wss://&lt;host&gt;/jet/rdp</c>, where the browser connects.
    /// </summary>
    [JsonPropertyName("gateway_url")]
    public required string GatewayUrl { get; init; }

    /// <summary>
    /// The one-session guest password (ADR-0078 D5).
    /// </summary>
    [JsonPropertyName("password")]
    public required string Password { get; init; }

    /// <summary>
    /// The latest instant the gateway keeps the session (<c>jet_ttl</c>).
    /// </summary>
    [JsonPropertyName("session_expires_at")]
    public required DateTimeOffset SessionExpiresAt { get; init; }

    /// <summary>The <c>session_id</c> property.</summary>
    [JsonPropertyName("session_id")]
    public required Guid SessionId { get; init; }

    /// <summary>
    /// The association token. Valid for <c>token_ttl_secs</c> (60 s) plus the
    /// gateway's clock leeway.
    /// </summary>
    [JsonPropertyName("token")]
    public required string Token { get; init; }

    /// <summary>
    /// The guest account to log in as.
    /// </summary>
    [JsonPropertyName("username")]
    public required string Username { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(OpenVirtualDesktopSessionResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Clipboard, other.Clipboard)
        && global::Hyperfluid.Equality.Equal(Destination, other.Destination)
        && global::Hyperfluid.Equality.Equal(ExpiresAt, other.ExpiresAt)
        && global::Hyperfluid.Equality.Equal(FileTransfer, other.FileTransfer)
        && global::Hyperfluid.Equality.Equal(GatewayUrl, other.GatewayUrl)
        && global::Hyperfluid.Equality.Equal(Password, other.Password)
        && global::Hyperfluid.Equality.Equal(SessionExpiresAt, other.SessionExpiresAt)
        && global::Hyperfluid.Equality.Equal(SessionId, other.SessionId)
        && global::Hyperfluid.Equality.Equal(Token, other.Token)
        && global::Hyperfluid.Equality.Equal(Username, other.Username)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Clipboard));
        hash.Add(global::Hyperfluid.Equality.Hash(Destination));
        hash.Add(global::Hyperfluid.Equality.Hash(ExpiresAt));
        hash.Add(global::Hyperfluid.Equality.Hash(FileTransfer));
        hash.Add(global::Hyperfluid.Equality.Hash(GatewayUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(Password));
        hash.Add(global::Hyperfluid.Equality.Hash(SessionExpiresAt));
        hash.Add(global::Hyperfluid.Equality.Hash(SessionId));
        hash.Add(global::Hyperfluid.Equality.Hash(Token));
        hash.Add(global::Hyperfluid.Equality.Hash(Username));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
