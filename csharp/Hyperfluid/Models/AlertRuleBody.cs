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
/// Write payload; maps 1:1 to <c>AlertRuleInput</c>.
/// </summary>
public sealed partial record AlertRuleBody
{
    /// <summary>
    /// Notification channels of the organization this rule delivers to.
    /// Omitted: unchanged on update, none on create. <c>[]</c>: the rule follows
    /// its signal's routing again.
    /// </summary>
    [JsonPropertyName("channel_ids")]
    public IReadOnlyList<Guid>? ChannelIds { get; init; }

    /// <summary>The <c>comparator</c> property.</summary>
    [JsonPropertyName("comparator")]
    public required Comparator Comparator { get; init; }

    /// <summary>The <c>critical_value</c> property.</summary>
    [JsonPropertyName("critical_value")]
    public double? CriticalValue { get; init; }

    /// <summary>The <c>enabled</c> property.</summary>
    [JsonPropertyName("enabled")]
    public bool? Enabled { get; init; }

    /// <summary>
    /// Mirrors the column's own default: vmalert-style rules are usually left
    /// at five minutes unless a customer has a reason to tighten or loosen it.
    /// </summary>
    [JsonPropertyName("for_seconds")]
    public int? ForSeconds { get; init; }

    /// <summary>
    /// Id of the panel in the catalog, e.g. <c>trino_queued_queries</c>. The list comes from <c>GET
    /// /alertable-panels</c>.
    /// </summary>
    [JsonPropertyName("panel_id")]
    public required string PanelId { get; init; }

    /// <summary>The <c>resource_kind</c> property.</summary>
    [JsonPropertyName("resource_kind")]
    public required ResourceKind ResourceKind { get; init; }

    /// <summary>The <c>resource_name</c> property.</summary>
    [JsonPropertyName("resource_name")]
    public required string ResourceName { get; init; }

    /// <summary>
    /// The console-side identity of the watched resource — the same value the
    /// Monitoring page resolves to a <c>MonitoringTarget</c> for this kind.
    /// </summary>
    [JsonPropertyName("resource_ref")]
    public required string ResourceRef { get; init; }

    /// <summary>The <c>warning_value</c> property.</summary>
    [JsonPropertyName("warning_value")]
    public double? WarningValue { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AlertRuleBody? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ChannelIds, other.ChannelIds)
        && global::Hyperfluid.Equality.Equal(Comparator, other.Comparator)
        && global::Hyperfluid.Equality.Equal(CriticalValue, other.CriticalValue)
        && global::Hyperfluid.Equality.Equal(Enabled, other.Enabled)
        && global::Hyperfluid.Equality.Equal(ForSeconds, other.ForSeconds)
        && global::Hyperfluid.Equality.Equal(PanelId, other.PanelId)
        && global::Hyperfluid.Equality.Equal(ResourceKind, other.ResourceKind)
        && global::Hyperfluid.Equality.Equal(ResourceName, other.ResourceName)
        && global::Hyperfluid.Equality.Equal(ResourceRef, other.ResourceRef)
        && global::Hyperfluid.Equality.Equal(WarningValue, other.WarningValue)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ChannelIds));
        hash.Add(global::Hyperfluid.Equality.Hash(Comparator));
        hash.Add(global::Hyperfluid.Equality.Hash(CriticalValue));
        hash.Add(global::Hyperfluid.Equality.Hash(Enabled));
        hash.Add(global::Hyperfluid.Equality.Hash(ForSeconds));
        hash.Add(global::Hyperfluid.Equality.Hash(PanelId));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceKind));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceName));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceRef));
        hash.Add(global::Hyperfluid.Equality.Hash(WarningValue));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
