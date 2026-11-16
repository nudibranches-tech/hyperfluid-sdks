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
/// A rule plus its live evaluation, so the UI never has to reconstruct
/// pending/firing from raw timestamps itself.
/// </summary>
public sealed partial record AlertRuleDto
{
    /// <summary>
    /// Notification channels this rule delivers to. Empty: the rule follows
    /// its signal's routing (the bindings, else every enabled channel).
    /// </summary>
    [JsonPropertyName("channel_ids")]
    public required IReadOnlyList<Guid> ChannelIds { get; init; }

    /// <summary>The <c>comparator</c> property.</summary>
    [JsonPropertyName("comparator")]
    public required Comparator Comparator { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>critical_value</c> property.</summary>
    [JsonPropertyName("critical_value")]
    public double? CriticalValue { get; init; }

    /// <summary>The <c>enabled</c> property.</summary>
    [JsonPropertyName("enabled")]
    public required bool Enabled { get; init; }

    /// <summary>The <c>for_seconds</c> property.</summary>
    [JsonPropertyName("for_seconds")]
    public required int ForSeconds { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>last_error</c> property.</summary>
    [JsonPropertyName("last_error")]
    public string? LastError { get; init; }

    /// <summary>The <c>last_value</c> property.</summary>
    [JsonPropertyName("last_value")]
    public double? LastValue { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>The <c>panel_id</c> property.</summary>
    [JsonPropertyName("panel_id")]
    public required string PanelId { get; init; }

    /// <summary>The <c>resource_kind</c> property.</summary>
    [JsonPropertyName("resource_kind")]
    public required ResourceKind ResourceKind { get; init; }

    /// <summary>The <c>resource_name</c> property.</summary>
    [JsonPropertyName("resource_name")]
    public required string ResourceName { get; init; }

    /// <summary>The <c>resource_ref</c> property.</summary>
    [JsonPropertyName("resource_ref")]
    public required string ResourceRef { get; init; }

    /// <summary>
    /// "firing" | "pending" | "ok" | "unknown", derived here so every caller
    /// (console UI, CLI) renders the same thing without duplicating the rule.
    /// </summary>
    [JsonPropertyName("state")]
    public required string State { get; init; }

    /// <summary>The <c>updated_at</c> property.</summary>
    [JsonPropertyName("updated_at")]
    public required DateTimeOffset UpdatedAt { get; init; }

    /// <summary>The <c>warning_value</c> property.</summary>
    [JsonPropertyName("warning_value")]
    public double? WarningValue { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AlertRuleDto? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ChannelIds, other.ChannelIds)
        && global::Hyperfluid.Equality.Equal(Comparator, other.Comparator)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(CriticalValue, other.CriticalValue)
        && global::Hyperfluid.Equality.Equal(Enabled, other.Enabled)
        && global::Hyperfluid.Equality.Equal(ForSeconds, other.ForSeconds)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(LastError, other.LastError)
        && global::Hyperfluid.Equality.Equal(LastValue, other.LastValue)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(PanelId, other.PanelId)
        && global::Hyperfluid.Equality.Equal(ResourceKind, other.ResourceKind)
        && global::Hyperfluid.Equality.Equal(ResourceName, other.ResourceName)
        && global::Hyperfluid.Equality.Equal(ResourceRef, other.ResourceRef)
        && global::Hyperfluid.Equality.Equal(State, other.State)
        && global::Hyperfluid.Equality.Equal(UpdatedAt, other.UpdatedAt)
        && global::Hyperfluid.Equality.Equal(WarningValue, other.WarningValue)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ChannelIds));
        hash.Add(global::Hyperfluid.Equality.Hash(Comparator));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(CriticalValue));
        hash.Add(global::Hyperfluid.Equality.Hash(Enabled));
        hash.Add(global::Hyperfluid.Equality.Hash(ForSeconds));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(LastError));
        hash.Add(global::Hyperfluid.Equality.Hash(LastValue));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(PanelId));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceKind));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceName));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceRef));
        hash.Add(global::Hyperfluid.Equality.Hash(State));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(WarningValue));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
