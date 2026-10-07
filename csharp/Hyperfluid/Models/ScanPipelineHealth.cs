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
/// The pipeline's own health, independent of any single scan's outcome — see
/// [<c>crate::hf_console::domain::workload_security::risk::pipeline_health</c>].
/// </summary>
public sealed partial record ScanPipelineHealth
{
    /// <summary>
    /// The pipeline cannot be trusted at all right now (stale inventory, no
    /// successful scan far past the interval while digests exist, or a
    /// dangerously outdated vulnerability database) — the UI should show a
    /// blocking banner, not just a warning badge.
    /// </summary>
    [JsonPropertyName("broken")]
    public required bool Broken { get; init; }

    /// <summary>
    /// Degraded but still trustworthy (elevated failure rate, or a backed-up
    /// queue) — worth a warning, not a blocking banner.
    /// </summary>
    [JsonPropertyName("degraded")]
    public required bool Degraded { get; init; }

    /// <summary>
    /// <c>true</c> when <c>workload_security.enabled = false</c> (chart/config) — the
    /// feature was deliberately switched off, so <c>broken</c>/<c>degraded</c> are
    /// always <c>false</c> here too (a disabled feature is not a pipeline
    /// failure, and the chart-gated vmalert rules key on <c>broken</c>/
    /// <c>degraded</c>, so a disabled deployment must not spuriously page).
    /// </summary>
    [JsonPropertyName("disabled")]
    public required bool Disabled { get; init; }

    /// <summary>The <c>failed</c> property.</summary>
    [JsonPropertyName("failed")]
    public required long Failed { get; init; }

    /// <summary>The <c>inflight</c> property.</summary>
    [JsonPropertyName("inflight")]
    public required long Inflight { get; init; }

    /// <summary>The <c>inventory_age_seconds</c> property.</summary>
    [JsonPropertyName("inventory_age_seconds")]
    public long? InventoryAgeSeconds { get; init; }

    /// <summary>The <c>oldest_success_age_seconds</c> property.</summary>
    [JsonPropertyName("oldest_success_age_seconds")]
    public long? OldestSuccessAgeSeconds { get; init; }

    /// <summary>The <c>reasons</c> property.</summary>
    [JsonPropertyName("reasons")]
    public required IReadOnlyList<string> Reasons { get; init; }

    /// <summary>The <c>trivy_db_age_hours</c> property.</summary>
    [JsonPropertyName("trivy_db_age_hours")]
    public long? TrivyDbAgeHours { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ScanPipelineHealth? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Broken, other.Broken)
        && global::Hyperfluid.Equality.Equal(Degraded, other.Degraded)
        && global::Hyperfluid.Equality.Equal(Disabled, other.Disabled)
        && global::Hyperfluid.Equality.Equal(Failed, other.Failed)
        && global::Hyperfluid.Equality.Equal(Inflight, other.Inflight)
        && global::Hyperfluid.Equality.Equal(InventoryAgeSeconds, other.InventoryAgeSeconds)
        && global::Hyperfluid.Equality.Equal(OldestSuccessAgeSeconds, other.OldestSuccessAgeSeconds)
        && global::Hyperfluid.Equality.Equal(Reasons, other.Reasons)
        && global::Hyperfluid.Equality.Equal(TrivyDbAgeHours, other.TrivyDbAgeHours)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Broken));
        hash.Add(global::Hyperfluid.Equality.Hash(Degraded));
        hash.Add(global::Hyperfluid.Equality.Hash(Disabled));
        hash.Add(global::Hyperfluid.Equality.Hash(Failed));
        hash.Add(global::Hyperfluid.Equality.Hash(Inflight));
        hash.Add(global::Hyperfluid.Equality.Hash(InventoryAgeSeconds));
        hash.Add(global::Hyperfluid.Equality.Hash(OldestSuccessAgeSeconds));
        hash.Add(global::Hyperfluid.Equality.Hash(Reasons));
        hash.Add(global::Hyperfluid.Equality.Hash(TrivyDbAgeHours));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
