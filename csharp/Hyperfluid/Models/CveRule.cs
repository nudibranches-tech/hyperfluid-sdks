// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>CveRule</c> object.</summary>
public sealed partial record CveRule
{
    /// <summary>The <c>actions</c> property.</summary>
    [JsonPropertyName("actions")]
    public required IReadOnlyList<CveAction> Actions { get; init; }

    /// <summary>The <c>alert_level</c> property.</summary>
    [JsonPropertyName("alert_level")]
    public required AlertLevel AlertLevel { get; init; }

    /// <summary>The <c>conditions</c> property.</summary>
    [JsonPropertyName("conditions")]
    public required RuleConditions Conditions { get; init; }

    /// <summary>The <c>description</c> property.</summary>
    [JsonPropertyName("description")]
    public string? Description { get; init; }

    /// <summary>The <c>enabled</c> property.</summary>
    [JsonPropertyName("enabled")]
    public required bool Enabled { get; init; }

    /// <summary>
    /// Minutes between first detection and enforcement. Alerts are never delayed.
    /// </summary>
    [JsonPropertyName("grace_minutes")]
    public required int GraceMinutes { get; init; }

    /// <summary>
    /// <c>preset:&lt;preset&gt;:&lt;slug&gt;</c> for a preset rule, a UUID otherwise.
    /// </summary>
    [JsonPropertyName("id")]
    public required string Id { get; init; }

    /// <summary>The <c>mode</c> property.</summary>
    [JsonPropertyName("mode")]
    public required PolicyMode Mode { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public Guid? OrganizationId { get; init; }

    /// <summary>The <c>origin</c> property.</summary>
    [JsonPropertyName("origin")]
    public required RuleOrigin Origin { get; init; }

    /// <summary>
    /// Workload kinds the rule applies to (empty = every kind).
    /// </summary>
    [JsonPropertyName("workload_kinds")]
    public IReadOnlyList<string>? WorkloadKinds { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CveRule? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Actions, other.Actions)
        && global::Hyperfluid.Equality.Equal(AlertLevel, other.AlertLevel)
        && global::Hyperfluid.Equality.Equal(Conditions, other.Conditions)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(Enabled, other.Enabled)
        && global::Hyperfluid.Equality.Equal(GraceMinutes, other.GraceMinutes)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(Mode, other.Mode)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(Origin, other.Origin)
        && global::Hyperfluid.Equality.Equal(WorkloadKinds, other.WorkloadKinds)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Actions));
        hash.Add(global::Hyperfluid.Equality.Hash(AlertLevel));
        hash.Add(global::Hyperfluid.Equality.Hash(Conditions));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(Enabled));
        hash.Add(global::Hyperfluid.Equality.Hash(GraceMinutes));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(Mode));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(Origin));
        hash.Add(global::Hyperfluid.Equality.Hash(WorkloadKinds));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
