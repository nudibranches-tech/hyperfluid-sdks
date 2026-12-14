// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>UserPoolClientStatus</c> object.</summary>
public sealed partial record UserPoolClientStatus
{
    /// <summary>The <c>clientId</c> property.</summary>
    [JsonPropertyName("clientId")]
    public string? ClientId { get; init; }

    /// <summary>The <c>conditions</c> property.</summary>
    [JsonPropertyName("conditions")]
    public IReadOnlyList<IReadOnlyDictionary<string, JsonNode>>? Conditions { get; init; }

    /// <summary>The <c>observedGeneration</c> property.</summary>
    [JsonPropertyName("observedGeneration")]
    public long? ObservedGeneration { get; init; }

    /// <summary>The <c>phase</c> property.</summary>
    [JsonPropertyName("phase")]
    public UserPoolPhase? Phase { get; init; }

    /// <summary>
    /// Facade id of the pool <c>client_id</c> is registered in. A client whose
    /// <c>poolRef</c> moved is unregistered from this pool first.
    /// </summary>
    [JsonPropertyName("poolId")]
    public string? PoolId { get; init; }

    /// <summary>
    /// Secret in the same namespace holding <c>client_id</c>, <c>client_secret</c> and
    /// <c>issuer</c> (Confidential and Machine only).
    /// </summary>
    [JsonPropertyName("secretName")]
    public string? SecretName { get; init; }

    /// <summary>
    /// The <c>ROTATE_SECRET_ANNOTATION</c> value the current secret answers.
    /// </summary>
    [JsonPropertyName("secretRotation")]
    public string? SecretRotation { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(UserPoolClientStatus? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ClientId, other.ClientId)
        && global::Hyperfluid.Equality.Equal(Conditions, other.Conditions)
        && global::Hyperfluid.Equality.Equal(ObservedGeneration, other.ObservedGeneration)
        && global::Hyperfluid.Equality.Equal(Phase, other.Phase)
        && global::Hyperfluid.Equality.Equal(PoolId, other.PoolId)
        && global::Hyperfluid.Equality.Equal(SecretName, other.SecretName)
        && global::Hyperfluid.Equality.Equal(SecretRotation, other.SecretRotation)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ClientId));
        hash.Add(global::Hyperfluid.Equality.Hash(Conditions));
        hash.Add(global::Hyperfluid.Equality.Hash(ObservedGeneration));
        hash.Add(global::Hyperfluid.Equality.Hash(Phase));
        hash.Add(global::Hyperfluid.Equality.Hash(PoolId));
        hash.Add(global::Hyperfluid.Equality.Hash(SecretName));
        hash.Add(global::Hyperfluid.Equality.Hash(SecretRotation));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
