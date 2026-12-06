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
/// Who holds a role, by kind.
/// </summary>
public sealed partial record RoleHolders
{
    /// <summary>The <c>groups</c> property.</summary>
    [JsonPropertyName("groups")]
    public required int Groups { get; init; }

    /// <summary>The <c>service_accounts</c> property.</summary>
    [JsonPropertyName("service_accounts")]
    public required int ServiceAccounts { get; init; }

    /// <summary>The <c>users</c> property.</summary>
    [JsonPropertyName("users")]
    public required int Users { get; init; }

    /// <summary>
    /// Holders that got the role through an approved access request.
    /// </summary>
    [JsonPropertyName("via_requests")]
    public required int ViaRequests { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RoleHolders? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Groups, other.Groups)
        && global::Hyperfluid.Equality.Equal(ServiceAccounts, other.ServiceAccounts)
        && global::Hyperfluid.Equality.Equal(Users, other.Users)
        && global::Hyperfluid.Equality.Equal(ViaRequests, other.ViaRequests)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Groups));
        hash.Add(global::Hyperfluid.Equality.Hash(ServiceAccounts));
        hash.Add(global::Hyperfluid.Equality.Hash(Users));
        hash.Add(global::Hyperfluid.Equality.Hash(ViaRequests));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
