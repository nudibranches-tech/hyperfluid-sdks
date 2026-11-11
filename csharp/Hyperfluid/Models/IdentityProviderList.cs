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
/// The organization's brokers, and whether it may change them.
/// </summary>
public sealed partial record IdentityProviderList
{
    /// <summary>The <c>providers</c> property.</summary>
    [JsonPropertyName("providers")]
    public required IReadOnlyList<IdentityProvider> Providers { get; init; }

    /// <summary>
    /// A platform provider owns this organization's sign-in exclusively: its
    /// own brokers cannot be created, edited or enabled until it lets go.
    /// </summary>
    [JsonPropertyName("sign_in_enforced_by_platform")]
    public required bool SignInEnforcedByPlatform { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(IdentityProviderList? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Providers, other.Providers)
        && global::Hyperfluid.Equality.Equal(SignInEnforcedByPlatform, other.SignInEnforcedByPlatform)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Providers));
        hash.Add(global::Hyperfluid.Equality.Hash(SignInEnforcedByPlatform));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
