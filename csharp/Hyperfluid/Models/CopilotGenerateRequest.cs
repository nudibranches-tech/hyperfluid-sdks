// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>CopilotGenerateRequest</c> object.</summary>
public sealed partial record CopilotGenerateRequest
{
    /// <summary>The <c>current_widget</c> property.</summary>
    [JsonPropertyName("current_widget")]
    public DashboardWidget? CurrentWidget { get; init; }

    /// <summary>
    /// Data Dock whose schema grounds the generation.
    /// </summary>
    [JsonPropertyName("data_dock_id")]
    public required Guid DataDockId { get; init; }

    /// <summary>
    /// Titles of widgets already on the dashboard, so the copilot avoids
    /// duplicates and builds complementary ones (issue #2955).
    /// </summary>
    [JsonPropertyName("existing_widget_titles")]
    public IReadOnlyList<string>? ExistingWidgetTitles { get; init; }

    /// <summary>
    /// Prior conversation turns for context (issue #2955). Bounded server-side.
    /// </summary>
    [JsonPropertyName("history")]
    public IReadOnlyList<CopilotTurn>? History { get; init; }

    /// <summary>
    /// Model override; defaults to the platform's generation model.
    /// </summary>
    [JsonPropertyName("model")]
    public string? Model { get; init; }

    /// <summary>
    /// The user's natural-language ask ("bed occupancy by service, monthly").
    /// May be empty when <c>repair</c> drives the request.
    /// </summary>
    [JsonPropertyName("prompt")]
    public string? Prompt { get; init; }

    /// <summary>The <c>repair</c> property.</summary>
    [JsonPropertyName("repair")]
    public CopilotRepairContext? Repair { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CopilotGenerateRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CurrentWidget, other.CurrentWidget)
        && global::Hyperfluid.Equality.Equal(DataDockId, other.DataDockId)
        && global::Hyperfluid.Equality.Equal(ExistingWidgetTitles, other.ExistingWidgetTitles)
        && global::Hyperfluid.Equality.Equal(History, other.History)
        && global::Hyperfluid.Equality.Equal(Model, other.Model)
        && global::Hyperfluid.Equality.Equal(Prompt, other.Prompt)
        && global::Hyperfluid.Equality.Equal(Repair, other.Repair)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CurrentWidget));
        hash.Add(global::Hyperfluid.Equality.Hash(DataDockId));
        hash.Add(global::Hyperfluid.Equality.Hash(ExistingWidgetTitles));
        hash.Add(global::Hyperfluid.Equality.Hash(History));
        hash.Add(global::Hyperfluid.Equality.Hash(Model));
        hash.Add(global::Hyperfluid.Equality.Hash(Prompt));
        hash.Add(global::Hyperfluid.Equality.Hash(Repair));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
