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
/// Aggregated egress flows for a workstation pod. Best-effort: Hubble
/// Relay's ring buffer, not a complete historical record — see the module doc.
/// </summary>
public sealed partial record DevWorkstationEgressFlowsResponse
{
    /// <summary>The <c>flows</c> property.</summary>
    [JsonPropertyName("flows")]
    public required IReadOnlyList<EgressFlowSummaryDto> Flows { get; init; }

    /// <summary>
    /// Effective lookback window this response covers, in seconds.
    /// </summary>
    [JsonPropertyName("window_secs")]
    public required long WindowSecs { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DevWorkstationEgressFlowsResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Flows, other.Flows)
        && global::Hyperfluid.Equality.Equal(WindowSecs, other.WindowSecs)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Flows));
        hash.Add(global::Hyperfluid.Equality.Hash(WindowSecs));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
