// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>InvitationPreview</c> object.</summary>
public sealed partial record InvitationPreview
{
    /// <summary>The <c>access_summary</c> property.</summary>
    [JsonPropertyName("access_summary")]
    public InvitationAccessSummary? AccessSummary { get; init; }

    /// <summary>The <c>email</c> property.</summary>
    [JsonPropertyName("email")]
    public required string Email { get; init; }

    /// <summary>The <c>expires_at</c> property.</summary>
    [JsonPropertyName("expires_at")]
    public required DateTimeOffset ExpiresAt { get; init; }

    /// <summary>The <c>inviter_name</c> property.</summary>
    [JsonPropertyName("inviter_name")]
    public required string InviterName { get; init; }

    /// <summary>The <c>is_accepted</c> property.</summary>
    [JsonPropertyName("is_accepted")]
    public required bool IsAccepted { get; init; }

    /// <summary>The <c>is_declined</c> property.</summary>
    [JsonPropertyName("is_declined")]
    public required bool IsDeclined { get; init; }

    /// <summary>The <c>is_expired</c> property.</summary>
    [JsonPropertyName("is_expired")]
    public required bool IsExpired { get; init; }

    /// <summary>The <c>organization_name</c> property.</summary>
    [JsonPropertyName("organization_name")]
    public required string OrganizationName { get; init; }

    /// <summary>The <c>organization_slug</c> property.</summary>
    [JsonPropertyName("organization_slug")]
    public required string OrganizationSlug { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(InvitationPreview? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AccessSummary, other.AccessSummary)
        && global::Hyperfluid.Equality.Equal(Email, other.Email)
        && global::Hyperfluid.Equality.Equal(ExpiresAt, other.ExpiresAt)
        && global::Hyperfluid.Equality.Equal(InviterName, other.InviterName)
        && global::Hyperfluid.Equality.Equal(IsAccepted, other.IsAccepted)
        && global::Hyperfluid.Equality.Equal(IsDeclined, other.IsDeclined)
        && global::Hyperfluid.Equality.Equal(IsExpired, other.IsExpired)
        && global::Hyperfluid.Equality.Equal(OrganizationName, other.OrganizationName)
        && global::Hyperfluid.Equality.Equal(OrganizationSlug, other.OrganizationSlug)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AccessSummary));
        hash.Add(global::Hyperfluid.Equality.Hash(Email));
        hash.Add(global::Hyperfluid.Equality.Hash(ExpiresAt));
        hash.Add(global::Hyperfluid.Equality.Hash(InviterName));
        hash.Add(global::Hyperfluid.Equality.Hash(IsAccepted));
        hash.Add(global::Hyperfluid.Equality.Hash(IsDeclined));
        hash.Add(global::Hyperfluid.Equality.Hash(IsExpired));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationName));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationSlug));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
