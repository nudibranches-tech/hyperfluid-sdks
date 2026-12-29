// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>MatrixBotBody</c> object.</summary>
public sealed partial record MatrixBotBody
{
    /// <summary>
    /// Whether the bot may post into a room that is not end-to-end encrypted. Off unless set.
    /// </summary>
    [JsonPropertyName("allow_unencrypted_rooms")]
    public bool? AllowUnencryptedRooms { get; init; }

    /// <summary>
    /// Generic preset only (<c>https://…</c>); refused with Tchap, whose homeserver follows from
    /// the MXID.
    /// </summary>
    [JsonPropertyName("homeserver_url")]
    public string? HomeserverUrl { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>
    /// Plaintext secret holding the bot account's password.
    /// </summary>
    [JsonPropertyName("password_secret_id")]
    public required Guid PasswordSecretId { get; init; }

    /// <summary>The <c>preset</c> property.</summary>
    [JsonPropertyName("preset")]
    public required MatrixBotPreset Preset { get; init; }

    /// <summary>
    /// Plaintext secret holding the recovery key the account showed at setup.
    /// </summary>
    [JsonPropertyName("recovery_key_secret_id")]
    public required Guid RecoveryKeySecretId { get; init; }

    /// <summary>
    /// The bot's MXID, e.g. <c>@bot-alerts:agent.example.tchap.gouv.fr</c>.
    /// </summary>
    [JsonPropertyName("user_id")]
    public required string UserId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(MatrixBotBody? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AllowUnencryptedRooms, other.AllowUnencryptedRooms)
        && global::Hyperfluid.Equality.Equal(HomeserverUrl, other.HomeserverUrl)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(PasswordSecretId, other.PasswordSecretId)
        && global::Hyperfluid.Equality.Equal(Preset, other.Preset)
        && global::Hyperfluid.Equality.Equal(RecoveryKeySecretId, other.RecoveryKeySecretId)
        && global::Hyperfluid.Equality.Equal(UserId, other.UserId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AllowUnencryptedRooms));
        hash.Add(global::Hyperfluid.Equality.Hash(HomeserverUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(PasswordSecretId));
        hash.Add(global::Hyperfluid.Equality.Hash(Preset));
        hash.Add(global::Hyperfluid.Equality.Hash(RecoveryKeySecretId));
        hash.Add(global::Hyperfluid.Equality.Hash(UserId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
