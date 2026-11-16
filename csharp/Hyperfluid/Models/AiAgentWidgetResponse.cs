// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>AiAgentWidgetResponse</c> object.</summary>
public sealed partial record AiAgentWidgetResponse
{
    /// <summary>The <c>config</c> property.</summary>
    [JsonPropertyName("config")]
    public AiAgentWidgetConfig? Config { get; init; }

    /// <summary>
    /// The question cap visitors get, with the default applied.
    /// </summary>
    [JsonPropertyName("effective_max_question_length")]
    public required int EffectiveMaxQuestionLength { get; init; }

    /// <summary>The <c>enabled</c> property.</summary>
    [JsonPropertyName("enabled")]
    public required bool Enabled { get; init; }

    /// <summary>
    /// Why this agent cannot have a widget (a capability, no explicit tool list,
    /// general hfctl), when it cannot: enabling is refused with this message.
    /// </summary>
    [JsonPropertyName("ineligible_reason")]
    public string? IneligibleReason { get; init; }

    /// <summary>The <c>phase</c> property.</summary>
    [JsonPropertyName("phase")]
    public required AiAgentWidgetPhaseDto Phase { get; init; }

    /// <summary>The <c>script</c> property.</summary>
    [JsonPropertyName("script")]
    public AiAgentWidgetScript? Script { get; init; }

    /// <summary>
    /// What the owner should know before exposing this agent to anonymous visitors:
    /// what it can read, its service account's rights, and a proxy configuration
    /// that makes every visitor share one rate limit. Never blocks on its own.
    /// </summary>
    [JsonPropertyName("warnings")]
    public required IReadOnlyList<string> Warnings { get; init; }

    /// <summary>
    /// <c>wa_…</c>, the snippet's <c>data-agent</c>. Absent until the first enable.
    /// </summary>
    [JsonPropertyName("widget_id")]
    public string? WidgetId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AiAgentWidgetResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Config, other.Config)
        && global::Hyperfluid.Equality.Equal(EffectiveMaxQuestionLength, other.EffectiveMaxQuestionLength)
        && global::Hyperfluid.Equality.Equal(Enabled, other.Enabled)
        && global::Hyperfluid.Equality.Equal(IneligibleReason, other.IneligibleReason)
        && global::Hyperfluid.Equality.Equal(Phase, other.Phase)
        && global::Hyperfluid.Equality.Equal(Script, other.Script)
        && global::Hyperfluid.Equality.Equal(Warnings, other.Warnings)
        && global::Hyperfluid.Equality.Equal(WidgetId, other.WidgetId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Config));
        hash.Add(global::Hyperfluid.Equality.Hash(EffectiveMaxQuestionLength));
        hash.Add(global::Hyperfluid.Equality.Hash(Enabled));
        hash.Add(global::Hyperfluid.Equality.Hash(IneligibleReason));
        hash.Add(global::Hyperfluid.Equality.Hash(Phase));
        hash.Add(global::Hyperfluid.Equality.Hash(Script));
        hash.Add(global::Hyperfluid.Equality.Hash(Warnings));
        hash.Add(global::Hyperfluid.Equality.Hash(WidgetId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
