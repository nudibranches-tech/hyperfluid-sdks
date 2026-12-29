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
/// Records the OIDC client the platform provisioned for a container app.
/// </summary>
public sealed partial record ContainerAppAuthStatus
{
    /// <summary>
    /// <c>client_id</c> of the OIDC client this app signs users in with.
    /// </summary>
    [JsonPropertyName("clientId")]
    public required string ClientId { get; init; }

    /// <summary>
    /// Organization realm the client lives in, or the pool id when the app
    /// signs in through a user pool.
    /// </summary>
    [JsonPropertyName("realm")]
    public required string Realm { get; init; }

    /// <summary>
    /// The <c>UserPool</c> the app signs in through; absent for the organization
    /// realm.
    /// </summary>
    [JsonPropertyName("userPool")]
    public string? UserPool { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ContainerAppAuthStatus? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ClientId, other.ClientId)
        && global::Hyperfluid.Equality.Equal(Realm, other.Realm)
        && global::Hyperfluid.Equality.Equal(UserPool, other.UserPool)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ClientId));
        hash.Add(global::Hyperfluid.Equality.Hash(Realm));
        hash.Add(global::Hyperfluid.Equality.Hash(UserPool));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
