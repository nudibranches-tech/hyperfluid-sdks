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
/// Opening a ticket. No <c>status</c> and no assignee by construction — both are
/// decided by the conversation and by the platform team, never by the form.
/// </summary>
public sealed partial record CreateSupportTicketRequest
{
    /// <summary>The <c>body_markdown</c> property.</summary>
    [JsonPropertyName("body_markdown")]
    public required string BodyMarkdown { get; init; }

    /// <summary>The <c>category</c> property.</summary>
    [JsonPropertyName("category")]
    public TicketCategory? Category { get; init; }

    /// <summary>
    /// Context carried from the page the reporter was on. Everything here is
    /// shown to them on the form before the ticket is sent — the console
    /// collects nothing the customer has not seen.
    /// </summary>
    [JsonPropertyName("harbor_id")]
    public Guid? HarborId { get; init; }

    /// <summary>The <c>hyperfluid_version</c> property.</summary>
    [JsonPropertyName("hyperfluid_version")]
    public string? HyperfluidVersion { get; init; }

    /// <summary>
    /// Locale of the reporter's browser, as a language tag (<c>fr-FR</c>).
    /// </summary>
    [JsonPropertyName("locale")]
    public string? Locale { get; init; }

    /// <summary>The <c>priority</c> property.</summary>
    [JsonPropertyName("priority")]
    public TicketPriority? Priority { get; init; }

    /// <summary>The <c>resource_id</c> property.</summary>
    [JsonPropertyName("resource_id")]
    public string? ResourceId { get; init; }

    /// <summary>The <c>resource_kind</c> property.</summary>
    [JsonPropertyName("resource_kind")]
    public string? ResourceKind { get; init; }

    /// <summary>
    /// Path of the console page the reporter came from.
    /// </summary>
    [JsonPropertyName("route")]
    public string? Route { get; init; }

    /// <summary>The <c>subject</c> property.</summary>
    [JsonPropertyName("subject")]
    public required string Subject { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreateSupportTicketRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BodyMarkdown, other.BodyMarkdown)
        && global::Hyperfluid.Equality.Equal(Category, other.Category)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(HyperfluidVersion, other.HyperfluidVersion)
        && global::Hyperfluid.Equality.Equal(Locale, other.Locale)
        && global::Hyperfluid.Equality.Equal(Priority, other.Priority)
        && global::Hyperfluid.Equality.Equal(ResourceId, other.ResourceId)
        && global::Hyperfluid.Equality.Equal(ResourceKind, other.ResourceKind)
        && global::Hyperfluid.Equality.Equal(Route, other.Route)
        && global::Hyperfluid.Equality.Equal(Subject, other.Subject)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BodyMarkdown));
        hash.Add(global::Hyperfluid.Equality.Hash(Category));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(HyperfluidVersion));
        hash.Add(global::Hyperfluid.Equality.Hash(Locale));
        hash.Add(global::Hyperfluid.Equality.Hash(Priority));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceId));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceKind));
        hash.Add(global::Hyperfluid.Equality.Hash(Route));
        hash.Add(global::Hyperfluid.Equality.Hash(Subject));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
