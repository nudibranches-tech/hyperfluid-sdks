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
/// <c>PUT /findings/{identity_id}/triage</c>.
/// </summary>
public sealed partial record RedTeamTriageRequest
{
    /// <summary>
    /// Required for <c>accepted_risk</c>, and only there: in the future, and at
    /// most <c>redTeam.maxRiskAcceptanceDays</c> away. The finding returns to
    /// <c>open</c> when it passes.
    /// </summary>
    [JsonPropertyName("accepted_until")]
    public DateTimeOffset? AcceptedUntil { get; init; }

    /// <summary>
    /// Required for <c>accepted_risk</c> and <c>false_positive</c>; at most 2,000
    /// characters. Stored scrubbed of credential shapes.
    /// </summary>
    [JsonPropertyName("reason")]
    public string? Reason { get; init; }

    /// <summary>The <c>state</c> property.</summary>
    [JsonPropertyName("state")]
    public required RedTeamTriageState State { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RedTeamTriageRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AcceptedUntil, other.AcceptedUntil)
        && global::Hyperfluid.Equality.Equal(Reason, other.Reason)
        && global::Hyperfluid.Equality.Equal(State, other.State)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AcceptedUntil));
        hash.Add(global::Hyperfluid.Equality.Hash(Reason));
        hash.Add(global::Hyperfluid.Equality.Hash(State));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
