// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>UserPoolStatus</c> object.</summary>
public sealed partial record UserPoolStatus
{
    /// <summary>The <c>conditions</c> property.</summary>
    [JsonPropertyName("conditions")]
    public IReadOnlyList<IReadOnlyDictionary<string, JsonNode>>? Conditions { get; init; }

    /// <summary>
    /// The host the pool is served on, allocated once and never recomputed.
    /// </summary>
    [JsonPropertyName("host")]
    public string? Host { get; init; }

    /// <summary>The <c>issuer</c> property.</summary>
    [JsonPropertyName("issuer")]
    public string? Issuer { get; init; }

    /// <summary>The <c>observedGeneration</c> property.</summary>
    [JsonPropertyName("observedGeneration")]
    public long? ObservedGeneration { get; init; }

    /// <summary>The <c>phase</c> property.</summary>
    [JsonPropertyName("phase")]
    public UserPoolPhase? Phase { get; init; }

    /// <summary>
    /// The facade's id for the pool, stable for its whole life.
    /// </summary>
    [JsonPropertyName("poolId")]
    public string? PoolId { get; init; }

    /// <summary>
    /// Codes of the security rules the operator applied to the spec
    /// (<c>Restriction::code</c>), for the console to explain.
    /// </summary>
    [JsonPropertyName("restrictions")]
    public IReadOnlyList<string>? Restrictions { get; init; }

    /// <summary>
    /// The pool's client in the organization's realm, deleted once the staff
    /// connection leaves the spec.
    /// </summary>
    [JsonPropertyName("staffClient")]
    public string? StaffClient { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(UserPoolStatus? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Conditions, other.Conditions)
        && global::Hyperfluid.Equality.Equal(Host, other.Host)
        && global::Hyperfluid.Equality.Equal(Issuer, other.Issuer)
        && global::Hyperfluid.Equality.Equal(ObservedGeneration, other.ObservedGeneration)
        && global::Hyperfluid.Equality.Equal(Phase, other.Phase)
        && global::Hyperfluid.Equality.Equal(PoolId, other.PoolId)
        && global::Hyperfluid.Equality.Equal(Restrictions, other.Restrictions)
        && global::Hyperfluid.Equality.Equal(StaffClient, other.StaffClient)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Conditions));
        hash.Add(global::Hyperfluid.Equality.Hash(Host));
        hash.Add(global::Hyperfluid.Equality.Hash(Issuer));
        hash.Add(global::Hyperfluid.Equality.Hash(ObservedGeneration));
        hash.Add(global::Hyperfluid.Equality.Hash(Phase));
        hash.Add(global::Hyperfluid.Equality.Hash(PoolId));
        hash.Add(global::Hyperfluid.Equality.Hash(Restrictions));
        hash.Add(global::Hyperfluid.Equality.Hash(StaffClient));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
