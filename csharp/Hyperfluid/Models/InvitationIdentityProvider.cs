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
/// An identity provider offered on the invitation page, so the invitee can
/// sign in through it instead of setting a password. Only the fields the public
/// invite page needs — never any secret.
/// </summary>
public sealed partial record InvitationIdentityProvider
{
    /// <summary>The <c>alias</c> property.</summary>
    [JsonPropertyName("alias")]
    public required string Alias { get; init; }

    /// <summary>The <c>display_name</c> property.</summary>
    [JsonPropertyName("display_name")]
    public required string DisplayName { get; init; }

    /// <summary>
    /// The organization signs in only through this provider (a platform
    /// provider in exclusive mode): the invite page offers no password form.
    /// </summary>
    [JsonPropertyName("enforced")]
    public required bool Enforced { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(InvitationIdentityProvider? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Alias, other.Alias)
        && global::Hyperfluid.Equality.Equal(DisplayName, other.DisplayName)
        && global::Hyperfluid.Equality.Equal(Enforced, other.Enforced)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Alias));
        hash.Add(global::Hyperfluid.Equality.Hash(DisplayName));
        hash.Add(global::Hyperfluid.Equality.Hash(Enforced));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
