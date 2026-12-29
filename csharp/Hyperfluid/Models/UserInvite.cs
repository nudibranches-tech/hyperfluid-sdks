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
/// A user created by invitation: they get an email to verify their address
/// and set a password.
/// </summary>
public sealed partial record UserInvite
{
    /// <summary>
    /// Client of the pool the email's "back to application" link returns to.
    /// Goes with <c>redirect_uri</c>: both or neither.
    /// </summary>
    [JsonPropertyName("client_id")]
    public string? ClientId { get; init; }

    /// <summary>The <c>email</c> property.</summary>
    [JsonPropertyName("email")]
    public required string Email { get; init; }

    /// <summary>The <c>first_name</c> property.</summary>
    [JsonPropertyName("first_name")]
    public string? FirstName { get; init; }

    /// <summary>The <c>last_name</c> property.</summary>
    [JsonPropertyName("last_name")]
    public string? LastName { get; init; }

    /// <summary>
    /// One of the redirect URIs registered on <c>client_id</c>, matched exactly.
    /// </summary>
    [JsonPropertyName("redirect_uri")]
    public string? RedirectUri { get; init; }

    /// <summary>
    /// Email the invitation now. With <c>false</c> the account is only created and
    /// the invitation can be sent later with <c>POST /users/{user_id}/invitation</c>.
    /// </summary>
    [JsonPropertyName("send_invitation")]
    public bool? SendInvitation { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(UserInvite? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ClientId, other.ClientId)
        && global::Hyperfluid.Equality.Equal(Email, other.Email)
        && global::Hyperfluid.Equality.Equal(FirstName, other.FirstName)
        && global::Hyperfluid.Equality.Equal(LastName, other.LastName)
        && global::Hyperfluid.Equality.Equal(RedirectUri, other.RedirectUri)
        && global::Hyperfluid.Equality.Equal(SendInvitation, other.SendInvitation)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ClientId));
        hash.Add(global::Hyperfluid.Equality.Hash(Email));
        hash.Add(global::Hyperfluid.Equality.Hash(FirstName));
        hash.Add(global::Hyperfluid.Equality.Hash(LastName));
        hash.Add(global::Hyperfluid.Equality.Hash(RedirectUri));
        hash.Add(global::Hyperfluid.Equality.Hash(SendInvitation));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
