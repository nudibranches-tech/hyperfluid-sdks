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
/// One timeline entry.
/// </summary>
/// <remarks>
/// On the tenant plane <c>actor_display</c> has already been redacted to a generic
/// label for a platform actor, and assignment rows are absent entirely — both
/// in SQL, by <c>list_events_for_tenant</c>. Which member of the platform team
/// acted is internal routing, exactly as it is on [<c>SupportTicketResponse</c>];
/// the timeline is the one surface where that could otherwise leak, because
/// <c>PlatformAdminIdentity::actor()</c> is an email address.
/// </remarks>
public sealed partial record SupportTicketEventResponse
{
    /// <summary>The <c>actor_display</c> property.</summary>
    [JsonPropertyName("actor_display")]
    public required string ActorDisplay { get; init; }

    /// <summary>The <c>actor_kind</c> property.</summary>
    [JsonPropertyName("actor_kind")]
    public required MessageAuthorKind ActorKind { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>from_value</c> property.</summary>
    [JsonPropertyName("from_value")]
    public string? FromValue { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>kind</c> property.</summary>
    [JsonPropertyName("kind")]
    public required string Kind { get; init; }

    /// <summary>The <c>to_value</c> property.</summary>
    [JsonPropertyName("to_value")]
    public string? ToValue { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(SupportTicketEventResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ActorDisplay, other.ActorDisplay)
        && global::Hyperfluid.Equality.Equal(ActorKind, other.ActorKind)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(FromValue, other.FromValue)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(ToValue, other.ToValue)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ActorDisplay));
        hash.Add(global::Hyperfluid.Equality.Hash(ActorKind));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(FromValue));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(ToValue));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
