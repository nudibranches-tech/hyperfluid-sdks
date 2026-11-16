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
/// The Matrix / Tchap channel. The same document is sent to set the channel and
/// returned when it is read, so a client can round-trip it. An unset option is the
/// gateway's default and is never stored; an empty list does not restrict.
/// </summary>
public sealed partial record AiAgentMatrixChannelConfig
{
    /// <summary>
    /// Lets a Tchap bot hand decrypted messages to a model outside the cluster.
    /// </summary>
    [JsonPropertyName("allow_external_inference")]
    public bool? AllowExternalInference { get; init; }

    /// <summary>
    /// Room ids (<c>!opaque:server.name</c>) the bot answers in.
    /// </summary>
    [JsonPropertyName("allowed_rooms")]
    public IReadOnlyList<string>? AllowedRooms { get; init; }

    /// <summary>
    /// MXID globs (<c>*</c>, <c>?</c>) of the people the bot answers.
    /// </summary>
    [JsonPropertyName("allowed_users")]
    public IReadOnlyList<string>? AllowedUsers { get; init; }

    /// <summary>The <c>auto_join</c> property.</summary>
    [JsonPropertyName("auto_join")]
    public MatrixAutoJoinDto? AutoJoin { get; init; }

    /// <summary>
    /// Answer direct messages; needs a non-empty <c>allowed_users</c>. Absent: <c>true</c>
    /// with an <c>allowed_users</c>, else off.
    /// </summary>
    [JsonPropertyName("direct_messages")]
    public bool? DirectMessages { get; init; }

    /// <summary>
    /// Extra MAS hosts, for the gateway's <c>.well-known</c> check.
    /// </summary>
    [JsonPropertyName("extra_auth_hosts")]
    public IReadOnlyList<string>? ExtraAuthHosts { get; init; }

    /// <summary>
    /// Client-server API base URL, <c>https://</c>. Required with <c>generic</c>; refused with
    /// <c>tchap</c>, whose homeserver is <c>https://matrix.&lt;server name&gt;</c> of the MXID, a
    /// server under <c>tchap.gouv.fr</c>.
    /// </summary>
    [JsonPropertyName("homeserver_url")]
    public string? HomeserverUrl { get; init; }

    /// <summary>
    /// Id of a <c>plaintext</c> Passe Partout secret of this organization holding the
    /// bot's password. Required. Used only while the bot has no device.
    /// </summary>
    [JsonPropertyName("password_secret_id")]
    public Guid? PasswordSecretId { get; init; }

    /// <summary>The <c>preset</c> property.</summary>
    [JsonPropertyName("preset")]
    public MatrixPresetDto? Preset { get; init; }

    /// <summary>
    /// Id of a <c>plaintext</c> secret holding the recovery key Tchap web showed at
    /// account setup. Required. Used only while the bot has no device.
    /// </summary>
    [JsonPropertyName("recovery_key_secret_id")]
    public Guid? RecoveryKeySecretId { get; init; }

    /// <summary>The <c>unencrypted_rooms</c> property.</summary>
    [JsonPropertyName("unencrypted_rooms")]
    public MatrixUnencryptedRoomsDto? UnencryptedRooms { get; init; }

    /// <summary>
    /// The bot's MXID (<c>@localpart:server.name</c>). Required.
    /// </summary>
    [JsonPropertyName("user_id")]
    public string? UserId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AiAgentMatrixChannelConfig? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AllowExternalInference, other.AllowExternalInference)
        && global::Hyperfluid.Equality.Equal(AllowedRooms, other.AllowedRooms)
        && global::Hyperfluid.Equality.Equal(AllowedUsers, other.AllowedUsers)
        && global::Hyperfluid.Equality.Equal(AutoJoin, other.AutoJoin)
        && global::Hyperfluid.Equality.Equal(DirectMessages, other.DirectMessages)
        && global::Hyperfluid.Equality.Equal(ExtraAuthHosts, other.ExtraAuthHosts)
        && global::Hyperfluid.Equality.Equal(HomeserverUrl, other.HomeserverUrl)
        && global::Hyperfluid.Equality.Equal(PasswordSecretId, other.PasswordSecretId)
        && global::Hyperfluid.Equality.Equal(Preset, other.Preset)
        && global::Hyperfluid.Equality.Equal(RecoveryKeySecretId, other.RecoveryKeySecretId)
        && global::Hyperfluid.Equality.Equal(UnencryptedRooms, other.UnencryptedRooms)
        && global::Hyperfluid.Equality.Equal(UserId, other.UserId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AllowExternalInference));
        hash.Add(global::Hyperfluid.Equality.Hash(AllowedRooms));
        hash.Add(global::Hyperfluid.Equality.Hash(AllowedUsers));
        hash.Add(global::Hyperfluid.Equality.Hash(AutoJoin));
        hash.Add(global::Hyperfluid.Equality.Hash(DirectMessages));
        hash.Add(global::Hyperfluid.Equality.Hash(ExtraAuthHosts));
        hash.Add(global::Hyperfluid.Equality.Hash(HomeserverUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(PasswordSecretId));
        hash.Add(global::Hyperfluid.Equality.Hash(Preset));
        hash.Add(global::Hyperfluid.Equality.Hash(RecoveryKeySecretId));
        hash.Add(global::Hyperfluid.Equality.Hash(UnencryptedRooms));
        hash.Add(global::Hyperfluid.Equality.Hash(UserId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
