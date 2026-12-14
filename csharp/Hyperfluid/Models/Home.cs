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
/// What <c>GET home</c> returns: the caller's teams and everything of the catalog.
/// </summary>
public sealed partial record Home
{
    /// <summary>
    /// The caller may change the settings, the AI model among them: "Configure a model" is offered
    /// to them, and a short note to everyone else. The service leaves it unset, the route sets it.
    /// </summary>
    [JsonPropertyName("can_change_settings")]
    public required bool CanChangeSettings { get; init; }

    /// <summary>
    /// The caller may create a team: "Create the team for this product" is offered, else a caller
    /// in no team is told to ask an administrator.
    /// </summary>
    [JsonPropertyName("can_create_team")]
    public required bool CanCreateTeam { get; init; }

    /// <summary>
    /// Every group, product and part, by name.
    /// </summary>
    [JsonPropertyName("nodes")]
    public required IReadOnlyList<Node> Nodes { get; init; }

    /// <summary>The <c>products</c> property.</summary>
    [JsonPropertyName("products")]
    public required IReadOnlyList<ProductSummary> Products { get; init; }

    /// <summary>The <c>settings</c> property.</summary>
    [JsonPropertyName("settings")]
    public required CatalogSettings Settings { get; init; }

    /// <summary>
    /// The caller may change the settings, is the only member of the organization, and the catalog
    /// has no product yet: the New product form suggests the Solo preset. Never set once the
    /// preset is Solo. The service leaves it unset: the route sets it, because it costs a read of
    /// the organization's members that [<c>Home::solo_candidate</c>] spares every other visit.
    /// </summary>
    [JsonPropertyName("suggest_solo")]
    public required bool SuggestSolo { get; init; }

    /// <summary>The <c>teams</c> property.</summary>
    [JsonPropertyName("teams")]
    public required IReadOnlyList<Team> Teams { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(Home? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CanChangeSettings, other.CanChangeSettings)
        && global::Hyperfluid.Equality.Equal(CanCreateTeam, other.CanCreateTeam)
        && global::Hyperfluid.Equality.Equal(Nodes, other.Nodes)
        && global::Hyperfluid.Equality.Equal(Products, other.Products)
        && global::Hyperfluid.Equality.Equal(Settings, other.Settings)
        && global::Hyperfluid.Equality.Equal(SuggestSolo, other.SuggestSolo)
        && global::Hyperfluid.Equality.Equal(Teams, other.Teams)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CanChangeSettings));
        hash.Add(global::Hyperfluid.Equality.Hash(CanCreateTeam));
        hash.Add(global::Hyperfluid.Equality.Hash(Nodes));
        hash.Add(global::Hyperfluid.Equality.Hash(Products));
        hash.Add(global::Hyperfluid.Equality.Hash(Settings));
        hash.Add(global::Hyperfluid.Equality.Hash(SuggestSolo));
        hash.Add(global::Hyperfluid.Equality.Hash(Teams));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
