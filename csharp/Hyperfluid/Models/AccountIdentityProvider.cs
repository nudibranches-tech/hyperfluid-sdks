// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>AccountIdentityProvider</c> object.</summary>
public sealed partial record AccountIdentityProvider
{
    /// <summary>
    /// Alias of the provider in the organization's realm, the argument of the <c>idp_link</c> account
    /// action.
    /// </summary>
    [JsonPropertyName("alias")]
    public required string Alias { get; init; }

    /// <summary>The <c>display_name</c> property.</summary>
    [JsonPropertyName("display_name")]
    public required string DisplayName { get; init; }

    /// <summary>
    /// The organization's sign-in is enforced through this provider by the
    /// platform administrator: the link cannot be removed.
    /// </summary>
    [JsonPropertyName("enforced_by_platform")]
    public required bool EnforcedByPlatform { get; init; }

    /// <summary>The <c>linked</c> property.</summary>
    [JsonPropertyName("linked")]
    public required bool Linked { get; init; }

    /// <summary>
    /// Disabled by the platform while another provider owns the organization's
    /// sign-in: it cannot be linked or used meanwhile.
    /// </summary>
    [JsonPropertyName("suspended_by_platform")]
    public required bool SuspendedByPlatform { get; init; }

    /// <summary>
    /// The account's username at that provider, when linked.
    /// </summary>
    [JsonPropertyName("username")]
    public string? Username { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AccountIdentityProvider? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Alias, other.Alias)
        && global::Hyperfluid.Equality.Equal(DisplayName, other.DisplayName)
        && global::Hyperfluid.Equality.Equal(EnforcedByPlatform, other.EnforcedByPlatform)
        && global::Hyperfluid.Equality.Equal(Linked, other.Linked)
        && global::Hyperfluid.Equality.Equal(SuspendedByPlatform, other.SuspendedByPlatform)
        && global::Hyperfluid.Equality.Equal(Username, other.Username)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Alias));
        hash.Add(global::Hyperfluid.Equality.Hash(DisplayName));
        hash.Add(global::Hyperfluid.Equality.Hash(EnforcedByPlatform));
        hash.Add(global::Hyperfluid.Equality.Hash(Linked));
        hash.Add(global::Hyperfluid.Equality.Hash(SuspendedByPlatform));
        hash.Add(global::Hyperfluid.Equality.Hash(Username));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
